package game;


public class Monster {
    // INSTANCE VARIABLES (properties)
    private int health;
    private double damage;
    private int speed;
    private String special;
    private Game game;

    // CONSTRUCTOR
    public Monster(Game game){
        this.game = game;
        // randomly generate health, damage, speed
        health = (int)(Math.random() * 80 + 1) + 20;
        // random 10 - 50
        damage = (Math.random() * 41) + 10;
        // speed: random 1-10
        speed = (int)(Math.random() * 10) + 1;
        // by default, the monster doesn't have a special move
        special = "";
    }
    // OVERLOADED CONSTRUCTOR
    public Monster(Game game, String special){
        this(game);
        this.special = special;
        if(special.equals("pfundstein")) {
            game.getGUI().displayMessage("Keep leading... to your DOOM!");
        }
        if(special.equals("Nibbles")) {
            game.getGUI().displayMessage("*Rabbit sounds*");
        }
        if(special.equals("Aladdin")) {
            game.getGUI().displayMessage("*Bobs head at you*");
        }
        if(special.equals("Quaffle")) {
            game.getGUI().displayMessage("MEOW!");
        }
        if(special.equals("Snitch")) {
            game.getGUI().displayMessage("Meow.");
        }
        if(special.equals("Mochi")) {
            game.getGUI().displayMessage("WOOF WOOF!");
        }

    }
    
    // ACCESSOR METHODS
    public int health() { return this.health; }
    public double damage() { 
        if(special.equals("pfundstein")) {
            game.getGUI().displayMessage("pfundstein: Where's your YONDER!?");
            if(health < 15){
                speed += 1;
                game.getGUI().displayMessage("pfundstein increased his speed!");
            }
        }
        if(special.equals("Nibbles")) {
            game.getGUI().displayMessage("Nibbles: *Rabbit noises*");
            if(speed < 10){
                damage += 2;
                game.getGUI().displayMessage("Nibbles increased her damage!");
            }
        }
        if(special.equals("Aladdin")) {
            game.getGUI().displayMessage("Aladdin: *Bearded Dragon noises*");
            if(health < 20){
                enrage();
            }
        }
        if(special.equals("Quaffle")) {
            game.getGUI().displayMessage("Quaffle: MEOWWWWWWWWW!!!");
            this.heal(5);
            game.getGUI().displayMessage("Quaffle healed for 5 HP!");
        }
        if(special.equals("Snitch")) {
            game.getGUI().displayMessage("Snitch: Meow?!!!");
            game.reduceShield(10);
            game.getGUI().displayMessage("Snitch scratched through 10 of your shield!");
        }
        if(special.equals("Mochi")) {
            game.getGUI().displayMessage("Mochi: WOOF!!!!!!!");
            if(health < 30){
                enrage();
            }
        }
        return Math.round(damage * 100.0) / 100.0;
    }
    public int speed() { return speed; }
    public String special() { return this.special; }

    // MUTATOR METHODS
    public void takeDamage(int dmg){ health -= dmg; }
    public void heal(int heal){ health += heal; }

    // UTILITY METHODS
    public void heal(Monster friend, int heal){
        friend.heal(heal);
    }

    public void enrage(){
        game.getGUI().displayMessage("Let's go beserk! It's gonna be wild!");
        for(Monster m : game.getMonsters()){
            m.twoFast2furious();
        }
    }

    // beserker mode
    public void twoFast2furious(){
        // lowers health to 25%, not less than 5
        health /= 4;
        if(health < 5) health = 5;

        // damage and speed increase by 4x
        damage *= 4;
        speed *= 4;
        // can we post a message?
        game.getGUI().displayMessage("WRAWRR!!");
    }
}