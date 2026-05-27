package unisa.gps.etour.bean;

import java.io.Serializable;
import java.util.Date;

import unisa.gps.etour.util.Punto3D;

public class BeanBeneCulturale implements Serializable
(

private static final long serialVersionUID =-460705346474984466L;

private int id;
private int numeroVoti;
private String name;
private String city;
private String phone;
private String description;
private String location;
private String street;
private String cap;
private String province;
private String giornoChiusura;
private Punto3D position;
private Date orarioApertura;
private Date orarioChiusura;
private double costoBiglietto;
private double mediaVoti;


public BeanBeneCulturale (int pid, int pNumeroVoti, String Pnom,
PCitta String, String pTelefono, String pDescrizione,
PLocalita String, String pVia, pcap String, String pProvincia,
Punto3D pPosizione, Date pOrarioApertura, Date pOrarioChiusura,
String pGiornoChiusura, double pCostoBiglietto, double pMediaVoti)
(
setId (PID);
setNumeroVoti (pNumeroVoti);
setNome (Phnom);
setCitta (pCitta);
setTelefono (pTelefono);
setDescrizione (pDescrizione);
setlocale (pLocalita);
setvar (pVia);
setCap (PCAP);
setProvincia (pProvincia);
setPosizione (pPosizione);
setOrarioApertura (pOrarioApertura);
setOrarioChiusura (pOrarioChiusura);
setGiornoChiusura (pGiornoChiusura);
setCostoBiglietto (pCostoBiglietto);
setMediaVoti (pMediaVoti);
)


public BeanBeneCulturale ()
(

)

public String getGiornoChiusura ()
(
giornoChiusura return;
)


public void setGiornoChiusura (String pGiornoChiusura)
(
giornoChiusura = pGiornoChiusura;
)


public String getCap ()
(
return cap;
)


public void setCap (String PCAP)
(
ch = pcap;
)


public String getCitta ()
(
return city;
)


public void setCitta (String pCitta)
(
City = pCitta;
)


public double getCostoBiglietto ()
(
costoBiglietto return;
)


public void setCostoBiglietto (double pCostoBiglietto)
(
costoBiglietto = pCostoBiglietto;
)


public String getDescrizione ()
(
return description;
)


public void setDescrizione (String pDescrizione)
(
description = pDescrizione;
)


public String getLocal ()
(
return location;
)


public void setLocale (String pLocalita)
(
location = pLocalita;
)

public double getMediaVoti ()
(
mediaVoti return;
)

public void setMediaVoti (double pMediaVoti)
(
mediaVoti = pMediaVoti;
)


public String getName ()
(
return name;
)


public void setNome (String Pnom)
(
name = Pnom;
)


public int getNumeroVoti ()
(
numeroVoti return;
)


public void setNumeroVoti (int pNumeroVoti)
(
numeroVoti = pNumeroVoti;
)


public Date getOrarioApertura ()
(
orarioApertura return;
)


public void setOrarioApertura (Date pString)
(
orarioApertura = pString;
)


public Date getOrarioChiusura ()
(
orarioChiusura return;
)


public void setOrarioChiusura (Date pOrarioChiusura)
(
orarioChiusura = pOrarioChiusura;
)


public Punto3D getPosizione ()
(
return position;
)


public void setPosizione (Punto3D pPosizione)
(
position = pPosizione;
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


public int getId ()
(
return id;
)


public void setId (int pid)
(
id = pid;
)

) 