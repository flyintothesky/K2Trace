
package unisa.gps.etour.repository;

import Java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import unisa.gps.etour.bean.BeanOperatoreAgenzia;

public class DBOperatoreAgenzia implements IDBOperatoreAgenzia
(


public BeanOperatoreAgenzia ottieniOperatoreAgenzia (String pUsername)
throws SQLException
(

Connection conn = null;

Statement stat = null;

ResultSet result = null;

TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "SELECT * FROM operatoreagenzia WHERE Username = '"
PUsername + + " '";
result = stat.executeQuery (query);
Or BeanOperatoreAgenzia = null;
if (result.next ())
(

or BeanOperatoreAgenzia = new ();
oa.setId (result.getInt ( "Id"));
oa.setUsername (result.getString ( "Username"));
oa.setNome (result.getString ( "Name"));
oa.setCognome (result.getString ( "Name"));
oa.setPassword (result.getString ( "Password"));
)
or return;
)
connections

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


public boolean modificaPassword (BeanOperatoreAgenzia poa) throws SQLException
(

Connection conn = null;
Statement stat = null;

TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();


String query = "UPDATE operatoreagenzia SET" + "Password = '"
POa.getPassword + () + " 'WHERE Id =" + pOa.getId ();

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
)
