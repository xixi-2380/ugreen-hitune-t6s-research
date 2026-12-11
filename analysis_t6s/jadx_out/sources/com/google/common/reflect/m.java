package com.google.common.reflect;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type[] f22056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22057b;

    public m(Type[] typeArr, boolean z10) {
        this.f22056a = typeArr;
        this.f22057b = z10;
    }

    public final boolean a(Type type) {
        Type[] typeArr = this.f22056a;
        int length = typeArr.length;
        int i3 = 0;
        while (true) {
            boolean z10 = this.f22057b;
            if (i3 >= length) {
                return !z10;
            }
            if (TypeToken.of(typeArr[i3]).isSubtypeOf(type) == z10) {
                return z10;
            }
            i3++;
        }
    }
}
