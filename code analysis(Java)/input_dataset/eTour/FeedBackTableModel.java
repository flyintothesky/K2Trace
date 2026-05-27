
package unisa.gps.etour.gui.operatoreagenzia.tables;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.table .*;
import unisa.gps.etour.bean.BeanVisitaBC;
import unisa.gps.etour.bean.BeanVisitaPR;




public class extends FeedBackTableModel AbstractTableModel
(

private static final long serialVersionUID = 1L;
private static final String [] headers = ( "rating", "Comment",
"Release Date", "Issued by");
private static final Class [] (columnClasses = Integer.class, String.class,
Date.class, String.class);
<Object[]> private ArrayList data;


public FeedBackTableModel ()
(
<Object[]> data = new ArrayList ();
)


public FeedBackTableModel (HashMap <?, String> pDatiFeedback)
(
this ();
if (pDatiFeedback == null | | pDatiFeedback.size () == 0)
(
return;
)
Iterator <?> Iter = pDatiFeedback.keySet (). Iterator ();
while (itera.hasNext ())
(
Object current = itera.next ();
if (current instanceof BeanVisitaBC)
(
insertVisitaBC ((BeanVisitaBC) current pDatiFeedback.get (current));
)
else if (current instanceof BeanVisitaPR)
(
insertVisitaPR ((BeanVisitaPR) current pDatiFeedback.get (current));
)
)
)

public int getColumnCount ()
(
headers.length return;
)


public int GetRowCount ()
(
data.size return ();
)



public String getColumnName (int pColumn) throws IllegalArgumentException
(
if (pColumn> = getColumnCount () | | pColumn <0)
(
throw new IllegalArgumentException (
"The column index is not provided in the model.");
)
return headers [pColumn];
)


public Object getValueAt (pRow int, int pColumn) throws IllegalArgumentException
(
if (pRow> = GetRowCount () | | pRow <0)
(
throw new IllegalArgumentException ( "The row index is not provided in the model.");
)
if (pColumn> = getColumnCount () | | pColumn <0)
(
throw new IllegalArgumentException ( "The column index is not provided in the model.");
)
return data.get (pRow) [pColumn];
)


public class getColumnClass (int pColumn) throws IllegalArgumentException
(
if (pColumn> = getColumnCount () | | pColumn <0)
(
throw new IllegalArgumentException ( "The column index is not provided in the model.");
)
return columnClasses [pColumn];
)


public boolean isCellEditable (pRow int, int pColumn) throws IllegalArgumentException
(
return false;
)


public void setValueAt (Object value, int row, int col)
(

)


public void insertVisitaBC (BeanVisitaBC pVisitaBC, String pUsername) throws IllegalArgumentException
(
if (pVisitaBC == null | | pUsername == null | | pUsername.equals (""))
(
throw new IllegalArgumentException ( "invalid parameters supplied input.");
)
Object [] aRow = new Object [6];
aRow [0] = pVisitaBC.getVoto ();
aRow [1] = pVisitaBC.getCommento ();
aRow [2] = pVisitaBC.getDataVisita ();
aRow [3] = pUsername;
aRow [4] = pVisitaBC.getIdBeneCulturale ();
aRow [5] = pVisitaBC.getIdTurista ();
data.add (aRow);
)


public void insertVisitaPR (BeanVisitaPR pVisitaPR, String pUsername) throws IllegalArgumentException
(
if (pVisitaPR == null | | pUsername == null | | pUsername.equals (""))
(
throw new IllegalArgumentException ( "invalid parameters supplied input.");
)
Object [] aRow = new Object [6];
aRow [0] = pVisitaPR.getVoto ();
aRow [1] = pVisitaPR.getCommento ();
aRow [2] = pVisitaPR.getDataVisita ();
aRow [3] = pUsername;
aRow [4] = pVisitaPR.getIdPuntoDiRistoro ();
aRow [5] = pVisitaPR.getIdTurista ();
data.add (aRow);
)

public void modificaCommento (pNuovoCommento String, int pRow) throws IllegalArgumentException
(
if (pRow> = GetRowCount () | | pRow <0)
(
throw new IllegalArgumentException ( "The row index is not provided in the model.");
)
if (null == pNuovoCommento)
(
throw new IllegalArgumentException ( "The new comment can not be null.");
)
data.get (pRow) [1] = pNuovoCommento;
fireTableDataChanged ();
)


public int [] getIDFeedback (int pRow) throws IllegalArgumentException
(
if (pRow> = GetRowCount () | | pRow <0)
(
throw new IllegalArgumentException ( "The row index is not provided in the model.");
)
int [] ids = new int [2];
ids [0] = (Integer) data.get (pRow) [4];
ids [1] = (Integer) data.get (pRow) [5];
return ids;
)


public int [] removeFeedback (int pRow) throws IllegalArgumentException
(
int [] ids = getIDFeedback (pRow);
data.remove (pRow);
return ids;
)
)
