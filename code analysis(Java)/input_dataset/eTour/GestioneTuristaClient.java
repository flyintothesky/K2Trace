package unisa.gps.etour.control.GestioneUtentiRegistrati;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanPreferenzaDiRicerca;
import unisa.gps.etour.bean.BeanPreferenzeGeneriche;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;
import unisa.gps.etour.repository.DBBeneCulturale;
import unisa.gps.etour.repository.DBPreferenzeDiRicerca;
import unisa.gps.etour.repository.DBPreferenzeGeneriche;
import unisa.gps.etour.repository.DBPuntoDiRistoro;
import unisa.gps.etour.repository.DBTurista;
import unisa.gps.etour.repository.DBVisitaBC;
import unisa.gps.etour.repository.DBVisitaPR;
import unisa.gps.etour.repository.IDBBeneCulturale;
import unisa.gps.etour.repository.IDBPreferenzeDiRicerca;
import unisa.gps.etour.repository.IDBPreferenzeGeneriche;
import unisa.gps.etour.repository.IDBPuntoDiRistoro;
import unisa.gps.etour.repository.IDBTurista;
import unisa.gps.etour.repository.IDBVisitaBC;
import unisa.gps.etour.repository.IDBVisitaPR;
import unisa.gps.etour.util.ControlloDati;
import unisa.gps.etour.util.MessaggiErrore;



