package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;

import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.repository.DBTurista;
import unisa.gps.etour.util.ControlloDati;
import unisa.gps.etour.util.MessaggiErrore;

public class Authentication extends UnicastRemoteObject implements IAutenticazione
(

private static final long serialVersionUID = 0L;

public Authentication () throws RemoteException
(
super ();
)


private DBTurista tourist DBTurista = new ();
private BeanTurista bTurista;

public int login (String pUsername, String pPassword, byte pTipologiaUtente)
throws RemoteException
(

if (ControlloDati.controllaStringa (pUsername, true, true, "_-", null,
6, 12)
& & ControlloDati.controllaStringa (pPassword, true, true, "_-",
null, 5, 12))
TRY
(
switch (pTipologiaUtente)
(

VISITORS homes:

bTurista = turista.ottieniTurista (pUsername);

if (bTurista = null
BTurista.getPassword & & (). Equals (pPassword))
bTurista.getId return ();

homes OP_PUNTO_DI_RISTORO:

return -1;

default:
return -1;
)
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e) (
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

return -1;
)
) 