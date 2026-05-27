
package unisa.gps.etour.control.GestioneAdvertisement.test.stubs;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

import unisa.gps.etour.bean.BeanConvenzione;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.repository.IDBConvenzione;

public class DBConvenzione implements IDBConvenzione
(
private static int NUM_TEST = 1;

public boolean cancellaConvenzione (int pIdConvenzione) throws SQLException
(

return false;
)


<BeanConvenzione> ottieniStoricoConvenzione public ArrayList (int idPuntoDiRistoro)
throws SQLException

return null;
)


public boolean inserisciConvenzione (BeanConvenzione pConvenzione)
throws SQLException
(

return false;
)


public boolean modificaConvenzione (BeanConvenzione pConvenzione)
throws SQLException
(

return false;
)


public BeanConvenzione ottieniConvezioneAttiva (int pIdPuntoDiRistoro)
throws SQLException
(
BeanConvenzione Convention BeanConvenzione = new ();
convenzione.setAttiva (true);
convenzione.setDataFine (new Date ());
convenzione.setDataInizio (new Date ());
convenzione.setId (12);
convenzione.setIdPuntoDiRistoro (3);
convenzione.setPrezzo (100);

if (NUM_TEST == 1)
(

convenzione.setMaxBanner (4);
return agreement;
)
else if (NUM_TEST == 2)
(

convenzione.setMaxBanner (3);
return agreement;
) else (
return null;
)
)


<BeanPuntoDiRistoro> ottieniListaConvenzioneAttivaPR public ArrayList ()
throws SQLException

return null;
)

public static void setNUM_TEST (int num_test)
(
NUM_TEST = num_test;
)

)
