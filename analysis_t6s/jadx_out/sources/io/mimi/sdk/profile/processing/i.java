package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31887a;

    public i(String str) {
        this.f31887a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.h.b(this.f31887a, ((i) obj).f31887a);
    }

    public final int hashCode() {
        String str = this.f31887a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("PresetParameterChanged(payload="), this.f31887a, ')');
    }
}
