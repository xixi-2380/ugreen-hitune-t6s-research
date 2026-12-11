package A;

import java.util.Iterator;
import kotlin.collections.AbstractC1939i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC1939i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f26a;

    public j(e eVar) {
        this.f26a = eVar;
    }

    @Override // kotlin.collections.AbstractC1939i
    public final int a() {
        return this.f26a.d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f26a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f26a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        p[] pVarArr = new p[8];
        for (int i3 = 0; i3 < 8; i3++) {
            pVarArr[i3] = new q(2);
        }
        return new i(this.f26a, pVarArr);
    }
}
