package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends e {
    public abstract Random getImpl();

    @Override // kotlin.random.e
    public int nextBits(int i3) {
        return ((-i3) >> 31) & (getImpl().nextInt() >>> (32 - i3));
    }

    @Override // kotlin.random.e
    public boolean nextBoolean() {
        return getImpl().nextBoolean();
    }

    @Override // kotlin.random.e
    public byte[] nextBytes(byte[] array) {
        h.g(array, "array");
        getImpl().nextBytes(array);
        return array;
    }

    @Override // kotlin.random.e
    public double nextDouble() {
        return getImpl().nextDouble();
    }

    @Override // kotlin.random.e
    public float nextFloat() {
        return getImpl().nextFloat();
    }

    @Override // kotlin.random.e
    public int nextInt() {
        return getImpl().nextInt();
    }

    @Override // kotlin.random.e
    public long nextLong() {
        return getImpl().nextLong();
    }

    @Override // kotlin.random.e
    public int nextInt(int i3) {
        return getImpl().nextInt(i3);
    }
}
