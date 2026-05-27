package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;
import unisa.gps.etour.repository.DBVisitaBC;
import unisa.gps.etour.repository.DBVisitaPR;
import unisa.gps.etour.repository.IDBVisitaBC;
import unisa.gps.etour.repository.IDBVisitaPR;
import unisa.gps.etour.util.MessaggiErrore;


public class GestioneTuristiAgenzia extends GestioneTuristaComune implements
IGestioneTuristiAgenzia
(

Private IDBVisitaBC feedbackBC;
Private IDBVisitaPR feedbackPR;

public GestioneTuristiAgenzia () throws RemoteException
(
super ();
TRY
(
feedbackBC = new DBVisitaBC ();
feedbackPR = new DBVisitaPR ();
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)

<BeanTurista> ottieniTuristi public ArrayList () throws RemoteException
(
ArrayList <BeanTurista> toReturn;
TRY
(
toReturn = turista.ottieniTuristi ("");
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (SQLException e)
(
System.out.println ( "Error in method ottieniTuristi"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniTuristi"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

account
public ArrayList <BeanTurista> ottieniTuristi (boolean statoAccount)
throws RemoteException
(
/ / ArrayList containing the results
ArrayList <BeanTurista> toReturn;
/ / Retrieve data
TRY
(
toReturn = turista.ottieniTuristi (statoAccount);
)
/ / Exception in implementing the operation on the database
catch (SQLException e)
(
exception remote
System.out.println ( "Error in method ottieniTuristi (boolean)"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniTuristi (boolean)"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

public boolean attivaTurista (int pIdTurista) throws RemoteException
(
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
/ / Bean that contains the data of tourists to activate
BeanTurista toChange;
/ / Retrieve and edit data required
TRY
(
/ / Get the data from the Database
toChange = turista.ottieniTurista (pIdTurista);
/ / Check that the tourist is not already activated
if (toChange.isAttiva ())
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
toChange.setAttiva (true);
if (turista.modificaTurista (toChange))
return true;
)
catch (SQLException e)
(
exception remote
System.out.println ( "Error in method attivaTurista"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method attivaTurista"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

public boolean disattivaTurista (int pIdTurista) throws RemoteException
(
/ / Check the validity of data
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
BeanTurista toChange / / bean that contains the data from the tourist
TRY
(
/ / Get the data from the database
toChange = turista.ottieniTurista (pIdTurista);
/ / Check that the tourist is active
if (! toChange.isAttiva ())
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
toChange.setAttiva (false);
if (turista.modificaTurista (toChange))
return true;
)
catch (SQLException e)
(
exception remote
System.out.println ( "Error in method disattivaTurista"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method disattivaTurista"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

public boolean delete (int pIdTurista) throws RemoteException
(
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
TRY
(
if (turista.cancellaTurista (pIdTurista))
return true;
)
catch (SQLException e)
(
exception remote
System.out.println ( "Error in delete method"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in delete method"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
cancellation
return false;
)

<BeanVisitaBC> ottieniFeedbackBC public ArrayList (int pIdTurista)
throws RemoteException
(
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
ArrayList <BeanVisitaBC> toReturn;
TRY
(
toReturn = feedbackBC.ottieniListaVisitaBCTurista (pIdTurista);
)
catch (SQLException e)
(
System.out.println ( "Error in method ottieniFeedbackBC"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniFeedbackBC"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

<BeanVisitaPR> ottieniFeedbackPR public ArrayList (int pIdTurista)
throws RemoteException
(
if (pIdTurista <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
ArrayList <BeanVisitaPR> toReturn 
TRY
(
toReturn = feedbackPR.ottieniListaVisitaPRTurista (pIdTurista);
)
catch (SQLException e)
(
exception remote
System.out.println ( "Error in method ottieniFeedbackPR"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniFeedbackPR"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)
)
