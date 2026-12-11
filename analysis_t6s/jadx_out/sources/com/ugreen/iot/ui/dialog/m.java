package com.ugreen.iot.ui.dialog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ChooseMapAppDialog$MapType f28630b;

    public m(String str, ChooseMapAppDialog$MapType type) {
        kotlin.jvm.internal.h.g(type, "type");
        this.f28629a = str;
        this.f28630b = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.h.b(this.f28629a, mVar.f28629a) && this.f28630b == mVar.f28630b;
    }

    public final int hashCode() {
        return this.f28630b.hashCode() + (this.f28629a.hashCode() * 31);
    }

    public final String toString() {
        return "MapApp(name=" + this.f28629a + ", type=" + this.f28630b + ")";
    }
}
