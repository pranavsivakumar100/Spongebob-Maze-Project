public class Location
{
    private int row, col; 

    public Location(int row, int col){
        this.row = row; 
        this.col = col; 
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void increaseRow(int num) {
        row += num; 
    }

    public void increaseCol(int num) {
       col += num; 
    }

    public void set(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public boolean equals(Location other) {
        if (this.getRow() == other.getRow() && this.getCol() == other.getCol()) {
            return true; 
        }
        return false;
    }

    public boolean equals(int row, int col) {
        if (this.getRow() == row && this.getCol() == col) {
            return true; 
        }
        return false;
    }

    public String toString() {
        return "Row: " + row + " Col: " + col;
    }
}