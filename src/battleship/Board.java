package battleship;

/** class of Board  */

public class Board{
    /** attribut width for the number of rows */
    private int width;
    /** attribut length for the number of cols */
    private int length;
    /** the grid of the board */
    private Cell[][] grid;

    /** constructor of the class Board
     * @param width the width of grid
     * @param length the lenght of the grid;
     */

    public Board(int width, int length){
        this.width = width;
        this.length = length;
        this.grid = new Cell[width][length];
        this.fill(); 
    }
    /** get the grid of the board
     * @return the grid of the board
     */
    public Cell[][] getGrid(){
        return this.grid;
    }

    /**
     * return the cell at a certain position
     * @return cell at pos
     */
    public Cell getCell(Position pos){
        return this.grid[pos.getRow()][pos.getCol()];
    }

    /**
     * places a ship on the grid 
     * @param ship ship to place
     * @param pos position to place the ship
     * @param orientation orientation of the ship
     * @execption InvalidPositionExecption  exeception for invalid position
     */
    public void placeShip(Ship ship,Position pos, Orientation direction)throws InvalidPositionException{ 
        if (!(this.canPlaceShip(ship, pos, direction))){
            throw new InvalidPositionException("invalid position");
        }
        else{
            int x = pos.getRow();
            int y = pos.getCol();
            if (direction == Orientation.HORIZONTAL){
                for (int i=0; i < ship.getLength();i++){
                    this.grid[x][y+i] = new Cell(ship,new Position(x, y+i));
                }
            }
            else{
                for (int i=0; i < ship.getLength(); i++){
                    this.grid[x+i][y] = new Cell(ship,new Position(x+i, y));
                }
            }
        }
    }

    /**
     * verify if the ship can be placed, true if placed false if not
     * @param pos
     * @param orientation
     * @param ship to check possibily of being placed
     * @return true if possibe to place false if not
     */

    public boolean canPlaceShip(Ship ship, Position position, Orientation direction){
        if (!(positionIsValid(position))){
            return false;
        }
        int x = position.getRow();
        int y = position.getCol();
        if(direction == Orientation.HORIZONTAL){
            if (y + ship.getLength() > this.length){
                return false;
            }
            for (int i=0; i < ship.getLength(); i++){
                if (this.grid[x][y+i].isOccupied()){
                    return false;
                }
            }
        }
        else{
            if (x + ship.getLength() > this.width){
                return false;
            }
            for (int i=0; i < ship.getLength(); i++){
                if (this.grid[x+i][y].isOccupied()){
                    return false;
                }
            }
        }
        return true;
        
    }

    /**
     * return the number of hits on the board
     * @return  count the nb Of hits on the board
     */
    
    public int nbHits(){
        int count = 0;
        for(int i = 0; i < this.width; i++){
            for (int j = 0; j < this.length; j++){
                if(this.grid[i][j].getState() == Shoot.MISSED || this.grid[i][j].getState() == Shoot.HIT){
                    count = count + 1;
                }
            }
        }
        return count;
    } 



    /**
     * fill the Board  with cells
     */
    public void fill(){
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.length;j++){
                this.grid[i][j] = new Cell(new Position(i,j));
            }
        }
    }

    /**
    * define an attack method that allow the attacker to attack a ship on the grid 
    * @param pos position of the board we are shooting at
    * @execption throws invalid position execption if the pos is not valid 
    */ 
    public void attackShipOnBoard(Position position)throws InvalidPositionException{
        if (!(positionIsValid(position))){
            throw new InvalidPositionException("Invalid position");
        }
        else{
            Cell cell = this.grid[position.getRow()][position.getCol()];
            cell.isAttacked();
        }   
    }

    

    /** verify if a position is valid
     *@param position position to see if it's valid
     *@return true if position valid and false if not 
    */
    public boolean positionIsValid(Position position){
        return position.getRow() >= 0 && position.getCol()>=0 && position.getRow() < this.width && position.getCol() < this.length;
        
    }
    

    /*
     * true if not more ships are on the board
     * @return true if the board has no more ships
     */

     public boolean noMoreShips(){
        for(int i=0; i<this.width;i++){
            for(int j=0; j<this.length;j++){
                if(this.grid[i][j].isOccupied()){
                    return false;
                }
            }
        }
        return true;
     }
    
    /**
    * display the board
    * @return a grid shape to display a board
    */
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append("Board:\n");
    
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.length; j++) {
                Cell cell = this.grid[i][j];
                char symbol = '.';
            
                if (cell.getState() == Shoot.HIT) {
                    symbol = '*';
                } 
                if (cell.getState() == Shoot.MISSED && !(cell.isOccupied())){
                    symbol = '~';
                }
                sb.append(symbol).append(" ");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
   
}