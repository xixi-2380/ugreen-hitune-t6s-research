package com.ugreen.iot.ui.dev;

import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.k0;
import com.ugreen.iot.viewModel.x0;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1567f implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.iot.repository.q f28541b;
    public final com.ugreen.care.domain.repo.k c;

    public /* synthetic */ C1567f(com.ugreen.iot.repository.q qVar, com.ugreen.care.domain.repo.k kVar, int i3) {
        this.f28540a = i3;
        this.f28541b = qVar;
        this.c = kVar;
    }

    @Override // androidx.p011lifecycle.k0
    public final i0 b(Class cls) {
        switch (this.f28540a) {
            case 0:
                if (!cls.isAssignableFrom(x0.class)) {
                    throw new IllegalArgumentException("Unknown ViewModel class");
                }
                com.ugreen.care.domain.repo.k kVar = this.c;
                return new x0(this.f28541b, kVar, new com.ugreen.care.repo.device.setup.b(kVar));
            default:
                if (!cls.isAssignableFrom(x0.class)) {
                    throw new IllegalArgumentException("Unknown ViewModel class");
                }
                com.ugreen.care.domain.repo.k kVar2 = this.c;
                return new x0(this.f28541b, kVar2, new com.ugreen.care.repo.device.setup.b(kVar2));
        }
    }
}
