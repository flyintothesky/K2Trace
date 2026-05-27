package unisa.gps.etour.gui.operatoreagenzia;

import java.awt .*;
import java.awt.event .*;
import javax.swing .*;
import java.util .*;
import javax.swing.border .*;
import unisa.gps.etour.bean.BeanBeneCulturale;
import unisa.gps.etour.bean.BeanTag;
import unisa.gps.etour.control.GestioneBeniCulturali.IGestioneBeniCulturaliAgenzia;
import unisa.gps.etour.control.GestioneBeniCulturali.IGestioneBeniCulturaliComune;
import unisa.gps.etour.control.GestioneTag.IGestioneTagComune;
import unisa.gps.etour.gui.DeskManager;
import unisa.gps.etour.gui.HelpManager;
import unisa.gps.etour.gui.operatoreagenzia.tables.MediaVotiRenderer;
import unisa.gps.etour.gui.operatoreagenzia.tables.Punto3DRenderer;
import unisa.gps.etour.gui.operatoreagenzia.tables.ScrollableTable;
import unisa.gps.etour.gui.operatoreagenzia.tables.SitoTableModel;
import unisa.gps.etour.util.Punto3D;
import java.io.FileNotFoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;



public class JInternalFrame extends Beniculturali
(
Private JDesktopPane JDesktopPane;
private JPanel jContentPane = null;
Private JToolBar BCToolbar = null;
private JButton btnNuovoBC = null;
private JButton btnSchedaBC = null;
private JButton btnEliminaBC = null;
private JButton btnModificaBC = null;
private JPanel rightPanel = null;
private JPanel searchPanel = null;
private JPanel helpPanel = null;
private JScrollPane JScrollPane = null;
private JTable tableBC = null;
Private TagPanel pannelloTag = null;
private JTextPane textGuida = null;
private JTextField nomeBC = null;
private JButton btnRicerca = null;
private JButton btnAzzera = null;
private DeskManager desktopManager;
<SchedaBC> private ArrayList children;
private SitoTableModel TableModel;
private HelpManager bcHelp;
private IGestioneBeniCulturaliAgenzia gestioneBC;
private IGestioneTagComune tags;
protected IGestioneBeniCulturaliComune ricercaBC;


public Beniculturali ()
(
super ( "Cultural Heritage");
setPreferredSize (Home.CHILD_SIZE);
frameIcon = new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "BC.png"));
setDefaultCloseOperation (JInternalFrame.DO_NOTHING_ON_CLOSE);
closable = true;
resizable = true;
iconable = true;
maximizable = true;


