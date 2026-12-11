package com.ugreen.uikit.dialog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f29672a;

    public G(CharSequence charSequence) {
        this.f29672a = charSequence;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G) && kotlin.jvm.internal.h.b(this.f29672a, ((G) obj).f29672a);
    }

    public final int hashCode() {
        return this.f29672a.hashCode();
    }

    public final String toString() {
        return "Content(text=" + ((Object) this.f29672a) + ")";
    }
}
