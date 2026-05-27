package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanTurista;

public interface IDBTurista
(

public boolean inserisciTurista (BeanTurista pTurista) throws SQLException;


public boolean modificaTurista (BeanTurista pTurista) throws SQLException;


public boolean delete (int pIdTurista) throws SQLException;


public BeanTurista ottieniTurista (String pUsername) throws SQLException;


public boolean inserisciBeneCulturalePreferito (int pIdTurista,
pIdBeneCulturale int) throws SQLException;


public boolean inserisciPuntoDiRistoroPreferito (int pIdTurista,
pIdPuntoDiRistoro int) throws SQLException;


public boolean cancellaBeneCulturalePreferito (int pIdTurista,
pIdBeneCulturale int) throws SQLException;


public boolean cancellaPuntoDiRistoroPreferito (int pIdTurista,
pIdPuntoDiRistoro int) throws SQLException;


public ArrayList <BeanTurista> ottieniTuristi (String pUsernameTurista)
throws SQLException;


public ArrayList <BeanTurista> ottieniTuristi (boolean condition)
throws SQLException;


public BeanTurista ottieniTurista (int pIdTurista) throws SQLException;


<Integer> ottieniBeniCulturaliPreferiti public ArrayList (int pIdTurista)
throws SQLException;


<Integer> ottieniPuntoDiRistoroPreferiti public ArrayList (int pIdTurista)
throws SQLException;

) 