package androidx.room;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements kotlin.coroutines.f {
    public static final b3.s c = new b3.s(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f13590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f13591b = new AtomicInteger(0);

    public D(kotlin.coroutines.d dVar) {
        this.f13590a = dVar;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.g getKey() {
        return c;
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
