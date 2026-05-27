package unisa.gps.etour.control.GestionePuntiDiRistoro;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.bean.BeanVisitaPR;
import unisa.gps.etour.repository.DBPuntoDiRistoro;
import unisa.gps.etour.repository.DBVisitaPR;
import unisa.gps.etour.repository.DBTag;
import unisa.gps.etour.repository.IDBPuntoDiRistoro;
import unisa.gps.etour.repository.IDBTag;
import unisa.gps.etour.repository.IDBTurista;
import unisa.gps.etour.repository.IDBVisitaPR;
import unisa.gps.etour.util.CostantiGlobali;
import unisa.gps.etour.util.MessaggiErrore;


public class GestionePuntiDiRistoroComune extends UnicastRemoteObject implements IGestionePuntiDiRistoroComune
(

private static final long serialVersionUID = 1L;
protected IDBPuntoDiRistoro puntoRistoro;
protected IDBTag tags;
protected IDBVisitaPR feeds;
protected IDBTurista dbTurista;

public GestionePuntiDiRistoroComune () throws RemoteException
(
super ();
TRY
(
puntoRistoro = new DBPuntoDiRistoro ();
tag = new DBTag ();
feed = new DBVisitaPR ();
)
catch (Exception e)
(
System.out.println ( "Error:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)


public BeanPuntoDiRistoro ottieniPuntoDiRistoro (int pPuntoDiRistoroID)
throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
BeanPuntoDiRistoro toReturn = null;
TRY
(
toReturn = puntoRistoro.ottieniPuntoDiRistoro (pPuntoDiRistoroID);
)
catch (SQLException e)
(
System.out.println ( "Error:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error:" + ee.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

identification of a
<BeanTag> ottieniTagPuntoDiRistoro public ArrayList (int pPuntoDiRistoroID)
throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
ArrayList <BeanTag> toReturn = null;
TRY
(
toReturn = tag.ottieniTagPuntoDiRistoro (pPuntoDiRistoroID);
)
catch (SQLException e)
(
System.out.println ( "Error:" + e.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error:" + ee.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

public String [] ottieniUltimiCommenti (int pPuntoDiRistoroID)
throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
String [] toReturn = new String [10];
<BeanVisitaPR> ArrayList temp = null;
TRY
(
temp = feed.ottieniListaVisitaPR (pPuntoDiRistoroID);
)
catch (SQLException e)
(
System.out.println ( "Error in method ottieniUltimiCommenti"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniUltimiCommenti"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
for (int i = 0; i <10; i + +)
(
toReturn [i] = (temp.get (temp.size () - (i + 1))). getCommento ();
)
toReturn return;
)

public ArrayList <Integer> ottieniStatistichePuntoDiRistoro (
pPuntoDiRistoroID int) throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
ArrayList <BeanVisitaPR> bVisita = null;
ArrayList <Integer> listaRisultati <Integer> = new ArrayList (5);
for (int i = 0; i <5; i + +)
listaRisultati.add (Integer.valueOf (0));
Date ultimiTrentaGiorni = new Date (new Date (). GetTime ()
- CostantiGlobali.TRENTA_GIORNI);

System.out.println ( "The date of 30 days ago:" + ultimiTrentaGiorni);

TRY
(
bVisita = feed.ottieniListaVisitaPR (pPuntoDiRistoroID);
for (Iterator <BeanVisitaPR> iteratoreVisitaPR = bVisita.iterator (); iteratoreVisitaPR
. hasNext ();)
(
BeanVisitaPR bVisitaTemp = iteratoreVisitaPR.next ();
System.out.println ( "The date of this visit is:
BVisitaTemp.getDataVisita + ());
if (bVisitaTemp.getDataVisita (). after (ultimiTrentaGiorni))
listaRisultati.set (bVisitaTemp.getVoto () - 1, Integer
. valueOf (listaRisultati.get (
bVisitaTemp.getVoto () - 1). intValue () + 1));
)
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method ottieniStatistichePuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method ottieniStatistichePuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == listaRisultati)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
listaRisultati return;
)

public boolean modificaFeedbackPuntoDiRistoro (int pPuntoDiRistoroId,
BeanVisitaPR nuovaVisita) throws RemoteException
(
if ((pPuntoDiRistoroId <0) | | (! (nuovaVisita instanceof BeanVisitaPR)))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
BeanVisitaPR temp = null;
TRY
(
temp = feed.ottieniVisitaPR (pPuntoDiRistoroId, nuovaVisita
. getIdTurista ());
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method modificaFeedbackPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method modificaFeedbackPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (temp.getVoto ()! nuovaVisita.getVoto = ())
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
else
(
TRY
(
feed.modificaVisitaPR (nuovaVisita);
return true;
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method modificaFeedbackPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method modificaFeedbackPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)
)
)
