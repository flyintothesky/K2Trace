package unisa.gps.etour.control.GestionePuntiDiRistoro;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;

import unisa.gps.etour.bean.BeanConvenzione;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanVisitaPR;


public interface DiRistoroAgenzia extends IGestionePunti
IGestionePuntiDiRistoroComune
(


public boolean inserisciPuntoDiRistoro (BeanPuntoDiRistoro pPuntoDiRistoro)
throws RemoteException;


public boolean cancellaPuntoDiRistoro (int pPuntoDiRistoroID)
throws RemoteException;


<BeanPuntoDiRistoro> ottieniPuntiDiRistoro public ArrayList ()
throws RemoteException;


public ArrayList <BeanPuntoDiRistoro> ottieniPuntiDiRistoro (
statoConvenzione boolean) throws RemoteException;


public boolean attivaConvenzione (int pPuntoDiRistoroID,
BeanConvenzione pConv) throws RemoteException;


public HashMap <BeanVisitaPR, String> ottieniFeedbackPuntoDiRistoro (
pPuntoDiRistoroID int) throws RemoteException;


public boolean modificaPuntoDiRistoro (
BeanPuntoDiRistoro pPuntoDiRistoroAggiornato)
throws RemoteException;


public boolean inserisciTagPuntoDiRistoro (pPuntoDiRistoroId int, int pTagId)
throws RemoteException;


public boolean cancellaTagPuntoDiRistoro (pPuntoDiRistoroId int, int pTagId)
throws RemoteException;

) 