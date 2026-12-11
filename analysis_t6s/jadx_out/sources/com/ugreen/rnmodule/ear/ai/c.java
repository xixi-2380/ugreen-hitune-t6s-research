package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29444b;

    public c(int i3, String str) {
        this.f29443a = i3;
        this.f29444b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f29443a == cVar.f29443a && kotlin.jvm.internal.h.b(this.f29444b, cVar.f29444b);
    }

    public final int hashCode() {
        return this.f29444b.hashCode() + (Integer.hashCode(this.f29443a) * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.g("AiChatRecognize(index=", this.f29443a, ", text=", this.f29444b, ")");
    }
}
