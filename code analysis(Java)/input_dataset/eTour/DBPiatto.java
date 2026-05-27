package unisa.gps.etour.repository;

import Java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanPiatto;


public class DBPiatto implements IDBPiatto
(

public DBPiatto ()
(

)

public boolean cancellaPiatto (int pIdPiatto) throws SQLException
(
Connection conn = null;
Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "DELETE FROM courses WHERE ID =" + pIdPiatto;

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

public boolean inserisciPiatto (BeanPiatto pPiatto) throws SQLException
(
Connection conn = null;
Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();
String query = "INSERT INTO courses (Name, Price, IdMenu) VALUES ( '"
PPiatto.getNome + () + " '," + pPiatto.getPrezzo () + "'
PPiatto.getIdMenu + () + ")";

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

public boolean modificaPiatto (BeanPiatto pPiatto) throws SQLException
(
Connection conn = null;
Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();
String query = "UPDATE courses SET" + "Name = '"
PPiatto.getNome + () + " ', Price =" + pPiatto.getPrezzo ()
+ ", IdMenu =" + pPiatto.getIdMenu () + "WHERE Id ="
+ PPiatto.getId ();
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

<BeanPiatto> ottieniPiatto public ArrayList (int pIdMenu) throws SQLException
(
Connection conn = null;
Statement stat = null;
ResultSet result = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "SELECT * FROM courses WHERE IdMenu =" + pIdMenu;

result = stat.executeQuery (query);

<BeanPiatto> ArrayList list = new ArrayList <BeanPiatto> ();
while (result.next ())
(

lista.add (new BeanPiatto (result.getInt ( "Price"), result
. getString ( "Name"), result.getInt ( "IdMenu"), result
. getInt ( "id ")));
)
return list;
)
Statement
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
