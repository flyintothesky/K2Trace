package unisa.gps.etour.control.GestioneBeniCulturali;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.repository.DBTag;
/ / import unisa.gps.etour.repository.DBBeneCulturale;
/ / import unisa.gps.etour.repository.DBTurista;
/ / import unisa.gps.etour.repository.DBVisitaBC;
import unisa.gps.etour.repository.IDBBeneCulturale;
import unisa.gps.etour.repository.IDBTag;
import unisa.gps.etour.repository.IDBTurista;
import unisa.gps.etour.repository.IDBVisitaBC;
import unisa.gps.etour.util.CostantiGlobali;
import unisa.gps.etour.util.MessaggiErrore;

/ / Stub
import unisa.gps.etour.control.GestioneBeniCulturali.test.stub.DBBeneCulturale 
import unisa.gps.etour.control.GestioneBeniCulturali.test.stub.DBTurista 
import unisa.gps.etour.control.GestioneBeniCulturali.test.stub.DBVisitaBC 


GestioneBeniCulturaliComune UnicastRemoteObject public class extends implements
IGestioneBeniCulturaliComune
(
protected IDBBeneCulturale dbbc;

protected IDBTag dbtag;

protected IDBVisitaBC dbvisita;

protected IDBTurista dbturista;


public GestioneBeniCulturaliComune () throws RemoteException
(
super ();

TRY
(
dbbc = new DBBeneCulturale ();
dbtag = new DBTag ();
dbvisita = new DBVisitaBC ();
dbturista = new DBTurista ();
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)
)


public BeanBeneCulturale ottieniBeneCulturale (int pBeneCulturaleID) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

BBC BeanBeneCulturale = null;

TRY
(
bbc = dbbc.ottieniBeneCulturale (pBeneCulturaleID);
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

bbc return;
)


<BeanTag> ottieniTagBeneCulturale public ArrayList (int pBeneCulturaleID) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

ArrayList <BeanTag> btag = null;

TRY
(
btag = dbtag.ottieniTagBeneCulturale (pBeneCulturaleID);
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

btag return;
)


<BeanVisitaBC, String> ottieniFeedbackBeneCulturale public HashMap (int pBeneCulturaleID) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

HashMap <BeanVisitaBC, String> mappaRitorno;

TRY
(
mappaRitorno = new HashMap <BeanVisitaBC, String> (dbvisita.ottieniListaVisitaBC (pBeneCulturaleID). size ());

for (BeanVisitaBC b: dbvisita.ottieniListaVisitaBC (pBeneCulturaleID))
mappaRitorno.put (b, dbturista.ottieniTurista (b.getIdTurista ()). GetUserName ());

)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

mappaRitorno return;
)



if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

ArrayList <Integer> listaRisultati <Integer> = new ArrayList (5);

for (int i = 0; i <5; i + +)
listaRisultati.add (i, Integer.valueOf (0));

Date ultimiTrentaGiorni = new Date (new Date (). GetTime () - CostantiGlobali.TRENTA_GIORNI);

TRY
(
for (BeanVisitaBC b: dbvisita.ottieniListaVisitaBC (pBeneCulturaleID))
if (b.getDataVisita (). after (ultimiTrentaGiorni))
listaRisultati.set (b.getVoto () - 1, Integer.valueOf (listaRisultati.get (b.getVoto () - 1). intValue () + 1));
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

listaRisultati return;
)


public boolean modificaFeedbackBeneCulturale (int pBeneCulturaleID, BeanVisitaBC pBeanVisitaBC) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID) | |
! ControlloVisiteBeniCulturali.controllaDatiVisitaBeneCulturale (pBeanVisitaBC))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);


votoOk boolean = true;

TRY
(
votoOk = dbvisita.ottieniVisitaBC (pBeneCulturaleID, pBeanVisitaBC.getIdTurista ()). getVoto () == pBeanVisitaBC.getVoto ();
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)


if (votoOk)
TRY
(
return (dbvisita.modificaVisitaBC (pBeanVisitaBC));
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)
catch (Exception e)
(
throw new RemoteException (MessaggiErrore.ERRORE_SCONOSCIUTO);
)

return false;
)
) 