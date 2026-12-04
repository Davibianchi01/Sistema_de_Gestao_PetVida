package br.com.petvida.bo;

import br.com.petvida.dao.FuncionarioDAO;
import br.com.petvida.dto.FuncionarioDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioBO {

    private final FuncionarioDAO dao =
            new FuncionarioDAO();

    private final SetorBO setorBO =
            new SetorBO();

    // listar
    public List<FuncionarioDTO> listarFuncionarios()
            throws SQLException {
        return dao.listarFuncionarios();
    }

    // buscar
    public FuncionarioDTO buscarPorCodigo(int codigo)
            throws SQLException {

        validarCodigo(codigo);
        return dao.buscarPorCodigo(codigo);
    }

    // cadastrar
    public void cadastrarFuncionario(FuncionarioDTO f)
            throws SQLException {

        validarFuncionario(f);

        if (dao.buscarPorCodigo(f.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "Codigo ja cadastrado.");
        }

        if (dao.buscarPorCpf(f.getCpf()) != null) {
            throw new IllegalArgumentException(
                    "CPF ja cadastrado.");
        }

        dao.cadastrarFuncionario(f);
    }

    // atualizar
    public boolean atualizarFuncionario(FuncionarioDTO f)
            throws SQLException {

        validarFuncionario(f);

        FuncionarioDTO existente =
                dao.buscarPorCodigo(f.getCodigo());

        if (existente == null) {
            return false;
        }

        FuncionarioDTO mesmoCpf =
                dao.buscarPorCpf(f.getCpf());

        if (mesmoCpf != null &&
                mesmoCpf.getCodigo() != f.getCodigo()) {

            throw new IllegalArgumentException(
                    "CPF pertence a outro funcionario.");
        }

        return dao.atualizarFuncionario(f);
    }

    // excluir
    public boolean excluirFuncionario(int codigo)
            throws SQLException {

        validarCodigo(codigo);
        return dao.excluirFuncionario(codigo);
    }

    // validar codigo
    private void validarCodigo(int codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "Codigo deve ser maior que zero.");
        }
    }

    // validar funcionario
    private void validarFuncionario(FuncionarioDTO f)
            throws SQLException {

        if (f == null) {
            throw new IllegalArgumentException(
                    "Funcionario nao pode ser nulo.");
        }

        validarCodigo(f.getCodigo());

        if (f.getNome() == null ||
                f.getNome().isBlank() ||
                f.getNome().length() > 100) {

            throw new IllegalArgumentException(
                    "Nome obrigatorio (maximo 100 caracteres).");
        }

        if (f.getCpf() == null ||
                !f.getCpf().matches(
                        "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {

            throw new IllegalArgumentException(
                    "CPF deve estar no formato 000.000.000-00.");
        }

        if (f.getTelefone() != null &&
                f.getTelefone().length() > 20) {

            throw new IllegalArgumentException(
                    "Telefone deve ter ate 20 caracteres.");
        }

        // corresponde ao VARCHAR(150) da coluna funcionario.endereco.
        if (f.getEndereco() != null &&
                f.getEndereco().length() > 150) {
            throw new IllegalArgumentException(
                    "Endereço deve ter no máximo 150 caracteres.");
        }

        // O DAO aceita cargo por nome (MVC legado) ou por codigo.
        // Quando os dois forem enviados, o DAO compara nome e codigo.
        Integer codigoCargo = f.getCodigoCargo();
        String nomeCargo = f.getCargo();

        if (codigoCargo != null && codigoCargo <= 0) {
            throw new IllegalArgumentException(
                    "Codigo do cargo deve ser maior que zero.");
        }

        if ((nomeCargo == null || nomeCargo.isBlank()) &&
                codigoCargo == null) {
            throw new IllegalArgumentException(
                    "Selecione um cargo cadastrado.");
        }

        if (nomeCargo != null && nomeCargo.length() > 50) {
            throw new IllegalArgumentException(
                    "Nome do cargo deve ter no maximo 50 caracteres.");
        }

        if (f.getSalario() == null ||
                f.getSalario().compareTo(BigDecimal.ZERO) < 0 ||
                f.getSalario().compareTo(
                        new BigDecimal("99999999.99")) > 0 ||
                f.getSalario().scale() > 2) {

            throw new IllegalArgumentException(
                    "Salario invalido. Use ate 2 casas decimais.");
        }

        if (f.getCodigoSetor() <= 0 ||
                setorBO.buscarPorCodigo(f.getCodigoSetor()) == null) {

            throw new IllegalArgumentException(
                    "Selecione um setor existente.");
        }
    }
}