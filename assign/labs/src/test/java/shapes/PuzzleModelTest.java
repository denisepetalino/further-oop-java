package shapes;

import geometry.Vec2d;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class PuzzleModelTest {
    // todo: implement JUnit tests for PuzzleModel and its methods
    @Test
    public void testGetTileAt(){
        ArrayList<Vec2d> vertices = new ArrayList<>();
        vertices.add(new Vec2d(-50, -50));
        vertices.add(new Vec2d(50, -50));
        vertices.add(new Vec2d(50, 50));
        vertices.add(new Vec2d(-50, 50));
        Tile tile = new Tile(new Vec2d(100, 100), vertices, Color.MAGENTA);

        ArrayList<Vec2d> vertices2 = new ArrayList<>();
        vertices2.add(new Vec2d(-30, -30));
        vertices2.add(new Vec2d(30, -30));
        vertices2.add(new Vec2d(30, 30));
        vertices2.add(new Vec2d(-30, 30));
        Tile tile2 = new Tile(new Vec2d(200, 200), vertices2, Color.BLUE);

        ArrayList<Tile> tiles = new ArrayList<>();
        tiles.add(tile);
        tiles.add(tile2);

        Tile box = new Tile(new Vec2d(0,0), new ArrayList<>(), Color.BLACK);
        PuzzleModel model = new PuzzleModel(box, tiles);

        Vec2d pointInsideTile1 = new Vec2d(110,110);
        assertEquals(tile, model.getTileAt(pointInsideTile1));

        Vec2d pointInsideTile2 = new Vec2d(210,210);
        assertEquals(tile2, model.getTileAt(pointInsideTile2));

        Vec2d pointOutside = new Vec2d(300,300);
        assertNull(model.getTileAt(pointOutside));
    }

    @Test
    public void testCheckOverlaps(){
        ArrayList<Vec2d> vertices = new ArrayList<>();
        vertices.add(new Vec2d(-50, -50));
        vertices.add(new Vec2d(50, -50));
        vertices.add(new Vec2d(50, 50));
        vertices.add(new Vec2d(-50, 50));
        Tile tile = new Tile(new Vec2d(100, 100), vertices, Color.MAGENTA);

        ArrayList<Vec2d> vertices2 = new ArrayList<>();
        vertices2.add(new Vec2d(-50, -50));
        vertices2.add(new Vec2d(50, -50));
        vertices2.add(new Vec2d(50, 50));
        vertices2.add(new Vec2d(-50, 50));
        Tile tile2 = new Tile(new Vec2d(140, 140), vertices, Color.BLUE);

        ArrayList<Tile> tiles = new ArrayList<>();
        tiles.add(tile);
        tiles.add(tile2);

        Tile box = new Tile(new Vec2d(0,0), new ArrayList<>(), Color.BLACK);
        PuzzleModel model = new PuzzleModel(box, tiles);

        assertTrue(model.checkOverlaps(tile));
        assertTrue(model.checkOverlaps(tile2));
    }

    @Test
    public void testCountOverlaps(){
        ArrayList<Vec2d> vertices = new ArrayList<>();
        vertices.add(new Vec2d(-50, -50));
        vertices.add(new Vec2d(50, -50));
        vertices.add(new Vec2d(50, 50));
        vertices.add(new Vec2d(-50, 50));
        Tile tile = new Tile(new Vec2d(100, 100), vertices, Color.MAGENTA);

        ArrayList<Vec2d> vertices2 = new ArrayList<>();
        vertices2.add(new Vec2d(-50, -50));
        vertices2.add(new Vec2d(50, -50));
        vertices2.add(new Vec2d(50, 50));
        vertices2.add(new Vec2d(-50, 50));
        Tile tile2 = new Tile(new Vec2d(140, 140), vertices, Color.BLUE);

        ArrayList<Vec2d> vertices3 = new ArrayList<>();
        vertices3.add(new Vec2d(-50, -50));
        vertices3.add(new Vec2d(50, -50));
        vertices3.add(new Vec2d(50, 50));
        vertices3.add(new Vec2d(-50, 50));
        Tile tile3 = new Tile(new Vec2d(300, 300), vertices, Color.GREEN);

        ArrayList<Tile> tiles = new ArrayList<>();
        tiles.add(tile);
        tiles.add(tile2);
        tiles.add(tile3);

        Tile box = new Tile(new Vec2d(0,0), new ArrayList<>(), Color.BLACK);
        PuzzleModel model = new PuzzleModel(box, tiles);

        assertEquals(2, model.countOverlaps());
    }

    @Test
    public void testCountContains() {
        ArrayList<Vec2d> boxVertices = new ArrayList<>();
        boxVertices.add(new Vec2d(-200, -200));
        boxVertices.add(new Vec2d(200, -200));
        boxVertices.add(new Vec2d(200, 200));
        boxVertices.add(new Vec2d(-200, 200));
        Tile box = new Tile(new Vec2d(0, 0), boxVertices, Color.GRAY);

        ArrayList<Vec2d> vertices1 = new ArrayList<>();
        vertices1.add(new Vec2d(-50, -50));
        vertices1.add(new Vec2d(50, -50));
        vertices1.add(new Vec2d(50, 50));
        vertices1.add(new Vec2d(-50, 50));
        Tile tile = new Tile(new Vec2d(0, 0), vertices1, Color.BLUE); // Fully inside

        ArrayList<Vec2d> vertices2 = new ArrayList<>();
        vertices2.add(new Vec2d(-100, -100));
        vertices2.add(new Vec2d(300, -100));
        vertices2.add(new Vec2d(300, 300));
        vertices2.add(new Vec2d(-100, 300));
        Tile tile2 = new Tile(new Vec2d(0, 0), vertices2, Color.RED); // Partially outside

        ArrayList<Tile> tiles = new ArrayList<>();
        tiles.add(tile);
        tiles.add(tile2);

        PuzzleModel model = new PuzzleModel(box, tiles);

        assertEquals(1, model.countContains(), "Only one tile should be fully contained in the box");
    }
}
