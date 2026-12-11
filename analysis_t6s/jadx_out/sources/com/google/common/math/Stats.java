package com.google.common.math;

import com.google.common.base.y;
import com.google.common.reflect.x;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public Stats(long j, double d10, double d11, double d12, double d13) {
        this.count = j;
        this.mean = d10;
        this.sumOfSquaresOfDeltas = d11;
        this.min = d12;
        this.max = d13;
    }

    public static Stats fromByteArray(byte[] bArr) {
        bArr.getClass();
        y.d(40, bArr.length, "Expected Stats.BYTES = %s remaining , got %s", bArr.length == 40);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    public static Stats of(Iterable<? extends Number> iterable) {
        double dK;
        double d10;
        Iterator<? extends Number> it = iterable.iterator();
        double d11 = 0.0d;
        double d12 = 0.0d;
        double dMax = Double.NaN;
        long j = 0;
        double d13 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j != 0) {
                j++;
                if (com.google.common.primitives.a.k(dDoubleValue) && com.google.common.primitives.a.k(d11)) {
                    double d14 = dDoubleValue - d11;
                    dK = (d14 / j) + d11;
                    d10 = ((dDoubleValue - dK) * d14) + d12;
                } else {
                    dK = F0.a.k(d11, dDoubleValue);
                    d10 = Double.NaN;
                }
                double dMin = Math.min(d13, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d13 = dMin;
                d12 = d10;
                d11 = dK;
            } else if (com.google.common.primitives.a.k(dDoubleValue)) {
                dMax = dDoubleValue;
                d11 = dMax;
                d13 = d11;
                j = 1;
            } else {
                dMax = dDoubleValue;
                d11 = dMax;
                d13 = d11;
                j = 1;
                d12 = Double.NaN;
            }
        }
        return new Stats(j, d11, d12, d13, dMax);
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        y.d(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public long count() {
        return this.count;
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max)});
    }

    public double max() {
        y.r(this.count != 0);
        return this.max;
    }

    public double mean() {
        y.r(this.count != 0);
        return this.mean;
    }

    public double min() {
        y.r(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        y.r(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        double d10 = this.sumOfSquaresOfDeltas;
        y.f(!Double.isNaN(d10));
        return Math.max(d10, 0.0d) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        y.r(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        double d10 = this.sumOfSquaresOfDeltas;
        y.f(!Double.isNaN(d10));
        return Math.max(d10, 0.0d) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            x xVarC = y.C(this);
            xVarC.k(this.count, "count");
            return xVarC.toString();
        }
        x xVarC2 = y.C(this);
        xVarC2.k(this.count, "count");
        xVarC2.m("mean", String.valueOf(this.mean));
        xVarC2.m("populationStandardDeviation", String.valueOf(populationStandardDeviation()));
        xVarC2.m("min", String.valueOf(this.min));
        xVarC2.m("max", String.valueOf(this.max));
        return xVarC2.toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        y.d(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterator<? extends Number> it) {
        y.f(it.hasNext());
        double dDoubleValue = it.next().doubleValue();
        long j = 1;
        while (it.hasNext()) {
            double dDoubleValue2 = it.next().doubleValue();
            j++;
            dDoubleValue = (com.google.common.primitives.a.k(dDoubleValue2) && com.google.common.primitives.a.k(dDoubleValue)) ? ((dDoubleValue2 - dDoubleValue) / j) + dDoubleValue : F0.a.k(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static double meanOf(double... dArr) {
        y.f(dArr.length > 0);
        double dK = dArr[0];
        for (int i3 = 1; i3 < dArr.length; i3++) {
            double d10 = dArr[i3];
            dK = (com.google.common.primitives.a.k(d10) && com.google.common.primitives.a.k(dK)) ? ((d10 - dK) / ((double) (i3 + 1))) + dK : F0.a.k(dK, d10);
        }
        return dK;
    }

    public static Stats of(Iterator<? extends Number> it) {
        double dK;
        double d10;
        double d11 = 0.0d;
        double d12 = 0.0d;
        double dMax = Double.NaN;
        long j = 0;
        double d13 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j == 0) {
                if (com.google.common.primitives.a.k(dDoubleValue)) {
                    dMax = dDoubleValue;
                    d11 = dMax;
                    d13 = d11;
                    j = 1;
                } else {
                    dMax = dDoubleValue;
                    d11 = dMax;
                    d13 = d11;
                    j = 1;
                    d12 = Double.NaN;
                }
            } else {
                j++;
                if (com.google.common.primitives.a.k(dDoubleValue) && com.google.common.primitives.a.k(d11)) {
                    double d14 = dDoubleValue - d11;
                    dK = (d14 / j) + d11;
                    d10 = ((dDoubleValue - dK) * d14) + d12;
                } else {
                    dK = F0.a.k(d11, dDoubleValue);
                    d10 = Double.NaN;
                }
                double dMin = Math.min(d13, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d13 = dMin;
                d12 = d10;
                d11 = dK;
            }
        }
        return new Stats(j, d11, d12, d13, dMax);
    }

    public static double meanOf(int... iArr) {
        y.f(iArr.length > 0);
        double dK = iArr[0];
        for (int i3 = 1; i3 < iArr.length; i3++) {
            double d10 = iArr[i3];
            dK = (com.google.common.primitives.a.k(d10) && com.google.common.primitives.a.k(dK)) ? ((d10 - dK) / ((double) (i3 + 1))) + dK : F0.a.k(dK, d10);
        }
        return dK;
    }

    public static Stats of(double... dArr) {
        double dK;
        double d10;
        double[] dArr2 = dArr;
        int length = dArr2.length;
        int i3 = 0;
        double d11 = 0.0d;
        double d12 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i3 < length) {
            double d13 = dArr2[i3];
            if (j == 0) {
                if (com.google.common.primitives.a.k(d13)) {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                    d12 = Double.NaN;
                }
            } else {
                j++;
                if (com.google.common.primitives.a.k(d13) && com.google.common.primitives.a.k(d11)) {
                    double d14 = d13 - d11;
                    dK = (d14 / j) + d11;
                    d10 = ((d13 - dK) * d14) + d12;
                } else {
                    dK = F0.a.k(d11, d13);
                    d10 = Double.NaN;
                }
                dMin = Math.min(dMin, d13);
                dMax = Math.max(dMax, d13);
                d12 = d10;
                d11 = dK;
            }
            i3++;
            dArr2 = dArr;
            length = length;
        }
        return new Stats(j, d11, d12, dMin, dMax);
    }

    public static double meanOf(long... jArr) {
        y.f(jArr.length > 0);
        double dK = jArr[0];
        for (int i3 = 1; i3 < jArr.length; i3++) {
            double d10 = jArr[i3];
            dK = (com.google.common.primitives.a.k(d10) && com.google.common.primitives.a.k(dK)) ? ((d10 - dK) / ((double) (i3 + 1))) + dK : F0.a.k(dK, d10);
        }
        return dK;
    }

    public static Stats of(int... iArr) {
        double dK;
        double d10;
        int[] iArr2 = iArr;
        int length = iArr2.length;
        int i3 = 0;
        double d11 = 0.0d;
        double d12 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i3 < length) {
            double d13 = iArr2[i3];
            if (j == 0) {
                if (com.google.common.primitives.a.k(d13)) {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                    d12 = Double.NaN;
                }
            } else {
                j++;
                if (com.google.common.primitives.a.k(d13) && com.google.common.primitives.a.k(d11)) {
                    double d14 = d13 - d11;
                    dK = (d14 / j) + d11;
                    d10 = ((d13 - dK) * d14) + d12;
                } else {
                    dK = F0.a.k(d11, d13);
                    d10 = Double.NaN;
                }
                dMin = Math.min(dMin, d13);
                dMax = Math.max(dMax, d13);
                d12 = d10;
                d11 = dK;
            }
            i3++;
            iArr2 = iArr;
            length = length;
        }
        return new Stats(j, d11, d12, dMin, dMax);
    }

    public static Stats of(long... jArr) {
        double dK;
        double d10;
        long[] jArr2 = jArr;
        int length = jArr2.length;
        int i3 = 0;
        double d11 = 0.0d;
        double d12 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i3 < length) {
            double d13 = jArr2[i3];
            if (j == 0) {
                if (com.google.common.primitives.a.k(d13)) {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d13;
                    dMin = dMax;
                    d11 = dMin;
                    j = 1;
                    d12 = Double.NaN;
                }
            } else {
                j++;
                if (com.google.common.primitives.a.k(d13) && com.google.common.primitives.a.k(d11)) {
                    double d14 = d13 - d11;
                    dK = (d14 / j) + d11;
                    d10 = ((d13 - dK) * d14) + d12;
                } else {
                    dK = F0.a.k(d11, d13);
                    d10 = Double.NaN;
                }
                dMin = Math.min(dMin, d13);
                dMax = Math.max(dMax, d13);
                d12 = d10;
                d11 = dK;
            }
            i3++;
            jArr2 = jArr;
            length = length;
        }
        return new Stats(j, d11, d12, dMin, dMax);
    }
}
