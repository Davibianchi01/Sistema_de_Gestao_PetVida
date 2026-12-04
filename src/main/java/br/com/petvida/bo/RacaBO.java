package br.com.petvida.bo;

import br.com.petvida.dao.RacaDAO;
import br.com.petvida.dto.RacaDTO;
import java.sql.SQLException;
import java.util.List;

public class RacaBO {
    private final RacaDAO dao = new RacaDAO();

    public List<RacaDTO> listarRacasPorEspecie(int codigoEspecie) throws SQLException {
        if (codigoEspecie <= 0) {
            throw new IllegalArgumentException("Selecione uma espécie válida.");
        }
        return dao.listarRacasPorEspecie(codigoEspecie);
    }

    public RacaDTO buscarPorCodigo(int codigo) throws SQLException {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Código de raça inválido.");
        }
        return dao.buscarPorCodigo(codigo);
    }
}