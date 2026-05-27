package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;

import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.repository.DBTurista;
import unisa.gps.etour.repository.IDBTurista;
import unisa.gps.etour.util.MessaggiErrore;


GestioneTuristaComune UnicastRemoteObject public class extends implements
IGestioneTuristaComune
(

protected IDBTurista tourist;

public GestioneTuristaComune () throws RemoteException
(
super ();
TRY
(
Tourists DBTurista = new ();
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

public boolean modificaTurista (BeanTurista pProfiloTurista)
throws RemoteException
(
if ((pProfiloTurista == null)
| | (! (PProfiloTurista instanceof BeanTurista)))
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
TRY
(
if (turista.modificaTurista (pProfiloTurista))
return true;
)
catch (SQLException e)
(

System.out.println ( "Error in method modificaTurista"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method modificaTurista"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

public BeanTurista ottieniTurista (int pIdTurista) throws RemoteException
(
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
BeanTurista toReturn = null, / / variable return
TRY
(
toReturn = turista.ottieniTurista (pIdTurista);
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (SQLException e)
(
System.out.println ( "Error in method ottieniTurista"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniTurista"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
toReturn return;
)
) 