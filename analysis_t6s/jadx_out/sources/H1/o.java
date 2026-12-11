package H1;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.airbnb.lottie.parser.moshi.a f2393a = com.airbnb.lottie.parser.moshi.a.a("x", "y");

    public static int a(com.airbnb.lottie.parser.moshi.b bVar) {
        bVar.a();
        int iR = (int) (bVar.r() * 255.0d);
        int iR2 = (int) (bVar.r() * 255.0d);
        int iR3 = (int) (bVar.r() * 255.0d);
        while (bVar.m()) {
            bVar.b0();
        }
        bVar.d();
        return Color.argb(255, iR, iR2, iR3);
    }

    public static PointF b(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        int i3 = n.f2392a[bVar.B().ordinal()];
        if (i3 == 1) {
            float fR = (float) bVar.r();
            float fR2 = (float) bVar.r();
            while (bVar.m()) {
                bVar.b0();
            }
            return new PointF(fR * f10, fR2 * f10);
        }
        if (i3 == 2) {
            bVar.a();
            float fR3 = (float) bVar.r();
            float fR4 = (float) bVar.r();
            while (bVar.B() != JsonReader$Token.END_ARRAY) {
                bVar.b0();
            }
            bVar.d();
            return new PointF(fR3 * f10, fR4 * f10);
        }
        if (i3 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + bVar.B());
        }
        bVar.c();
        float fD = CropImageView.DEFAULT_ASPECT_RATIO;
        float fD2 = 0.0f;
        while (bVar.m()) {
            int iF = bVar.F(f2393a);
            if (iF == 0) {
                fD = d(bVar);
            } else if (iF != 1) {
                bVar.J();
                bVar.b0();
            } else {
                fD2 = d(bVar);
            }
        }
        bVar.l();
        return new PointF(fD * f10, fD2 * f10);
    }

    public static ArrayList c(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        ArrayList arrayList = new ArrayList();
        bVar.a();
        while (bVar.B() == JsonReader$Token.BEGIN_ARRAY) {
            bVar.a();
            arrayList.add(b(bVar, f10));
            bVar.d();
        }
        bVar.d();
        return arrayList;
    }

    public static float d(com.airbnb.lottie.parser.moshi.b bVar) {
        JsonReader$Token jsonReader$TokenB = bVar.B();
        int i3 = n.f2392a[jsonReader$TokenB.ordinal()];
        if (i3 == 1) {
            return (float) bVar.r();
        }
        if (i3 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$TokenB);
        }
        bVar.a();
        float fR = (float) bVar.r();
        while (bVar.m()) {
            bVar.b0();
        }
        bVar.d();
        return fR;
    }
}
