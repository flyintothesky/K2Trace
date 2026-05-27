package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanPiatto;

public interface IDBPiatto
(

public boolean inserisciPiatto (BeanPiatto pPiatto) throws SQLException;


public boolean modificaPiatto (BeanPiatto pPiatto) throws SQLException;


public boolean cancellaPiatto (int pIdPiatto) throws SQLException;


<BeanPiatto> ottieniPiatto public ArrayList (int pIdMenu) throws SQLException;

)
