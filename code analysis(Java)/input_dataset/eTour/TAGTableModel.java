
package unisa.gps.etour.gui.operatoreagenzia;

import java.util.Vector;
import javax.swing.table.AbstractTableModel;
import unisa.gps.etour.bean.BeanTag;


public class TAGTableModel extends AbstractTableModel (


private static final long serialVersionUID = 1L;
private static final String [] headers =
( "Name", "Description");
private static final Class [] = columnClasses
(String.class, String.class);
<Object[]> private Vector data;

public TAGTableModel (BeanTag [] tags)
(
<Object[]> data = new Vector ();
for (int i = 0; i <tag.length i + +)
(
Object [] new = new Object [10];
new [0] = tag [i]. getId ();
New [1] = tag [i]. getName ();
new [2] = tag [i]. getDescrizione ();

)
)


public int getColumnCount () (
headers.length return;
)


public int GetRowCount () (
data.size return ();
)


public String getColumnName (int pCol) (
return headers [pCol];
)


public Object getValueAt (int prow, int pCol) (
return data.get (pRow) [pCol];
)


public class getColumnClass (int pCol) (
return columnClasses [pCol];
)

public boolean isCellEditable (int row, int col) (
return false;
)


public void setValueAt (Object value, int row, int col) (

)

) 