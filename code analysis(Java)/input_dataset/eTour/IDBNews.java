package unisa.gps.etour.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import unisa.gps.etour.bean.BeanNews;


public interface IDBNews
(

public boolean inserisciNews (BeanNews Pnews) throws SQLException;


public boolean modificaNews (BeanNews Pnews) throws SQLException;


public boolean cancellaNews (int pIdNews) throws SQLException;


<BeanNews> ottieniNews public ArrayList () throws SQLException;
)