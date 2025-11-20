package blocks;

/**
 * Logical model for the Blocks Puzzle
 * This handles the game logic, such as the grid, the pieces, and the rules for
 * placing pieces and removing lines and subgrids.
 * <p>
 * Note this has no dependencies on the UI or the game view, and no
 * concept of pixel-space or screen coordinates.
 * <p>
 * The standard block puzzle is on a 9x9 grid, so all placeable shapes will have
 * cells in that range.
 */

import blocks.BlockShapes.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Model2dArray extends State2dArray implements ModelInterface {
    List<Shape> regions = new RegionHelper().allRegions();

    public Model2dArray() {
        grid = new boolean[width][height];
        // initially all cells are empty (false) - they would be by default anyway
        // but this makes it explicit
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = false;
            }
        }
    }

    public int getScore() {
        return score;
    }
    public void increaseScore(int regionsPopped){
        int pointsPerRegion = 10;
        int streakBonus = regionsPopped > 1 ? (regionsPopped-1)*5:0;
        int increment = regionsPopped * pointsPerRegion + streakBonus;
        score += increment;
        System.out.println("Regions popped: "+ regionsPopped + ", Points added: "+ increment);
    }


    // interestingly, for canPlace we could also use sets to store the occupied cells
    // and then check if the shape's cells intersect with the occupied cells

    public boolean canPlace(Piece piece) {
        // todo: implement
        // check if the shape can be placed at this loc
        return piece.cells().stream()
                .allMatch(cell -> isWithinBounds(cell) && !grid[cell.x()][cell.y()]);
    }

    private boolean isWithinBounds(Cell cell){
        return cell.x() >= 0 && cell.x() < width && cell.y() >= 0 && cell.y() < height;
    }

    @Override
    public void place(Piece piece) {
        // todo: implement
        piece.cells().forEach(cell -> grid[cell.x()][cell.y()] = true);
        List<Shape> poppableRegions = getPoppableRegions(piece);

        poppableRegions.forEach(this::remove);
        increaseScore(poppableRegions.size());
    }

    @Override
    public void remove(Shape region) {
        // todo: implement
        region.forEach(cell -> grid[cell.x()][cell.y()]= false);
    }

    public boolean isComplete(Shape region) {
        // todo: implement
        // check if the shape is complete, i.e. all cells are occupied
        return region.stream().allMatch(cell -> grid[cell.x()][cell.y()]);
    }

    private boolean wouldBeComplete(Shape region, List<Cell> toAdd) {
        // todo: implement
        // check if the shape is complete, i.e. all cells are occupied
        boolean[][] tempGrid = new boolean[width][height];
        for(int i=0;i<width;i++){
            System.arraycopy(grid[i],0, tempGrid[i], 0, height);
        }
        toAdd.forEach(cell -> tempGrid[cell.x()][cell.y()]= true);

        return region.stream().allMatch(cell -> tempGrid[cell.x()][cell.y()]);
    }

    @Override
    public boolean isGameOver(List<Shape> palettePieces) {
        // todo: implement
        // if any shape in the palette can be placed, the game is not over
        return palettePieces.stream().noneMatch(this::canPlaceAnywhere);
    }

    public boolean canPlaceAnywhere(Shape shape) {
        // todo: implement
        // check if the shape can be placed anywhere on the grid
        // by checking if it can be placed at any loc
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (canPlace(new Piece(shape, new Cell(x, y)))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public List<Shape> getPoppableRegions(Piece piece) {
        // todo: implement
        // iterate over the regions
        List<Shape> poppable = new ArrayList<>();
        Set<Cell> tempOccupied = new HashSet<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (grid[x][y]) {  // If the cell is occupied (true)
                    tempOccupied.add(new Cell(x, y));
                }
            }
        }
        tempOccupied.addAll(piece.cells());
        for (Shape region : regions) {
            if (wouldBeComplete(region, new ArrayList<>(piece.cells()))) {
                poppable.add(region);
            }
        }
        return poppable;
    }

    @Override
    public Set<Cell> getOccupiedCells() {
        //todo: implement
        Set<Cell> occupiedCells = new HashSet<>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (grid[i][j]) {
                    occupiedCells.add(new Cell(i, j));
                }
            }
        }
        return occupiedCells;
    }
}