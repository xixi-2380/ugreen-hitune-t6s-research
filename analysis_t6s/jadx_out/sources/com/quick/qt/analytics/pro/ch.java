package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f24222b;
    public final int c;

    public ch() {
        this("", (byte) 0, 0);
    }

    public boolean a(ch chVar) {
        return this.f24221a.equals(chVar.f24221a) && this.f24222b == chVar.f24222b && this.c == chVar.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ch) {
            return a((ch) obj);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<TMessage name:'");
        sb2.append(this.f24221a);
        sb2.append("' type: ");
        sb2.append((int) this.f24222b);
        sb2.append(" seqid:");
        return androidx.compose.foundation.text.o.p(sb2, this.c, ">");
    }

    public ch(String str, byte b10, int i3) {
        this.f24221a = str;
        this.f24222b = b10;
        this.c = i3;
    }
}
