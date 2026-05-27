package unisa.gps.etour.control.GestioneBeniCulturali.test.stub;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;
import unisa.gps.etour.repository.IDBVisitaBC;

public class DBVisitaBC implements IDBVisitaBC
(
public boolean inserisciVisitaBC (BeanVisitaBC PVIS) throws SQLException
(
return false;
)

public boolean modificaVisitaBC (BeanVisitaBC PVIS) throws SQLException
(
return false;
)

<BeanVisitaBC> ottieniListaVisitaBC public ArrayList (int pIdBeneCulturale)
throws SQLException
(
<BeanVisitaBC> FinteVisite ArrayList = new ArrayList <BeanVisitaBC> (0);

finteVisite.add (new BeanVisitaBC (4, 1, "beautiful exhibition", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (3, 1, "show particular but interesting", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (4, 1, "beautiful exhibition", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (3, 1, "show particular but interesting", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (4, 1, "beautiful exhibition", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (3, 1, "show particular but interesting", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (4, 1, "beautiful exhibition", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (3, 1, "show particular but interesting", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (4, 1, "beautiful exhibition", 1, new Date ()));
finteVisite.add (new BeanVisitaBC (3, 1, "show particular but interesting", 1, new Date ()));






finteVisite return;
)

<BeanVisitaBC> ottieniListaVisitaBCTurista public ArrayList (int pIdTurista)
throws SQLException
(
return null;
)

public BeanVisitaBC ottieniVisitaBC (pIdBeneCulturale int, int pIdTurista)
throws SQLException
(
return null;
)
)
