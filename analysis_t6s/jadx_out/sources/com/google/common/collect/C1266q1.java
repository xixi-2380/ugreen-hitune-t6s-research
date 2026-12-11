package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1266q1 extends Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1233j3 f21947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21948b = false;

    public C1266q1(int i3) {
        this.f21947a = new C1233j3(i3, 0);
    }

    @Override // com.google.common.collect.Z0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1266q1 a(Object obj) {
        return f(1, obj);
    }

    public C1266q1 e(Object... objArr) {
        for (Object obj : objArr) {
            a(obj);
        }
        return this;
    }

    public C1266q1 f(int i3, Object obj) {
        Objects.requireNonNull(this.f21947a);
        if (i3 == 0) {
            return this;
        }
        if (this.f21948b) {
            C1233j3 c1233j3 = this.f21947a;
            C1233j3 c1233j4 = new C1233j3();
            c1233j4.g(c1233j3.c);
            for (int iC = c1233j3.c(); iC != -1; iC = c1233j3.j(iC)) {
                com.google.common.base.y.k(iC, c1233j3.c);
                c1233j4.l(c1233j3.e(iC), c1233j3.f21890a[iC]);
            }
            this.f21947a = c1233j4;
        }
        this.f21948b = false;
        obj.getClass();
        C1233j3 c1233j5 = this.f21947a;
        c1233j5.l(c1233j5.d(obj) + i3, obj);
        return this;
    }

    @Override // com.google.common.collect.Z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ImmutableMultiset b() {
        Objects.requireNonNull(this.f21947a);
        if (this.f21947a.c == 0) {
            return ImmutableMultiset.of();
        }
        this.f21948b = true;
        return new RegularImmutableMultiset(this.f21947a);
    }
}
