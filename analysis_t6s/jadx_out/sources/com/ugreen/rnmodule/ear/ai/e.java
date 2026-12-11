package com.ugreen.rnmodule.ear.ai;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29447b;
    public final String c;

    public e(int i3, String str, boolean z10) {
        this.f29446a = i3;
        this.f29447b = z10;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f29446a == eVar.f29446a && this.f29447b == eVar.f29447b && kotlin.jvm.internal.h.b(this.c, eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.e(Integer.hashCode(this.f29446a) * 31, 31, this.f29447b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AiChatTranslation(chatId=");
        sb2.append(this.f29446a);
        sb2.append(", isFinish=");
        sb2.append(this.f29447b);
        sb2.append(", text=");
        return d1.p(this.c, ")", sb2);
    }
}
