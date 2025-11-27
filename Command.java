 
/**
 * Classe Command - une commande du jeu d'aventure Zuul.
 *
 * @author votre nom
 */
public class Command
{
    private String aCommandWord;
    private String aSecondWord;
    
    /**
     * Constructeur Naturel.
     */
    public Command(final String pCommandWord,final String pSecondWord)
    {
        this.aCommandWord = pCommandWord;
        this.aSecondWord = pSecondWord;
    }//Command(..)
    
    /**
     * Renvoi la valeur de l'attribut CommandWord.
     */
    public String getCommandWord()
    {
        return this.aCommandWord;
    }//getCommandWord()
    
    /**
     * Renvoi la valeur de l'attribut SecondWord.
     */
    public String getSecondWord()
    {
        return this.aSecondWord;
    }//getSecondWord()
    
    /**
     * Fonction booléenne qui permet de savoit si une commande a un deuxieme mot.
     */
    public boolean hasSecondWord()
    {
        return this.aSecondWord != null;
    }// hasSecondWord()
    
    /**
     * Fonction booléenne qui permet de savoir si la commande est invalide ou pas.
     */
    public boolean isUnknown()
    {
        return this.aCommandWord == null;
    }// isUnknown()
    
    
    
} // Command
