package unisa.gps.etour.repository;

import Java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DBConnessionePool
(
private final static String driver = "com.mysql.jdbc.Driver";
private final static String urlConnessione = "jdbc: mysql: / / localhost / eTour? user = & password = mauro mauro";
private static List <Connection> connessioniLibere;


static
(
connessioniLibere = <Connection> new ArrayList ();
TRY
(
Class.forName (driver);
)
catch (ClassNotFoundException e)
(
e.printStackTrace ();
)
)


public static synchronized Connection ottieniConnessione ()
throws SQLException
(
Connection connection;

if (! connessioniLibere.isEmpty ())
(

connection = connessioniLibere.get (0);
DBConnessionePool.connessioniLibere.remove (0);

TRY
(

if (connection.isClosed ())
DBConnessionePool.ottieniConnessione connection = ();
)
catch (SQLException e)
(
DBConnessionePool.ottieniConnessione connection = ();
)
)
else

DBConnessionePool.creaDBConnessione connection = ();

return connection;
)

public static void rilasciaConnessione (Connection pReleasedConnection)
(

DBConnessionePool.connessioniLibere.add (pReleasedConnection);
)

private static Connection creaDBConnessione () throws SQLException
(
Connection nuovaConnessione = null;

nuovaConnessione = DriverManager.getConnection (urlConnessione);
nuovaConnessione.setAutoCommit (true);
nuovaConnessione return;
)
) 