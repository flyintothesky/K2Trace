package unisa.gps.etour.control.GestioneBeniCulturali;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.util.MessaggiErrore;


public class GestioneBeniCulturaliAgenzia extends GestioneBeniCulturaliComune implements IGestioneBeniCulturaliAgenzia
(

public GestioneBeniCulturaliAgenzia () throws RemoteException
(
super ();
)


public boolean cancellaBeneCulturale (int pBeneCulturaleID)
throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

TRY
(
return (dbbc.cancellaBeneCulturale (pBeneCulturaleID));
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


public boolean inserisciBeneCulturale (BeanBeneCulturale pBeneCulturale)
throws RemoteException
(
if (! ControlloBeniCulturali.controllaDatiBeneCulturale (pBeneCulturale))
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);

TRY
(
return (dbbc.inserisciBeneCulturale (pBeneCulturale));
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


<BeanBeneCulturale> ottieniBeniCulturali public ArrayList () throws RemoteException
(
TRY
(
return (dbbc.ottieniListaBC ());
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


public boolean modificaBeneCulturale (BeanBeneCulturale pBeneCulturale)
throws RemoteException
(
if (! ControlloBeniCulturali.controllaDatiBeneCulturale (pBeneCulturale))
throw new RemoteException (MessaggiErrore.ERRORE_FORMATO_BEAN);

TRY
(
return (dbbc.modificaBeneCulturale (pBeneCulturale));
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


public boolean aggiungiTagBeneCulturale (pBeneCulturaleID int, int pTagID) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID) | |! (pTagID> 0))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);


ArrayList <BeanTag> tempTag = null;

contieneTag boolean = false;

TRY
(
tempTag = dbtag.ottieniTagBeneCulturale (pBeneCulturaleID);
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)


for (t BeanTag: tempTag)
if (t.getId () == pTagID)
contieneTag = true;

if (! contieneTag)
TRY
(
return (dbtag.aggiungeTagBeneCulturale (pBeneCulturaleID, pTagID));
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


public boolean rimuoviTagBeneCulturale (pBeneCulturaleID int, int pTagID) throws RemoteException
(
if (! ControlloBeniCulturali.controllaIdBeneCulturale (pBeneCulturaleID) | |! (pTagID> 0))
throw new RemoteException (MessaggiErrore.ERRORE_DATI);

ArrayList <BeanTag> tempTag = null;

TRY
(
tempTag = dbtag.ottieniTagBeneCulturale (pBeneCulturaleID);
)
catch (SQLException e)
(
throw new RemoteException (MessaggiErrore.ERRORE_DBMS);
)

for (t BeanTag: tempTag)
(
if (t.getId () == pTagID)
(
TRY
(
return (dbtag.cancellaTagBeneCulturale (pBeneCulturaleID, pTagID));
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
)

return false;
)
) 