import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;

/**
 * Classe Room - un lieu du jeu d'aventure Zuul.
 *
 * @author Fehmoun Adam
 */
public class Room
{
    private String aDescription;
    private HashMap<String, Room> aExits;
    public static final Room UNKNOWN_DIRECTION = new Room( "Unknown direction !" );
    
    /**
     * Construction Naturel.
     */
    public Room(final String pDescription)
    {
        this.aDescription = pDescription;
        this.aExits = new HashMap<String, Room>();
    }//Room(.)
    
    /**
     * Permet d'acceder à la description de la salle .
     */
    public String getDescription()
    {
        return this.aDescription;
    }//getDescription()
    
    /**
     * Procédure qui permet d'initialiser une des sorties d'une salle.
     * 
     * @param pDirection La direction qu'on veut rajouter.
     * 
     * @param pVoisin La salle disponible dans la direction choisie.
     */
    public void setExit(final String pDirection, final Room pVoisin)
    {
        this.aExits.put(pDirection, pVoisin);
    }//setExits(..)
    
    /**
     * Connaitre la sortie dans la direction souhaiter.
     * 
     * @param pDirection La direction dont on souhaite connaitre la sortie.
     */
    public Room getExit(final String pDirection)
    {
        return this.aExits.get(pDirection);
    }//getExit(.)
    
    /**
     * Fonction qui renvoie une String contenant toutes les sorties d'une salle.
     * 
     */
    public String getExitString()
    {
        String vReturnString = "Exits:";
        Set<String> vKeys = this.aExits.keySet();
        for(String vExit : vKeys)
        {
            vReturnString += " " + vExit;
        }
        return vReturnString;
 
    }//getExitString()
    
    /**
     * Renvoie une description longue de la salle actuelle.
     */
    public String getLongDescription()
    {

        return "You are " + this.aDescription + ".\n " + getExitString();
    }//getLongDescription()
} // Room
