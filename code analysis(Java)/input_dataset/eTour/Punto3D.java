package unisa.gps.etour.util;



public class Punto3D
(
final double EARTH_RADIUS = 6371.0;
private double latitude, longitude, altitude;

public Punto3D ()
(
latitude = longitude = height = 0;
)

public Punto3D (double pLatitudine, double pLongitudine, double pAltitudine)
(
N = pLatitudine;
longitude = pLongitudine;
altitude = pAltitudine;
)


public double getLatitudine ()
(
return latitude;
)


public void setLatitudine (double pLatitudine)
(
this.latitudine = pLatitudine;
)


public double getLongitudine ()
(
return longitude;
)


public void setLongitudine (double pLongitudine)
(
this.longitudine = pLongitudine;
)


public double getAltitudine ()
(
return altitude;
)


public void setAltitudine (double pAltitudine)
(
this.altitudine = pAltitudine;
)


public double distance (Punto3D p)
(
double differenzaLongitudine = this.longitudine - p.longitudine;
double p1 = Math.pow (Math.cos (p.latitudine)
* Math.sin (differenzaLongitudine), 2);
double p2 = Math.pow (Math.cos (latitude) * Math.sin (p.latitudine)
- Math.sin (latitude) * Math.cos (p.latitudine)
* Math.cos (differenzaLongitudine), 2);
double p3 = Math.sin (latitude) * Math.sin (p.latitudine)
+ Math.cos (latitude) * Math.cos (p.latitudine)
* Math.cos (differenzaLongitudine);
return (Math.atan (Math.sqrt (p1 + p2) / p3) * EARTH_RADIUS);
)

Return Punto3D with the coordinates in radians

public static Punto3D gradiRadianti (double pLatitudine,
pLongitudine double, double pAltitudine)
(
Punto3D point = new Punto3D ();
punto.setLatitudine (pLatitudine * Math.PI / 180);
punto.setLongitudine (pLongitudine * Math.PI / 180);
punto.setAltitudine (pAltitudine);
return point;
)
) 