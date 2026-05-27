package unisa.gps.etour.bean;
import java.io.Serializable;



public class BeanPiatto implements Serializable
(
private int id;
private String name;
private double price;
private int idMenu;
private static final long serialVersionUID =-3775462843748984482L;


public BeanPiatto (int pid, String Pnom, double pPrezzo, int pIdMenu)
(
setId (PID);
setNome (Phnom);
setPrezzo (pPrezzo);
setIdMenu (pIdMenu);
)


public BeanPiatto ()
(

)


public String getName ()
(
return name;
)


public void setNome (String Pnom)
(
name = Pnom;
)

public double getPrezzo ()
(
return price;
)


public void setPrezzo (double pPrezzo)
(
Price = pPrezzo;
)


public int getId ()
(
return id;
)


public int getIdMenu ()
(
idMenu return;
)


public void setId (int pid)
(
id = pid;
)


public void setIdMenu (int pIdMenu)
(
idMenu = pIdMenu;
)

) 