package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Y0 extends Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f21782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21783b;
    public boolean c;

    public Y0(int i3) {
        AbstractC1187a2.o(i3, "initialCapacity");
        this.f21782a = new Object[i3];
        this.f21783b = 0;
    }

    public final void d(Object obj) {
        obj.getClass();
        f(1);
        Object[] objArr = this.f21782a;
        int i3 = this.f21783b;
        this.f21783b = i3 + 1;
        objArr[i3] = obj;
    }

    public final void e(Object[] objArr, int i3) {
        AbstractC1187a2.m(objArr, i3);
        f(i3);
        System.arraycopy(objArr, 0, this.f21782a, this.f21783b, i3);
        this.f21783b += i3;
    }

    public final void f(int i3) {
        Object[] objArr = this.f21782a;
        int iC = Z0.c(objArr.length, this.f21783b + i3);
        if (iC > objArr.length || this.c) {
            this.f21782a = Arrays.copyOf(this.f21782a, iC);
            this.c = false;
        }
    }
}
