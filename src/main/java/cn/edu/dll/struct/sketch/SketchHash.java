package cn.edu.dll.struct.sketch;

import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;

import java.nio.charset.StandardCharsets;
import java.util.Random;

public class SketchHash {
    private final HashFunction[] hashes;
    private final int width;

    public SketchHash(int depth, int width, long seed) {
        this.width = width;
        this.hashes = new HashFunction[depth];

        Random random = new Random(seed);

        for (int i = 0; i < depth; i++) {
            hashes[i] = Hashing.murmur3_32_fixed(
                    random.nextInt()
            );
        }
    }

    public int hash(int row, String key) {
        int h = hashes[row]
                .hashString(key, StandardCharsets.UTF_8)
                .asInt();

        return Math.floorMod(h, width);
    }

    public int hash(int row, int key) {
        int h = hashes[row].hashInt(key).asInt();

        return Math.floorMod(h, width);
    }

    public int hash(int row, long key) {
        int h = hashes[row].hashLong(key).asInt();

        return Math.floorMod(h, width);
    }
}
