package unisa.gps.etour.control;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import unisa.gps.etour.control.GestioneBeniCulturali.GestioneBeniCulturaliComune;
import unisa.gps.etour.control.GestioneBeniCulturali.IGestioneBeniCulturaliComune;


public class ControlServerLauncher
(

public static void main (String [] args)
(


TRY
(
interface IGestioneBeniCulturaliComune,

GestioneBeniCulturaliComune gBCC = new GestioneBeniCulturaliComune ();


IGestioneBeniCulturaliComune stubGBCC = (IGestioneBeniCulturaliComune) UnicastRemoteObject.exportObject (gBCC, 0);

Registry registry = LocateRegistry.getRegistry ();
registry.bind (IGestioneBeniCulturaliComune "stubGBCC);
)
catch (Exception e)
(
System.out.println ( "Exception:" + e.getLocalizedMessage ());
)
)
)
