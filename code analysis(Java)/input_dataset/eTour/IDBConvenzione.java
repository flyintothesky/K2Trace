package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanConvenzione;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;


public interface IDBConvenzione
(


public boolean inserisciConvenzione (BeanConvenzione pConvenzione)
throws SQLException;


public boolean modificaConvenzione (BeanConvenzione pConvenzione)
throws SQLException;


public boolean cancellaConvenzione (int pIdConvenzione) throws SQLException;


public ArrayList <BeanConvenzione> ottieniStoricoConvenzione (
idPuntoDiRistoro int) throws SQLException;


public BeanConvenzione ottieniConvezioneAttiva (int pIdPuntoDiRistoro)
throws SQLException;

<BeanPuntoDiRistoro> ottieniListaConvenzioneAttivaPR public ArrayList ()
throws SQLException;

) 