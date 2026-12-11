package com.google.common.reflect;

import com.google.common.collect.C1216g1;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ImmutableMap f22067b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f22068a;

    static {
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        for (Method method : x.class.getMethods()) {
            if (method.getDeclaringClass().equals(x.class)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                c1216g1Builder.g(method.getName(), method);
            }
        }
        f22067b = c1216g1Builder.c();
    }

    public y(x xVar) {
        this.f22068a = xVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        Method method2 = (Method) f22067b.get(name);
        if (method2 == null) {
            throw new UnsupportedOperationException(name);
        }
        try {
            return method2.invoke(this.f22068a, objArr);
        } catch (InvocationTargetException e10) {
            throw e10.getCause();
        }
    }
}
