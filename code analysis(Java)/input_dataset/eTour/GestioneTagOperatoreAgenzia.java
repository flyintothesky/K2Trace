package unisa.gps.etour.control.GestioneTag;

import java.rmi.RemoteException;
import java.sql.SQLException;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.util.MessaggiErrore;


public class GestioneTagOperatoreAgenzia extends GestioneTagComune implements
IGestioneTagOperatoreAgenzia
(

private static final long serialVersionUID = 1L;

public GestioneTagOperatoreAgenzia () throws RemoteException
(
super ();
)

public boolean cancellaTag (int pTagID) throws RemoteException
(
if ((pTagID <= 0))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
TRY
(
tag.cancellaTag (pTagID);
return true;
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method cancellaTag:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method cancellaTag"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

public boolean inserisciTag (BeanTag pTagNuovo) throws RemoteException
(
if (null == pTagNuovo)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
if ((pTagNuovo = checkTag (pTagNuovo)) == null)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
TRY
(
tag.inserisciTag (pTagNuovo);
return true;
)
catch (SQLException e)
(
System.out.println ( "Error in method inserisciTag"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method inserisciTag"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

public boolean modificaTag (BeanTag pTagModificato) throws RemoteException
(
if ((pTagModificato = checkTag (pTagModificato)) == null)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
TRY
(
tag.modificaTag (pTagModificato);
return true;
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method modificaTag:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
/ / Unexpected exceptions caused by other factors
catch (Exception ee)
(
System.out.println ( "Error in method modificaTag"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

public BeanTag ottieniTag (int pTagID) throws RemoteException
(
if (pTagID <= 0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
/ / Bean to return
BeanTag toReturn;
TRY
(
/ / Execute the operation on the Database
toReturn = tag.ottieniTag (pTagID);
)
/ / Exception running the operation on Database
catch (SQLException e)
(
System.out.println ( "Error in method ottieniTag:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
/ / Unexpected exceptions caused by other factors
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method ottieniTag:" + ee.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

/ / Method that controls all the attributes of a BeanTag
Private BeanTag checkTag (BeanTag toControl)
(
/ / Check the ID
if (toControl.getId () <= 0)
return null;
/ / Check the description
if (toControl.getDescrizione (). equals (""))
toControl.setDescrizione ("***");
/ / Check the name
if (toControl.getNome (). equals (""))
return null;
/ / Check that the name does not contain a space
if (toControl.getNome (). Contains ( ""))
return null;
toControl return;
)
)
