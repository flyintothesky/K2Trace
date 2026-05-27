
package unisa.gps.etour.gui.operatoreagenzia.tables;

import java.awt.Component;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;


public class extends PrioritaRenderer JSlider implements TableCellRenderer
(

public PrioritaRenderer ()
(
setOpaque (true);
setOrientation (Horizontal);
setMinimum (1);
setMaximum (5);
setLabelTable (createStandardLabels (1));
setMajorTickSpacing (1);
setPaintTicks (true);
)


public Component getTableCellRendererComponent (pTable JTable, Object pValue,
pIsSelected boolean, boolean pHasFocus, pRow int, int pColumn) throws IllegalArgumentException
(
if ((pValue instanceof Integer))
(
throw new IllegalArgumentException ( "unexpected value cell");
)
int value = (Integer) pValue;
if (value <1 | | value> 5)
(
throw new IllegalArgumentException ( "Illegal value cell.");
)
if (pIsSelected)
(
setBackground (pTable.getSelectionBackground ());
)
else
(
setBackground (pTable.getBackground ());
)
setValue (value);
return this;
)
) 