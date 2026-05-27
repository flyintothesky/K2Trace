package unisa.gps.etour.bean;

import java.io.Serializable;
import java.util.Date;

public class BeanConvenzione implements Serializable
(

private static final long serialVersionUID =-3255500940680220001L;
private int id;
private int maxBanner;
private Date StartDate;
private Date EndDate;
private double price;
private boolean active;
private int idPuntoDiRistoro;


public BeanConvenzione (int pid, int pMaxBanner, Date pDataInizio,Date pDataFine, double pPrezzo, boolean terms,int pidPuntoDiRistoro)
(
setId (PID);
setMaxBanner (pMaxBanner);
setDataInizio (pDataInizio);
setDataFine (pDataFine);
setPrezzo (pPrezzo);
setAttiva (Patti);
setIdPuntoDiRistoro (pidPuntoDiRistoro);
)


public BeanConvenzione ()
(

)


public boolean isAttiva ()
(
return active;
)


public void setAttiva (boolean Patti)
(
active = Pact;
)


public Date getDataFine ()
(
EndDate return;
)


public void setDataFine (Date pDataFine)
(
EndDate = pDataFine;
)


public Date getDataInizio ()
(
StartDate return;
)


public void setDataInizio (Date pDataInizio)
(
StartDate = pDataInizio;
)


public int getMaxBanner ()
(
return maxBanner;
)


public void setMaxBanner (int pMaxBanner)
(
maxBanner = pMaxBanner;
)


public double getPrezzo ()
(
return price;
)


public void setPrezzo (double pPrezzo)
(
Price = pPrezzo;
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