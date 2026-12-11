package com.ugreen.track;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29645a;

    public b(String str) {
        this.f29645a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f29645a, ((b) obj).f29645a);
    }

    public final int hashCode() {
        String str = this.f29645a;
        return (str == null ? 0 : str.hashCode()) * 961;
    }

    public final String toString() {
        return o.C("ConnectTrackOptions(productModel=", this.f29645a, ", firmwareVersion=null, connectType=null)");
    }

    public /* synthetic */ b(String str, int i3) {
        this((i3 & 1) != 0 ? null : str);
    }
}
