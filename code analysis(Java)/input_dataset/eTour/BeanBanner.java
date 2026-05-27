package unisa.gps.etour.bean;


import java.io.Serializable;

public class BeanBanner implements Serializable
(
private static final long serialVersionUID =-872783211721655763L;
private int id;
private int idPuntoDiRistoro;
private String filepath;



public BeanBanner (int pid, String pPercorsoFile, int pidPuntoDiRistoro)
(
setId (PID);
setPercorsoFile (pPercorsoFile);
setIdPuntoDiRistoro (pidPuntoDiRistoro);
)

public BeanBanner ()
(

)



public String getPercorsoFile ()
(
return filepath;
)


public void setPercorsoFile (String pPercorsoFile)
(
filepath = pPercorsoFile;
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