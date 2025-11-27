/**
 * Classe Game - le moteur du jeu d'aventure Zuul.
 *
 * @author FEHMOUN Adam
 */
public class Game
{
    private Room aCurrentRoom;
    private Parser aParser;
    
    /**
     *  Constructeur par defaut.
     */
    public Game()
    {
        this.createRooms();
        this.aParser =  new Parser();
    }//Game()
    
    /**
     * Procédure qui crée les salles et les liens entres eux en initialisant la salle courante.
     */
    private void createRooms()
    {
        // creation des salles
        
        Room vReception = new Room("in the aero club lobby, by the front desk");
        Room vWorkshop = new Room( "in the maintenance workshop, tools on the benches");
        Room vLocker = new Room ("in the PPE locker room where safety gear is stored");
        Room vSecurity = new Room ("at the security gate between the lobby and the tarmac");
        Room vTarmac = new Room ( "on the airport tarmac under the tower lights");
        Room vHangarN = new Room ( "inside the north hangar beside the DR-400");
        Room vBriefing = new Room ( "in the briefing room with flight charts on the wall" );
        //Positionnement des sorties
        
        vBriefing.setExit("Down" , vReception );
        
        vReception.setExit("Up" , vBriefing );
        vReception.setExit("East", vWorkshop);
        vReception.setExit("South", vSecurity);
        
        
        vWorkshop.setExit("South" , vLocker );
        vWorkshop.setExit("West" , vReception ) ;
        
        vLocker.setExit("North", vWorkshop);
        
        vSecurity.setExit("North",vReception);
        vSecurity.setExit("South", vTarmac);
        
        vTarmac.setExit("North", vSecurity);
        vTarmac.setExit("East", vHangarN);
        
        vHangarN.setExit("West", vTarmac);
        
        //Initialiser le debut du jeu
        
        this.aCurrentRoom = vReception;
    }// createRooms()
    
    /**
     * Procédure qui permet d'aller dans la direction choisie.
     * 
     * @param pDirection La direction dont on souhaite aller.
     */
    private void goRoom(final Command pDirection)
    {
        //a veirfie si la commande a un second mot
        if(!pDirection.hasSecondWord())
        {System.out.println("Go Where ?");return;}
        
        //b determine la prochaine salle
        Room vNextRoom = null;
        String vDirection = pDirection.getSecondWord();
        vNextRoom = this.aCurrentRoom.getExit(vDirection);

        //c verifie si vNextRoom est toujours null
        if (vNextRoom == null){System.out.println("There is no door !");return;}
        if (vNextRoom == Room.UNKNOWN_DIRECTION) {
            System.out.println( Room.UNKNOWN_DIRECTION.getDescription() );
            return;
        }        
        // d on change de lieu 
        this.aCurrentRoom = vNextRoom;
        this.printLocationInfo();
        
        
        
    }//goRoom(.)
    
    /**
     * Procédure qui permet d'envoyer le message de bienvenue.
     */
    private void printWelcome ()
    {
        System.out.println("Welcome to the World of Zuul!\nWorld of Zuul is a new, incredibly boring adventure game.\nType 'help' if you need help.");
        this.printLocationInfo();
    }//printWelcome()
    
    
    /**
     * Procédure qui permet d'envoyer la localisation actuelle avec la description et les sorties disponibles.
     */
    private void printLocationInfo() 
    { 
        System.out.println(aCurrentRoom.getLongDescription());
    }//printLocationInfo()
    
    /**
     * Procédure qui permet d'envoyer le message d'aide.
     */
    private void printHelp()
    {
        System.out.println("You are lost. You are alone.\nYou wander around at the AeroClub.\n\nYour command words are:");
        this.aParser.showCommands();
    }//printHelp()
    
    /**
     * Fonction qui permet de quitter le jeu.
     */
    private boolean quit(final Command pCommande)
    {
        if(pCommande.hasSecondWord()){System.out.print("Quit what ?");return false;}
        return true;
    }// quit(.)
    
    /**
     * Permet d'avoir la Description complete de la salle actuelle.
     */
    private void look(final Command pCommand)
    {
        if(pCommand.hasSecondWord()){System.out.println("I don't know how to look at something in particular yet.");return;}
        System.out.println(aCurrentRoom.getLongDescription());
    }//look()
    
    /**
     * Permet de manger.
     */
    private void eat(final Command pCommand)
    {
        if(pCommand.hasSecondWord()){System.out.println("I don't know how to eat something in particular yet.");return;}
        System.out.println("You have eaten now and you are not hungry any more");
    }//eat(.)
    /**
     * Fonction qui permet de reconnaitre les commandes.
     */
    private boolean processCommand(final Command pCommand)
    {
        // a
        if(pCommand.isUnknown()){System.out.print("I don't know what you mean...");return false;}
        
        //b
        String vCommandWord = pCommand.getCommandWord();
        if(vCommandWord.equals("go")){this.goRoom(pCommand);return false;}
        else if (vCommandWord.equals("help")){this.printHelp();return false;}
        else if(vCommandWord.equals("quit"))return this.quit(pCommand);
        else if(vCommandWord.equals("look")) {this.look(pCommand);return false;}       
        else if(vCommandWord.equals("eat")) {this.eat(pCommand);return false;}       

        else {System.out.print("Erreur du programmeur : commande non reconnue !");
            return true;}
        
    }//processCommand(.)
    
    /**
     * Procédure qui permet de commencer le jeu.
     */
    public void play()
    {
        this.printWelcome();
        boolean vFinished = false;
        
        //4a/b
        while(vFinished==false)
        {
            Command vCommandeTapee = aParser.getCommand();
            vFinished = this.processCommand(vCommandeTapee);
            
        }
        System.out.print("Thank you for playing.  Good bye.");
    }//play()
} // Game
