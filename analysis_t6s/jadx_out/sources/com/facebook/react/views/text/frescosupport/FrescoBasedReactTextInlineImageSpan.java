package com.facebook.react.views.text.frescosupport;

import J2.f;
import M2.a;
import O2.b;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import com.facebook.imagepipeline.request.c;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.fresco.ReactNetworkImageRequest;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.image.ImageResizeMode;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J9\u0010#\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(JW\u00100\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R&\u0010\u000e\u001a\u0014\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00107R\u0014\u00108\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00102R\u0014\u0010;\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00102R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R(\u0010B\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010G¨\u0006I"}, d2 = {"Lcom/facebook/react/views/text/frescosupport/FrescoBasedReactTextInlineImageSpan;", "Lcom/facebook/react/views/text/internal/span/TextInlineImageSpan;", "Landroid/content/res/Resources;", "resources", "", "height", "width", "tintColor", "Landroid/net/Uri;", "uri", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "LJ2/f;", "Lcom/facebook/imagepipeline/request/b;", "draweeControllerBuilder", "", "callerContext", "", ViewProps.RESIZE_MODE, "<init>", "(Landroid/content/res/Resources;IIILandroid/net/Uri;Lcom/facebook/react/bridge/ReadableMap;LJ2/f;Ljava/lang/Object;Ljava/lang/String;)V", "Lkotlin/m;", "onDetachedFromWindow", "()V", "onStartTemporaryDetach", "onAttachedToWindow", "onFinishTemporaryDetach", "Landroid/graphics/Paint;", "paint", "", "text", "start", ViewProps.END, "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "Landroid/widget/TextView;", "textView", "setTextView", "(Landroid/widget/TextView;)V", "Landroid/graphics/Canvas;", "canvas", "", "x", ViewProps.TOP, "y", ViewProps.BOTTOM, "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "I", "Lcom/facebook/react/bridge/ReadableMap;", "LJ2/f;", "Ljava/lang/Object;", "Ljava/lang/String;", "Landroid/widget/TextView;", "_uri", "Landroid/net/Uri;", "_width", "_height", "LO2/b;", "LM2/a;", "draweeHolder", "LO2/b;", "Landroid/graphics/drawable/Drawable;", TmpConstant.PROPERTY_VALUE, "drawable", "Landroid/graphics/drawable/Drawable;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getWidth", "()I", "getHeight", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrescoBasedReactTextInlineImageSpan extends TextInlineImageSpan {
    private final int _height;
    private final Uri _uri;
    private final int _width;
    private final Object callerContext;
    private Drawable drawable;
    private final f draweeControllerBuilder;
    private final b draweeHolder;
    private final ReadableMap headers;
    private final String resizeMode;
    private TextView textView;
    private final int tintColor;

    public FrescoBasedReactTextInlineImageSpan(Resources resources, int i3, int i10, int i11, Uri EMPTY, ReadableMap readableMap, f draweeControllerBuilder, Object obj, String str) {
        h.g(resources, "resources");
        h.g(draweeControllerBuilder, "draweeControllerBuilder");
        this.tintColor = i11;
        this.headers = readableMap;
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.callerContext = obj;
        this.resizeMode = str;
        if (EMPTY == null) {
            EMPTY = Uri.EMPTY;
            h.f(EMPTY, "EMPTY");
        }
        this._uri = EMPTY;
        this._width = (int) PixelUtil.toPixelFromDIP(i10);
        this._height = (int) PixelUtil.toPixelFromDIP(i3);
        this.draweeHolder = new b(new M2.b(resources).a());
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y6, int bottom, Paint paint) {
        h.g(canvas, "canvas");
        h.g(text, "text");
        h.g(paint, "paint");
        if (getDrawable() == null) {
            ReactNetworkImageRequest reactNetworkImageRequestFromBuilderWithHeaders$default = ReactNetworkImageRequest.Companion.fromBuilderWithHeaders$default(ReactNetworkImageRequest.INSTANCE, c.d(this._uri), this.headers, null, 4, null);
            N2.b bVar = this.draweeHolder.f3869d;
            bVar.getClass();
            q scaleType = ImageResizeMode.toScaleType(this.resizeMode);
            scaleType.getClass();
            o oVarF = ((a) bVar).f(2);
            if (!g.f(oVarF.f20012a, scaleType)) {
                oVarF.f20012a = scaleType;
                oVarF.h();
                oVarF.invalidateSelf();
            }
            this.draweeControllerBuilder.b();
            f fVar = this.draweeControllerBuilder;
            fVar.f2897f = this.draweeHolder.f3870e;
            Object obj = this.callerContext;
            if (obj != null) {
                fVar.f2893a = obj;
            }
            fVar.f2894b = reactNetworkImageRequestFromBuilderWithHeaders$default;
            this.draweeHolder.f(fVar.a());
            this.draweeControllerBuilder.b();
            N2.b bVar2 = this.draweeHolder.f3869d;
            M2.c cVar = bVar2 == null ? null : ((a) bVar2).f3317d;
            if (cVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            cVar.setBounds(0, 0, this._width, this._height);
            if (this.tintColor != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    cVar.setColorFilter(new BlendModeColorFilter(this.tintColor, BlendMode.SRC_IN));
                } else {
                    cVar.setColorFilter(new PorterDuffColorFilter(this.tintColor, PorterDuff.Mode.SRC_IN));
                }
            }
            cVar.setCallback(this.textView);
            this.drawable = cVar;
        }
        canvas.save();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.translate(x, ((y6 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - (drawable.getBounds().height() / 2));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public Drawable getDrawable() {
        return this.drawable;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public int get_height() {
        return this._height;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        h.g(paint, "paint");
        h.g(text, "text");
        if (fm != null) {
            int i3 = -this._height;
            fm.ascent = i3;
            fm.descent = 0;
            fm.top = i3;
            fm.bottom = 0;
        }
        return this._width;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public int get_width() {
        return this._width;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onAttachedToWindow() {
        b bVar = this.draweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
        bVar.f3868b = true;
        bVar.b();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onDetachedFromWindow() {
        b bVar = this.draweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
        bVar.f3868b = false;
        bVar.b();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onFinishTemporaryDetach() {
        b bVar = this.draweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
        bVar.f3868b = true;
        bVar.b();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onStartTemporaryDetach() {
        b bVar = this.draweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
        bVar.f3868b = false;
        bVar.b();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void setTextView(TextView textView) {
        this.textView = textView;
    }
}
