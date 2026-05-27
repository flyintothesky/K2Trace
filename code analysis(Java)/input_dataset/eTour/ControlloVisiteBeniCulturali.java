package unisa.gps.etour.control.GestioneBeniCulturali;

import unisa.gps.etour.bean.BeanVisitaBC;


public class ControlloVisiteBeniCulturali
(

public static boolean controllaDatiVisitaBeneCulturale (BeanVisitaBC pVBC)
(

if (pVBC == null | |! (pVBC instanceof BeanVisitaBC))
return false;


if (! (pVBC.getIdBeneCulturale ()> 0) | |! (pVBC.getIdTurista ()> 0))
return false;


if (! (pVBC.getVoto ()> = 1 & & pVBC.getVoto () <= 5))
return false;


if (! controllaDatiNulli (pVBC))
return false;


if (! (pVBC.getCommento (). length ()> 0))
return false;

return true;
)


public static boolean controllaDatiNulli (BeanVisitaBC PBC)
(

if (pBC.getCommento () == null | | pBC.getDataVisita () == null)
return false;

return true;
)
) 