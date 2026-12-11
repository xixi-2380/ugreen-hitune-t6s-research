package androidx.compose.ui.platform;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.platform.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0830s0 implements androidx.compose.ui.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0674e0 f12058a = C0663c.H(1.0f);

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
        return this.f12058a.k();
    }
}
