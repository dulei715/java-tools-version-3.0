package cn.edu.dll.struct.sketch;

import cn.edu.dll.struct.pair.CombinePair;

import java.util.List;

public class Sketch {
    protected int lineSize;
    protected int width;

    protected int[][] countMatrix;
//    protected List<CombinePair<SketchHash, SketchHash>> hashFunctionPairList;
    protected SketchHash positionSketchHash;
    protected SketchHash valueSketchHash;

    public Sketch(int lineSize, int width, long positionSeed, long valueSeed) {
        this.lineSize = lineSize;
        this.width = width;
        this.countMatrix = new int[lineSize][width];
        positionSketchHash = new SketchHash(lineSize, width, positionSeed);
        valueSketchHash = new SketchHash(lineSize, 2, valueSeed);
    }
}
