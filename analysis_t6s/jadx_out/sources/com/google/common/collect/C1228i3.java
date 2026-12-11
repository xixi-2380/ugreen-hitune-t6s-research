package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1228i3 extends AbstractC1213f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21882b;
    public final /* synthetic */ C1233j3 c;

    public C1228i3(C1233j3 c1233j3, int i3) {
        this.c = c1233j3;
        this.f21881a = c1233j3.f21890a[i3];
        this.f21882b = i3;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final int getCount() {
        int i3 = this.f21882b;
        Object obj = this.f21881a;
        C1233j3 c1233j3 = this.c;
        if (i3 == -1 || i3 >= c1233j3.c || !com.google.common.base.y.u(obj, c1233j3.f21890a[i3])) {
            this.f21882b = c1233j3.f(obj);
        }
        int i10 = this.f21882b;
        if (i10 == -1) {
            return 0;
        }
        return c1233j3.f21891b[i10];
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final Object getElement() {
        return this.f21881a;
    }
}
