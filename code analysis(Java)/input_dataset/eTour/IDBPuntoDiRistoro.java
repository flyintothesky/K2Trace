package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.util.Punto3D;



public interface IDBPuntoDiRistoro
(

public boolean inserisciPuntoDiRistoro (BeanPuntoDiRistoro pPuntoDiRistoro)
throws SQLException;


public boolean modificaPuntoDiRistoro (BeanPuntoDiRistoro pPuntoDiRistoro)
throws SQLException;


public boolean cancellaPuntoDiRistoro (int pIdPuntoDiRistoro)
throws SQLException;


public BeanPuntoDiRistoro ottieniPuntoDiRistoro (int pid)
throws SQLException;


<BeanPuntoDiRistoro> ricercaAvanzata public ArrayList (int pIdTurista,
PKeyword String, ArrayList <BeanTag> pTags, pNumeroPagina int, int pNumeroElementiPerPagina,
Punto3D pPosizione, double pDistanzaMassima) throws SQLException;


public int ottieniNumeroElementiRicercaAvanzata (int pIdTurista,
PKeyword String, ArrayList <BeanTag> pTags, Punto3D pPosizione,
double pDistanzaMassima) throws SQLException;


public ArrayList <BeanPuntoDiRistoro> search (String pKeyword,
ArrayList <BeanTag> pTags, pNumeroPagina int, int pNumeroElementiPerPagina, Punto3D pPosizione,
double pDistanzaMassima) throws SQLException;


public int ottieniNumeroElementiRicerca (String pKeyword,
ArrayList <BeanTag> pTags, Punto3D pPosizione,
double pDistanzaMassima) throws SQLException;

<BeanPuntoDiRistoro> ottieniListaPR public ArrayList () throws SQLException;
) 