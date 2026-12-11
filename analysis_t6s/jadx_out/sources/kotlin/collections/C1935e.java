package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: renamed from: kotlin.collections.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1935e extends AbstractC1936f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1936f f33849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33850b;
    public final int c;

    public C1935e(AbstractC1936f abstractC1936f, int i3, int i10) {
        this.f33849a = abstractC1936f;
        this.f33850b = i3;
        C1933c c1933c = AbstractC1936f.Companion;
        int size = abstractC1936f.size();
        c1933c.getClass();
        C1933c.d(i3, i10, size);
        this.c = i10 - i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC1936f.Companion.getClass();
        C1933c.b(i3, this.c);
        return this.f33849a.get(this.f33850b + i3);
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.c;
    }
}
