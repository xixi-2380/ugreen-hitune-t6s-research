package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f33888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33889b;

    public a(int[] array) {
        h.g(array, "array");
        this.f33888a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33889b < this.f33888a.length;
    }

    @Override // kotlin.collections.C
    public final int nextInt() {
        try {
            int[] iArr = this.f33888a;
            int i3 = this.f33889b;
            this.f33889b = i3 + 1;
            return iArr[i3];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f33889b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
