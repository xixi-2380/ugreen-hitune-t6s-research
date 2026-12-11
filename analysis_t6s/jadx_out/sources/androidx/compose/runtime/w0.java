package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f10991a = new w0();

    @Override // androidx.compose.runtime.U
    public final Object B(Function1 function1, Continuation continuation) {
        Zc.e eVar = kotlinx.coroutines.L.f35054a;
        return kotlinx.coroutines.D.N(kotlinx.coroutines.internal.m.f35302a, new SdkStubsFallbackFrameClock$withFrameNanos$2(function1, null), continuation);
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
}
