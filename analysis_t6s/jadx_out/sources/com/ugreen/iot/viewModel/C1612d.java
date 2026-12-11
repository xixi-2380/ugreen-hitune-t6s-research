package com.ugreen.iot.viewModel;

import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1612d implements InterfaceC1614e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29199a;

    public C1612d(List updatedAgreementKeys) {
        kotlin.jvm.internal.h.g(updatedAgreementKeys, "updatedAgreementKeys");
        this.f29199a = updatedAgreementKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1612d) && kotlin.jvm.internal.h.b(this.f29199a, ((C1612d) obj).f29199a);
    }

    public final int hashCode() {
        return this.f29199a.hashCode();
    }

    public final String toString() {
        return "UpdateRequired(updatedAgreementKeys=" + this.f29199a + ")";
    }
}
