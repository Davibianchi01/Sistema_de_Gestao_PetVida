package br.com.petvida.testes;

import br.com.petvida.dao.FuncionarioDAO;
import br.com.petvida.dto.FuncionarioDTO;
import br.com.petvida.util.ConexaoMySQL;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public final class TesteFuncionarioCrudSeguro {

    private static final String NOME_TESTE = "PETVIDA TESTE TEMPORARIO";
    private static final String ENDERECO_INICIAL = "Rua Teste de Integracao, 100";
    private static final String ENDERECO_ATUALIZADO = "Rua Teste de Integracao, 200";

    private TesteFuncionarioCrudSeguro() {
    }

    public static void main(String[] args) throws Exception {
        FuncionarioDAO dao = new FuncionarioDAO();
        CargoExistente cargo = buscarCargoExistente();
        int codigoSetor = buscarSetorExistente();
        int codigoTeste = encontrarCodigoLivre(dao);
        String cpfTeste = gerarCpfFicticioValido(codigoTeste);
        boolean registroCriado = false;

        System.out.println("=== PETVIDA | TESTE CRUD DE FUNCIONARIO ===");
        System.out.println("Registro temporario: " + codigoTeste);
        System.out.println("Cargo utilizado: " + cargo.nome());
        System.out.println("Setor utilizado: " + codigoSetor);

        try {
            FuncionarioDTO novo = new FuncionarioDTO(
                    codigoTeste,
                    NOME_TESTE,
                    cpfTeste,
                    "(47) 99999-0000",
                    cargo.nome(),
                    new BigDecimal("2100.00"),
                    codigoSetor
            );
            novo.setCodigoCargo(cargo.codigo());
            novo.setEndereco(ENDERECO_INICIAL);

            dao.cadastrarFuncionario(novo);
            registroCriado = true;
            System.out.println("[OK] Cadastro realizado");

            FuncionarioDTO salvo = exigirFuncionario(dao.buscarPorCodigo(codigoTeste));
            validarIgual("CPF cadastrado", cpfTeste, salvo.getCpf());
            validarIgual("Endereco cadastrado", ENDERECO_INICIAL, salvo.getEndereco());
            validarIgual("Codigo cargo cadastrado", cargo.codigo(), salvo.getCodigoCargo());
            validarIgual("Codigo setor cadastrado", codigoSetor, salvo.getCodigoSetor());
            validarIgual("Busca por CPF", codigoTeste,
                    exigirFuncionario(dao.buscarPorCpf(cpfTeste)).getCodigo());
            System.out.println("[OK] Leitura, endereco, cargo, setor e CPF conferidos");

            salvo.setNome("PETVIDA TESTE ATUALIZADO");
            salvo.setTelefone("(47) 98888-0000");
            salvo.setEndereco(ENDERECO_ATUALIZADO);
            salvo.setSalario(new BigDecimal("2350.00"));
            if (!dao.atualizarFuncionario(salvo)) {
                throw new IllegalStateException("DAO nao atualizou o funcionario temporario.");
            }
            System.out.println("[OK] Atualizacao realizada");

            FuncionarioDTO atualizado = exigirFuncionario(dao.buscarPorCodigo(codigoTeste));
            validarIgual("Endereco atualizado", ENDERECO_ATUALIZADO, atualizado.getEndereco());
            validarIgual("Nome atualizado", "PETVIDA TESTE ATUALIZADO", atualizado.getNome());
            validarIgual("Telefone atualizado", "(47) 98888-0000", atualizado.getTelefone());
            if (atualizado.getSalario() == null
                    || atualizado.getSalario().compareTo(new BigDecimal("2350.00")) != 0) {
                throw new IllegalStateException("Salario nao foi atualizado no MySQL.");
            }
            List<FuncionarioDTO> listagem = dao.listarFuncionarios();
            boolean encontrado = listagem.stream().anyMatch(f ->
                    f.getCodigo() == codigoTeste
                            && ENDERECO_ATUALIZADO.equals(f.getEndereco()));
            if (!encontrado) {
                throw new IllegalStateException("Listagem nao trouxe o endereco atualizado.");
            }
            System.out.println("[OK] Atualizacao confirmada em busca por codigo e listagem");

            if (!dao.excluirFuncionario(codigoTeste)) {
                throw new IllegalStateException("Exclusao nao removeu o registro temporario.");
            }
            registroCriado = false;
            if (dao.buscarPorCodigo(codigoTeste) != null) {
                throw new IllegalStateException("Registro ainda existe apos a exclusao.");
            }
            System.out.println("[OK] Exclusao confirmada");
            System.out.println("\nSUCESSO: cadastro, consulta, atualizacao e exclusao foram validados.");
            System.out.println("Nenhum funcionario permanente foi alterado.");

        } finally {
            if (registroCriado) {
                FuncionarioDTO existente = dao.buscarPorCodigo(codigoTeste);
                if (existente != null && cpfTeste.equals(existente.getCpf())) {
                    try {
                        dao.excluirFuncionario(codigoTeste);
                        System.out.println("[LIMPEZA] Registro temporario removido.");
                    } catch (SQLException e) {
                        System.err.println("[ATENCAO] Limpeza falhou. Verifique APENAS o codigo "
                                + codigoTeste + " / CPF " + cpfTeste + ": " + e.getMessage());
                    }
                }
            }
        }
    }

    private static FuncionarioDTO exigirFuncionario(FuncionarioDTO funcionario) {
        if (funcionario == null) {
            throw new IllegalStateException("Funcionario temporario nao encontrado.");
        }
        return funcionario;
    }

    private static void validarIgual(String campo, Object esperado, Object atual) {
        if (!Objects.equals(esperado, atual)) {
            throw new IllegalStateException(campo + " | esperado: " + esperado
                    + " | encontrado: " + atual);
        }
    }

    private static CargoExistente buscarCargoExistente() throws SQLException {
        String sql = "SELECT codigo, nome FROM cargo ORDER BY codigo LIMIT 1";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (!rs.next()) {
                throw new IllegalStateException("Nenhum cargo cadastrado para testar.");
            }
            return new CargoExistente(rs.getInt("codigo"), rs.getString("nome"));
        }
    }

    private static int buscarSetorExistente() throws SQLException {
        String sql = "SELECT codigo FROM setor ORDER BY codigo LIMIT 1";
        try (Connection conexao = ConexaoMySQL.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (!rs.next()) {
                throw new IllegalStateException("Nenhum setor cadastrado para testar.");
            }
            return rs.getInt("codigo");
        }
    }

    private static int encontrarCodigoLivre(FuncionarioDAO dao) throws SQLException {
        for (int codigo = 900001; codigo <= 900500; codigo++) {
            String cpf = gerarCpfFicticioValido(codigo);
            if (dao.buscarPorCodigo(codigo) == null && dao.buscarPorCpf(cpf) == null) {
                return codigo;
            }
        }
        throw new IllegalStateException("Nao ha codigo temporario livre na faixa reservada.");
    }

    private static String gerarCpfFicticioValido(int codigo) {
        String noveDigitos = "9" + String.format("%08d", codigo);
        int primeiro = digitoVerificador(noveDigitos, 10);
        int segundo = digitoVerificador(noveDigitos + primeiro, 11);
        String cpf = noveDigitos + primeiro + segundo;
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "."
                + cpf.substring(6, 9) + "-" + cpf.substring(9);
    }

    private static int digitoVerificador(String base, int pesoInicial) {
        int soma = 0;
        for (int i = 0; i < base.length(); i++) {
            soma += Character.digit(base.charAt(i), 10) * (pesoInicial - i);
        }
        int resto = (soma * 10) % 11;
        return resto == 10 ? 0 : resto;
    }

    private record CargoExistente(int codigo, String nome) {
    }
}