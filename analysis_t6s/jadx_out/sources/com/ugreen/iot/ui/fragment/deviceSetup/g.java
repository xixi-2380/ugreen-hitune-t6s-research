package com.ugreen.iot.ui.fragment.deviceSetup;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28723a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28724b = "";
    public final String c = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28723a.equals(gVar.f28723a) && this.f28724b.equals(gVar.f28724b) && this.c.equals(gVar.c);
    }

    public final int hashCode() {
        return o.d(o.c(8388611, o.d(this.f28723a.hashCode() * 31, 31, this.f28724b), 31), 31, this.c);
    }

    public final String toString() {
        return d1.p(this.c, ", onNext=null)", androidx.media3.common.d.o("FailData(imgData=null, title=", this.f28723a, ", content=", this.f28724b, ", contentGravity=8388611, btnText="));
    }
}
