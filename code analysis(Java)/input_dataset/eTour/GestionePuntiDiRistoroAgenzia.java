package unisa.gps.etour.control.GestionePuntiDiRistoro;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import unisa.gps.etour.bean.BeanConvenzione;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaPR;
import unisa.gps.etour.repository.DBConvenzione;
import unisa.gps.etour.repository.DBTurista;
import unisa.gps.etour.repository.IDBConvenzione;
import unisa.gps.etour.util.MessaggiErrore;


public class GestionePuntiDiRistoroAgenzia extends GestionePuntiDiRistoroComune implements IGestionePuntiDiRistoroAgenzia
(

private static final long serialVersionUID = 1L;

public GestionePuntiDiRistoroAgenzia () throws RemoteException
(
super ();
dbTurista = new DBTurista ();
)

public boolean cancellaPuntoDiRistoro (int pPuntoDiRistoroID)
throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
TRY
(
if (puntoRistoro.cancellaPuntoDiRistoro (pPuntoDiRistoroID))
return true;
)
catch (SQLException e)
(
System.out.println ( "Error in method cancellaPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method cancellaPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

public boolean inserisciPuntoDiRistoro (BeanPuntoDiRistoro pPuntoDiRistoro)
throws RemoteException
(
if ((pPuntoDiRistoro == null)
| | (! (PPuntoDiRistoro instanceof BeanPuntoDiRistoro)))
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
TRY
(
if (puntoRistoro.inserisciPuntoDiRistoro (pPuntoDiRistoro))
return true;
)
catch (SQLException e)
(
System.out.println ( "Error in method inserisciPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method inserisciPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

<BeanPuntoDiRistoro> ottieniPuntiDiRistoro public ArrayList ()
throws RemoteException
(
ArrayList <BeanPuntoDiRistoro> toReturn = null;
TRY
(
toReturn = puntoRistoro.ottieniListaPR ();
)
catch (SQLException e)
(
System.out.println ( "Error in method ottieniPuntiDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniPuntiDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

public ArrayList <BeanPuntoDiRistoro> ottieniPuntiDiRistoro (
statoConvenzione boolean) throws RemoteException
(
ArrayList <BeanPuntoDiRistoro> toReturn = null;
ArrayList <BeanPuntoDiRistoro> active = null;
IDBConvenzione conv = new DBConvenzione ();
TRY
(
conv.ottieniListaConvenzioneAttivaPR assets = ();
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method ottieniPuntiDiRistoro (boolean)"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method ottieniPuntiDiRistoro (boolean)"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (statoConvenzione)
(
if (active == null)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
return active;
)
else
(
TRY
(
toReturn = puntoRistoro.ottieniListaPR ();
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method ottieniPuntiDiRistoro (boolean)"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method ottieniPuntiDiRistoro (boolean)"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
int dim = toReturn.size ();
boolean present = false;
for (int i = 0; i <dim; i + +)
(
for (int j = 0 j <attivi.size () j + +)
(
if (attivi.get (j). getId () == toReturn.get (i). getId ())
present = true;
)
if (present)
toReturn.remove (i);
)
)
toReturn return;
)

public boolean modificaPuntoDiRistoro (
BeanPuntoDiRistoro pPuntoDiRistoroAggiornato)
throws RemoteException
(
if (null == pPuntoDiRistoroAggiornato
| | (! (PPuntoDiRistoroAggiornato instanceof BeanPuntoDiRistoro)))
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
TRY
(
if (puntoRistoro.modificaPuntoDiRistoro (pPuntoDiRistoroAggiornato))
return true;
)
catch (SQLException e)
(
System.out.println ( "Error in method modificaPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method modificaPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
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
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method ottieniPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
if (null == toReturn)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
toReturn return;
)

public boolean attivaConvenzione (int pPuntoDiRistoroID,
BeanConvenzione pConv) throws RemoteException
(
if ((pPuntoDiRistoroID <0) | | (pConv == null)
| | (! (PConv instanceof BeanConvenzione)))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
if (pConv.getIdPuntoDiRistoro ()! = pPuntoDiRistoroID)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
IDBConvenzione conv = null;
TRY
(
conv = new DBConvenzione ();
if (conv.ottieniConvezioneAttiva (pPuntoDiRistoroID) == null)
(
pConv.setAttiva (true);
conv.modificaConvenzione (pConv);
return true;
)
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method attivaConvenzione"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
return false;
)

public HashMap <BeanVisitaPR, String> ottieniFeedbackPuntoDiRistoro (
pPuntoDiRistoroID int) throws RemoteException
(
if (pPuntoDiRistoroID <0)
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
HashMap <BeanVisitaPR, String> mappaRitorno = null;
ArrayList <BeanVisitaPR> bvisita = null;
TRY
(
bvisita = feed.ottieniListaVisitaPR (pPuntoDiRistoroID);
mappaRitorno = new HashMap <BeanVisitaPR, String> (bvisita.size ());
for (Iterator <BeanVisitaPR> iteratoreVisitaPR = bvisita.iterator (); iteratoreVisitaPR
. hasNext ();)
(
BeanVisitaPR bVisitaTemp = iteratoreVisitaPR.next ();
BeanTurista bTuristaTemp = dbTurista.ottieniTurista (bVisitaTemp
. getIdTurista ());
String usernameTuristaTemp = bTuristaTemp.getUsername ();
mappaRitorno.put (bVisitaTemp, usernameTuristaTemp);
)
)
catch (SQLException e)
(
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
if (null == mappaRitorno)
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);
mappaRitorno return;
)

public boolean cancellaTagPuntoDiRistoro (pPuntoDiRistoroId int, int pTagId)
throws RemoteException
(
if ((pPuntoDiRistoroId <0) | | (pTagId <0))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
ArrayList <BeanTag> tags;
boolean present = false;
TRY
(
tags = tag.ottieniTagPuntoDiRistoro (pPuntoDiRistoroId);
)
catch (SQLException e)
(
System.out.println ( "Error in method cancellaTagPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
/ / Unexpected exception due to other factors
catch (Exception ee)
(
System.out.println ( "Error in method cancellaTagPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
for (t BeanTag: tags)
if (t.getId () == pTagId)
present = true;
if (present)
(
TRY
(
return tag.cancellaTagPuntoDiRistoro (pPuntoDiRistoroId, pTagId);
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method cancellaTagPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method cancellaTagPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)
return false;
)

public boolean inserisciTagPuntoDiRistoro (pPuntoDiRistoroId int, int pTagId)
throws RemoteException
(
if ((pPuntoDiRistoroId <0) | | (pTagId <0))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

ArrayList <BeanTag> tags;
boolean present = false;
TRY
(
tags = tag.ottieniTagPuntoDiRistoro (pPuntoDiRistoroId);
)
catch (SQLException e)
(
System.out.println ( "Error in method inserisciTagPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out.println ( "Error in method inserisciTagPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
for (t BeanTag: tags)
if (t.getId () == pTagId)
present = true;
if (present)
(
TRY
(
return tag.aggiungeTagPuntoDiRistoro (pPuntoDiRistoroId, pTagId);
)
catch (SQLException e)
(
System.out
. System.out.println ( "Error in method inserisciTagPuntoDiRistoro"
+ E.toString ());
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception ee)
(
System.out
. System.out.println ( "Error in method inserisciTagPuntoDiRistoro"
Ee.toString + ());
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)
return false;
)
)
