package unisa.gps.etour.repository;

import java.sql.SQLException;

import unisa.gps.etour.bean.BeanOperatoreAgenzia;


public interface IDBOperatoreAgenzia
(

public BeanOperatoreAgenzia ottieniOperatoreAgenzia (String pUsername) throws SQLException;


public boolean modificaPassword (BeanOperatoreAgenzia poa) throws SQLException;

)