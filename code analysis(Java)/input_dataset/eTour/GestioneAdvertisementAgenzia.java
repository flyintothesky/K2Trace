
package unisa.gps.etour.control.GestioneAdvertisement;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanNews;
import unisa.gps.etour.repository.DBNews;
import unisa.gps.etour.repository.IDBNews;
import unisa.gps.etour.util.ControlloDati;
import unisa.gps.etour.util.CostantiGlobali;
import unisa.gps.etour.util.MessaggiErrore;


public class GestioneAdvertisementAgenzia extends GestioneAdvertisement
implements IGestioneAdvertisementAgenzia
(
private static final long serialVersionUID = 1L;

public GestioneAdvertisementAgenzia () throws RemoteException
(
super ();
dbNews = new DBNews ();
)


public boolean cancellaNews (int pNewsID) throws RemoteException
(

TRY
(
if (pNewsID> 0) (
return (dbNews.cancellaNews (pNewsID));
) else (
return false;
)
) Catch (SQLException e) (
throw new RemoteException (MessaggiErrore.ERRORE_CONNESSIONE_DBMS);
)
)


public boolean inserisciNews (BeanNews Pnews) throws RemoteException
(
TRY
(
if (! ControlloDati.checkBeanNews (Pnews)) (
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
)
int numNews = dbNews.ottieniNews (). size ();
if (numNews <CostantiGlobali.MAX_NEWS_ATTIVE) (
return (dbNews.inserisciNews (Pnews));
) else (
return false;
)
) Catch (SQLException e) (
throw new RemoteException (MessaggiErrore.ERRORE_CONNESSIONE_DBMS);
)
)


public boolean modificaNews (BeanNews Pnews) throws RemoteException
(

TRY
(
if (! ControlloDati.checkBeanNews (Pnews)) (
throw new RemoteException (MessaggiErrore.ERRORE_DATI);
)
return (dbNews.modificaNews (Pnews));
) Catch (SQLException e) (
throw new RemoteException (MessaggiErrore.ERRORE_CONNESSIONE_DBMS);
)
)


<BeanNews> ottieniAllNews public ArrayList () throws RemoteException
(

TRY
(
return (dbNews.ottieniNews ());
) Catch (SQLException e) (
throw new RemoteException (MessaggiErrore.ERRORE_CONNESSIONE_DBMS);
)
)
) 