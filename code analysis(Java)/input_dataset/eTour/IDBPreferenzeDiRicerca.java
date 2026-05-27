package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanPreferenzaDiRicerca;


public interface IDBPreferenzeDiRicerca
(

public boolean inserisciPreferenzaDiRicerca (
BeanPreferenzaDiRicerca pPreferenza) throws SQLException;


public boolean cancellaPreferenzaDiRicerca (int pIdPreferenza)
throws SQLException;


public ArrayList <BeanPreferenzaDiRicerca> ottieniPreferenzeDiRicercaDelTurista (
pIdTurista int) throws SQLException;


public ArrayList <BeanPreferenzaDiRicerca> ottieniPreferenzeDiRicercaDelBC (
pIdBeneCulturale int) throws SQLException;


public ArrayList <BeanPreferenzaDiRicerca> ottieniPreferenzeDiRicercaDelPR (
pIdPuntoDiRistoro int) throws SQLException;


public boolean inserisciPreferenzaDiRicercaDelBC (int pIdBeneCulturale,
pIdPreferenzaDiRicerca int) throws SQLException;


public boolean inserisciPreferenzaDiRicercaDelTurista (int pIdTurista,
pIdPreferenzaDiRicerca int) throws SQLException;


public boolean inserisciPreferenzaDiRicercaDelPR (int pIdPuntoDiRistoro,
pIdPreferenzaDiRicerca int) throws SQLException;


public boolean cancellaPreferenzaDiRicercaTurista (int pIdTurista,
pIdPreferenza int) throws SQLException;

public boolean cancellaPreferenzaDiRicercaBC (int pIdBeneCulturale,
pIdPreferenzaDiRicerca int) throws SQLException;


public boolean cancellaPreferenzaDiRicercaPR (int pIdPuntoDiistoro,
pIdPreferenza int) throws SQLException;

<BeanPreferenzaDiRicerca> ottieniPreferenzeDiRicerca public ArrayList ()
throws SQLException;

)

