package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34987b;
    public final Function1 c;

    public h(j jVar, boolean z10, Function1 predicate) {
        kotlin.jvm.internal.h.g(predicate, "predicate");
        this.f34986a = jVar;
        this.f34987b = z10;
        this.c = predicate;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new f(this);
    }
}
