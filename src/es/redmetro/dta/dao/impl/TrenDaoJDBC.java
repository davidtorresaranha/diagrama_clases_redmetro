package es.redmetro.dta.dao.impl;

import java.sql.Connection;

import es.redmetro.dta.dao.ITrenDAO;
import es.redmetro.dta.vo.Tren;

public class TrenDaoJDBC implements ITrenDAO {
	
	private Connection conexion;

    @Override
    public void anyadirTren(Tren tren) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Tren buscarTrenPorID(int idTren) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void actualizarInformacionTren(Tren tren) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Tren borrarTrenPorID(int idTren) {
        // TODO Auto-generated method stub
        return null;
    }

}
