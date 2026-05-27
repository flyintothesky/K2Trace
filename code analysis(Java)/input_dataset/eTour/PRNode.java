package unisa.gps.etour.gui.operatoreagenzia.tables;

import javax.swing.tree.DefaultMutableTreeNode;


public class PRNode extends DefaultMutableTreeNode
(
private int id;

public PRNode ()
(
super ();
)

public PRNode (String Phnom , int pid) throws IllegalArgumentException
(
super ();
if (Phnom == null | | pNome.equals (""))
(
throw new IllegalArgumentException (
"Name of refreshment supplied invalid input.");
)
setUserObject (Phnom);
id = pid;
)


public int getID ()
(
return id;
)


public void setID (int pid)
(
id = pid;
)


public String getName ()
(
return (String) super.getUserObject ();
)


public void setNome (String Pnom) throws IllegalArgumentException
(
if (Phnom == null | | pNome.equals (""))
(
throw new IllegalArgumentException (
"Name of refreshment supplied invalid input.");
)
setUserObject (Phnom);
)
) 