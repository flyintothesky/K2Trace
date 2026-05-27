package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;

public interface IGestioneTuristiAgenzia extends IGestioneTuristaComune
(


public boolean delete (int pIdTurista) throws RemoteException;


public boolean attivaTurista (int pIdTurista) throws RemoteException;


public boolean disattivaTurista (int pIdTurista) throws RemoteException;


<BeanTurista> ottieniTuristi public ArrayList () throws RemoteException;


public ArrayList <BeanTurista> ottieniTuristi (boolean statoAccount)
throws RemoteException;


<BeanVisitaPR> ottieniFeedbackPR public ArrayList (int pIdTurista)
throws RemoteException;


<BeanVisitaBC> ottieniFeedbackBC public ArrayList (int pIdTurista)
throws RemoteException;

)