textGuida = new JTextPane ();
TRY
(
bcHelp = new HelpManager (Home.URL_HELP + "BeniCulturali.txt"
textGuida);
)
catch (FileNotFoundException e)
(
textGuida
. setText ( "<html> <b> Help not available </ b> </ html>");
)
setContentPane (getJContentPane ());
<SchedaBC> children = new ArrayList ();
addInternalFrameListener (new InternalFrameAdapter ()
(


public void internalFrameOpened (InternalFrameEvent pEvent)
(
PEvent.getInternalFrame JInternalFrame frame = ();
JDesktopPane frame.getDesktopPane = ();
desktopManager = (DeskManager) jDesktopPane.getDesktopManager ();


TRY
(
Registry reg = LocateRegistry.getRegistry (Home.HOST);
gestioneBC = (IGestioneBeniCulturaliAgenzia) reg
. lookup ( "GestioneBeniCulturaliAgenzia");
tag = (IGestioneTagComune) reg.lookup (GestioneTagComune ");
ricercaBC = (IGestioneBeniCulturaliComune) reg
. lookup ( "GestioneBeniCulturaliComune");

caricaTabella (false);
caricaTags ();
)


catch (Exception ex)
(
JLabel error = new JLabel (
"<html> <h2> Unable to communicate with the server eTour. </ h2>"
+ "<h3> <u> The dialog management request is closed. </ U> </ h3>"
+ "<p> <b> Possible Causes: </ b>"
+ "<ul> <li> No connection to the network. </ Li>"
+ "Server <li> inactive. </ Li>"
+ "Server <li> clogged. </ Li> </ ul>"
+ "<p> Please try again later. </ P>"
+ "<p> If the error persists, please contact technical support. </ P>"
+ "<p> We apologize for the inconvenience. </ Html>");
Err = new ImageIcon ImageIcon (getClass (). GetResource (
Home.URL_IMAGES + "error48.png"));
JOptionPane.showMessageDialog (JDesktopPane, error,
"Error!" JOptionPane.ERROR_MESSAGE, err);
frame.dispose ();
)
)


public void internalFrameClosing (InternalFrameEvent pEvent)
(

Root = new JPanel JPanel (new BorderLayout ());
JLabel message = new JLabel (
"Are you sure you want to close the management of cultural heritage?");
message.setFont (new Font ( "Dialog", Font.BOLD, 14));
JLabel alert = new JLabel (
"NB will be closed all the windows opened by this administration."
SwingConstants.CENTER);
avviso.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "warning16.png ")));
root.add (message, BorderLayout.NORTH);
root.add (notice, BorderLayout.CENTER);
String [] options = ( "Close", "Cancel");
int choice = JOptionPane.showInternalOptionDialog (jContentPane,
root, "Confirm closing of Cultural Heritage",
JOptionPane.OK_CANCEL_OPTION,
JOptionPane.QUESTION_MESSAGE, frameIcon, options,
options [1]);

if (choice == JOptionPane.OK_OPTION)
(
for (int i = 0; i <figli.size (); i + +)
(
figli.get (i). dispose ();
)
pEvent.getInternalFrame (). dispose ();
)
)

));
)


protected void updateTableModel (BeanBeneCulturale PBC)
(
tableModel.updateBC (PBC);
)


protected void closeScheda (SchedaBC pScheda)
(
figli.remove (pScheda);
pScheda.dispose ();
)


private JPanel getJContentPane ()
(
if (null == jContentPane)
(
jContentPane = new JPanel ();
jContentPane.setLayout (new BorderLayout ());
jContentPane.add (getBCToolbar (), BorderLayout.NORTH);
jContentPane.add (getPannelloDestro (), BorderLayout.EAST);
jContentPane.add (getJScrollPane (), BorderLayout.CENTER);
)
jContentPane return;
)


Private JToolBar getBCToolbar ()
(
if (null == BCToolbar)
(
BCToolbar JToolBar = new ();
BCToolbar.setPreferredSize (new Dimension (1, 50));
BCToolbar.setFloatable (false);
BCToolbar.setOrientation (JToolBar.HORIZONTAL);
BCToolbar.setLayout (null);
BCToolbar.add (getBtnNuovoBC ());
BCToolbar.addSeparator ();
BCToolbar.add (getBtnModificaBC ());
BCToolbar.addSeparator ();
BCToolbar.add (getBtnSchedaBC ());
BCToolbar.addSeparator ();
BCToolbar.add (getBtnEliminaBC ());
)
BCToolbar return;
)


private JButton getBtnNuovoBC ()
(
if (null == btnNuovoBC)
(
btnNuovoBC = new JButton ();
btnNuovoBC.setText ( "<html> New <br> Cultural Heritage </ html>");
btnNuovoBC.setBounds (5, 5, 140, 40);
btnNuovoBC.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "nuovoBC.png ")));
btnNuovoBC.setName (btnNuovoBC ");
btnNuovoBC.addMouseListener (bcHelp);
btnNuovoBC
. setCursor (Cursor.getPredefinedCursor (Cursor.HAND_CURSOR));
btnNuovoBC.addActionListener (new ActionListener ()
(
public void actionPerformed (ActionEvent pEvent)
(

OpenOffice.org Messenger MSN Gaim (null, false);
)
));
)
btnNuovoBC return;
)


