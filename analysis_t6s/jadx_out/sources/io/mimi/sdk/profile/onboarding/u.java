package io.mimi.sdk.profile.onboarding;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f31835a;

    public u(Uri uri) {
        kotlin.jvm.internal.h.g(uri, "uri");
        this.f31835a = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && kotlin.jvm.internal.h.b(this.f31835a, ((u) obj).f31835a);
    }

    public final int hashCode() {
        return this.f31835a.hashCode();
    }

    public final String toString() {
        return "Loaded(uri=" + this.f31835a + ')';
    }
}
