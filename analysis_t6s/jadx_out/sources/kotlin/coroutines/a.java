package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f33863a;

    public a(g key) {
        kotlin.jvm.internal.h.g(key, "key");
        this.f33863a = key;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public f get(g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlin.coroutines.f
    public final g getKey() {
        return this.f33863a;
    }

    @Override // kotlin.coroutines.h
    public h minusKey(g gVar) {
        return G2.a.D(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final h plus(h hVar) {
        return G2.a.H(hVar, this);
    }
}