private JButton getBtnSchedaBC ()
(
if (null == btnSchedaBC)
(
btnSchedaBC = new JButton ();
btnSchedaBC.setBounds (305, 5, 140, 40);
btnSchedaBC.setText ( "<html> Card <br> Cultural Heritage </ html>");
btnSchedaBC.setVerticalTextPosition (SwingConstants.TOP);
btnSchedaBC.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "scheda.png ")));
btnSchedaBC.setEnabled (false);
btnSchedaBC.setCursor (Cursor
. getPredefinedCursor (Cursor.HAND_CURSOR));
btnSchedaBC.setName (btnSchedaBC ");
btnSchedaBC.addMouseListener (bcHelp);
btnSchedaBC.addActionListener (new ActionListener ()
(
public void actionPerformed (ActionEvent pEvent)
(
int selectedRow = tableBC.getSelectedRow ();
BeanBeneCulturale todo = null;
TRY
(
todo = gestioneBC.ottieniBeneCulturale (TableModel
. getID (selectedRow));
/ / Open the card with the change of the cultural
/ / Disabled.
OpenOffice.org Messenger MSN Gaim (todo, false);
)
catch (Exception ex)
(
JLabel error = new JLabel (
"<html> <h2> Unable to communicate with the server eTour. </ h2>"
+ "The card <h3> <u> request can not be loaded. </ U> </ h3>"
+ "<p> Please try again later. </ P>"
+ "<p> If the error persists, please contact technical support. </ P>"
+ "<p> We apologize for the inconvenience. </ Html>");
Err = new ImageIcon ImageIcon (getClass (). GetResource (
Home.URL_IMAGES + "error48.png"));
JOptionPane.showMessageDialog (JDesktopPane, error,
"Error!" JOptionPane.ERROR_MESSAGE, err);
)
)
));
)
btnSchedaBC return;
)


private JButton getBtnModificaBC ()
(
if (null == btnModificaBC)
(
btnModificaBC = new JButton ();
btnModificaBC.setBounds (155, 5, 140, 40);
btnModificaBC
. setText ( "Edit Data <html> <br> Cultural Heritage </ html>");
btnModificaBC.setEnabled (false);
btnModificaBC.setCursor (Cursor
. getPredefinedCursor (Cursor.HAND_CURSOR));
btnModificaBC.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "ModificaBC32.png ")));
btnModificaBC.setName (btnModificaBC ");
btnModificaBC.addMouseListener (bcHelp);
btnModificaBC.addActionListener (new ActionListener ()
(
public void actionPerformed (ActionEvent pEvent)
(
int selectedRow = tableBC.getSelectedRow ();
BeanBeneCulturale todo = null;
TRY
(
todo = gestioneBC.ottieniBeneCulturale (TableModel
. getID (selectedRow));

OpenOffice.org Messenger MSN Gaim (todo, true);
)
catch (Exception ex)
(
JLabel error = new JLabel (
"<html> <h2> Unable to communicate with the server eTour. </ h2>"
+ "The card <h3> <u> request can not be loaded. </ U> </ h3>"
+ "<p> Please try again later. </ P>"
+ "<p> If the error persists, please contact technical support. </ P>"
+ "<p> We apologize for the inconvenience. </ Html>");
Err = new ImageIcon ImageIcon (getClass (). GetResource (
Home.URL_IMAGES + "error48.png"));
JOptionPane.showMessageDialog (JDesktopPane, error,
"Error!" JOptionPane.ERROR_MESSAGE, err);
)

)
));
)
btnModificaBC return;
)


