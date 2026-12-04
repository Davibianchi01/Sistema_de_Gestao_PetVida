package br.com.petvida.bo;

import br.com.petvida.dao.EspecieDAO;
import br.com.petvida.dto.EspecieDTO;
import java.sql.SQLException;
import java.util.List;

public class EspecieBO{

    private final EspecieDAO dao = new EspecieDAO();

    public List<EspecieDTO> listarEspecies() throws SQLException {
        return dao.listarEspecies();
    }

    public EspecieDTO buscarPorCodigo(int codigo) throws SQLException {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Código de espécie inválido.");
        }
        return dao.buscarPorCodigo(codigo);
    }
}