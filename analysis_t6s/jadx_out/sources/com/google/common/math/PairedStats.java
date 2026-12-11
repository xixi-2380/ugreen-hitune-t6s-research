package com.google.common.math;

import com.google.common.base.y;
import com.google.common.reflect.x;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class PairedStats implements Serializable {
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    public PairedStats(Stats stats, Stats stats2, double d10) {
        this.xStats = stats;
        this.yStats = stats2;
        this.sumOfProductsOfDeltas = d10;
    }

    private static double ensureInUnitRange(double d10) {
        if (d10 >= 1.0d) {
            return 1.0d;
        }
        if (d10 <= -1.0d) {
            return -1.0d;
        }
        return d10;
    }

    private static double ensurePositive(double d10) {
        if (d10 > 0.0d) {
            return d10;
        }
        return Double.MIN_VALUE;
    }

    public static PairedStats fromByteArray(byte[] bArr) {
        bArr.getClass();
        y.d(BYTES, bArr.length, "Expected PairedStats.BYTES = %s, got %s", bArr.length == BYTES);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(byteBufferOrder), Stats.readFrom(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public long count() {
        return this.xStats.count();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.xStats.equals(pairedStats.xStats) && this.yStats.equals(pairedStats.yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(pairedStats.sumOfProductsOfDeltas);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas)});
    }

    public g leastSquaresFit() {
        boolean z10 = false;
        y.r(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return d.f22030a;
        }
        double dSumOfSquaresOfDeltas = this.xStats.sumOfSquaresOfDeltas();
        if (dSumOfSquaresOfDeltas <= 0.0d) {
            y.r(this.yStats.sumOfSquaresOfDeltas() > 0.0d);
            double dMean = this.xStats.mean();
            y.f(kotlin.reflect.full.a.F(dMean));
            return new f(dMean);
        }
        if (this.yStats.sumOfSquaresOfDeltas() <= 0.0d) {
            double dMean2 = this.yStats.mean();
            y.f(kotlin.reflect.full.a.F(dMean2));
            return new e(0.0d, dMean2);
        }
        double dMean3 = this.xStats.mean();
        double dMean4 = this.yStats.mean();
        if (kotlin.reflect.full.a.F(dMean3) && kotlin.reflect.full.a.F(dMean4)) {
            z10 = true;
        }
        y.f(z10);
        double d10 = this.sumOfProductsOfDeltas / dSumOfSquaresOfDeltas;
        y.f(true ^ Double.isNaN(d10));
        return kotlin.reflect.full.a.F(d10) ? new e(d10, dMean4 - (dMean3 * d10)) : new f(dMean3);
    }

    public double pearsonsCorrelationCoefficient() {
        y.r(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return Double.NaN;
        }
        double dSumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
        double dSumOfSquaresOfDeltas2 = yStats().sumOfSquaresOfDeltas();
        y.r(dSumOfSquaresOfDeltas > 0.0d);
        y.r(dSumOfSquaresOfDeltas2 > 0.0d);
        return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(ensurePositive(dSumOfSquaresOfDeltas * dSumOfSquaresOfDeltas2)));
    }

    public double populationCovariance() {
        y.r(count() != 0);
        return this.sumOfProductsOfDeltas / count();
    }

    public double sampleCovariance() {
        y.r(count() > 1);
        return this.sumOfProductsOfDeltas / (count() - 1);
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(BYTES).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(byteBufferOrder);
        this.yStats.writeTo(byteBufferOrder);
        byteBufferOrder.putDouble(this.sumOfProductsOfDeltas);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            x xVarC = y.C(this);
            xVarC.l(this.xStats, "xStats");
            xVarC.l(this.yStats, "yStats");
            return xVarC.toString();
        }
        x xVarC2 = y.C(this);
        xVarC2.l(this.xStats, "xStats");
        xVarC2.l(this.yStats, "yStats");
        xVarC2.m("populationCovariance", String.valueOf(populationCovariance()));
        return xVarC2.toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}
