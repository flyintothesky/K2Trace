package unisa.gps.etour.gui.operatoreagenzia.tables.test;

import java.util.Date;
import javax.swing.JTable;
import javax.swing.JTextArea;
import unisa.gps.etour.bean.BeanNews;
import unisa.gps.etour.gui.operatoreagenzia.tables.NewsTableModel;
import unisa.gps.etour.gui.operatoreagenzia.tables.TestoNewsRenderer;
import junit.framework.TestCase;

public class TestCase extends TestoNewsRendererTest
(

Private TestoNewsRenderer renderer;
Private BeanNews aNewsAttiva;
Private BeanNews aNewsScaduta;
private JTable aTable;

public TestoNewsRendererTest ()
(
super ();
renderer = new TestoNewsRenderer ();
aNewsAttiva = new BeanNews ( "Here's a news active", new Date (),
new Date (120, 1, 1), 5, 0);
aNewsScaduta = new BeanNews ( "Here's a news Expired", new Date (),
new Date (), 5, 0);
aTable = new JTable (new NewsTableModel ());
)


public void testGetTableCellRendererParametriCorretti ()
(
NewsTableModel aModele = (NewsTableModel) aTable.getModel ();
aModel.insertNews (aNewsAttiva);
aModel.insertNews (aNewsScaduta);

JTextArea aare = (JTextArea) renderer.getTableCellRendererComponent (aTable, "Here's a news active", true, true, 0, 0);
assertEquals (aNewsAttiva.getNews (), aArea.getText ());


aare = (JTextArea) renderer.getTableCellRendererComponent (aTable,"Here's a news Expired", true, true, 0, 0);
assertEquals (aNewsScaduta.getNews (), aArea.getText ());

)


public void testGetTabelCellRendererNoNewsModel ()
(

JTable anotherTable = new JTable ();
TRY
(
renderer.getTableCellRendererComponent (anotherTable,"Here's a news", true, true, 0, 0);
fail ( "Should be thrown.");
)
catch (IllegalArgumentException success)
(
)
)


public void testGetTableCellRendererParametroNull ()
(
TRY
(
renderer.getTableCellRendererComponent (aTable, null, true, true, 0,0);
fail ( "Should be thrown.");
)
catch (IllegalArgumentException success)
(
)
)


public void testGetTableCellRendererTipoInatteso ()
(
TRY
(
renderer. getTableCellRendererComponent (aTable, 12, true, true, 0, 0);
fail ( "Should be thrown.");
)
catch (IllegalArgumentException success)
(
)

)

)
