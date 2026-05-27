package unisa.gps.etour.gui.operatoreagenzia.tables;

import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;
import unisa.gps.etour.util.Punto3D;


public class Punto3DRenderer implements TableCellRenderer
(

public Component getTableCellRendererComponent (JTable pTable,
Object pValue, boolean pSelected, boolean pHasFocus, int prow,
int pColumn)
(
if ((pValue instanceof Punto3D))
(
throw new IllegalArgumentException ( "Value Cella unexpected.");
)
Pointe Punto3D = (Punto3D) pValue;
APoint.getLatitudine String point = () + ";"
APoint.getLongitudine + () + "" + aPoint.getAltitudine ();
JLabel aLabel = new JLabel (point, SwingConstants.CENTER);
if (pSelected)
(
aLabel.setForeground (pTable.getSelectionForeground ());
aLabel.setBackground (pTable.getSelectionBackground ());
)
aLabel return;

)

)
