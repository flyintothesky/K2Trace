package unisa.gps.etour.bean;
import java.io.Serializable;
import java.util.Date;

public class BeanVisitaBC implements Serializable
(
private static final long serialVersionUID = 3331567128449243852L;
private int rating;
private int idBeneCulturale;
private String comment;
private int IdTurista;
private Date dataVisita;


public BeanVisitaBC (pVoto int, int pIdBeneCulturale,
PCommento String, int pIdTurista, Date pDataVisita)
(
setVoto (pVoto);
setIdBeneCulturale (pIdBeneCulturale);
setCommento (pCommento);
setIdTurista (pIdTurista);
setDataVisita (pDataVisita);
)


public BeanVisitaBC ()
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


public int getIdBeneCulturale ()
(
idBeneCulturale return;
)


public void setIdBeneCulturale (int pIdBeneCulturale)
(
idBeneCulturale = pIdBeneCulturale;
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
