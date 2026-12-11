package p272wb;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.C0314b;
import androidx.compose.ui.node.U;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.profile.results.ptt.audiogram.PTTAudiogramView;
import io.mimi.sdk.ux.util.f;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p081g0.k;
import p283xb.b;
import p283xb.c;
import p283xb.d;
import p283xb.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f38229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f38230b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f38231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p283xb.a f38232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f38233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f38234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f38235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f38236i;
    public final C0314b j;
    public final C0314b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0314b f38237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f38238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f38239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f38240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f38241p;

    public a(Context context, AttributeSet attributeSet) {
        Typeface typefaceA;
        super(context, attributeSet, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.mimiFontRegular, R.attr.mimiFontMedium});
        h.f(typedArrayObtainStyledAttributes, "this.obtainStyledAttributes(attrs)");
        TypedValue typedValue = new TypedValue();
        Typeface[] typefaceArr = new Typeface[2];
        int i3 = 0;
        while (true) {
            Typeface typefaceCreate = null;
            if (i3 >= 2) {
                typedArrayObtainStyledAttributes.recycle();
                Typeface typeface = typefaceArr[0];
                Typeface typeface2 = typefaceArr[1];
                Paint paint = new Paint(1);
                paint.setColor(f.a(R.attr.mimiForegroundColorNormal, context));
                paint.setTextSize(f.b(14));
                paint.setTypeface(typeface2);
                Paint paint2 = new Paint(1);
                paint2.setColor(f.a(R.attr.mimiEarLeftColor, context));
                paint2.setStrokeWidth(f.b(2));
                this.f38229a = new b(paint2, paint, f.b(5), f.b(14));
                Paint paint3 = new Paint(1);
                paint3.setColor(f.a(R.attr.mimiEarRightColor, context));
                paint3.setStrokeWidth(f.b(2));
                this.f38230b = new b(paint3, paint, f.b(5), f.b(14));
                Paint paint4 = new Paint(1);
                paint4.setColor(f.a(R.attr.mimiTertiaryTintColorHighlighted, context));
                paint4.setStrokeWidth(f.b(1));
                paint4.setAlpha(125);
                Paint paint5 = new Paint(1);
                paint5.setColor(f.a(R.attr.mimiTertiaryTintColorHighlighted, context));
                paint5.setStrokeWidth(f.b(2));
                Paint paint6 = new Paint(1);
                paint6.setColor(f.a(R.attr.mimiSecondaryTextColorNormal, context));
                paint6.setTextSize(f.b(12));
                paint6.setTypeface(typeface);
                Paint paint7 = new Paint(1);
                paint7.setColor(f.a(R.attr.mimiSecondaryTextColorNormal, context));
                paint7.setTextSize(f.b(12));
                paint7.setTypeface(typeface2);
                this.c = new d(paint4, paint5, paint6, paint7, f.b(6), f.b(32));
                Paint paint8 = new Paint(1);
                paint8.setColor(f.a(R.attr.mimiSecondaryTextColorNormal, context));
                paint8.setTextSize(f.b(12));
                paint8.setTypeface(typeface);
                this.f38231d = new c(paint8, f.b(6));
                Paint paint9 = new Paint(1);
                paint9.setColor(f.a(R.attr.mimiSecondaryTextColorNormal, context));
                paint9.setTextSize(f.b(12));
                paint9.setTypeface(typeface2);
                paint9.setTextAlign(Paint.Align.CENTER);
                this.f38232e = new p283xb.a(paint9);
                this.f38233f = new RectF();
                this.f38234g = new RectF();
                this.f38235h = new RectF();
                C0314b c0314b = new C0314b();
                this.j = c0314b;
                C0314b c0314b2 = new C0314b();
                this.k = c0314b2;
                C0314b c0314b3 = new C0314b();
                this.f38237l = c0314b3;
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(c0314b);
                imageView.setLayerType(2, null);
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageDrawable(c0314b2);
                imageView2.setLayerType(2, null);
                this.f38238m = imageView2;
                ImageView imageView3 = new ImageView(context);
                imageView3.setImageDrawable(c0314b3);
                imageView3.setLayerType(2, null);
                this.f38239n = imageView3;
                addView(imageView);
                addView(imageView3);
                addView(imageView2);
                this.f38240o = true;
                this.f38241p = true;
                return;
            }
            if (typedArrayObtainStyledAttributes.getValue(i3, typedValue)) {
                int i10 = typedValue.resourceId;
                if (i10 != 0) {
                    try {
                        typefaceA = k.a(i10, context);
                    } catch (Resources.NotFoundException unused) {
                        typefaceA = null;
                    }
                } else {
                    typefaceA = null;
                }
                if (typefaceA != null) {
                    typefaceCreate = typefaceA;
                } else if (typedValue.type == 3) {
                    CharSequence charSequence = typedValue.string;
                    h.f(charSequence, "value.string");
                    if (charSequence.length() > 0) {
                        typefaceCreate = Typeface.create(typedValue.string.toString(), 0);
                    }
                }
            }
            if (typefaceCreate == null) {
                typefaceCreate = Typeface.DEFAULT;
            }
            h.f(typefaceCreate, "typeface ?: Typeface.DEFAULT");
            typefaceArr[i3] = typefaceCreate;
            i3++;
        }
    }

    public final void a() {
        e eVar;
        d dVar = this.f38236i;
        if (dVar != null) {
            PTTAudiogramView pTTAudiogramView = (PTTAudiogramView) this;
            List list = pTTAudiogramView.leftEarData;
            String string = pTTAudiogramView.getContext().getString(R.string.mimi_ear_label_left);
            h.f(string, "context.getString(R.string.mimi_ear_label_left)");
            eVar = new e(dVar, list, string, pTTAudiogramView.getLeftEarStyle());
        } else {
            eVar = null;
        }
        C0314b c0314b = this.k;
        c0314b.f7791b = eVar;
        c0314b.invalidateSelf();
    }

    public final void b() {
        e eVar;
        d dVar = this.f38236i;
        if (dVar != null) {
            PTTAudiogramView pTTAudiogramView = (PTTAudiogramView) this;
            List list = pTTAudiogramView.rightEarData;
            String string = pTTAudiogramView.getContext().getString(R.string.mimi_ear_label_right);
            h.f(string, "context.getString(R.string.mimi_ear_label_right)");
            eVar = new e(dVar, list, string, pTTAudiogramView.getRightEarStyle());
        } else {
            eVar = null;
        }
        C0314b c0314b = this.f38237l;
        c0314b.f7791b = eVar;
        c0314b.invalidateSelf();
    }

    public abstract List<Object> getFieldLabels();

    public final boolean getLeftEarActive() {
        return this.f38240o;
    }

    public final b getLeftEarStyle() {
        return this.f38229a;
    }

    public final boolean getRightEarActive() {
        return this.f38241p;
    }

    public final b getRightEarStyle() {
        return this.f38230b;
    }

    public abstract String getXAxisLabel();

    public abstract List<f> getXTicks();

    public abstract String getYAxisLabel();

    public abstract List<f> getYTicks();

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        if (!z10) {
            return;
        }
        int i13 = i11 - i3;
        int iB = f.b(8) + (i12 - i10);
        int i14 = 0;
        while (true) {
            if (!(i14 < getChildCount())) {
                float fB = iB - (f.b(8) * 2);
                RectF viewBounds = this.f38233f;
                viewBounds.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i13, fB);
                float fB2 = viewBounds.left + f.b(25);
                float f10 = viewBounds.top;
                float f11 = viewBounds.right;
                float fB3 = viewBounds.bottom - f.b(25);
                RectF rectF = this.f38234g;
                rectF.set(fB2, f10, f11, fB3);
                float fB4 = rectF.left + f.b(46);
                float fB5 = rectF.top + f.b(2);
                float fB6 = rectF.right - f.b(20);
                float fB7 = rectF.bottom - f.b(15);
                RectF rectF2 = this.f38235h;
                rectF2.set(fB4, fB5, fB6, fB7);
                List<f> xTicks = getXTicks();
                List<f> yTicks = getYTicks();
                h.g(xTicks, "xTicks");
                h.g(yTicks, "yTicks");
                float f12 = rectF2.left;
                float f13 = rectF2.right;
                float f14 = ((f) s.C0(xTicks)).f38249a;
                float f15 = ((f) s.K0(xTicks)).f38249a;
                boolean z11 = f14 > f15;
                c cVar = new c(z11 ? f15 : f14, z11 ? f14 : f15, z11, f12, f13, false);
                float f16 = rectF2.top;
                float f17 = rectF2.bottom;
                float f18 = ((f) s.C0(yTicks)).f38249a;
                float f19 = ((f) s.K0(yTicks)).f38249a;
                boolean z12 = f18 > f19;
                d dVar = new d(cVar, new b(z12 ? f19 : f18, z12 ? f18 : f19, z12, f16, f17, true));
                this.f38236i = dVar;
                U u3 = new U(dVar, rectF, rectF2, getXTicks(), getYTicks(), this.c);
                z zVar = new z(dVar, rectF, getFieldLabels(), this.f38231d);
                String xAxisLabel = getXAxisLabel();
                String yAxisLabel = getYAxisLabel();
                h.g(viewBounds, "viewBounds");
                h.g(xAxisLabel, "xAxisLabel");
                h.g(yAxisLabel, "yAxisLabel");
                p283xb.a style = this.f38232e;
                h.g(style, "style");
                He.d dVar2 = new He.d();
                dVar2.f2552a = viewBounds;
                dVar2.f2553b = xAxisLabel;
                dVar2.c = yAxisLabel;
                dVar2.f2554d = style;
                dVar2.f2555e = new Rect();
                dVar2.f2556f = new Paint.FontMetrics();
                p082g1.a aVar = new p082g1.a(new e[]{u3, zVar, dVar2}, 19);
                C0314b c0314b = this.j;
                c0314b.f7791b = aVar;
                c0314b.invalidateSelf();
                b();
                a();
                return;
            }
            int i15 = i14 + 1;
            View childAt = getChildAt(i14);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            childAt.layout(0, 0, i13, iB);
            i14 = i15;
        }
    }

    public final void setLeftEarActive(boolean z10) {
        this.f38240o = z10;
        this.f38238m.setAlpha(z10 ? 1.0f : 0.3f);
        this.f38239n.setAlpha(this.f38241p ? 1.0f : 0.3f);
    }

    public final void setRightEarActive(boolean z10) {
        this.f38241p = z10;
        this.f38238m.setAlpha(this.f38240o ? 1.0f : 0.3f);
        this.f38239n.setAlpha(this.f38241p ? 1.0f : 0.3f);
    }
}
