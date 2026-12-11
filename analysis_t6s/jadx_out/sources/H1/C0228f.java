package H1;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;

/* JADX INFO: renamed from: H1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0228f implements F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0228f f2370b = new C0228f(0);
    public static final C0228f c = new C0228f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0228f f2371d = new C0228f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0228f f2372e = new C0228f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0228f f2373f = new C0228f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0228f f2374g = new C0228f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2375a;

    public /* synthetic */ C0228f(int i3) {
        this.f2375a = i3;
    }

    @Override // H1.F
    public final Object c(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        switch (this.f2375a) {
            case 0:
                boolean z10 = bVar.B() == JsonReader$Token.BEGIN_ARRAY;
                if (z10) {
                    bVar.a();
                }
                double dR = bVar.r();
                double dR2 = bVar.r();
                double dR3 = bVar.r();
                double dR4 = bVar.B() == JsonReader$Token.NUMBER ? bVar.r() : 1.0d;
                if (z10) {
                    bVar.d();
                }
                if (dR <= 1.0d && dR2 <= 1.0d && dR3 <= 1.0d) {
                    dR *= 255.0d;
                    dR2 *= 255.0d;
                    dR3 *= 255.0d;
                    if (dR4 <= 1.0d) {
                        dR4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dR4, (int) dR, (int) dR2, (int) dR3));
            case 1:
                return Float.valueOf(o.d(bVar) * f10);
            case 2:
                return Integer.valueOf(Math.round(o.d(bVar) * f10));
            case 3:
                return o.b(bVar, f10);
            case 4:
                JsonReader$Token jsonReader$TokenB = bVar.B();
                if (jsonReader$TokenB == JsonReader$Token.BEGIN_ARRAY) {
                    return o.b(bVar, f10);
                }
                if (jsonReader$TokenB == JsonReader$Token.BEGIN_OBJECT) {
                    return o.b(bVar, f10);
                }
                if (jsonReader$TokenB != JsonReader$Token.NUMBER) {
                    throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonReader$TokenB);
                }
                PointF pointF = new PointF(((float) bVar.r()) * f10, ((float) bVar.r()) * f10);
                while (bVar.m()) {
                    bVar.b0();
                }
                return pointF;
            default:
                boolean z11 = bVar.B() == JsonReader$Token.BEGIN_ARRAY;
                if (z11) {
                    bVar.a();
                }
                float fR = (float) bVar.r();
                float fR2 = (float) bVar.r();
                while (bVar.m()) {
                    bVar.b0();
                }
                if (z11) {
                    bVar.d();
                }
                return new J1.c((fR / 100.0f) * f10, (fR2 / 100.0f) * f10);
        }
    }
}
