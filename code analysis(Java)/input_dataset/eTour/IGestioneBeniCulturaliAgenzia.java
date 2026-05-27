package unisa.gps.etour.control.GestioneBeniCulturali;

import java.rmi.RemoteException;
import java.util.ArrayList;
import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanVisitaBC;


public interface extends IGestioneBeniCulturaliAgenzia
IGestioneBeniCulturaliComune
(

public boolean inserisciBeneCulturale (BeanBeneCulturale pBeneCulturale) throws RemoteException;


public boolean cancellaBeneCulturale (int pBeneCulturaleID) throws RemoteException;


<BeanBeneCulturale> ottieniBeniCulturali public ArrayList () throws RemoteException;


public boolean modificaBeneCulturale (BeanBeneCulturale pBeneCulturale) throws RemoteException;


public boolean aggiungiTagBeneCulturale (pBeneCulturaleID int, int pTagID) throws RemoteException;


public boolean rimuoviTagBeneCulturale (pBeneCulturaleID int, int pTagID) throws RemoteException;
) 