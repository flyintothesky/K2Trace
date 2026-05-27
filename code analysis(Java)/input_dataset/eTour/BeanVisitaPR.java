package unisa.gps.etour.bean;

import java.io.Serializable;
import java.util.Date;


public class BeanVisitaPR implements Serializable
(

private static final long serialVersionUID =-4065240072283418782L;
private int rating;
private int idPuntoDiRistoro;
private String comment;
private int IdTurista;
private Date dataVisita;



public BeanVisitaPR (int pVoto , int pIdPuntoDiRistoro, String PCommento , int pIdTurista, Date pDataVisita)
(
setVoto (pVoto);
setIdPuntoDiRistoro (pIdPuntoDiRistoro);
setCommento (pCommento);
setIdTurista (pIdTurista);
setDataVisita (pDataVisita);
)



public BeanVisitaPR ()
(

)



public String getCommento ()
(
return comment;
)



public void setCommento (String pCommento)
(
comment = pCommento;
)



public Date getDataVisita ()
(
dataVisita return;
)



public void setDataVisita (Date pDataVisita)
(
dataVisita = pDataVisita;
)



public int getIdPuntoDiRistoro ()
(
idPuntoDiRistoro return;
)



public void setIdPuntoDiRistoro (int pIdPuntoDiRistoro)
(
idPuntoDiRistoro = pIdPuntoDiRistoro;
)



public int getIdTurista ()
(
IdTurista return;
)



public void setIdTurista (int pIdTurista)
(
IdTurista = pIdTurista;
)



public int getVoto ()
(
return rating;
)



public void setVoto (int pVoto)
(
vote = pVoto;
)

)
