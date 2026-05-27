package unisa.gps.etour.gui.operatoreagenzia.tables;

import java.awt.Component;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import unisa.gps.etour.gui.operatoreagenzia.Home;


public class MediaVotiRenderer extends DefaultTableCellRenderer
(


public Component getTableCellRendererComponent (JTable pTable,
Object pValue, boolean pSelected, boolean pFocus, int prow,
pColumn int) throws IllegalArgumentException
(
if ((pValue instanceof Double | | pValue instanceof Integer))
(
throw new IllegalArgumentException ( "Value cell unexpected.");
)
double rating = 0;
if (pValue instanceof Double)
(
Rate = (Double) pValue;
)
else
(
Rating + = (Integer) pValue;
)

JLabel aLabel = new JLabel ("");
aLabel.setHorizontalAlignment (JLabel.CENTER);

if (rating> 4)
(
aLabel.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "stella5.gif ")));
)
else if (rating <= 4 & & rating> 3)
(
aLabel.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "stella4.gif ")));
)
else if (rating <= 3 & & rating> 2)
(
aLabel.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "stella3.gif ")));
)
else if (grade <= 2 & & rating> 1)
(
aLabel.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "stella2.gif ")));
)
else
(
aLabel.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "stella1.gif ")));
)
aLabel return;

)

) 