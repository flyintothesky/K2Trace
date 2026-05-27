package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanVisitaBC;


public interface IDBVisitaBC
(


public boolean inserisciVisitaBC (BeanVisitaBC PVIS) throws SQLException;


public boolean modificaVisitaBC (BeanVisitaBC PVIS) throws SQLException;


<BeanVisitaBC> ottieniListaVisitaBC public ArrayList (int pIdBeneCulturale)
throws SQLException;


<BeanVisitaBC> ottieniListaVisitaBCTurista public ArrayList (int pIdTurista)
throws SQLException;


public BeanVisitaBC ottieniVisitaBC (pIdBeneCulturale int, int pIdTurista)
throws SQLException;
)
