package com.squareup.moshi;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.squareup.moshi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1380b extends C {
    public final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Class f25978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AccessibleObject f25979m;

    public C1380b(Constructor constructor, Class cls) {
        this.f25979m = constructor;
        this.f25978l = cls;
    }

    @Override // com.squareup.moshi.C
    public final Object e() {
        switch (this.k) {
            case 0:
                return ((Constructor) this.f25979m).newInstance(null);
            default:
                return ((Method) this.f25979m).invoke(null, this.f25978l, Object.class);
        }
    }

    public final String toString() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.f25978l.getName();
    }

    public C1380b(Method method, Class cls) {
        this.f25979m = method;
        this.f25978l = cls;
    }
}
