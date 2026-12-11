package androidx.compose.material3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z2 implements androidx.compose.ui.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0540a3 f10086a;

    public Z2(C0540a3 c0540a3) {
        this.f10086a = c0540a3;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return G2.a.D(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return G2.a.H(hVar, this);
    }

    @Override // androidx.compose.ui.q
    public final float v() {
        return this.f10086a.f10103g;
    }
}
