package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1953c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p095h3.c f33975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p095h3.c f33976b;

    static {
        C1951b c1951b = C1951b.f33965b;
        int i3 = AbstractC1949a.f33962a;
        f33975a = new p095h3.c(c1951b);
        f33976b = new p095h3.c(C1951b.c);
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static final A a(Class jClass) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.h.g(jClass, "jClass");
        p095h3.c cVar = f33975a;
        cVar.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVar.c;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((Function1) cVar.f30783b).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (A) objInvoke;
    }
}
