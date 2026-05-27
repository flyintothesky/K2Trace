package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanTag;

public interface IDBTag
(

public boolean inserisciTag (BeanTag ptagi) throws SQLException;


public boolean modificaTag (BeanTag ptagi) throws SQLException;


public boolean cancellaTag (int pIdTag) throws SQLException;


<BeanTag> ottieniListaTag public ArrayList () throws SQLException;


public BeanTag ottieniTag (int pid) throws SQLException;


public boolean aggiungeTagBeneCulturale (pIdBeneCulturale int, int pIdTag)
throws SQLException;

public boolean aggiungeTagPuntoDiRistoro (pIdPuntoDiRistoro int, int pIdTag)
throws SQLException;

<BeanTag> ottieniTagBeneCulturale public ArrayList (int pIdBeneCulturale)
throws SQLException;


<BeanTag> ottieniTagPuntoDiRistoro public ArrayList (int pIdPuntoDiRistoro)
throws SQLException;


public boolean cancellaTagBeneCulturale (pIdBeneCulturale int, int pIdTag)
throws SQLException;


public boolean cancellaTagPuntoDiRistoro (pIdPuntoDiRistoro int, int pIdTag)
throws SQLException;

) 