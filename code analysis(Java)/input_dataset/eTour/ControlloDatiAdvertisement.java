package com.trapan.spg.control.GestioneAdvertisement;

import java.util.Date;

import com.trapan.spg.bean.BeanBanner;
import com.trapan.spg.bean.BeanNews;

public class ControlloDatiAdvertisement
(

public static boolean controlloBanner (BeanBanner pBanner) (
toReturn boolean = false;

if (pBanner = null) (
toReturn = (pBanner.getId ()> 0 & & & & pBanner.getPercorsoFile ()!=""
pBanner.getIdPuntoDiRistoro ()> 0);
)

toReturn return;
)

public static boolean controlloNews (BeanNews Pnews) (
toReturn boolean = false;


if (Pnews = null) (

Date dataPubb = pNews.getDataPubblicazione () 
Date dataScad = pNews.getDataScadenza () 
PNews.getNews String news = (), 


if (dataPubb! dataScad = null & &! = null & & news = null) (

toReturn = dataPubb.before (dataScad);


toReturn = toReturn & & (news! = "");


toReturn = toReturn & & (pNews.getId ()> 0);


)

)

toReturn return;

)
) 