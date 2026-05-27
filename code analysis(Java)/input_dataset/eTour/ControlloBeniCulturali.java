package unisa.gps.etour.control.GestioneBeniCulturali;

import java.util.Date;
import unisa.gps.etour.bean.BeanBeneCulturale;


public class ControlloBeniCulturali
(

public static boolean controllaDatiBeneCulturale (BeanBeneCulturale PBC)
(

if (PBC == null | |! (PBC instanceof BeanBeneCulturale))
return false;



if (! controllaIdBeneCulturale (pBC.getId ()))
return false;


if (! controllaDateBeneCulturale (PBC))
return false;


if (! controllaDatiNulli (PBC))
return false;

if (pBC.getCap (). length ()! = 5 | | pBC.getProvincia (). length ()! = 2)
return false;

return true;
)


public static boolean controllaDatiNulli (BeanBeneCulturale PBC)
(
if (pBC.getCap () == null | | pBC.getCitta () == null | | pBC.getDescrizione () == null | | pBC.getGiornoChiusura () == null | |
pBC.getLocalita () == null | | pBC.getNome () == null | | pBC.getOrarioApertura () == null | |
pBC.getOrarioChiusura () == null | | pBC.getProvincia () == null | | pBC.getTelefono () == null | | pBC.getVia () == null)
return false;

return true;
)


public static boolean controllaDateBeneCulturale (BeanBeneCulturale PBC)
(
if (pBC.getOrarioApertura () == null | |! (pBC.getOrarioApertura () instanceof Date) | |
pBC.getOrarioChiusura () == null | |! (pBC.getOrarioChiusura () instanceof Date))
return false;

return true;
)


public static boolean controllaIdBeneCulturale (int pid)
(
return (pid> 0);
)
) 