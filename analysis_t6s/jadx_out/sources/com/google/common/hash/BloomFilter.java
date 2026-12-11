package com.google.common.hash;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class BloomFilter<T> implements com.google.common.base.w, Serializable {
    private static final long serialVersionUID = 912559;
    private final e bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = e.e(((BloomFilter) bloomFilter).bits.f22004a);
            this.numHashFunctions = ((BloomFilter) bloomFilter).numHashFunctions;
            this.funnel = ((BloomFilter) bloomFilter).funnel;
            this.strategy = ((BloomFilter) bloomFilter).strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new e(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface Strategy extends Serializable {
        <T> boolean mightContain(T t3, Funnel<? super T> funnel, int i3, e eVar);

        int ordinal();

        <T> boolean put(T t3, Funnel<? super T> funnel, int i3, e eVar);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i3, double d10) {
        return create(funnel, i3, d10);
    }

    public static long optimalNumOfBits(long j, double d10) {
        if (d10 == 0.0d) {
            d10 = Double.MIN_VALUE;
        }
        return (long) ((Math.log(d10) * (-j)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    public static int optimalNumOfHashFunctions(long j, long j2) {
        return Math.max(1, (int) Math.round(Math.log(2.0d) * (j2 / j)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream inputStream, Funnel<? super T> funnel) throws IOException {
        int i3;
        int i10;
        com.google.common.base.y.l(inputStream, "InputStream");
        com.google.common.base.y.l(funnel, "Funnel");
        int i11 = -1;
        try {
            try {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                byte b10 = dataInputStream.readByte();
                try {
                    i10 = dataInputStream.readByte() & 255;
                    try {
                        i11 = dataInputStream.readInt();
                        BloomFilterStrategies bloomFilterStrategies = BloomFilterStrategies.values()[b10];
                        e eVar = new e(ve.a.t(i11));
                        for (int i12 = 0; i12 < i11; i12++) {
                            eVar.c(i12, dataInputStream.readLong());
                        }
                        return new BloomFilter<>(eVar, i10, funnel, bloomFilterStrategies);
                    } catch (Exception e10) {
                        e = e10;
                        int i13 = i11;
                        i11 = b10;
                        i3 = i13;
                        StringBuilder sbL = androidx.media3.common.d.l(i11, i10, "Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ", " numHashFunctions: ", " dataLength: ");
                        sbL.append(i3);
                        throw new IOException(sbL.toString(), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    i10 = -1;
                    i11 = b10;
                    i3 = -1;
                }
            } catch (IOException e12) {
                throw e12;
            }
        } catch (Exception e13) {
            e = e13;
            i3 = -1;
            i10 = -1;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.w
    @Deprecated
    public boolean apply(T t3) {
        return mightContain(t3);
    }

    public long approximateElementCount() {
        double dA = this.bits.a();
        return com.google.common.math.b.b(((-Math.log1p(-(this.bits.f22005b.sum() / dA))) * dA) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    public long bitSize() {
        return this.bits.a();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(new e(e.e(this.bits.f22004a)), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BloomFilter) {
            BloomFilter bloomFilter = (BloomFilter) obj;
            if (this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy)) {
                return true;
            }
        }
        return false;
    }

    public double expectedFpp() {
        return Math.pow(this.bits.f22005b.sum() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits});
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public boolean mightContain(T t3) {
        return this.strategy.mightContain(t3, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T t3) {
        return this.strategy.put(t3, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        com.google.common.base.y.g(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i3 = this.numHashFunctions;
        int i10 = bloomFilter.numHashFunctions;
        com.google.common.base.y.d(i3, i10, "BloomFilters must have the same number of hash functions (%s != %s)", i3 == i10);
        boolean z10 = bitSize() == bloomFilter.bitSize();
        long jBitSize = bitSize();
        long jBitSize2 = bloomFilter.bitSize();
        if (!z10) {
            throw new IllegalArgumentException(com.google.common.base.y.y("BloomFilters must have the same size underlying bit arrays (%s != %s)", Long.valueOf(jBitSize), Long.valueOf(jBitSize2)));
        }
        com.google.common.base.y.j(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        com.google.common.base.y.j(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        e eVar = this.bits;
        e eVar2 = bloomFilter.bits;
        AtomicLongArray atomicLongArray = eVar.f22004a;
        int length = atomicLongArray.length();
        AtomicLongArray atomicLongArray2 = eVar2.f22004a;
        com.google.common.base.y.d(atomicLongArray.length(), atomicLongArray2.length(), "BitArrays must be of equal length (%s != %s)", length == atomicLongArray2.length());
        for (int i11 = 0; i11 < atomicLongArray.length(); i11++) {
            eVar.c(i11, atomicLongArray2.get(i11));
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        long jOrdinal = this.strategy.ordinal();
        byte b10 = (byte) jOrdinal;
        com.google.common.base.y.h(((long) b10) == jOrdinal, "Out of range: %s", jOrdinal);
        dataOutputStream.writeByte(b10);
        long j = this.numHashFunctions;
        com.google.common.base.y.h((j >> 8) == 0, "out of range: %s", j);
        dataOutputStream.writeByte((byte) j);
        dataOutputStream.writeInt(this.bits.f22004a.length());
        for (int i3 = 0; i3 < this.bits.f22004a.length(); i3++) {
            dataOutputStream.writeLong(this.bits.f22004a.get(i3));
        }
    }

    private BloomFilter(e eVar, int i3, Funnel<? super T> funnel, Strategy strategy) {
        com.google.common.base.y.e(i3, "numHashFunctions (%s) must be > 0", i3 > 0);
        com.google.common.base.y.e(i3, "numHashFunctions (%s) must be <= 255", i3 <= 255);
        eVar.getClass();
        this.bits = eVar;
        this.numHashFunctions = i3;
        funnel.getClass();
        this.funnel = funnel;
        strategy.getClass();
        this.strategy = strategy;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d10) {
        return create(funnel, j, d10, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i3) {
        return create(funnel, i3);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j) {
        return create(funnel, j, 0.03d);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d10, Strategy strategy) {
        funnel.getClass();
        com.google.common.base.y.h(j >= 0, "Expected insertions (%s) must be >= 0", j);
        com.google.common.base.y.i(d10 > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d10));
        com.google.common.base.y.i(d10 < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d10));
        strategy.getClass();
        if (j == 0) {
            j = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j, d10);
        try {
            return new BloomFilter<>(new e(jOptimalNumOfBits), optimalNumOfHashFunctions(j, jOptimalNumOfBits), funnel, strategy);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.j(jOptimalNumOfBits, "Could not create BloomFilter of ", " bits"), e10);
        }
    }
}
