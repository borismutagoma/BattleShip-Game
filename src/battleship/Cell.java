package battleship;

/** class for the cell */

public class Cell {
    /** attribut occupied of type boolean */
    private boolean occupied;
    /** attribut state to represente the state of the case */
    private Shoot state;
    /** the ship that occupy the case */
    private Ship ship;
    /** position of the case */
    private Position pos;

    /** constructor 1 of Case where we have a ship
     * @param ship ship that is the case
     * @param pos postion of the case
     */

    public Cell(Ship ship, Position pos){
        this.occupied = true;
        this.state = null; /* pour pouvoir le modifier */
        this.ship = ship;
        this.pos = pos;
    }

    /** constructor 1 of Case where we have a ship
     * @param pos postion of the case
     */

    public Cell(Position pos){
        this.occupied = false;
        this.state = null;
        this.pos = pos;
    }

    /**
     * give the ship in the cell
     * @return the ship in the cell
     */
    public Ship getShip(){
        if (this.occupied){
            return this.ship;
        }
        return null;
    }

    /* returns the state of the cell
     * @return the state
     */
    public Shoot getState(){
        return this.state;
    }

    /** 
     * true if the case is occupied
     * @return true if occupied
    */
    public boolean isOccupied(){
        return this.occupied;
    }

    /** return the postion of the cell 
     * @return position of the cell
    */
    public Position getPosition(){
        return this.pos;
    }

    /** change the state of the cell */
    public void isAttacked(){
        if(this.occupied){
            this.state = Shoot.HIT;
            this.occupied = false;
        }
        else{
            this.state = Shoot.MISSED;
        }
    }
    /* true if cell are identical
     * @param objet 
     * @return true if equal
     */
    public boolean equals(Object o){
        if (!(o instanceof Cell)){
            return false;
        }
        else{
            Cell other = (Cell) o;
            if(this.occupied){
                return this.pos.equals(other.getPosition()) && this.state == other.state && this.ship.equals(other.getShip());
            }
            else{
                return this.pos.equals(other.getPosition()) && this.state == other.state;   
            }
            
        }
    }

}