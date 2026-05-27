package unisa.gps.etour.control.GestioneRicerche;

import java.rmi.Remote;
import java.rmi.RemoteException;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.util.Punto3D;


public interface IRicerca extends Remote 
(

/ / Constants identify the types of site
public final static byte BENE_CULTURALE = 0;
public final static byte PUNTO_DI_RISTORO = 1;


public int search (int pIdTurista, pParoleChiave String, int [] pTagsId, double pRaggioMax,
int pElementiPerPagina, Punto3D pPosizioneUtente,
pTipologiaSito bytes) throws RemoteException;


public BeanBeneCulturale [] ottieniPaginaRisultatiBeneCulturale (int pPagina)
throws RemoteException;


public BeanPuntoDiRistoro [] ottieniPaginaRisultatiPuntoDiRistoro (int pPagina)
throws RemoteException;


public int ottieniNumeroElementiRicerca () throws RemoteException;


public int ottieniNumeroPagineRicerca () throws RemoteException;

)
