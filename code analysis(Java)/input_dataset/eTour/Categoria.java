package unisa.gps.etour.control.fuzzy;

import java.io.Serializable;
import java.util.Hashtable;

public class Category implements Serializable
(


private static final long serialVersionUID =-8652232946927756089L;
private String name; 
private Hashtable <string, float[]> terms, 


public Category (String Pnom)
(
name = Pnom;
terms <String,float[]> = new Hashtable ();
)


<string, float[]> getTermini public Hashtable ()
(
return terms;
)


public String getName ()
(
return name;
)


public float [] getval (pTermine String) throws NullPointerException
(
if (esisteTermine (pTermine))
return termini.get (pTermine);

return null;
)


public void addTermine (String pTermine)
(
termini.put (pTermine, new float [3]);
)


public boolean addTermine (String pTermine, float [] pVal)
(
if ((pVal == null) | | (pTermine.equals ("")))
return false;
termini.put (pTermine, pVal);

return true;
)


public boolean setValTermine (String pTermine, float [] pVal)
throws NullPointerException
(
if (esisteTermine (pTermine))
(
termini.put (pTermine, pVal);
return true;
)

return false;
)


public void setTermini (Hashtable <String,float[]> pTermini)
(
Term = pTermini;
)


public boolean esisteTermine (String pTermine)
(
TRY
(
float [] ret = termini.get (pTermine);
if (ret! = null)
return true;
)
catch (NullPointerException e)
(
return false;
)

return false;
)

) 