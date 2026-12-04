package br.com.petvida.bo;

import br.com.petvida.dao.AnimalDAO;
import br.com.petvida.dao.ConsultaDAO;
import br.com.petvida.dao.FuncionarioDAO;
import br.com.petvida.dto.ConsultaDTO;
import br.com.petvida.dto.FuncionarioDTO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ConsultaBO {

    private final ConsultaDAO consultaDAO =
            new ConsultaDAO();

    private final AnimalDAO animalDAO =
            new AnimalDAO();

    private final FuncionarioDAO funcionarioDAO =
            new FuncionarioDAO();

    // listar consultas
    public List<ConsultaDTO> listarConsultas()
            throws SQLException {

        return consultaDAO.listarConsultas();
    }

    // buscar consulta
    public ConsultaDTO buscarPorCodigo(int codigo)
            throws SQLException {

        validarCodigo(codigo);
        return consultaDAO.buscarPorCodigo(codigo);
    }

    // cadastrar consulta
    public void cadastrarConsulta(ConsultaDTO consulta)
            throws SQLException {

        validarConsulta(consulta);

        if (consultaDAO.buscarPorCodigo(
                consulta.getCodigo()) != null) {

            throw new IllegalArgumentException(
                    "Ja existe uma consulta com este codigo.");
        }

        consultaDAO.cadastrarConsulta(consulta);
    }

    // atualizar consulta
    public boolean atualizarConsulta(ConsultaDTO consulta)
            throws SQLException {

        validarConsulta(consulta);

        return consultaDAO.atualizarConsulta(consulta);
    }

    // excluir consulta
    public boolean excluirConsulta(int codigo)
            throws SQLException {

        validarCodigo(codigo);

        return consultaDAO.excluirConsulta(codigo);
    }

    private void validarCodigo(int codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "Codigo deve ser maior que zero.");
        }
    }

    // identificar veterinario pelo cargo
    // Reutiliza a regra do DTO (Veterinario/Veterinaria, com ou sem acento).
    // Utilizado pela tela e pela validacao de cadastro/atualizacao.

    public static boolean ehVeterinario(FuncionarioDTO funcionario) {
        return funcionario != null && funcionario.ehVeterinario();
    }

    // validar consulta
    private void validarConsulta(ConsultaDTO consulta)
            throws SQLException {

        if (consulta == null) {
            throw new IllegalArgumentException(
                    "Consulta nao pode ser nula.");
        }

        validarCodigo(consulta.getCodigo());

        if (consulta.getDataConsulta() == null) {
            throw new IllegalArgumentException(
                    "Data da consulta e obrigatoria.");
        }

        if (consulta.getHorario() == null) {
            throw new IllegalArgumentException(
                    "Horario da consulta e obrigatorio.");
        }

        if (consulta.getValor() == null ||
                consulta.getValor().compareTo(
                        BigDecimal.ZERO) < 0 ||
                consulta.getValor().compareTo(
                        new BigDecimal("99999999.99")) > 0 ||
                consulta.getValor().scale() > 2) {

            throw new IllegalArgumentException(
                    "Valor invalido. Use ate 2 casas decimais.");
        }

        if (consulta.getDiagnostico() != null &&
                consulta.getDiagnostico().length() > 255) {

            throw new IllegalArgumentException(
                    "Diagnostico deve ter ate 255 caracteres.");
        }

        // verificar animal
        if (consulta.getCodigoAnimal() <= 0 ||
                animalDAO.buscarPorCodigo(
                        consulta.getCodigoAnimal()) == null) {

            throw new IllegalArgumentException(
                    "Animal nao encontrado no banco.");
        }

        // verificar veterinario
        FuncionarioDTO veterinario =
                funcionarioDAO.buscarPorCodigo(
                        consulta.getCodigoVeterinario());

        if (!ehVeterinario(veterinario)) {

            throw new IllegalArgumentException(
                    "Selecione um funcionario veterinario.");
        }
    }
}