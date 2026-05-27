package unisa.gps.etour.gui.operatoreagenzia.tables;

import javax.swing.ImageIcon;
import javax.swing.tree.DefaultMutableTreeNode;


public class  BannerNode extends DefaultMutableTreeNode
(
private int id;

public BannerNode ()
(
super ();
)


public BannerNode (ImageIcon pBanner, int pid) throws IllegalArgumentException
(
super ();
if (null == pBanner)
(
throw new IllegalArgumentException ( "Image is invalid.");
)
setUserObject (pBanner);
id = pid;
)


public PRNode getParent ()
(
return (PRNode) super.getParent ();
)


public int getID ()
(
return id;
)


public void setID (int pid)
(
id = pid;
)


public ImageIcon getBanner ()
(
return (ImageIcon) getUserObject ();
)


public void setBanner (ImageIcon pImmagine) throws IllegalArgumentException
(
if (null == pImmagine)
(
throw new IllegalArgumentException ( "Image is invalid.");
)
setUserObject (pImmagine);
)
) 