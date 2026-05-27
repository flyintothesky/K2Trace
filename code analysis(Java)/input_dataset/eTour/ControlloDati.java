package unisa.gps.etour.util;

import java.awt.image.BufferedImage;
import java.util.Date;

import javax.swing.ImageIcon;

import unisa.gps.etour.bean.BeanBanner;
import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanConvenzione;
import unisa.gps.etour.bean.BeanMenu;
import unisa.gps.etour.bean.BeanNews;
import unisa.gps.etour.bean.BeanOperatorePuntoDiRistoro;
import unisa.gps.etour.bean.BeanPiatto;
import unisa.gps.etour.bean.BeanPreferenzaDiRicerca;
import unisa.gps.etour.bean.BeanPreferenzeGeneriche;
import unisa.gps.etour.bean.BeanPuntoDiRistoro;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.bean.BeanTurista;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;


public class ControlloDati
(

private static final String letter = "abcdefghijklmnopqrstuvxywz"
+ "ABCDEFGHIJKLMNOPQRSTUVXYWZ";
private final static String numbers = "0123456789";

public final static int max_length = 64;


public static boolean controllaStringa (String pStringa,
letterePermesse boolean, boolean numeriPermessi,
CaratteriPermessi String, String caratteriNecessari,
numeroCaratteriMin int, int numeroCaratteriMax)
(
Chance pStringa == null: the function returns false
if (null == pStringa)
return false;

int lunghezzaStringa = pStringa.length ();
CarattereCorrente character;


if (lunghezzaStringa <numeroCaratteriMin
| | LunghezzaStringa> numeroCaratteriMax)
(
return false;
)


if (caratteriNecessari = null)
(
if (! caratteriNecessari.equals (""))
for (int i = 0; i <caratteriNecessari.length (); i + +)
(
carattereCorrente = caratteriNecessari.charAt (i);
if (! pStringa.contains (carattereCorrente.toString ()))
(
return false;
)
)
)


String stringaCaratteriPermessi = caratteriPermessi
CaratteriNecessari + + (letterePermesse? Letters: "")
+ (NumeriPermessi? Numbers: "");


for (int i = 0; i <lunghezzaStringa i + +)
(

carattereCorrente = pStringa.charAt (i);


if (! (stringaCaratteriPermessi.contains (carattereCorrente
. toString ())))
(

return false;
)
)

return true;
)

public static String correggiStringa (String pStringa,
letterePermesse boolean, boolean numeriPermessi,
CaratteriPermessi String, int numeroCaratteriMax)
(

if (null == pStringa)
return null;

String stringaCaratteriPermessi = caratteriPermessi
+ (LetterePermesse? Letters: "")
+ (NumeriPermessi? Numbers: "");

CarattereCorrente character;
int lunghezzaStringa = pStringa.length ();
int i = 0;

while (i <lunghezzaStringa)
(
carattereCorrente = pStringa.charAt (i);

if (! (stringaCaratteriPermessi.contains (carattereCorrente
. toString ())))
(
pStringa = pStringa.replaceAll ( "\ \"
CarattereCorrente.toString + (), "");
lunghezzaStringa = pStringa.length ();

)
else
i + +;
)
if (lunghezzaStringa> numeroCaratteriMax)
(

pStringa = pStringa.substring (0, numeroCaratteriMax);
)

pStringa return;
)

public static boolean controllaData (String pData)
(

return true;
)

public static boolean controllaDate (Date pDataInizio, Date pDataFine)
(

boolean back = false;
if (pDataInizio! = null & & pDataFine = null)
(

if (pDataInizio.before (pDataFine))
return = true;
)

return receipt;
)

public static boolean checkBeanTurista (BeanTurista pTurista)
(
if (pTurista = null & & pTurista instanceof BeanTurista)
return true;
return false;
)

public static boolean checkBeanPreferenzaDiRicerca (
BeanPreferenzaDiRicerca pPreferenzaDiRicerca)
(
if (pPreferenzaDiRicerca = null
& & PPreferenzaDiRicerca instanceof BeanPreferenzaDiRicerca)
return true;
return true;
)

public static boolean checkBeanPreferenzeGeneriche (
BeanPreferenzeGeneriche pPreferenzeGeneriche)
(
if (pPreferenzeGeneriche = null
& & PPreferenzeGeneriche instanceof BeanPreferenzeGeneriche)
return true;
return false;
)

public static boolean checkBeanBeneCulturale (
BeanBeneCulturale pBeneCulturale)
(
if (pBeneCulturale = null
& & PBeneCulturale instanceof BeanBeneCulturale)
return true;
return false;
)

public static boolean checkBeanPuntoDiRistoto (
BeanPuntoDiRistoro pPuntoDiRistoro)
(
if (pPuntoDiRistoro = null
& & PPuntoDiRistoro instanceof BeanPuntoDiRistoro)
return true;
return false;
)

public static boolean checkBeanOperatorePuntoDiRistoro (
BeanOperatorePuntoDiRistoro pOperaotorePuntoDiRistoro)
(
if (pOperaotorePuntoDiRistoro = null
& & POperaotorePuntoDiRistoro instanceof BeanOperatorePuntoDiRistoro)
return true;
return false;
)


public static boolean checkBeanBanner (BeanBanner pBanner)
(
toReturn boolean = false;

if (pBanner = null & & pBanner instanceof BeanBanner)
(
toReturn = (pBanner.getId ()> 0 & & pBanner.getPercorsoFile ()! = "" & & pBanner
. getIdPuntoDiRistoro ()> 0);
)

toReturn return;
)


public static boolean checkImmagine (ImageIcon image)
(

if (image! = null)
(
return (immagine.getImage () instanceof BufferedImage);
)
return false;
)


public static boolean checkBeanNews (BeanNews Pnews)
(
toReturn boolean = false;


if (Pnews = null)
(

PNews.getDataPubblicazione Date dataPubb = () 

Date dataScad = pNews.getDataScadenza () 
PNews.getNews String news = (), 
int priority = pNews.getPriorita ();


if (dataPubb! dataScad = null & &! = null & & news = null)
(

toReturn = dataPubb.before (dataScad);

toReturn = toReturn & & (news! = "");

toReturn = toReturn & & (pNews.getId ()> 0);

toReturn = toReturn
& & (Priority <= CostantiGlobali.MAX_PRIORITY_NEWS)
& & (Priority> = CostantiGlobali.MIN_PRIORITY_NEWS);
)
)
toReturn return;
)

public static boolean checkBeanTag (BeanTag ptagi)
(
if (ptagi! = null & & instanceof ptagi BeanTag)
return true;
return false;
)

public static boolean checkBeanConvenzione (BeanConvenzione pConvenzione)
(
if (pConvenzione = null & & pConvenzione instanceof BeanConvenzione)
return true;
return false;
)

public static boolean checkBeanMenu (BeanMenu pMenu)
(
if (pMenu = null & & instanceof pMenu BeanMenu)
return true;
return false;
)

public static boolean checkBeanPiatto (BeanPiatto pPiatto)
(
if (pPiatto = null & & pPiatto instanceof BeanPiatto)
return true;
return false;
)

public static boolean checkBeanVisitaBC (BeanVisitaBC pVisitaBC)
(
if (pVisitaBC = null & & pVisitaBC instanceof BeanVisitaBC)
return true;
return false;
)

public static boolean checkBeanVisitaPR (BeanVisitaPR pVisitaPR)
(
if (pVisitaPR = null & & pVisitaPR instanceof BeanVisitaPR)
return true;
return false;
)
) 