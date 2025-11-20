package shapes;

import geometry.Vec2d;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TileTest {
    // todo: implement JUnit tests for Tile
    @Test
    public void testVec2dContains() {
        ArrayList<Vec2d> vertices = new ArrayList<>();
        vertices.add(new Vec2d(-50, -50));
        vertices.add(new Vec2d(50, -50));
        vertices.add(new Vec2d(50, 50));
        vertices.add(new Vec2d(-50, 50));
        Tile tile = new Tile(new Vec2d(0, 0), vertices, Color.MAGENTA);

        //check for points inside the tile
        assertTrue(tile.contains(new Vec2d(0, 0)));
        assertTrue(tile.contains(new Vec2d(25, 25)));
        //check for points outside the tile
        assertFalse(tile.contains(new Vec2d(60, 60)));
        assertFalse(tile.contains(new Vec2d(-100, -100)));
    }
    @Test
    public void testTileContains(){
        ArrayList<Vec2d> vertices = new ArrayList<>();
        vertices.add(new Vec2d(-100, -100));
        vertices.add(new Vec2d(100, -100));
        vertices.add(new Vec2d(100, 100));
        vertices.add(new Vec2d(-100, 100));
        Tile bigTile = new Tile(new Vec2d(0, 0), vertices, Color.MAGENTA);

        ArrayList<Vec2d> smallerVertices = new ArrayList<>();
        smallerVertices.add(new Vec2d(-50, -50));
        smallerVertices.add(new Vec2d(50, -50));
        smallerVertices.add(new Vec2d(50, 50));
        smallerVertices.add(new Vec2d(-50, 50));
        Tile smallerTile = new Tile(new Vec2d(0, 0), smallerVertices, Color.CYAN);

        ArrayList<Vec2d> partialVertices = new ArrayList<>();
        partialVertices.add(new Vec2d(50, 50));
        partialVertices.add(new Vec2d(150, 50));
        partialVertices.add(new Vec2d(150, 150));
        partialVertices.add(new Vec2d(50, 150));
        Tile partialTile = new Tile(new Vec2d(0, 0), partialVertices, Color.GREEN);

        assertTrue(bigTile.contains(smallerTile));
        assertFalse(bigTile.contains(partialTile));
    }

    @Test
    public void testIntersects() {
        ArrayList<Vec2d> tile1Vertices = new ArrayList<>();
        tile1Vertices.add(new Vec2d(-50, -50));
        tile1Vertices.add(new Vec2d(50, -50));
        tile1Vertices.add(new Vec2d(50, 50));
        tile1Vertices.add(new Vec2d(-50, 50));
        Tile tile1 = new Tile(new Vec2d(0, 0), tile1Vertices, Color.RED);

        ArrayList<Vec2d> tile2Vertices = new ArrayList<>();
        tile2Vertices.add(new Vec2d(0, 0));
        tile2Vertices.add(new Vec2d(100, 0));
        tile2Vertices.add(new Vec2d(100, 100));
        tile2Vertices.add(new Vec2d(0, 100));
        Tile tile2 = new Tile(new Vec2d(0, 0), tile2Vertices, Color.BLUE);

        ArrayList<Vec2d> tile3Vertices = new ArrayList<>();
        tile3Vertices.add(new Vec2d(200, 200));
        tile3Vertices.add(new Vec2d(300, 200));
        tile3Vertices.add(new Vec2d(300, 300));
        tile3Vertices.add(new Vec2d(200, 300));
        Tile tile3 = new Tile(new Vec2d(0, 0), tile3Vertices, Color.GREEN);

        assertTrue(tile1.intersects(tile2));
        assertFalse(tile1.intersects(tile3));
    }
}
