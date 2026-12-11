package com.google.zxing;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f22156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22157b;

    public g(float f10, float f11) {
        this.f22156a = f10;
        this.f22157b = f11;
    }

    public static float a(g gVar, g gVar2) {
        return ve.a.v(gVar.f22156a, gVar.f22157b, gVar2.f22156a, gVar2.f22157b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f22156a == gVar.f22156a && this.f22157b == gVar.f22157b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f22157b) + (Float.floatToIntBits(this.f22156a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f22156a);
        sb2.append(StringUtil.COMMA);
        return d1.q(sb2, this.f22157b, ')');
    }
}
