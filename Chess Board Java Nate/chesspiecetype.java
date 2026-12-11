public class chesspiecetype extends Chesspieces {

    
    private String type; // Type of the chess piece (e.g., "Pawn", "Rook", etc.)

    // Constructor to initialize the color, name, and type of the chess piece
    public chesspiecetype(String color, String name, String type) {
        super(color, name); // Call the constructor of the superclass (Chesspieces)
        this.type = type;
    }

    // Getter for type
    public String getType() {
        return type;
    }

    // Setter for type
    public void setType(String type) {
        this.type = type;
    }
    
}
