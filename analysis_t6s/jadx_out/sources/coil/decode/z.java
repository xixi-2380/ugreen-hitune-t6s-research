package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import coil.p039size.Scale;
import com.caverock.androidsvg.B;
import com.caverock.androidsvg.C1066o;
import com.caverock.androidsvg.I0;
import com.caverock.androidsvg.P;
import com.caverock.androidsvg.Q;
import com.caverock.androidsvg.p0;
import com.caverock.androidsvg.x0;
import com.caverock.androidsvg.z0;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.Stack;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.m f14247b;

    public z(v vVar, coil.request.m mVar) {
        this.f14246a = vVar;
        this.f14247b = mVar;
    }

    @Override // coil.decode.i
    public final Object a(Continuation continuation) {
        return D.H(new p051dc.a() { // from class: coil.decode.SvgDecoder$decode$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final f invoke() throws IOException {
                float fWidth;
                float fHeight;
                Pair pair;
                int i3;
                int i10;
                float fMax;
                BufferedSource bufferedSourceL = this.this$0.f14246a.l();
                try {
                    p0 p0VarC = p0.c(bufferedSourceL.inputStream());
                    bufferedSourceL.close();
                    Q q3 = p0VarC.f19797a;
                    if (q3 == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    F.b bVar = q3.f19756o;
                    RectF rectF = bVar == null ? null : new RectF(bVar.f1547b, bVar.c, bVar.c(), bVar.d());
                    this.this$0.getClass();
                    if (rectF != null) {
                        fWidth = rectF.width();
                        fHeight = rectF.height();
                    } else {
                        if (p0VarC.f19797a == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        fWidth = p0VarC.a().f1548d;
                        if (p0VarC.f19797a == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        fHeight = p0VarC.a().f1549e;
                    }
                    coil.request.m mVar = this.this$0.f14247b;
                    coil.p039size.f fVar = mVar.f14416d;
                    Scale scale = mVar.f14417e;
                    if (kotlin.jvm.internal.h.b(fVar, coil.p039size.f.c)) {
                        pair = new Pair(Float.valueOf(fWidth > CropImageView.DEFAULT_ASPECT_RATIO ? fWidth : 512.0f), Float.valueOf(fHeight > CropImageView.DEFAULT_ASPECT_RATIO ? fHeight : 512.0f));
                    } else {
                        pair = new Pair(Float.valueOf(coil.util.a.d(fVar.f14449a, scale)), Float.valueOf(coil.util.a.d(fVar.f14450b, scale)));
                    }
                    float fFloatValue = ((Number) pair.component1()).floatValue();
                    float fFloatValue2 = ((Number) pair.component2()).floatValue();
                    if (fWidth <= CropImageView.DEFAULT_ASPECT_RATIO || fHeight <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        int iX = p078fc.b.X(fFloatValue);
                        int iX2 = p078fc.b.X(fFloatValue2);
                        i3 = iX;
                        i10 = iX2;
                    } else {
                        float f10 = fFloatValue / fWidth;
                        float f11 = fFloatValue2 / fHeight;
                        int i11 = g.f14217a[this.this$0.f14247b.f14417e.ordinal()];
                        if (i11 == 1) {
                            fMax = Math.max(f10, f11);
                        } else {
                            if (i11 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            fMax = Math.min(f10, f11);
                        }
                        i3 = (int) (fMax * fWidth);
                        i10 = (int) (fMax * fHeight);
                    }
                    if (rectF == null && fWidth > CropImageView.DEFAULT_ASPECT_RATIO && fHeight > CropImageView.DEFAULT_ASPECT_RATIO) {
                        Q q6 = p0VarC.f19797a;
                        if (q6 == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        q6.f19756o = new F.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fWidth, fHeight);
                    }
                    Q q10 = p0VarC.f19797a;
                    if (q10 == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    q10.f19721r = I0.s("100%");
                    Q q11 = p0VarC.f19797a;
                    if (q11 == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    q11.f19722s = I0.s("100%");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i10, coil.util.a.f(this.this$0.f14247b.f14415b));
                    if (this.this$0.f14247b.f14422l.f14427a.get("coil#css") != null) {
                        throw new ClassCastException();
                    }
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    F.b bVar2 = new F.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, canvas.getWidth(), canvas.getHeight());
                    z0 z0Var = new z0();
                    z0Var.f19853a = canvas;
                    z0Var.f19854b = p0VarC;
                    Q q12 = p0VarC.f19797a;
                    if (q12 == null) {
                        Log.w("SVGAndroidRenderer", "Nothing to render. Document is empty.");
                    } else {
                        F.b bVar3 = q12.f19756o;
                        C1066o c1066o = q12.f19748n;
                        z0Var.c = new x0();
                        z0Var.f19855d = new Stack();
                        z0Var.S(z0Var.c, P.b());
                        x0 x0Var = z0Var.c;
                        x0Var.f19846f = null;
                        x0Var.f19848h = false;
                        z0Var.f19855d.push(new x0(x0Var));
                        z0Var.f19857f = new Stack();
                        z0Var.f19856e = new Stack();
                        Boolean bool = q12.f19736d;
                        if (bool != null) {
                            z0Var.c.f19848h = bool.booleanValue();
                        }
                        z0Var.P();
                        F.b bVar4 = new F.b(bVar2);
                        B b10 = q12.f19721r;
                        if (b10 != null) {
                            bVar4.f1548d = b10.c(z0Var, bVar4.f1548d);
                        }
                        B b11 = q12.f19722s;
                        if (b11 != null) {
                            bVar4.f1549e = b11.c(z0Var, bVar4.f1549e);
                        }
                        z0Var.G(q12, bVar4, bVar3, c1066o);
                        z0Var.O();
                    }
                    return new f(new BitmapDrawable(this.this$0.f14247b.f14414a.getResources(), bitmapCreateBitmap), true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(bufferedSourceL, th);
                        throw th2;
                    }
                }
            }
        }, (ContinuationImpl) continuation);
    }
}
