package battleship;

/** class to represente the ship */

public class Ship {
    /** attribut for the lenght of the ship */
    private int length;
    /** attribut life, for the life left of the ship */
    private int life;

    /** constructor of the ship 
     * @param length length of the ship
     * @param direction direction of the ship
     */
    public Ship(int length, Orientation direction){
        this.length = length;
        this.life = length;  
    }
    /**
     * return the life of the ship
     * @return life life of the ship
     */
    public int getLife(){
        return this.life;
    }
    /**
     * return the length of a ship
     * @return length of the ship
     */
    public int getLength(){
        return this.length;
    }
    /**
     * change the value of life 
     */
    public void hit(){
        this.life = this.life - 1;
    } 
    /**
     * true if the ship is sunk false if not
     * @return true if sunk
     */
    public boolean isSunk(){
        return this.life == 0;
    }
}