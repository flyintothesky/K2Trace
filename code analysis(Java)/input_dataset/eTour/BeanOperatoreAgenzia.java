package unisa.gps.etour.bean;
import java.io.Serializable;

public class BeanOperatoreAgenzia implements Serializable
(


private static final long serialVersionUID =-3489147679484477440L;
private int id;
private String username;
private String name;
private String name;
private String password;


public BeanOperatoreAgenzia (int pid, String pUsername, String Pnom,
PCognome String, String pPassword)
(
setId (pid);
setUsername (pUsername);
setNome (Phnom);
setCognome (pCognome);
setPassword (pPassword);
)


public BeanOperatoreAgenzia ()
(

)


public String getCognome ()
(
return name;
)


public void setCognome (String pCognome)
(
last = pCognome;
)


public String getName ()
(
return name;
)


public void setNome (String Pnom)
(
name = Pnom;
)


public String getPassword ()
(
return password;
)


public void setPassword (String pPassword)
(
password = pPassword;
)


public String GetUserName ()
(
return username;
)


public void setUsername (String pUsername)
(
username = pUsername;
)


public void setId (int pid)
(
id = pid;
)


public int getId ()
(
return id;
)

) 