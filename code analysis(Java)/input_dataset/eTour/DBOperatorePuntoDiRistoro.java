package unisa.gps.etour.repository;

import Java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import unisa.gps.etour.bean.BeanOperatorePuntoDiRistoro;


public class DBOperatorePuntoDiRistoro implements IDBOperatorePuntoDiRistoro
(

public DBOperatorePuntoDiRistoro ()
(

)

public boolean cancellaOperatorePuntoDiRistoro (int pIdOperatore)
throws SQLException
(
Connection conn = null;
Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();

String query = "DELETE FROM operatorepuntodiristoro WHERE Id ="
+ PIdOperatore;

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

public boolean inserisciOperatorePuntoDiRistoro (
BeanOperatorePuntoDiRistoro popera) throws SQLException
(
Connection conn = null;
Statement stat = null;
Single ResultSet = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();
String query = "INSERT INTO operatorepuntodiristoro (Name, Surname,"
+ "Username, Password, Email, IdPuntoDiRistoro) VALUES ( '"
POperatore.getNome + () + "','" + pOperatore.getCognome ()
POperatore.getUsername + "','" + () + "','"
POperatore.getPassword + () + "','" + pOperatore.getEmail ()
+ " '," + POperatore.getIdPuntoDiRistoro () + ")";
Unique string = "SELECT IdPuntoDiRistoro FROM operatorepuntodiristoro WHERE IdPuntoDiRistoro ="
+ POperatore.getIdPuntoDiRistoro ();
single = stat.executeQuery (shops);
int j = 0;
while (unico.next ())
j + +;

if (j == 0)
(

int i = stat.executeUpdate (query);

System.out.println ( "If you include the PR");
return (i == 1);
)

else
(
System.out.println ( "Operator PR already exists for the PR");
return false;
)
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
if (unique! = null)
(
unico.close ();
)
)
)

public boolean modificaOperatorePuntoDiRistoro (
BeanOperatorePuntoDiRistoro popera) throws SQLException
(
Connection conn = null;
Statement stat = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();
String query = "UPDATE operatorepuntodiristoro SET" + "Name = '"
POperatore.getNome + () + " ', Name ='"
POperatore.getCognome + () + " ', password ='"
POperatore.getPassword + () + " ', Email ='"
POperatore.getEmail + () + " 'WHERE IdPuntoDiRistoro ="
+ POperatore.getIdPuntoDiRistoro ();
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

public BeanOperatorePuntoDiRistoro ottieniOperatorePuntoDiRistoro (
pIdOperatore int) throws SQLException
(

Connection conn = null;
Statement stat = null;
ResultSet result = null;
TRY
(

DBConnessionePool.ottieniConnessione conn = ();

stat = conn.createStatement ();
String query = "SELECT * FROM WHERE id = operatorepuntodiristoro"
+ PIdOperatore;

result = stat.executeQuery (query);

BeanOperatorePuntoDiRistoro beanTemp = null;
if (result.next ())
(

beanTemp = new BeanOperatorePuntoDiRistoro (result.getInt ( "Id")
result.getString ( "Name"), result.getString ( "Name"),
result.getString ( "Username"), result
. getString ( "Password"), result
. getString ( "Email"), result
. getInt ( "IdPuntoDiRistoro"));
)
beanTemp return;
)
catch (Exception e)
(
throw new SQLException ();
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