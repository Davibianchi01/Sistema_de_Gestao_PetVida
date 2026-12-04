package br.com.petvida.bo;

import br.com.petvida.dao.SetorDAO;
import br.com.petvida.dto.SetorDTO;
import java.sql.SQLException;
import java.util.List;

public class SetorBO {

    private final SetorDAO setorDAO;

    public SetorBO() {
        this.setorDAO = new SetorDAO();
    }

    // listar todos os setores
    public List<SetorDTO> listarSetores() throws SQLException {
        return setorDAO.listarSetores();
    }

    // buscar setores pelo codigo
    public SetorDTO buscarPorCodigo(int codigo) throws SQLException {

        validarCodigo(codigo);

        return setorDAO.buscarPorCodigo(codigo);
    }

    // cadastrar novo setor
    public void cadastrarSetor(SetorDTO setor) throws SQLException {

        validarSetor(setor);

        if (setorDAO.buscarPorCodigo(setor.getCodigo()) != null) {
            throw new IllegalStateException(
                    "Ja existe um setor com esse codigo.");
        }

        setorDAO.cadastrarSetor(setor);
    }

    // atualizar setor
    public boolean atualizarSetor(SetorDTO setor) throws SQLException {

        validarSetor(setor);

        return setorDAO.atualizarSetor(setor);
    }

    // excluir setor
    public boolean excluirSetor(int codigo) throws SQLException {

        validarCodigo(codigo);

        return setorDAO.excluirSetor(codigo);
    }

    // validar codigo
    private void validarCodigo(int codigo) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "O codigo do setor deve ser maior que zero.");
        }
    }

    // validar dados dos setor
    private void validarSetor(SetorDTO setor) {

        if (setor == null) {
            throw new IllegalArgumentException(
                    "Setor nao pode ser nulo.");
        }

        validarCodigo(setor.getCodigo());

        if (setor.getNome() == null ||
                setor.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do setor e obrigatorio.");
        }

        if (setor.getNome().length() > 50) {
            throw new IllegalArgumentException(
                    "O nome deve ter no maximo 50 caracteres.");
        }
    }
}