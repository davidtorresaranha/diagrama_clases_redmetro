package es.redmetro.dta.dao;

import es.redmetro.dta.vo.Tren;

public interface ITrenDAO {
	
	public void anyadirTren(Tren tren);

    public Tren buscarTrenPorID(int idTren);

    public void actualizarInformacionTren(Tren tren);

    public Tren borrarTrenPorID(int idTren);

}
