package p129jc;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f33614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f33615b;
    public final Class c;

    public y(Method method, List list) {
        this.f33614a = method;
        this.f33615b = list;
        Class<?> returnType = method.getReturnType();
        h.f(returnType, "getReturnType(...)");
        this.c = returnType;
    }

    @Override // p129jc.f
    public final List a() {
        return this.f33615b;
    }

    @Override // p129jc.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        return this.c;
    }
}
