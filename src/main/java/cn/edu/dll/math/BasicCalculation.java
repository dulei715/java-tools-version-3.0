package cn.edu.dll.math;

import cn.edu.dll.struct.pair.BasicPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BasicCalculation {

    public static Double get2Norm(List<Double> pointA, List<Double> pointB) {
        if (pointA.size() != pointB.size()) {
            throw new RuntimeException("The dimensionality of two points are not equal!");
        }
        int len = pointA.size();
        Double result = 0D;
        for (int i = 0; i < len; i++) {
            result += Math.pow(pointA.get(i)-pointB.get(i), 2);
        }
        return Math.sqrt(result);
    }

    /**
     * 获取中位数及该中位数在原数据中的下标。
     * 偶数长度时取排序后中间偏小的元素（下中位数），以保证中位数一定是原数据中的元素、下标有意义；
     * 存在重复值时取原下标最小的那个。
     *
     * @param data 原始数据
     * @return key 为原下标、value 为中位数的 Pair；data 为 null 或空时返回 null
     */
    public static BasicPair<Integer, Double> getDoubleMedianPair(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        List<BasicPair<Integer, Double>> indexValueList = new ArrayList<>(data.size());
        for (int i = 0; i < data.size(); i++) {
            Double value = data.get(i);
            if (value == null) {
                throw new RuntimeException("The data should not contain null value!");
            }
            indexValueList.add(new BasicPair<>(i, value));
        }
        indexValueList.sort((pairA, pairB) -> {
            int valueCompare = pairA.getValue().compareTo(pairB.getValue());
            return valueCompare != 0 ? valueCompare : pairA.getKey().compareTo(pairB.getKey());
        });
        return indexValueList.get((data.size() - 1) / 2);
    }

    public static BasicPair<Integer, Double> getDoubleMedianPair(double[] data) {
        if (data == null) {
            return null;
        }
        List<Double> dataList = new ArrayList<>(data.length);
        for (double value : data) {
            dataList.add(value);
        }
        return getDoubleMedianPair(dataList);
    }

    /**
     * 获取整数数据的中位数及该中位数在原数据中的下标。
     * 约定与 getDoubleMedianPair 一致：偶数长度取排序后中间偏小的元素（下中位数），
     * 存在重复值时取原下标最小的那个。
     *
     * @param data 原始数据
     * @return key 为原下标、value 为中位数的 Pair；data 为 null 或空时返回 null
     */
    public static BasicPair<Integer, Integer> getIntegerMedianPair(List<Integer> data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        List<BasicPair<Integer, Integer>> indexValueList = new ArrayList<>(data.size());
        for (int i = 0; i < data.size(); i++) {
            Integer value = data.get(i);
            if (value == null) {
                throw new RuntimeException("The data should not contain null value!");
            }
            indexValueList.add(new BasicPair<>(i, value));
        }
        indexValueList.sort((pairA, pairB) -> {
            int valueCompare = pairA.getValue().compareTo(pairB.getValue());
            return valueCompare != 0 ? valueCompare : pairA.getKey().compareTo(pairB.getKey());
        });
        return indexValueList.get((data.size() - 1) / 2);
    }

    public static BasicPair<Integer, Integer> getIntegerMedianPair(int[] data) {
        if (data == null) {
            return null;
        }
        List<Integer> dataList = new ArrayList<>(data.length);
        for (int value : data) {
            dataList.add(value);
        }
        return getIntegerMedianPair(dataList);
    }

}
