package U4;

import J.c;
import android.content.Context;
import android.graphics.Color;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import p093h0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5207f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5209b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5211e;

    public a(Context context) {
        boolean zR = g.R(context, R.attr.elevationOverlayEnabled, false);
        int iY = c.y(context, R.attr.elevationOverlayColor, 0);
        int iY2 = c.y(context, R.attr.elevationOverlayAccentColor, 0);
        int iY3 = c.y(context, R.attr.colorSurface, 0);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f5208a = zR;
        this.f5209b = iY;
        this.c = iY2;
        this.f5210d = iY3;
        this.f5211e = f10;
    }

    public final int a(float f10, int i3) {
        int i10;
        float f11 = this.f5211e;
        float fMin = (f11 <= CropImageView.DEFAULT_ASPECT_RATIO || f10 <= CropImageView.DEFAULT_ASPECT_RATIO) ? 0.0f : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i3);
        int iN = c.N(b.i(i3, 255), fMin, this.f5209b);
        if (fMin > CropImageView.DEFAULT_ASPECT_RATIO && (i10 = this.c) != 0) {
            iN = b.g(b.i(i10, f5207f), iN);
        }
        return b.i(iN, iAlpha);
    }
}
