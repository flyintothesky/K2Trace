package unisa.gps.etour.control.GestioneTag;

import java.rmi.RemoteException;

import unisa.gps.etour.bean.BeanTag;


public interface IGestioneTagOperatoreAgenzia extends IGestioneTagComune
(


public boolean inserisciTag (BeanTag pTagNuovo) throws RemoteException;


public boolean cancellaTag (int pTagID) throws RemoteException;


public boolean modificaTag (BeanTag pTagModificato) throws RemoteException;


public BeanTag ottieniTag (int pTagID) throws RemoteException;

) 