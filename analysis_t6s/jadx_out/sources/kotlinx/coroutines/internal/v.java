package kotlinx.coroutines.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f35311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f35312b;
    public final w c;

    public v(Integer num, ThreadLocal threadLocal) {
        this.f35311a = num;
        this.f35312b = threadLocal;
        this.c = new w(threadLocal);
    }

    public final void b(Object obj) {
        this.f35312b.set(obj);
    }

    @Override // kotlinx.coroutines.z0
    public final Object b0(kotlin.coroutines.h hVar) {
        ThreadLocal threadLocal = this.f35312b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f35311a);
        return obj;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        if (this.c.equals(gVar)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.g getKey() {
        return this.c;
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return this.c.equals(gVar) ? EmptyCoroutineContext.INSTANCE : this;
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return G2.a.H(hVar, this);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f35311a + ", threadLocal = " + this.f35312b + ')';
    }
}
