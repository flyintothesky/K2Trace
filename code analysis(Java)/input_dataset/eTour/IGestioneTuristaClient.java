package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanPreferenzaDiRicerca;
import unisa.gps.etour.bean.BeanPreferenzeGeneriche;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;


public interface IGestioneTuristaClient extends IGestioneTuristaComune
(


public boolean inserisciTurista (BeanTurista pTurista)
throws RemoteException;


public boolean inserisciPreferenzeGeneriche (
BeanPreferenzeGeneriche pPreferenzeGeneriche)
throws RemoteException;


public BeanPreferenzeGeneriche ottieniPreferenzeGeneriche (int pIdTurista)
throws RemoteException;


public boolean modificaPreferenzeGeneriche (
BeanPreferenzeGeneriche pPreferenzeGenericheNuove)
throws RemoteException;

public BeanPreferenzeGeneriche cancellaPreferenzeGeneriche (int pIdTurista)
throws RemoteException;


public boolean inserisciPreferenzaDiRicerca (int pIdTurista,
BeanPreferenzaDiRicerca pPreferenzaDiRicerca)
throws RemoteException;


public BeanPreferenzaDiRicerca [] ottieniPreferenzeDiRicerca (
pIdTurista int) throws RemoteException;


public BeanPreferenzaDiRicerca cancellaPreferenzeDiRicerca (int pIdTurista,
pIdPreferenzaDiRicerca int) throws RemoteException;


public BeanVisitaBC [] ottieniBeniCulturaliVisitati (int pIdTurista)
throws RemoteException;


public BeanVisitaPR [] ottieniPuntiDiRistoroVisitati (int pIdTurista)
throws RemoteException;


public boolean inserisciBeneCulturaleVisitato (BeanVisitaBC pVisitaBC)
throws RemoteException;


public boolean inserisciPuntoDiRistoroVisitato (BeanVisitaPR pVisitaPR)
throws RemoteException;


public boolean inserisciBeneCulturalePreferito (int pIdTurista,
pIdBeneCulturale int) throws RemoteException;


public boolean inserisciPuntoDiRistoroPreferito (int pIdTurista,
pIdPuntoDiRistoro int) throws RemoteException;


public boolean cancellaBeneCulturalePreferito (int pIdTurista,
pIdBeneCulturale int) throws RemoteException;


public boolean cancellaPuntoDiRistoroPreferito (int pIdTurista,
pIdPuntoDiRistoro int) throws RemoteException;


public BeanBeneCulturale [] ottieniBeniCulturaliPreferiti (int pIdTurista)
throws RemoteException;


public BeanPuntoDiRistoro [] ottieniPuntiDiRistoroPreferiti (int pIdTurista)
throws RemoteException;


)
