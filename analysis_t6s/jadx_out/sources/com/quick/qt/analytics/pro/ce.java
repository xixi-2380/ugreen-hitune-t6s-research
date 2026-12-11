package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f24216b;
    public final short c;

    public ce() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(ce ceVar) {
        return this.f24216b == ceVar.f24216b && this.c == ceVar.c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<TField name:'");
        sb2.append(this.f24215a);
        sb2.append("' type:");
        sb2.append((int) this.f24216b);
        sb2.append(" field-id:");
        return androidx.compose.foundation.text.o.p(sb2, this.c, ">");
    }

    public ce(String str, byte b10, short s10) {
        this.f24215a = str;
        this.f24216b = b10;
        this.c = s10;
    }
}
