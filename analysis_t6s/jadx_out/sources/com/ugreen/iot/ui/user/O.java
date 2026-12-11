package com.ugreen.iot.ui.user;

import com.ugreen.iot.viewModel.C1611c0;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1635t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements androidx.p011lifecycle.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28921b;

    public /* synthetic */ O(Object obj, int i3) {
        this.f28920a = i3;
        this.f28921b = obj;
    }

    @Override // androidx.p011lifecycle.k0
    public final androidx.p011lifecycle.i0 b(Class cls) {
        switch (this.f28920a) {
            case 0:
                if (cls.isAssignableFrom(C1617f0.class)) {
                    return new C1617f0((com.ugreen.iot.repository.r) this.f28921b, p087g9.c.f30625a.e());
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            case 1:
                if (cls.isAssignableFrom(C1635t.class)) {
                    return new C1635t((com.ugreen.iot.repository.r) this.f28921b);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            default:
                if (cls.isAssignableFrom(C1611c0.class)) {
                    return new C1611c0((com.ugreen.care.domain.repo.h) this.f28921b);
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }
}
