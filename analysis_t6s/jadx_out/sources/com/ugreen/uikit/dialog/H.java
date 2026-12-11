package com.ugreen.uikit.dialog;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f29673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29674b;
    public final boolean c;

    public H(A item, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(item, "item");
        this.f29673a = item;
        this.f29674b = z10;
        this.c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return kotlin.jvm.internal.h.b(this.f29673a, h10.f29673a) && this.f29674b == h10.f29674b && this.c == h10.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f29673a.hashCode() * 31, 31, this.f29674b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Item(item=");
        sb2.append(this.f29673a);
        sb2.append(", selected=");
        sb2.append(this.f29674b);
        sb2.append(", dividerVisible=");
        return AbstractC1141j.q(sb2, this.c, ")");
    }
}
