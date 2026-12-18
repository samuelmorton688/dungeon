package model;

public record Position(int row, int col) {

    public Position next(Direction d) {
        return new Position(row + d.dRow(), col + d.dCol());
    }

    public int distanceTo(Position other) {
        return Math.abs(row - other.row) + Math.abs(col - other.col);
    }
}
