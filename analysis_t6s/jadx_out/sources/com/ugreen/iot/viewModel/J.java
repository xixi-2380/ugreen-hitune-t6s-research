package com.ugreen.iot.viewModel;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29143a;

    public J(List updatedAgreementKeys) {
        kotlin.jvm.internal.h.g(updatedAgreementKeys, "updatedAgreementKeys");
        this.f29143a = updatedAgreementKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J) && kotlin.jvm.internal.h.b(this.f29143a, ((J) obj).f29143a);
    }

    public final int hashCode() {
        return this.f29143a.hashCode();
    }

    public final String toString() {
        return "WaitingAgreementDialog(updatedAgreementKeys=" + this.f29143a + ")";
    }
}
