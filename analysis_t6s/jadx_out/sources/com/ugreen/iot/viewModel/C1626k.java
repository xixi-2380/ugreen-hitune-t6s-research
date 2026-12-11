package com.ugreen.iot.viewModel;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1626k extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29242b;
    public final long c;

    public C1626k(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29242b = savedStateHandle;
        this.c = 60000L;
    }

    public final long i() {
        Long l3 = (Long) this.f29242b.b("key_code_sent_at_ms");
        if (l3 != null) {
            return l3.longValue();
        }
        return 0L;
    }
}
