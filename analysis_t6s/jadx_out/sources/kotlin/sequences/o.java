package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements j, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34995a;

    public o(j jVar) {
        this.f34995a = jVar;
    }

    @Override // kotlin.sequences.e
    public final j a(int i3) {
        return i3 >= 10 ? g.f34985a : new n(this.f34995a, i3, 10);
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new B(this);
    }

    @Override // kotlin.sequences.e
    public final j take() {
        return this;
    }
}
