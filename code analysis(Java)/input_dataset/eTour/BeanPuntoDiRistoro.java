package unisa.gps.etour.bean;
import java.io.Serializable;
import java.util.Date;

import unisa.gps.etour.util.Punto3D;


public class BeanPuntoDiRistoro implements Serializable
(
private static final long serialVersionUID = 8417686685147484931L;
private int id;
private int numeroVoti;
private double mediaVoti;
private String name;
private String description;
private String phone;
private String location;
private String city;
private String street;
private String cap;
private String province;
private String PartitaIva;
Private Punto3D position;
private Date orarioApertura;
private Date orarioChiusura;
private String giornoChiusura;


public BeanPuntoDiRistoro (int pid, int pNumeroVoti, double pMediaVoti,
Phnom String, String pDescrizione, String pTelefono,
PLocalita String, String pCitta, pVia String, String pcap,
PProvincia String, String pPartitaIva, Punto3D pPosizione,
Date pOrarioApertura, Date pOrarioChiusura, String pGiornoChiusura)
(
setId (PID);
setNumeroVoti (pNumeroVoti);
setMediaVoti (pMediaVoti);
setNome (Phnom);
setDescrizione (pDescrizione);
setTelefono (pTelefono);
setlocale (pLocalita);
setCitta (pCitta);
setvar (pVia);
setCap (PCAP);
setProvincia (pProvincia);
setPartitaIva (pPartitaIva);
setPosizione (pPosizione);
setOrarioApertura (pOrarioApertura);
setOrarioChiusura (pOrarioChiusura);
setGiornoChiusura (pGiornoChiusura);
)


public BeanPuntoDiRistoro ()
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


public String getCitta ()
(
return city;
)


public void setCitta (String pCitta)
(
City = pCitta;
)


public String getDescrizione ()
(
return description;
)


public void setDescrizione (String pDescrizione)
(
description = pDescrizione;
)


public String getGiornoChiusura ()
(
giornoChiusura return;
)


public void setGiornoChiusura (String pGiornoChiusura)
(
giornoChiusura = pGiornoChiusura;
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


public void setOrarioApertura (Date pOrarioApertura)
(
orarioApertura = pOrarioApertura;
)


public Date getOrarioChiusura ()
(
orarioChiusura return;
)


public void setOrarioChiusura (Date pOrarioChiusura)
(
orarioChiusura = pOrarioChiusura;
)


public String getPartitaIva ()
(
PartitaIva return;
)


public void setPartitaIva (String pPartitaIva)
(
PartitaIva = pPartitaIva;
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