private JButton getBtnEliminaBC ()
(
if (null == btnEliminaBC)
(
btnEliminaBC = new JButton ();
btnEliminaBC.setBounds (455, 5, 140, 40);
btnEliminaBC.setText ( "Delete <html> <br> Cultural Heritage </ html>");
btnEliminaBC.setVerticalTextPosition (SwingConstants.TOP);
btnEliminaBC.setCursor (Cursor
. getPredefinedCursor (Cursor.HAND_CURSOR));
btnEliminaBC.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "EliminaBC32.png ")));
btnEliminaBC.setCursor (Cursor
. getPredefinedCursor (Cursor.HAND_CURSOR));
btnEliminaBC.setEnabled (false);
btnEliminaBC.addActionListener (new ActionListener ()
(
public void actionPerformed (ActionEvent pEvent)
(
int selectedRow = tableBC.getSelectedRow ();
String name = (String) TableModel
. getValueAt (selectedRow, 0);


Root = new JPanel JPanel (new BorderLayout ());
JLabel message = new JLabel (
"Are you sure you want to delete the cultural heritage"
+ Name + "?");
message.setFont (new Font ( "Dialog", Font.BOLD, 14));
JLabel alert = new JLabel (
"The deleted data can not be filled again."
SwingConstants.CENTER);
avviso.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "warning16.png ")));
root.add (message, BorderLayout.NORTH);
root.add (notice, BorderLayout.CENTER);
String [] options = ( "Delete", "Cancel");
int choice = JOptionPane.showInternalOptionDialog (
jContentPane, root, "Confirm Delete",
JOptionPane.YES_NO_OPTION,
JOptionPane.QUESTION_MESSAGE,
new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "EliminaBC48.png")),
options, options [1]);

if (choice == JOptionPane.YES_OPTION)
(
TRY
(
gestioneBC.cancellaBeneCulturale (TableModel
. getID (selectedRow));
tableModel.removeSito (selectedRow);
JLabel confirm = new JLabel ( "The cultural heritage"
+ Name + "was deleted.");
confirm.setFont (new Font ( "Dialog", Font.BOLD, 14));
JOptionPane.showInternalMessageDialog (jContentPane,
confirm, "Cultural Heritage"
JOptionPane.OK_OPTION, new ImageIcon (
getClass (). getResource (
Home.URL_IMAGES
+ "Ok32.png ")));
)
catch (Exception ex)
(
JLabel error = new JLabel (
"<html> <h2> Unable to communicate with the server eTour. </ h2>"
+ "<h3> <u> Delete operation request can not be completed. </ U> </ h3>"
+ "<p> Please try again later. </ P>"
+ "<p> If the error persists, please contact technical support. </ P>"
+ "<p> We apologize for the inconvenience. </ Html>");
Err = new ImageIcon ImageIcon (getClass ()
. getResource (
Home.URL_IMAGES + "error48.png"));
JOptionPane.showMessageDialog (JDesktopPane, error,
"Error!" JOptionPane.ERROR_MESSAGE, err);
)
)
)
));
btnEliminaBC.setName (btnEliminaBC ");
btnEliminaBC.addMouseListener (bcHelp);

)
btnEliminaBC return;

)


private JPanel getPannelloDestro ()
(
if (null == rightPanel)
(
rightPanel = new JPanel ();
rightPanel.setLayout (new BorderLayout ());
rightPanel.add (getHelpPanel (), BorderLayout.CENTER);
rightPanel.add (getSearchPanel (), BorderLayout.CENTER);
)
rightPanel return;
)


