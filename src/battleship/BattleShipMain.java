package battleship;

public class BattleShipMain {
    public static void main(String[] args)throws InvalidPositionException{
        Board b = new Board(8, 12);
        Ship s1 = new Ship(3, Orientation.VERTICAL);
        Ship s2 = new Ship(2, Orientation.HORIZONTAL);
        b.placeShip(s1, new Position(0, 0), Orientation.VERTICAL);
        b.placeShip(s2, new Position(0, 1), Orientation.HORIZONTAL);
        System.out.println(new Position(0, 0).toString());
        System.out.println(new Position(0, 1).toString());
        Game G = new Game();
        G.Play(b);

    }
}
