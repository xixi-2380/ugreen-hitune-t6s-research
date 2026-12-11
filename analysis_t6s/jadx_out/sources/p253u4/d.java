package p253u4;

import C4.AbstractC0166a;
import android.graphics.Color;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.common.primitives.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37801b;
    public final Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37806h;

    public d(String str, int i3, Integer num, float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f37800a = str;
        this.f37801b = i3;
        this.c = num;
        this.f37802d = f10;
        this.f37803e = z10;
        this.f37804f = z11;
        this.f37805g = z12;
        this.f37806h = z13;
    }

    public static int a(String str) {
        boolean z10;
        try {
            int i3 = Integer.parseInt(str.trim());
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        Log.w("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(33, str));
            sb2.append("Failed to parse boolean value: '");
            sb2.append(str);
            sb2.append("'");
            AbstractC0166a.w("SsaStyle", sb2.toString(), e10);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC0166a.e(j <= 4294967295L);
            return Integer.valueOf(Color.argb(h.a(((j >> 24) & 255) ^ 255), h.a(j & 255), h.a((j >> 8) & 255), h.a((j >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(36, str));
            sb2.append("Failed to parse color expression: '");
            sb2.append(str);
            sb2.append("'");
            AbstractC0166a.w("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }
}