public class GestioneTuristaClient extends GestioneTuristaComune implements
IGestioneTuristaClient
(
private static final long serialVersionUID =-6161592850721537385L;
Private IDBTurista profiloTurista; 
Private IDBPreferenzeGeneriche prefGenTurista; 
Private IDBPreferenzeDiRicerca prefRicTurista;
Private IDBVisitaBC visitatiBC; 
Private IDBVisitaPR visitatiPR visited;
Private IDBBeneCulturale beneCulturale;
Private IDBPuntoDiRistoro puntoDiRistoro; 
refreshment areas (use the same object "beneCulturale");

public GestioneTuristaClient () throws RemoteException
(
super ();

profiloTurista = new DBTurista ();
prefGenTurista = new DBPreferenzeGeneriche ();
prefRicTurista = new DBPreferenzeDiRicerca ();
visitatiBC = new DBVisitaBC ();
visitatiPR = new DBVisitaPR ();
beneCulturale = new DBBeneCulturale ();
puntoDiRistoro = new DBPuntoDiRistoro ();
)


public BeanPreferenzaDiRicerca cancellaPreferenzeDiRicerca (pIdTurista int, int pIdPreferenzaDiRicerca) throws RemoteException
(
TRY
(
boolean delete = true;
BeanPreferenzaDiRicerca PrefRic = new BeanPreferenzaDiRicerca ();
<BeanPreferenzaDiRicerca> ElencoPrefRic ArrayList <BeanPreferenzaDiRicerca> = new ArrayList ();

ElencoPrefRic = prefRicTurista.ottieniPreferenzeDiRicercaDelTurista (pIdTurista);
<BeanPreferenzaDiRicerca> = ElencoPrefRic.iterator list iterator ();

while (elenco.hasNext () & & cancel == true)
(
PrefRic = elenco.next ();
if (PrefRic.getId () == pIdPreferenzaDiRicerca)
delete = false; / / Find the anniversary with the id
/ / We leave the interested
/ / Cycle
)

Cancellation prefRicTurista.cancellaPreferenzaDiRicercaTurista = (
pIdTurista, pIdPreferenzaDiRicerca);
PrefRic return;
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)

)


public BeanPreferenzeGeneriche cancellaPreferenzeGeneriche (int pIdTurista) throws RemoteException
(
TRY
(
BeanPreferenzeGeneriche temp = prefGenTurista.ottieniPreferenzaGenerica (pIdTurista);
boolean canceled = prefGenTurista.cancellaPreferenzaGenerica (temp.getId ());

if (cancel)
return temp;
else
return null; / / The cancellation occurred
)
catch (SQLException e)
(
/ / If the data layer is thrown an exception SQLException
/ / It throws RemoteException the remote exception
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)

)


public boolean inserisciPreferenzaDiRicerca (int pIdTurista, BeanPreferenzaDiRicerca pPreferenzaDiRicerca) throws RemoteException
(
TRY
(
boolean checkdate = ControlloDati.checkBeanPreferenzaDiRicerca (pPreferenzaDiRicerca);

if (checkdate)
(/ / If the data control is positive
return prefRicTurista.inserisciPreferenzaDiRicercaDelTurista (pIdTurista, pPreferenzaDiRicerca.getId ());
)
else
(
return false; / / Data error
)

)
catch (SQLException e)
(
/ / If the data layer is thrown an exception SQLException
/ / It throws RemoteException the remote exception
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
)


public boolean inserisciPreferenzeGeneriche (BeanPreferenzeGeneriche pPreferenzeGeneriche) throws RemoteException
(
TRY
(
boolean checkdate = ControlloDati.checkBeanPreferenzeGeneriche (pPreferenzeGeneriche);

if (checkdate)
(/ / If the data control is positive
return prefGenTurista.inserisciPreferenzaGenenerica (pPreferenzeGeneriche);
)
else
(
return false; / / Data error
)

)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
)


public boolean inserisciTurista (BeanTurista pTurista) throws RemoteException
(
TRY
(

BeanTurista temp = profiloTurista.ottieniTurista (pTurista.getUsername ());

if (temp == null)
(
boolean checkdate = ControlloDati.checkBeanTurista (pTurista);

if (checkdate)
(
return profiloTurista.inserisciTurista (pTurista);
)
else
(
return false; 
)
)
else
(
return false; 
)


)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
)


public boolean modificaPreferenzeGeneriche (BeanPreferenzeGeneriche pPreferenzeGenericheNuove) throws RemoteException
(
TRY
(
boolean checkdate = ControlloDati.checkBeanPreferenzeGeneriche (pPreferenzeGenericheNuove);

if (checkdate)
(/ / If the data control is positive
return prefGenTurista.modificaPreferenzaGenerica (pPreferenzeGenericheNuove);
)
else
(
return false; / / Data error
)

)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
)


public BeanPreferenzaDiRicerca [] ottieniPreferenzeDiRicerca (int pIdTurista) throws RemoteException
(
BeanPreferenzaDiRicerca [] preferences = null;

TRY
(
/ / ** Convert ArrayList (return type of method "ottieniPreferenzeDiRicerca") to simple array **
ArrayList <BeanPreferenzaDiRicerca> listaPreferenze = prefRicTurista.ottieniPreferenzeDiRicercaDelTurista (pIdTurista);
preferences = new BeanPreferenzaDiRicerca [listaPreferenze.size ()];
= listaPreferenze.toArray preferences (preferences);
/ / ** ** End Conversion
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)

return preferences;

)


public BeanPreferenzeGeneriche ottieniPreferenzeGeneriche (int pIdTurista) throws RemoteException
(
TRY
(
return prefGenTurista.ottieniPreferenzaGenerica (pIdTurista);
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
)


public boolean modificaTurista (BeanTurista pprofiloTurista) throws RemoteException
(
TRY
(
boolean checkdate = ControlloDati.checkBeanTurista (pprofiloTurista);

if (checkdate)
(/ / If the data control is positive
return profiloTurista.modificaTurista (pprofiloTurista);
)
else
(
return false; / / Data error
)

)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)

)

public BeanVisitaBC [] ottieniBeniCulturaliVisitati (int pIdTurista) throws RemoteException
(
BeanVisitaBC [] visited = null;
if (pIdTurista> 0)
(
TRY
(
ArrayList <BeanVisitaBC> listavisitati = visitatiBC.ottieniListaVisitaBCTurista (pIdTurista);
visited = new BeanVisitaBC [listavisitati.size ()];
visited = listavisitati.toArray (visited);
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
return visit;
)

public BeanVisitaPR [] ottieniPuntiDiRistoroVisitati (int pIdTurista) throws RemoteException
(
/ / Array containing the list of catering outlets visited by tourists with id "pIdTurista"
BeanVisitaPR [] visited = null;
if (pIdTurista> 0)
(
TRY
(
ArrayList <BeanVisitaPR> listavisitati = visitatiPR.ottieniListaVisitaPRTurista (pIdTurista);
visited = new BeanVisitaPR [listavisitati.size ()];
visited = listavisitati.toArray (visited);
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
return visit;
)

public boolean inserisciBeneCulturaleVisitato (BeanVisitaBC pVisitaBC) throws RemoteException
(
if (ControlloDati.checkBeanVisitaBC (pVisitaBC))
(
TRY
(

return visitatiBC.inserisciVisitaBC (pVisitaBC);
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
return false;
)

public boolean inserisciPuntoDiRistoroVisitato (BeanVisitaPR pVisitaPR) throws RemoteException
(
if (ControlloDati.checkBeanVisitaPR (pVisitaPR))
(
TRY
(
return visitatiPR.inserisciVisitaPR (pVisitaPR);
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
return false;
)

public boolean inserisciBeneCulturalePreferito (pIdTurista int, int pIdBeneCulturale) throws RemoteException
(
if (pIdTurista> 0 & & pIdBeneCulturale> 0)
(
TRY
(
return profiloTurista.inserisciBeneCulturalePreferito (pIdTurista, pIdBeneCulturale);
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
return false;
)

public boolean inserisciPuntoDiRistoroPreferito (pIdTurista int, int pIdPuntoDiRistoro) throws RemoteException
(
if (pIdTurista> 0 & & pIdPuntoDiRistoro> 0)
(
TRY
(
return profiloTurista.inserisciPuntoDiRistoroPreferito (pIdTurista, pIdPuntoDiRistoro);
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
return false;
)

public boolean cancellaBeneCulturalePreferito (pIdTurista int, int pIdBeneCulturale) throws RemoteException
(
if (pIdTurista> 0 & & pIdBeneCulturale> 0)
(
TRY
(
return profiloTurista.cancellaBeneCulturalePreferito (pIdTurista, pIdBeneCulturale);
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
return false;
)

public boolean cancellaPuntoDiRistoroPreferito (pIdTurista int, int pIdPuntoDiRistoro) throws RemoteException
(
if (pIdTurista> 0 & & pIdPuntoDiRistoro> 0)
(
TRY
(
return profiloTurista.cancellaPuntoDiRistoroPreferito (pIdTurista, pIdPuntoDiRistoro);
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
return false;
)

public BeanBeneCulturale [] ottieniBeniCulturaliPreferiti (int pIdTurista) throws RemoteException
(
if (pIdTurista> 0)
(
TRY
(
/ / List of cultural favorites of tourists cn id = "pIdTurista"
ArrayList <Integer> listaPreferiti = profiloTurista.ottieniBeniCulturaliPreferiti (pIdTurista);
/ / Convert ArrayList a simple array
BeanBeneCulturale [] favorites = null;
Favorite = new BeanBeneCulturale [listaPreferiti.size ()];
Favorite listaPreferiti.toArray = (favorites);

int k = 0, / / Cycle counter
for (Integer i: listaPreferiti)
(
/ / Fill the array with the favorite bean of all cultural favorites from the tourist
Favorites [k + +] = beneCulturale.ottieniBeneCulturale (i);
)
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
return null;
)

public BeanPuntoDiRistoro [] ottieniPuntiDiRistoroPreferiti (int pIdTurista) throws RemoteException
(
if (pIdTurista> 0)
(
TRY
(

ArrayList <Integer> listaPreferiti = profiloTurista.ottieniPuntoDiRistoroPreferiti (pIdTurista);

BeanPuntoDiRistoro [] favorites = null;
Favorite = new BeanPuntoDiRistoro [listaPreferiti.size ()];
Favorite listaPreferiti.toArray = (favorites);

int k = 0, 
for (Integer i: listaPreferiti)
(
Favorites [k + +] = puntoDiRistoro.ottieniPuntoDiRistoro (i);
)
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
return null;
)
)

