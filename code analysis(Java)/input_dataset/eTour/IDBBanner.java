package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanBanner;



public interface IDBBanner
(

public boolean inserisciBanner (BeanBanner pBanner) throws SQLException;


public boolean modificaBanner (BeanBanner pBanner) throws SQLException;


public boolean cancellaBanner (int pIdBanner) throws SQLException;


<BeanBanner> ottieniBanner public ArrayList (int pIdPuntoDiRistoro)
throws SQLException;


public BeanBanner ottieniBannerDaID (int pIdBanner) throws SQLException;
)
