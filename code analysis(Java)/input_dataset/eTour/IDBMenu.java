package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanMenu;



public interface IDBMenu
(

public boolean inserisciMenu (BeanMenu pMenu) throws SQLException;


public boolean modificaMenu (BeanMenu pMenu) throws SQLException;


public boolean cancellaMenu (int pIdMenu) throws SQLException;


public BeanMenu ottieniMenuDelGiorno (int pIdPuntoDiRistoro, String pGiorno)
throws SQLException;


<BeanMenu> ottieniMenu public ArrayList (int pIdPuntoDiRistoro)
throws SQLException;
) 