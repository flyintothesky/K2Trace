package unisa.gps.etour.control.GestioneTag;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.ArrayList;
import unisa.gps.etour.bean.BeanTag;

import unisa.gps.etour.repository.DBTag;
import unisa.gps.etour.repository.IDBTag;
import unisa.gps.etour.util.MessaggiErrore;


GestioneTagComune UnicastRemoteObject public class extends implements
IGestioneTagComune
(

private static final long serialVersionUID = 1L;
protected IDBTag tags;

public GestioneTagComune () throws RemoteException
(
super ();
/ / Connect to the Database
TRY
(
tag = new DBTag ();
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

/ / Method that returns all tags
<BeanTag> ottieniTags public ArrayList () throws RemoteException
(
ArrayList <BeanTag> toReturn;
/ / Retrieve data from Database
TRY
(
/ / Get the information from the Database
toReturn = tag.ottieniListaTag ();
)
/ / Exception in the execution of database operations
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method ottieniTags:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
/ / Unexpected exceptions caused by other factors
catch (Exception ee)
(
System.out.println ( "Error in method ottieniTags"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)
)
