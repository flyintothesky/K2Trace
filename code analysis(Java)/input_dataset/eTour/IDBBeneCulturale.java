package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.util.Punto3D;


public interface IDBBeneCulturale
(

public boolean inserisciBeneCulturale (BeanBeneCulturale pBene)
throws SQLException;

public boolean modificaBeneCulturale (BeanBeneCulturale pBene)
throws SQLException;

public boolean cancellaBeneCulturale (int pIdBene) throws SQLException;


public BeanBeneCulturale ottieniBeneCulturale (int pid) throws SQLException;


public int ottieniNumeroElementiRicercaAvanzata (int pIdTurista,
PKeyword String, ArrayList <BeanTag> pTags, Punto3D pPosizione,
double pDistanzaMassima) throws SQLException;

<BeanBeneCulturale> ottieniListaBC public ArrayList () throws SQLException;
) 