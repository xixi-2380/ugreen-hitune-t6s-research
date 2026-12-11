package com.ugreen.iot.ui.dialog;

import com.ugreen.data.DeviceBean;
import com.ugreen.uikit.dialog.a0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceBean f28653b;
    public final a0 c;

    public v(String str, DeviceBean deviceBean, a0 a0Var) {
        this.f28652a = str;
        this.f28653b = deviceBean;
        this.c = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.h.b(this.f28652a, vVar.f28652a) && kotlin.jvm.internal.h.b(this.f28653b, vVar.f28653b) && kotlin.jvm.internal.h.b(this.c, vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f28653b.hashCode() + (this.f28652a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DialogDevice(mac=" + this.f28652a + ", device=" + this.f28653b + ", item=" + this.c + ")";
    }
}
