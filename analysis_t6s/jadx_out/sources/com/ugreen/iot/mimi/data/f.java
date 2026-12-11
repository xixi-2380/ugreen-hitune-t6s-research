package com.ugreen.iot.mimi.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f28422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28423b;
    public final String c;

    public f(e eVar, String productSerialNo, String str) {
        kotlin.jvm.internal.h.g(productSerialNo, "productSerialNo");
        this.f28422a = eVar;
        this.f28423b = productSerialNo;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f28422a, fVar.f28422a) && kotlin.jvm.internal.h.b(this.f28423b, fVar.f28423b) && kotlin.jvm.internal.h.b(this.c, fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f28422a.hashCode() * 31, 31, this.f28423b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BindingKey(account=");
        sb2.append(this.f28422a);
        sb2.append(", productSerialNo=");
        sb2.append(this.f28423b);
        sb2.append(", deviceMac=");
        return d1.p(this.c, ")", sb2);
    }
}
