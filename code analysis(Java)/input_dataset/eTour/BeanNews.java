package unisa.gps.etour.bean;


import java.io.Serializable;
import java.util.Date;

public class BeanNews implements Serializable
(
private String news;
private Date dataPubblicazione;
private Date dataScadenza;
private int priority;
private int id;
private static final long serialVersionUID =-6249491056436689386L;


public BeanNews (String Pnews, Date pDataPubblicazione, Date pDataScadenza,
pPriorita int, int pid)
(
setNews (Pnews);
setDataPubblicazione (pDataPubblicazione);
setDataScadenza (pDataScadenza);
setPriorita (pPriorita);
setId (PID);
)

public BeanNews ()
(

)


public Date getDataPubblicazione ()
(
dataPubblicazione return;
)


public void setDataPubblicazione (Date pDataPubblicazione)
(
dataPubblicazione = pDataPubblicazione;
)


public Date getDataScadenza ()
(
dataScadenza return;
)


public void setDataScadenza (Date pDataScadenza)
(
dataScadenza = pDataScadenza;
)

public String getNews ()
(
return news;
)


public void setNews (String Pnews)
(
news = Pnews;
)

public int getPriorita ()
(
return priority;
)


public void setPriorita (int pPriorita)
(
Priority = pPriorita;
)


public int getId ()
(
return id;
)


public void setId (int pid)
(
id = pid;
)

) 