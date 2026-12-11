package p119ic;

import java.util.NoSuchElementException;
import kotlin.collections.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31156b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31157d;

    public h(int i3, int i10, int i11) {
        this.f31155a = i11;
        this.f31156b = i10;
        boolean z10 = false;
        if (i11 <= 0 ? i3 >= i10 : i3 <= i10) {
            z10 = true;
        }
        this.c = z10;
        this.f31157d = z10 ? i3 : i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // kotlin.collections.C
    public final int nextInt() {
        int i3 = this.f31157d;
        if (i3 != this.f31156b) {
            this.f31157d = this.f31155a + i3;
            return i3;
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return i3;
    }
}
