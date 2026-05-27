
package unisa.gps.etour.control.GestioneAdvertisement.test.stubs;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanNews;
import unisa.gps.etour.repository.IDBNews;
import unisa.gps.etour.util.CostantiGlobali;

public class DBNews implements IDBNews
(

private static int NUM_TEST = 0;


public boolean cancellaNews (int pIdNews) throws SQLException
(
if (NUM_TEST == 1) (
return true;
) else if (NUM_TEST == 2) (
throw new SQLException ();
)
return true;
)


public boolean inserisciNews (BeanNews Pnews) throws SQLException
(
if (NUM_TEST == 7) (
return false;
) else (
return true;
)
)


public boolean modificaNews (BeanNews Pnews) throws SQLException
(
return true;
)

<BeanNews> ottieniNews public ArrayList () throws SQLException
(
<BeanNews> ToReturn ArrayList <BeanNews> = new ArrayList ();

if (NUM_TEST == 5) (
for (int i = 1; i <= CostantiGlobali.MAX_NEWS_ATTIVE i + +) (
toReturn.add (new BeanNews ());
)
toReturn return;
) else (
toReturn.add (new BeanNews ());
toReturn return;
)
)


public static void setNUM_TEST (int num_test)
(
NUM_TEST = num_test;
)

) 