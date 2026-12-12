package cn.edu.dll.struct.sketch;

import cn.edu.dll.math.BasicCalculation;
import cn.edu.dll.struct.pair.CombinePair;

import java.util.List;
import cn.edu.dll.basic.BasicArrayUtil;

public class Sketch {
    public static final int[] valueArray = {-1, 1};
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
        this.positionSketchHash = new SketchHash(lineSize, width, positionSeed);
        this.valueSketchHash = new SketchHash(lineSize, 2, valueSeed);
    }

    public void add(String value) {
        int tempJ, tempK;
        for (int i = 0; i < lineSize; ++i) {
            tempJ = this.positionSketchHash.hash(i, value);
            tempK = this.valueSketchHash.hash(i, value);
            this.countMatrix[i][tempJ] += valueArray[tempK];
        }
    }

    public Integer getResult(int colIndex) {
        List<Integer> resultDataList = BasicArrayUtil.extractColArrayAsList(this.countMatrix, colIndex);
        return BasicCalculation.getIntegerMedianPair(resultDataList).getValue();
    }
}
