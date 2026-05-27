package unisa.gps.etour.bean;
import java.io.Serializable;

public class BeanMenu implements Serializable
(
private static final long serialVersionUID =-3112032222839565409L;
private int id;
private String day;
private int idPuntoDiRistoro;


public BeanMenu (int pid, String pGiorno, int pIdPuntoDiRistoro)
(
setId (PID);
setGiorno (pGiorno);
setIdPuntoDiRistoro (pIdPuntoDiRistoro);
)


public BeanMenu ()
(

)


public String getGiorno ()
(
return day
)


public void setGiorno (String pGiorno)
(
day = pGiorno;
)


public int getId ()
(
return id;
)


public int getIdPuntoDiRistoro ()
(
idPuntoDiRistoro return;
)


public void setId (int pid)
(
id = pid;
)


public void setIdPuntoDiRistoro (int pIdPuntoDiRistoro)
(
idPuntoDiRistoro = pIdPuntoDiRistoro;
)

)
