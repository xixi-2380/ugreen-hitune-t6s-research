package io.mimi.sdk.core.internal.analytics;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31355b;

    public f(String str, String str2) {
        this.f31354a = str;
        this.f31355b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f31354a, fVar.f31354a) && kotlin.jvm.internal.h.b(this.f31355b, fVar.f31355b);
    }

    public final int hashCode() {
        return this.f31355b.hashCode() + (this.f31354a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AppInfo(appName=");
        sb2.append(this.f31354a);
        sb2.append(", packageName=");
        return o.t(sb2, this.f31355b, ')');
    }
}