private JPanel getSearchPanel ()
(
if (null == searchPanel)
(
GridBagConstraints g = new GridBagConstraints ();
searchPanel = new JPanel (new GridBagLayout ());
searchPanel.setBorder (BorderFactory.createTitledBorder (
BorderFactory.createLineBorder (new Color (51, 102, 255), 3),
"Search for Cultural Heritage"
TitledBorder.DEFAULT_JUSTIFICATION,
TitledBorder.DEFAULT_POSITION, new Font ( "Dialog",
Font.BOLD, 12), new Color (0, 102, 204)));
g.anchor = GridBagConstraints.CENTER;

g.insets = new Insets (5, 5, 5, 5);
g.gridwidth = 2;
g.gridx = 0;
g.gridy = 0;
searchPanel.add (new JLabel ( "Name of Cultural Heritage"), g);
g.gridy = 1;
nomeBC = new JTextField ();
nomeBC.setColumns (12);
nomeBC.setName (nomeBC ");
nomeBC.addMouseListener (bcHelp);
searchPanel.add (nomeBC, g);
g.gridy = 2;
searchPanel.add (new JLabel ( "Select search tags:"), g);
g.fill = GridBagConstraints.VERTICAL;
g.gridy = 3;
g.weightx = 1.0;
g.weighty = 1.0;
g.insets = new Insets (5, 5, 10, 5);
pannelloTag = new TagPanel ();
pannelloTag.setPreferredSize (new Dimension (180, 40));
pannelloTag.setName (pannelloTag ");
pannelloTag.addMouseListener (bcHelp);
searchPanel.add (pannelloTag, g);
g.insets = new Insets (5, 5, 5, 5);
g.weightx = 0;
g.weighty = 0;
g.gridwidth = 1;
g.gridy = 4;
g.fill = GridBagConstraints.NONE;
searchPanel.add (getBtnRicerca (), g);
g.gridx = 1;
searchPanel.add (getBtnAzzera (), g);

)
searchPanel return;
)

private JPanel getHelpPanel ()
(
if (null == helpPanel)
(
helpPanel = new JPanel ();
helpPanel.setLayout (new BorderLayout ());
helpPanel.setBorder (BorderFactory.createTitledBorder (BorderFactory
. createLineBorder (new Color (51, 102, 255), 3),
"Help", TitledBorder.DEFAULT_JUSTIFICATION,
TitledBorder.DEFAULT_POSITION, new Font ( "Dialog",
Font.BOLD, 12), new Color (0, 102, 204)));
textGuida.setPreferredSize (new Dimension (100, 80));
textGuida.setContentType ( "text / html");
textGuida
. setText ( "<html> Move your mouse pointer over a control"
+ "Of interest to display the context-sensitive help. </ Html>");
textGuida.setEditable (false);
textGuida.setOpaque (false);
helpPanel.add (textGuida, BorderLayout.CENTER);
)
helpPanel return;
)


private JScrollPane getJScrollPane ()
(
if (JScrollPane == null)
(
if (null == tableBC)
(
SitoTableModel = new TableModel ();
tableBC = new ScrollableTable (TableModel);
tableBC.setRowHeight (32);
tableBC.setDefaultRenderer (Double.class,
New MediaVotiRenderer ());
tableBC
. setDefaultRenderer (Punto3D.class,
New Punto3DRenderer ());
tableBC.setSelectionMode (ListSelectionModel.SINGLE_SELECTION);
tableBC.setSelectionForeground (Color.RED);
tableBC.setSelectionBackground (Color.white);
tableBC.setShowVerticalLines (false);
tableBC.setColumnSelectionAllowed (false);
tableBC.addMouseListener (bcHelp);
tableBC.setName (tableBC ");


ListSelectionModel selectionModel = tableBC.getSelectionModel ();
selectionModel
. addListSelectionListener (new ListSelectionListener ()
(
public void ValueChanged (ListSelectionEvent pEvent)
(
if (tableBC.getSelectedRow ()! = -1)
(
btnEliminaBC.setEnabled (true);
btnSchedaBC.setEnabled (true);
btnModificaBC.setEnabled (true);
)
else
(
btnEliminaBC.setEnabled (false);
btnSchedaBC.setEnabled (false);
btnModificaBC.setEnabled (false);
)
)
));


tableBC.addKeyListener (new KeyAdapter ()
(
public void keyPressed (KeyEvent pEvent)
(
int keyCode = pEvent.getKeyCode ();
if (keyCode == KeyEvent.VK_ENTER)
(
btnSchedaBC.doClick ();
)
else if (keyCode == KeyEvent.VK_BACK_SPACE)
(
btnEliminaBC.doClick ();
)
else if (keyCode == KeyEvent.VK_SPACE)
(
btnModificaBC.doClick ();
)
)
));
)

JScrollPane = new JScrollPane (tableBC);
JScrollPane
. setHorizontalScrollBarPolicy (JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
JScrollPane
. setVerticalScrollBarPolicy (JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
)
JScrollPane return;
)



private JButton getBtnRicerca ()
(
if (null == btnRicerca)
(
btnRicerca = new JButton ();
btnRicerca.setText ( "Search");
btnRicerca.setPreferredSize (new Dimension (98, 26));
btnRicerca.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "Ricerca16.png ")));
btnRicerca
. setCursor (Cursor.getPredefinedCursor (Cursor.HAND_CURSOR));
btnRicerca.setName (btnRicerca ");
btnRicerca.addMouseListener (bcHelp);
)
btnRicerca return;
)


private JButton getBtnAzzera ()
(
if (null == btnAzzera)
(
btnAzzera = new JButton ();
btnAzzera.setText ( "Clear");
btnAzzera.setHorizontalTextPosition (SwingConstants.LEADING);
btnAzzera.setPreferredSize (new Dimension (98, 26));
btnAzzera.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "Azzera16.png ")));
btnAzzera.setName (btnAzzera ");
btnAzzera.setCursor (Cursor.getPredefinedCursor (Cursor.HAND_CURSOR));
btnAzzera.addMouseListener (bcHelp);
btnAzzera.addActionListener (new ActionListener ()
(
public void actionPerformed (ActionEvent arg0)
(
nomeBC.setText ("");
pannelloTag.azzera ();
)

));
)
btnAzzera return;
)



private void OpenOffice.org Messenger MSN Gaim (BeanBeneCulturale PBC, boolean pModifica)
(
SchedaBC new;
if (pbc == null)
(
new = new SchedaBC (this);

)
else
(
for (int i = 0; i <figli.size (); i + +)
(
SchedaBC current = figli.get (i);
if (pBc.getId () == corrente.getId ())
(
desktopManager.activateFrame (current);
return;
)
)
new = new SchedaBC (this, PBC, pModifica);
)
jDesktopPane.add (new, Integer.MAX_VALUE);
desktopManager.centerFrame (new);
nuova.setVisible (true);
figli.add (new);
)


private void caricaTabella (boolean pRicerca)
(
ArrayList <BeanBeneCulturale> Beniculturali = null;
TRY
(
if (pRicerca)
(

)
else
(
Beniculturali gestioneBC.ottieniBeniCulturali = ();
)
)

catch (RemoteException e)
(
JLabel error = new JLabel (
"<html> <h2> Unable to communicate with the server eTour. </ h2>"
+ "<h3> <u> The list of cultural goods has been loaded. </ U> </ h3>"
+ "<p> Please try again later. </ P>"
+ "<p> If the error persists, please contact technical support. </ P>"
+ "<p> We apologize for the inconvenience. </ Html>");
Err = new ImageIcon ImageIcon (getClass (). GetResource (
Home.URL_IMAGES + "error48.png"));
JOptionPane.showInternalMessageDialog (this, error, "Error!"
JOptionPane.ERROR_MESSAGE, err);
)
finally
(
SitoTableModel = new TableModel (Beniculturali);
tableBC.setModel (TableModel);
organizzaRiga ();
)
)


private void caricaTags ()
(
ArrayList <BeanTag> beanTags = null;
TRY
(
beanTags = tag.ottieniTags ();
for (BeanTag b: beanTags)
(
pannelloTag.insertTag (b);
)
pannelloTag.repaint ();
)

catch (RemoteException e)
(
)
)


private void organizzaRiga ()
(

tableBC.getColumnModel (). GetColumn (0). setPreferredWidth (120);

tableBC.getColumnModel (). GetColumn (1). setPreferredWidth (120);

tableBC.getColumnModel (). GetColumn (2). setPreferredWidth (80);

tableBC.getColumnModel (). GetColumn (3). setPreferredWidth (80);

tableBC.getColumnModel (). GetColumn (4). setPreferredWidth (80);

tableBC.getColumnModel (). GetColumn (5). setPreferredWidth (50);

tableBC.getColumnModel (). GetColumn (6). setPreferredWidth (30);

tableBC.getColumnModel (). GetColumn (7). setPreferredWidth (80);

tableBC.getColumnModel (). GetColumn (8). setPreferredWidth (120);
)
)