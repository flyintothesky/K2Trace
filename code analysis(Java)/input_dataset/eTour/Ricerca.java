package unisa.gps.etour.control.GestioneRicerche;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Hashtable;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.repository.DBBeneCulturale;
import unisa.gps.etour.repository.DBPuntoDiRistoro;
import unisa.gps.etour.repository.DBTag;
import unisa.gps.etour.repository.IDBBeneCulturale;
import unisa.gps.etour.repository.IDBPuntoDiRistoro;
import unisa.gps.etour.repository.IDBTag;
import unisa.gps.etour.util.ControlloDati;
import unisa.gps.etour.util.MessaggiErrore;
import unisa.gps.etour.util.Punto3D;

public class Search extends UnicastRemoteObject implements IRicerca
(

private static final long serialVersionUID =-6009809097302884655L;

public Search () throws RemoteException
(
super ();
)

/ / Search Parameters
private int pIdTurista = -1;
private String pParoleChiave;
private double pRaggioMax;
private Punto3D pPosizioneUtente;
private int pElementiPerPagina = -1;
private byte pTipologiaSito = -1;

Private IDBBeneCulturale BeneCulturale = new DBBeneCulturale ();
Private IDBPuntoDiRistoro PuntoDiRistoro = new DBPuntoDiRistoro ();
Private IDBTag Tag DBTag = new ();

private ArrayList <BeanTag> pTags;

private Hashtable <Integer, ArrayList <BeanBeneCulturale>> risultatiRicercaBeniCulturali = new Hashtable <Integer, ArrayList <BeanBeneCulturale>> ();
private Hashtable <Integer, ArrayList <BeanPuntoDiRistoro>> risultatiRicercaPuntiDiRistoro = new Hashtable <Integer, ArrayList <BeanPuntoDiRistoro>> ();

private int numeroPagineRisultati = -1;
private int numeroElementiRicerca = -1;


public int search (int pIdTurista, pParoleChiave String, int [] pTagsId,
pRaggioMax double, int pElementiPerPagina,
Punto3D pPosizioneUtente, byte pTipologiaSito)
throws RemoteException
(
azzeraParametri ();

TRY
(
this.pIdTurista = pIdTurista;
this.pTags = arrayToArrayListTag (pTagsId);
this.pParoleChiave = ControlloDati.correggiStringa (pParoleChiave,
true, true, "", ControlloDati.LUNGHEZZA_MASSIMA);
this.pRaggioMax = pRaggioMax;
this.pPosizioneUtente = pPosizioneUtente;
this.pTipologiaSito = pTipologiaSito;

if (pElementiPerPagina> 0
& & ((PTipologiaSito == 0) | | (pTipologiaSito == 1))
PRaggioMax & &> 0
PPosizioneUtente & &! = Null
& & (This.numeroElementiRicerca = ottieniNumeroElementiRicercaSpecializzato ())> = 0)
(
this.pElementiPerPagina = pElementiPerPagina;
this.numeroPagineRisultati = calcolaNumeroPagineRicerca ();

this.numeroElementiRicerca return;
)

else
return -1;
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

)


public BeanBeneCulturale [] ottieniPaginaRisultatiBeneCulturale (int pPagina)
throws RemoteException
(
if ((this.pTipologiaSito == BENE_CULTURALE) & & controllaPagina (pPagina))
(
BeanBeneCulturale [] results = new BeanBeneCulturale [calcolaNumeroElementiPagina (pPagina)];

results = ricercaPerPagina (pPagina). toArray (results);

return results;
)
else
return null;
)


public BeanPuntoDiRistoro [] ottieniPaginaRisultatiPuntoDiRistoro (int pPagina)
throws RemoteException
(
if ((this.pTipologiaSito == PUNTO_DI_RISTORO)
& & ControllaPagina (pPagina))
(
BeanPuntoDiRistoro [] results = new BeanPuntoDiRistoro [calcolaNumeroElementiPagina (pPagina)];
/ / Results = ricercaPuntiDiRistoroPerPagina (pPagina). ToArray (
/ / Results);

results = ricercaPerPagina (pPagina). toArray (results);

return results;
)
else
return null;
)


public int ottieniNumeroElementiRicerca () throws RemoteException
(
numeroElementiRicerca return;
)


public int ottieniNumeroPagineRicerca () throws RemoteException
(
numeroPagineRisultati return;
)


private int ottieniNumeroElementiRicercaSpecializzato () throws SQLException
(
/ / Check the type of site and gets the number of results
if (controllaIdTurista ())
(
switch (pTipologiaSito)
(
homes BENE_CULTURALE:
return pIdTurista> 0? BeneCulturale
. ottieniNumeroElementiRicercaAvanzata (
this.pIdTurista, this.pParoleChiave,
this.pTags, this.pPosizioneUtente,
this.pRaggioMax): BeneCulturale
. ottieniNumeroElementiRicerca (this.pParoleChiave,
this.pTags, this.pPosizioneUtente,
this.pRaggioMax);
homes PUNTO_DI_RISTORO:
return pIdTurista> 0? PuntoDiRistoro
. ottieniNumeroElementiRicercaAvanzata (
this.pIdTurista, this.pParoleChiave,
this.pTags, this.pPosizioneUtente,
this.pRaggioMax): PuntoDiRistoro
. ottieniNumeroElementiRicerca (this.pParoleChiave,
this.pTags, this.pPosizioneUtente,
this.pRaggioMax);
)
)
return -1;
)


private ArrayList <?> ricercaPerPagina (int pNumeroPagina)
throws RemoteException
(

/ / Declare the list of sites related to the page input
ArrayList <?> RisultatiPaginaCorrente = null;
TRY
(
if (controllaIdTurista ())
(
/ / Check the type of site
switch (pTipologiaSito)
(
homes BENE_CULTURALE:
/ / If the list has not already been obtained previously
/ / Search
if ((risultatiPaginaCorrente = risultatiRicercaBeniCulturali
. get (pNumeroPagina)) == null)
(
risultatiPaginaCorrente = (ArrayList <?>) (pIdTurista> 0? BeneCulturale
. ricercaAvanzata (pIdTurista, pParoleChiave,
pTags, pNumeroPagina,
pElementiPerPagina,
pPosizioneUtente, pRaggioMax)
: BeneCulturale.ricerca (pParoleChiave,
pTags, pNumeroPagina,
pElementiPerPagina,
pPosizioneUtente, pRaggioMax));
risultatiRicercaBeniCulturali
. put (
pNumeroPagina,
(ArrayList <BeanBeneCulturale>) risultatiPaginaCorrente);
)
break;

homes PUNTO_DI_RISTORO:
/ / If the list has not already been obtained previously
/ / Search
if ((risultatiPaginaCorrente = risultatiRicercaPuntiDiRistoro
. get (pNumeroPagina)) == null)
(
risultatiPaginaCorrente = (ArrayList <?>) (pIdTurista> 0? PuntoDiRistoro
. ricercaAvanzata (pIdTurista, pParoleChiave,
pTags, pNumeroPagina,
pElementiPerPagina,
pPosizioneUtente, pRaggioMax)
: PuntoDiRistoro.ricerca (pParoleChiave,
pTags, pNumeroPagina,
pElementiPerPagina,
pPosizioneUtente, pRaggioMax));
risultatiRicercaPuntiDiRistoro
. put (
pNumeroPagina,
(ArrayList <BeanPuntoDiRistoro>) risultatiPaginaCorrente);
)
break;
)
)
/ / Return the results
risultatiPaginaCorrente return;
)

catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

)


private int calcolaNumeroPagineRicerca ()
(
if (numeroPagineRisultati> = 0)
numeroPagineRisultati return;
if ((numeroElementiRicerca% pElementiPerPagina == 0))
return (numeroElementiRicerca / pElementiPerPagina);
return (numeroElementiRicerca / pElementiPerPagina) + 1;
)


private int calcolaNumeroElementiPagina (int nPagina)
(
if (nPagina == (numeroPagineRisultati - 1))
return (numeroElementiRicerca% pElementiPerPagina);
else
return (pElementiPerPagina);
)


private boolean controllaPagina (int pPagina)
(
return (pPagina> = 0 & & pPagina <numeroPagineRisultati);
)


private boolean controllaIdTurista ()
(
return ((pIdTurista> 0) | | (pIdTurista == -1));
)


private int azzeraParametri ()
(

pIdTurista = -1;
pTipologiaSito = -1;
pElementiPerPagina = -1;
numeroElementiRicerca = -1;
numeroPagineRisultati = -1;

risultatiRicercaBeniCulturali.clear ();
risultatiRicercaPuntiDiRistoro.clear ();

return -1;
)


private ArrayList <BeanTag> arrayToArrayListTag (int [] pTagsId)
throws SQLException
(
/ / Initialize the list of Tags
<BeanTag> PTags ArrayList <BeanTag> = new ArrayList ();
/ / If the list of identifiers of the tag is empty I get the tags
if (pTagsId = null)
(
BeanTag currentTag = null;
TRY
(

/ / Loop for the insertion of tags found in the list
for (int i = 0; i <pTagsId.length i + +)
(
/ / If the identifier is greater than 0
if (pTagsId [i]> 0)
(
currentTag = Tag.ottieniTag (pTagsId [i]);
/ / Check correctness on tags
if (ControlloDati.checkBeanTag (currentTag))
pTags.add (currentTag);
)
)

)
catch (SQLException e)
(
throw new SQLException (MessaggiErrore.ERRORE_DBMS);
)
)
/ / Return the list of tags
pTags return;
)
)
