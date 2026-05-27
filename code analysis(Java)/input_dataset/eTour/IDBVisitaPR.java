package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanVisitaPR;


public interface IDBVisitaPR
(


public boolean inserisciVisitaPR (BeanVisitaPR PVIS) throws SQLException;


public boolean modificaVisitaPR (BeanVisitaPR PVIS) throws SQLException;


<BeanVisitaPR> ottieniListaVisitaPR public ArrayList (int pIdPuntoDiRistoro)
throws SQLException;


public BeanVisitaPR ottieniVisitaPR (pIdPuntoDiRistoro int, int pIdTurista)
throws SQLException;


<BeanVisitaPR> ottieniListaVisitaPRTurista public ArrayList (int pIdTurista)
throws SQLException;

) 