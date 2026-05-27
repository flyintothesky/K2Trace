package unisa.gps.etour.control.GestioneAdvertisement;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.HashMap;

import javax.swing.ImageIcon;

import unisa.gps.etour.bean.BeanBanner;


public interface extends Remote IGestioneAdvertisement
(

public boolean inserisciBanner (int pIdPuntoDiRistoro, Imagelcon pImmagineBanner)
throws RemoteException;

public boolean cancellaBanner (int pBannerID) throws RemoteException;

public boolean modificaBanner (int pBannerID, Imagelcon pImmagine)
throws RemoteException;

<BeanBanner,ImageIcon> ottieniBannersDaID public HashMap (int pIdPuntoDiRistoro)
throws RemoteException;

)

