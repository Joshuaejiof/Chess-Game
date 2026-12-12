public class Chesspieces {
    private String color;
    private ChessPieceType type;
    private int row;
    private int column;

    public Chesspieces(String color, ChessPieceType type, int row, int column) {
        this.color = color;
        this.type = type;
        setPosition(row, column);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public ChessPieceType getType() {
        return type;
    }

    public void setType(ChessPieceType type) {
        this.type = type;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public void setPosition(int row, int column) {
        if (row < 0 || row >= 8 || column < 0 || column >= 8) {
            throw new IllegalArgumentException("Board position must be between 0 and 7");
        }

        this.row = row;
        this.column = column;
    }

}
