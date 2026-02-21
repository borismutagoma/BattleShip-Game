package battleship;

/** class of Postion to represente the postion*/
public class Position{
    /** attribut row represente the row index */
    private int row;
    /** attribut col represente the col index */
    private int col;

    /** constructor of the  class position 
     * @param row the index of the row
     * @param col the index of the col
    */
    public Position(int row,int col){
        this.row = row;
        this.col = col;
    }

    /** get the index of the row
     * @return the row index
     */
    public int getRow(){
        return this.row;
    }

    /** get the index of the row
     * @return the col index
     */
    public int getCol(){
        return this.col;
    }

    /** String method */
    public String toString(){
        String res;
        res = "position on " + this.getRow() + " line" + this.getCol() + "row";
        return res;
    }

}