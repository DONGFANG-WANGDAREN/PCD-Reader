package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class Random implements Serializable {
    private static final double DOUBLE_MASK = 9.007199254740992E15d;
    private static final float FLOAT_UNIT = 1.6777216E7f;
    private static final long INTEGER_MASK = 4294967295L;
    private static final long MULT_64 = 6364136223846793005L;
    static final AtomicLong UNIQUE_SEED = new AtomicLong(System.nanoTime());
    private static final long serialVersionUID = -4257915988930727506L;
    private boolean gausAvailable;
    private long inc;
    private double nextGaus;
    private long state;

    public Random() {
        this(getRandomSeed(), getRandomSeed());
    }

    private static long getRandomSeed() {
        AtomicLong atomicLong;
        long j4;
        long j5;
        do {
            atomicLong = UNIQUE_SEED;
            j4 = atomicLong.get();
            long j6 = (j4 >> 12) ^ j4;
            long j7 = j6 ^ (j6 << 25);
            j5 = (j7 ^ (j7 >> 27)) * 2685821657736338717L;
        } while (!atomicLong.compareAndSet(j4, j5));
        return j5;
    }

    private void setInc(long j4) {
        if (j4 != 0 && j4 % 2 != 0) {
            this.inc = j4;
        } else {
            throw new IllegalArgumentException("Increment may not be 0 or even. Value: " + j4);
        }
    }

    private void setState(long j4) {
        this.state = j4;
    }

    public boolean nextBoolean() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) & INTEGER_MASK) >>> 31) != 0;
    }

    public byte nextByte() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (byte) ((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) >>> 24);
    }

    public void nextBytes(byte[] bArr) {
        for (int i4 = 0; i4 < bArr.length; i4++) {
            long j4 = (this.state * MULT_64) + this.inc;
            this.state = j4;
            bArr[i4] = (byte) ((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) >>> 24);
        }
    }

    public char nextChar() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (char) ((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) >>> 16);
    }

    public double nextDouble() {
        long j4 = this.state * MULT_64;
        long j5 = this.inc;
        long j6 = j4 + j5;
        long j7 = (((j6 >>> 22) ^ j6) >>> ((int) ((j6 >>> 61) + 22))) & INTEGER_MASK;
        long j8 = (j6 * MULT_64) + j5;
        this.state = j8;
        return (((j7 >>> 6) << 27) + (((((j8 >>> 22) ^ j8) >>> ((int) ((j8 >>> 61) + 22))) & INTEGER_MASK) >>> 5)) / DOUBLE_MASK;
    }

    public float nextFloat() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) & INTEGER_MASK) >>> 8) / FLOAT_UNIT;
    }

    public int nextInt() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (int) (((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22)));
    }

    public long nextLong() {
        long j4 = this.state * MULT_64;
        long j5 = this.inc;
        long j6 = j4 + j5;
        long j7 = ((j6 >>> 22) ^ j6) >>> ((int) ((j6 >>> 61) + 22));
        long j8 = (j6 * MULT_64) + j5;
        this.state = j8;
        return (j7 << 32) + ((long) ((int) (((j8 >>> 22) ^ j8) >>> ((int) ((j8 >>> 61) + 22)))));
    }

    public short nextShort() {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        return (short) ((((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22))) >>> 16);
    }

    public void setSeed(long j4, long j5) {
        long j6 = (j5 << 1) | 1;
        this.inc = j6;
        this.state = j6 + j4;
    }

    public Random(long j4, long j5) {
        setSeed(j4, j5);
    }

    public boolean nextBoolean(double d) {
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException("probability must be between 0.0 and 1.0 inclusive.");
        }
        if (d == 0.0d) {
            return false;
        }
        if (d == 1.0d) {
            return true;
        }
        long j4 = this.state * MULT_64;
        long j5 = this.inc;
        long j6 = j4 + j5;
        long j7 = (((j6 >>> 22) ^ j6) >>> ((int) ((j6 >>> 61) + 22))) & INTEGER_MASK;
        long j8 = (j6 * MULT_64) + j5;
        this.state = j8;
        return ((double) (((j7 >>> 6) << 27) + (((((j8 >>> 22) ^ j8) >>> ((int) ((j8 >>> 61) + 22))) & INTEGER_MASK) >>> 5))) / DOUBLE_MASK < d;
    }

    public float nextFloat(boolean z4, boolean z5) {
        float f3;
        while (true) {
            long j4 = this.state * MULT_64;
            long j5 = this.inc;
            long j6 = j4 + j5;
            this.state = j6;
            f3 = (((((j6 >>> 22) ^ j6) >>> ((int) ((j6 >>> 61) + 22))) & INTEGER_MASK) >>> 8) / FLOAT_UNIT;
            if (z5) {
                long j7 = (j6 * MULT_64) + j5;
                this.state = j7;
                if ((((((j7 >>> 22) ^ j7) >>> ((int) ((j7 >>> 61) + 22))) & INTEGER_MASK) >>> 31) != 0) {
                    f3 += 1.0f;
                }
            }
            if (f3 <= 1.0f && (z4 || f3 != 0.0f)) {
                break;
            }
        }
        return f3;
    }

    public int nextInt(int i4) {
        long j4 = (this.state * MULT_64) + this.inc;
        this.state = j4;
        int i5 = ((int) (((j4 >>> 22) ^ j4) >>> ((int) ((j4 >>> 61) + 22)))) >>> 1;
        int i6 = i4 - 1;
        if ((i4 & i6) == 0) {
            return (int) ((((long) i4) * ((long) i5)) >> 31);
        }
        while (true) {
            int i7 = i5 % i4;
            if ((i5 - i7) + i6 >= 0) {
                return i7;
            }
            long j5 = (this.state * MULT_64) + this.inc;
            this.state = j5;
            i5 = ((int) (((j5 >>> 22) ^ j5) >>> ((int) ((j5 >>> 61) + 22)))) >>> 1;
        }
    }

    public double nextDouble(boolean z4, boolean z5) {
        double d;
        while (true) {
            long j4 = this.state * MULT_64;
            long j5 = this.inc;
            long j6 = j4 + j5;
            long j7 = (((j6 >>> 22) ^ j6) >>> ((int) ((j6 >>> 61) + 22))) & INTEGER_MASK;
            long j8 = (j6 * MULT_64) + j5;
            this.state = j8;
            d = (((j7 >>> 6) << 27) + (((((j8 >>> 22) ^ j8) >>> ((int) ((j8 >>> 61) + 22))) & INTEGER_MASK) >>> 5)) / DOUBLE_MASK;
            if (z5) {
                long j9 = (j8 * MULT_64) + j5;
                this.state = j9;
                if ((((((j9 >>> 22) ^ j9) >>> ((int) ((j9 >>> 61) + 22))) & INTEGER_MASK) >>> 31) != 0) {
                    d += 1.0d;
                }
            }
            if (d <= 1.0d && (z4 || d != 0.0d)) {
                break;
            }
        }
        return d;
    }

    public long nextLong(long j4) {
        long j5;
        long j6;
        if (j4 == 0) {
            throw new IllegalArgumentException("n has to be greater than 0");
        }
        do {
            long j7 = this.state * MULT_64;
            long j8 = this.inc;
            long j9 = j7 + j8;
            long j10 = ((j9 >>> 22) ^ j9) >>> ((int) ((j9 >>> 61) + 22));
            long j11 = (j9 * MULT_64) + j8;
            this.state = j11;
            j5 = ((j10 << 32) + ((long) ((int) (((j11 >>> 22) ^ j11) >>> ((int) ((j11 >>> 61) + 22)))))) >>> 1;
            j6 = j5 % j4;
        } while ((j4 - 1) + (j5 - j6) < 0);
        return j6;
    }

    private Random(long j4, long j5, boolean z4) {
        setState(j4);
        setInc(j5);
    }
}
