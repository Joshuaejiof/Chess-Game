public class Chesspieces {
    private String color; // Color of the chess piece (e.g., "White", "Black")
    private String name; // Name of the chess piece (e.g., "Pawn", "Rook", etc.)


   
    // Constructor to initialize the color and name of the chess piece
    public Chesspieces(String color, String name) {
        this.color = color;
        this.name = name;
    }

    
    //getters and setters for color and name
    public String getColor() {
        return color;
    }
    //setters for color and name
    public void setColor(String color) {
        this.color = color;
    }
    //getters and setters for color and name
    public String getName() {
        return name;
    }
    //setters for color and name
    public void setName(String name) {
        this.name = name;
    }

}
