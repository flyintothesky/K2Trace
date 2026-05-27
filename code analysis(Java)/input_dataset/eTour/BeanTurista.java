package unisa.gps.etour.bean;
import java.io.Serializable;
import java.util.Date;

public class BeanTurista implements Serializable
(
private static final long serialVersionUID = 4214744963263090577L;
private int id;
private String username;
private String name;
private String name;
private String cittaNascita;
private String cittaResidenza;
private String phone;
private String cap;
private String street;
private String province;
private String email;
private String password;
private Date dob;
private Date dataRegistrazione;
private boolean active;


public BeanTurista (int pid, String pUsername, String Pnom,
PCognome String, String pCittaNascita, String pCittaResidenza,
PTelefono String, String pcap, pVia String, String pProvincia,
PEmail String, String pPassword, Date pDataNascita,
Date pDataRegistrazione, boolean Patti)
(
setId (pid);
setUsername (pUsername);
setNome (Phnom);
setCognome (pCognome);
setCittaNascita (pCittaNascita);
setCittaResidenza (pCittaResidenza);
setTelefono (pTelefono);
setCap (PCAP);
setvar (pVia);
setProvincia (pProvincia);
setEmail (pEmail);
setPassword (pPassword);
setDataNascita (pDataNascita);
setDataRegistrazione (pDataRegistrazione);
setAttiva (Patti);
)


public BeanTurista ()
(

)


public String getCap ()
(
return cap;
)


public void setCap (String PCAP)
(
ch = pcap;
)


public String getCittaNascita ()
(
cittaNascita return;
)


public void setCittaNascita (String pCittaNascita)
(
cittaNascita = pCittaNascita;
)


public String getCittaResidenza ()
(
cittaResidenza return;
)


public void setCittaResidenza (String pCittaResidenza)
(
cittaResidenza = pCittaResidenza;
)


public String getCognome ()
(
return name;
)


public void setCognome (String pCognome)
(
last = pCognome;
)


public Date getDataNascita ()
(
return dob;
)


public void setDataNascita (Date pDataNascita)
(
dob = pDataNascita;
)


public Date getDataRegistrazione ()
(
dataRegistrazione return;
)


public void setDataRegistrazione (Date pDataRegistrazione)
(
dataRegistrazione = pDataRegistrazione;
)


public String getEmail ()
(
return email;
)


public void setEmail (String pEmail)
(
email = pEmail;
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


public String getProvincia ()
(
return province;
)


public void setProvincia (String pProvincia)
(
province = pProvincia;
)


public String getTelefono ()
(
return phone;
)


public void setTelefono (String pTelefono)
(
phone = pTelefono;
)

public String getVar ()
(
return path;
)


public void setvar (String pVia)
(
via = pVia;
)


public String GetUserName ()
(
return username;
)


public boolean isAttiva ()
(
return active;
)


public void setAttiva (boolean Patti)
(
active = Pact;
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