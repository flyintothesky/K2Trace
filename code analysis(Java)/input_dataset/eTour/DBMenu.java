package unisa.gps.etour.repository;

import Java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanMenu;


public class DBMenu implements IDBMenu
(

public DBMenu ()
(

)

public boolean cancellaMenu (int pIdMenu) throws SQLException
(

Connection conn = null;

Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "DELETE FROM menu WHERE id =" + pIdMenu;

int i = stat.executeUpdate (query);

return (i == 1);
)

finally
(
if (stat = null)
(
stat.close ();
)
if (conn! = null)
(
DBConnessionePool.rilasciaConnessione (conn);
)
)

)

public boolean inserisciMenu (BeanMenu pMenu) throws SQLException
(

Connection conn = null;

Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "INSERT INTO menu (Day, IdPuntoDiRistoro) VALUES ( '"
+ PMenu.getGiorno ()
+ " ',"
+ PMenu.getIdPuntoDiRistoro ()
+ ")";

int i = stat.executeUpdate (query);

return (i == 1);
)

finally
(
if (stat = null)
(
stat.close ();
)
if (conn! = null)
(
DBConnessionePool.rilasciaConnessione (conn);
)
)
)

public boolean modificaMenu (BeanMenu pMenu) throws SQLException
(

Connection conn = null;

Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "UPDATE menu SET" + "Date = '"
PMenu.getGiorno + () + " 'WHERE Id =" + pMenu.getId ();

int i = stat.executeUpdate (query);

return (i == 1);
)

finally
(
if (stat = null)
(
stat.close ();
)
if (conn! = null)
(
DBConnessionePool.rilasciaConnessione (conn);
)
)
)

<BeanMenu> ottieniMenu public ArrayList (int pIdPuntoDiRistoro)
throws SQLException
(

Connection conn = null;

Statement stat = null;

ResultSet result = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "SELECT * FROM menu WHERE IdPuntoDiRistoro ="
+ PIdPuntoDiRistoro;

result = stat.executeQuery (query);

<BeanMenu> ArrayList list = new ArrayList <BeanMenu> ();

while (result.next ())
(

list
. add (new BeanMenu (result.getInt ( "Id"), result
. getString ( "Day"), result
. getInt ( "IdPuntoDiRistoro ")));
)

return list;
)

finally
(
if (result! = null)
(
result.close ();
)
if (stat = null)
(
stat.close ();
)
if (conn! = null)
(
DBConnessionePool.rilasciaConnessione (conn);
)
)

)

public BeanMenu ottieniMenuDelGiorno (int pIdPuntoDiRistoro, String pGiorno)
throws SQLException
(

Connection conn = null;

Statement stat = null;

ResultSet result = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "SELECT * FROM menu WHERE IdPuntoDiRistoro ="
PIdPuntoDiRistoro + + "AND day = '" + pGiorno + "'";

result = stat.executeQuery (query);

BeanMenu beanTemp = null;
if (result.next ())
(

beanTemp = new BeanMenu (result.getInt ( "Id"), result
. getString ( "Day"), result.getInt ( "IdPuntoDiRistoro"));
)

beanTemp return;
)

finally
(
if (result! = null)
(
result.close ();
)
if (stat = null)
(
stat.close ();
)
if (conn! = null)
(
DBConnessionePool.rilasciaConnessione (conn);
)
)

)

) 