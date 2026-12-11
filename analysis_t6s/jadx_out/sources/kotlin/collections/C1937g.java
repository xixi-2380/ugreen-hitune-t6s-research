package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.collections.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1937g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1938h f33851a;

    public C1937g(AbstractC1938h abstractC1938h) {
        this.f33851a = abstractC1938h;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f33851a.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.f33851a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new androidx.compose.ui.graphics.vector.t(this.f33851a.a().iterator(), 1);
    }
}
