package blocks;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import blocks.BlockShapes.Shape;
import blocks.BlockShapes.ShapeSet;
import blocks.BlockShapes.SpriteState;
import blocks.BlockShapes.Sprite;
import blocks.BlockShapes.PixelLoc;

public class Palette {
    ArrayList<Shape> shapes = new ArrayList<>();
    List<Sprite> sprites;
    int nShapes = 3;

    public Palette() {
        shapes.addAll(new ShapeSet().getShapes());
        sprites = new ArrayList<>();
        replenish();
    }

    public ArrayList<Shape> getShapes() {
        return shapes;
    }

    public ArrayList<Shape> getShapesToPlace() {
        // todo: implement WORKS
        // return a list of shapes that are in the palette - could use streams to filter this
        return sprites.stream()
                .filter(sprite -> sprite.state == SpriteState.IN_PALETTE)
                .map(sprite -> sprite.shape)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public List<Sprite> getSprites() {
        return sprites;
    }

    // if we have a sprite that contains the point (px, py), return it
    // and the size of the cells - the sprite location is already in pixel coordinates
    public Sprite getSprite(PixelLoc mousePoint, int cellSize) {
        // todo: implement WORKS
       for(Sprite sprite:sprites){
           if (sprite.contains(mousePoint, cellSize)){
               return sprite;
           }
       }
       return null;
    }

    private int nReadyPieces() {
        int count = 0;
        for (Sprite sprite : sprites) {
            if (sprite.state == SpriteState.IN_PALETTE || sprite.state == SpriteState.IN_PLAY) {
                count++;
            }
        }
        System.out.println("nReadyPieces: " + count);
        return count;
    }

    public void doLayout(int x0, int y0, int cellSize) {
        // todo: implement WORKS
        // layout the sprites in the palette
        int x = x0;
        int y = y0;
        int margin = cellSize/2;
        for (Sprite sprite:sprites){
            sprite.px = x;
            sprite.py = y;
            x += 6 * cellSize + margin;
        }
    }

    public void replenish() {
        // todo: implement WORKS?
        if (nReadyPieces() > 0) {return;}

        sprites.clear();

        //add sprites to palette
        for(int i=0; i < nShapes; i++){
            Shape randomShape = shapes.get((int)(Math.random()*shapes.size()));
            sprites.add(new Sprite(randomShape, 0,0));
        }
        System.out.println("Replenished: " + sprites);
    }

    public static void main(String[] args) {
        Palette palette = new Palette();
        System.out.println(palette.shapes);
        System.out.println(palette.sprites);
        palette.doLayout(0, 0, 20);
        System.out.println(palette.sprites);
    }
}
