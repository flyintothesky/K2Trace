package unisa.gps.etour.control.fuzzy;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

public class ElencoCategorie implements Serializable
(


private static final long serialVersionUID = 1L;
private Hashtable <string, Categoria> categories, / / hash table that keeps

private Hashtable <string, float[]> totTermini / / hash table that keeps

maxDist float, / / contains the maximum distances


public ElencoCategorie ()
(
categories <string, Categoria> = new Hashtable ();
totTermini <string, float[]> = new Hashtable ();
)


public float getMaxDist ()
(
maxDist return;
)


<string, Categoria> getAllCategorie public Hashtable ()
(
return categories;
)


<string, float[]> getTotTermini public Hashtable ()
(
totTermini return;
)


getCategoria public Category (String pNomeCategoria)
(

if (esisteCategoria (pNomeCategoria)) 
return categorie.get (pNomeCategoria) 

return null, 
)


public float [] getTermine (String pTermine)
(
if (esisteTermine (pTermine)) 
return (float []) totTermini.get (pTermine) 
/ / Associate

return null, 
)


public boolean addCategoria (String pNomeCategoria, star pCategoria)
(
if (! esisteCategoria (pNomeCategoria)) 
return false; 

categorie.put (pNomeCategoria, pCategoria), / / otherwise load the
/ / Category in the table

return true; 
)


public boolean setCategoria (String pNomeCategoria, star pCategoria)
(
if (esisteCategoria (pNomeCategoria)) 
return false; 

categorie.put (pNomeCategoria, pCategoria) / / update the table of
/ / Catogorie

return true; 
)


public void setTermine (String pTermine, float [] pVal)
(

totTermini.put (pTermine, pVal);
)


public void setMaxDist (float pMaxDist)
(
maxDist = pMaxDist;
)


public Iterable <String> Categories ()
(
List <String> toReturn <String> = new ArrayList ();// create a new list
for (Enumeration <String> categorie.keys val = (); val.hasMoreElements ();)// iterates

/ / Table
(
toReturn.add (val.nextElement ());// adds to the list the name of
/ / A category
)

toReturn return;
)


public boolean esisteCategoria (String PKEY)
(
TRY
(
categorie.get (PKEY), 
return true;
)
catch (NullPointerException e)
(
return false; 
)
)


public boolean esisteTermine (String PKEY)
(
/ / see esisteCategoria
TRY
(
if (totTermini.get (PKEY)! = null)
return true;
)
catch (NullPointerException e)
(
return false;
)

return false;
)

) 