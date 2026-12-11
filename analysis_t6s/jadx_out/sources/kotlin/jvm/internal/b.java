package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f33890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33891b;

    public b(long[] array) {
        h.g(array, "array");
        this.f33890a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33891b < this.f33890a.length;
    }

    @Override // kotlin.collections.D
    public final long nextLong() {
        try {
            long[] jArr = this.f33890a;
            int i3 = this.f33891b;
            this.f33891b = i3 + 1;
            return jArr[i3];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f33891b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
