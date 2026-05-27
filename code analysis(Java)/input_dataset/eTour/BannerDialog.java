package unisa.gps.etour.gui.operatoreagenzia;

import java.awt .*;
import java.awt.event .*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing .*;
import javax.swing.filechooser.FileFilter;
import javax.swing.border .*;

import unisa.gps.etour.gui.operatoreagenzia.Home;


public class JPanel extends BannerDialog
(
private final static Dimension bannerSize = new Dimension (140, 40);
private JLabel preview = null;
private JButton btnCarica = null;
private JPanel that;


public BannerDialog ()
(
super (null);
this = this;
setPreferredSize (new Dimension (420, 160));
preview = new JLabel ();
anteprima.setBounds (new Rectangle (40, 20, 250, 60));
anteprima.setBorder (BorderFactory.createTitledBorder (BorderFactory
. createLineBorder (new Color (51, 102, 255), 3),
Preview Banner ", TitledBorder.DEFAULT_JUSTIFICATION,
TitledBorder.DEFAULT_POSITION,
new Font ( "Dialog", Font.BOLD, 12), new Color (0, 102, 204)));
btnCarica = new JButton ();
btnCarica.setBounds (new Rectangle (320, 30, 50, 40));
btnCarica.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "ApriFile.png ")));
btnCarica.addActionListener (new ActionListener ()
(

public void actionPerformed (ActionEvent arg0)
(
File f = apriFileDialog ();

if (f == null)
(
return;
)

BufferedImage img = null;
TRY
(
img = ImageIO.read (f);
if (img.getWidth ()> bannerSize.width
| | Img.getHeight ()> bannerSize.height)
(
img.getSubimage img = (0, 0, bannerSize.width,
bannerSize.height);
)
)
catch (Exception e)
(
e.printStackTrace ();
)
N = new ImageIcon ImageIcon (img);
anteprima.setIcon (n);
anteprima.repaint ();
)
));

JLabel txtAttenzione = new JLabel ( "Warning!");
txtAttenzione.setIcon (new ImageIcon (getClass (). getResource (
Home.URL_IMAGES + "warning16.png ")));
txtAttenzione.setBounds (10, 85, 100, 30);
JLabel txtTest = new JLabel (
"<html> <ul> <li> image for the banner can not exceed <b> <font color=\"red\">"
+ BannerSize.width
+ "X"
+ BannerSize.height
+ "</ Font> </ b> pixels."
+ "<li> Images of magnitude larger will be resized. </ Ul> </ html>");
txtTesto.setBounds (0, 90, 420, 80);
add (txtTest, null);
add (txtAttenzione, null);
add (prev, null);
add (btnCarica, null);

)


public void setSelectedBanner (ImageIcon pBanner)
(
anteprima.setIcon (pBanner);
)


public ImageIcon getSelectedBanner ()
(
return (ImageIcon) anteprima.getIcon ();
)


private File apriFileDialog ()
(
JFileChooser apriFile = new JFileChooser ();
apriFile.setDialogTitle ( "Select a new image");
apriFile.setAcceptAllFileFilterUsed (false);
apriFile.setMultiSelectionEnabled (false);


apriFile.setFileFilter (new FileFilter ()
(
public boolean accept (File arg0)
(
if (arg0.isDirectory ())
return true;
String name = arg0.getName (). ToLowerCase ();
if (nome.endsWith ( "jpg") | | nome.endsWith ( "gif")
| | Nome.endsWith ( "png"))
return true;
else
return false;
)

public String getDescription ()
(
return "Images (*. PNG, *. GIF, *. JPG)";
)

));
int returnVal = apriFile.showOpenDialog (this);
if (returnVal == JFileChooser.APPROVE_OPTION)
(
apriFile.getSelectedFile return ();
)
else
return null;

)

) 