package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface extends Remote IAutenticazione
(


public static final byte VISITORS = 0;
public static final byte OP_PUNTO_DI_RISTORO = 1;


public int login (String pUsername, String pPassword, byte pTipologiaUtente)
throws RemoteException;

)
