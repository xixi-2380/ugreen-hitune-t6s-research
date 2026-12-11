package io.mimi.sdk.core.internal.processing.recommendation.detection;

import io.mimi.sdk.core.model.MimiUser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.ugreen.unisdk.h6magic.custom.ota.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31483d;

    public i(MimiUser mimiUser) {
        this.f31483d = mimiUser;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.h.b(this.f31483d, ((i) obj).f31483d);
    }

    public final int hashCode() {
        Object obj = this.f31483d;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.r(new StringBuilder("Some(value="), this.f31483d, ')');
    }
}
