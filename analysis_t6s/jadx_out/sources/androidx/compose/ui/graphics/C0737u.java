package androidx.compose.ui.graphics;

import com.yalantis.ucrop.view.CropImageView;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0737u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f11260b = C.c(4278190080L);
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f11261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f11262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f11263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f11264g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11265a;

    static {
        C.c(4282664004L);
        C.c(4287137928L);
        C.c(4291611852L);
        C.c(4294967295L);
        c = C.c(4294901760L);
        C.c(4278255360L);
        f11261d = C.c(4278190335L);
        C.c(4294967040L);
        C.c(4278255615L);
        C.c(4294902015L);
        f11262e = ((long) 0) << 32;
        f11263f = C.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.colorspace.d.f11187s);
    }

    public /* synthetic */ C0737u(long j) {
        this.f11265a = j;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    public static final long a(long j, androidx.compose.ui.graphics.colorspace.c cVar) {
        androidx.compose.ui.graphics.colorspace.g eVar;
        long j2;
        long j3;
        androidx.compose.ui.graphics.colorspace.g gVar;
        androidx.compose.ui.graphics.colorspace.c cVarF = f(j);
        if (kotlin.jvm.internal.h.b(cVar, cVarF)) {
            return j;
        }
        androidx.compose.ui.graphics.colorspace.o oVar = androidx.compose.ui.graphics.colorspace.d.c;
        if (cVarF == oVar) {
            if (cVar == oVar) {
                eVar = androidx.compose.ui.graphics.colorspace.g.f11192e;
            } else if (cVar == androidx.compose.ui.graphics.colorspace.d.f11188t) {
                eVar = androidx.compose.ui.graphics.colorspace.g.f11193f;
            } else if (cVarF == cVar) {
                androidx.compose.ui.graphics.colorspace.e eVar2 = androidx.compose.ui.graphics.colorspace.g.f11192e;
                eVar = new androidx.compose.ui.graphics.colorspace.e(cVarF, cVarF, 1);
            } else {
                j2 = cVarF.f11171b;
                j3 = androidx.compose.ui.graphics.colorspace.b.f11166a;
                if (androidx.compose.ui.graphics.colorspace.b.a(j2, j3) || !androidx.compose.ui.graphics.colorspace.b.a(cVar.f11171b, j3)) {
                    gVar = new androidx.compose.ui.graphics.colorspace.g(cVarF, cVar, 0);
                } else {
                    gVar = new androidx.compose.ui.graphics.colorspace.f((androidx.compose.ui.graphics.colorspace.o) cVarF, (androidx.compose.ui.graphics.colorspace.o) cVar);
                }
                eVar = gVar;
            }
        } else if (cVarF == androidx.compose.ui.graphics.colorspace.d.f11188t && cVar == oVar) {
            eVar = androidx.compose.ui.graphics.colorspace.g.f11194g;
        } else if (cVarF == cVar) {
            androidx.compose.ui.graphics.colorspace.e eVar3 = androidx.compose.ui.graphics.colorspace.g.f11192e;
            eVar = new androidx.compose.ui.graphics.colorspace.e(cVarF, cVarF, 1);
        } else {
            j2 = cVarF.f11171b;
            j3 = androidx.compose.ui.graphics.colorspace.b.f11166a;
            if (androidx.compose.ui.graphics.colorspace.b.a(j2, j3)) {
                gVar = new androidx.compose.ui.graphics.colorspace.g(cVarF, cVar, 0);
            } else {
                gVar = new androidx.compose.ui.graphics.colorspace.g(cVarF, cVar, 0);
            }
            eVar = gVar;
        }
        return eVar.a(h(j), g(j), e(j), d(j));
    }

    public static long b(float f10, long j) {
        return C.b(h(j), g(j), e(j), f10, f(j));
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final float d(long j) {
        float f10;
        float f11;
        if ((63 & j) == 0) {
            f10 = (float) kotlin.d.f((j >>> 56) & 255);
            f11 = 255.0f;
        } else {
            f10 = (float) kotlin.d.f((j >>> 6) & 1023);
            f11 = 1023.0f;
        }
        return f10 / f11;
    }

    public static final float e(long j) {
        return (63 & j) == 0 ? ((float) kotlin.d.f((j >>> 32) & 255)) / 255.0f : B.b((short) ((j >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static final androidx.compose.ui.graphics.colorspace.c f(long j) {
        float[] fArr = androidx.compose.ui.graphics.colorspace.d.f11172a;
        return androidx.compose.ui.graphics.colorspace.d.f11189u[(int) (j & 63)];
    }

    public static final float g(long j) {
        return (63 & j) == 0 ? ((float) kotlin.d.f((j >>> 40) & 255)) / 255.0f : B.b((short) ((j >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static final float h(long j) {
        return (63 & j) == 0 ? ((float) kotlin.d.f((j >>> 48) & 255)) / 255.0f : B.b((short) ((j >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static String i(long j) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(h(j));
        sb2.append(", ");
        sb2.append(g(j));
        sb2.append(", ");
        sb2.append(e(j));
        sb2.append(", ");
        sb2.append(d(j));
        sb2.append(", ");
        return androidx.compose.foundation.text.o.t(sb2, f(j).f11170a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0737u) {
            return this.f11265a == ((C0737u) obj).f11265a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11265a);
    }

    public final String toString() {
        return i(this.f11265a);
    }
}
