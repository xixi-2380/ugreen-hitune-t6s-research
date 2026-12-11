package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12210b;
    public final Layout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f12214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f12215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f12216i;
    public final Paint.FontMetricsInt j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Q.h[] f12217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f12218m = new Rect();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f12219n;

    /* JADX WARN: Code duplicated, block: B:102:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[PHI: r13
  0x0129: PHI (r13v7 int) = (r13v6 int), (r13v9 int) binds: [B:67:0x013b, B:60:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01df  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    public t(CharSequence charSequence, float f10, TextPaint textPaint, int i3, TextUtils.TruncateAt truncateAt, int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, i iVar) {
        int i17;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        char c;
        long j;
        boolean z11;
        int i18;
        int i19;
        Q.h[] hVarArr;
        int length;
        int iMax;
        int iMax2;
        int i20;
        long j2;
        int i21;
        Layout layout;
        int i22;
        Paint.FontMetricsInt fontMetricsInt;
        int iD;
        int i23;
        boolean zA;
        this.f12209a = z10;
        int length2 = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = u.a(i10);
        Layout.Alignment alignment = r.f12206a;
        Layout.Alignment alignment2 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? Layout.Alignment.ALIGN_NORMAL : r.f12207b : r.f12206a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z12 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length2, Q.a.class) < length2;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = iVar.a();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            boolean z13 = true;
            k kVar = o.f12193a;
            if (metricsA == null || iVar.b() > f10 || z12) {
                z13 = true;
                kVar = kVar;
                this.f12216i = false;
                i17 = i11;
                textDirectionHeuristic = textDirectionHeuristicA;
                layoutA = kVar.a(new q(charSequence, charSequence.length(), textPaint, iCeil, textDirectionHeuristic, alignment2, i17, truncateAt, (int) Math.ceil(d10), i16, z10, i12, i13, i14, i15));
            } else {
                this.f12216i = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? b.a(charSequence, textPaint, iCeil, alignment2, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, metricsA, z10, true, truncateAt, iCeil) : c.a(charSequence, textPaint, iCeil, alignment2, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, metricsA, z10, truncateAt, iCeil);
                i17 = i11;
                textDirectionHeuristic = textDirectionHeuristicA;
            }
            this.c = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i17);
            this.f12211d = iMin;
            int i24 = iMin - 1;
            this.f12210b = iMin >= i17 && (layoutA.getEllipsisCount(i24) > 0 || layoutA.getLineEnd(i24) != charSequence.length());
            long j3 = u.f12221b;
            if (!z10) {
                if (this.f12216i) {
                    BoringLayout boringLayout = (BoringLayout) layoutA;
                    i18 = 33;
                    if (Build.VERSION.SDK_INT >= 33) {
                        zA = b.c(boringLayout);
                    } else {
                        zA = false;
                    }
                } else {
                    i18 = 33;
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i25 = Build.VERSION.SDK_INT;
                    if (i25 >= 33) {
                        zA = n.a(staticLayout);
                    } else if (i25 >= 28) {
                        zA = z13;
                    } else {
                        zA = false;
                    }
                }
                if (zA) {
                    c = ' ';
                    j = 4294967295L;
                    z11 = true;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    i19 = 0;
                    c = ' ';
                    Rect rectA = o.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    j = 4294967295L;
                    int i26 = rectA.top;
                    int topPadding = i26 < lineAscent ? lineAscent - i26 : layoutA.getTopPadding();
                    z11 = true;
                    rectA = iMin != 1 ? o.a(paint, text, layoutA.getLineStart(i24), layoutA.getLineEnd(i24)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i24);
                    int i27 = rectA.bottom;
                    int bottomPadding = i27 > lineDescent ? i27 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j3 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
                if (layoutA.getText() instanceof Spanned) {
                    CharSequence text2 = layoutA.getText();
                    kotlin.jvm.internal.h.e(text2, "null cannot be cast to non-null type android.text.Spanned");
                    hVarArr = (Q.h[]) ((Spanned) text2).getSpans(i19, layoutA.getText().length(), Q.h.class);
                    if (hVarArr.length == 0) {
                        hVarArr = new Q.h[i19];
                    }
                } else {
                    hVarArr = new Q.h[i19];
                }
                this.f12217l = hVarArr;
                length = hVarArr.length;
                iMax = i19;
                iMax2 = iMax;
                for (i20 = iMax2; i20 < length; i20++) {
                    Q.h hVar = hVarArr[i20];
                    int i28 = hVar.j;
                    iMax = i28 < 0 ? Math.max(iMax, Math.abs(i28)) : iMax;
                    i23 = hVar.k;
                    if (i23 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i23));
                    }
                }
                if (iMax == 0 || iMax2 != 0) {
                    j2 = (((long) iMax) << c) | (((long) iMax2) & j);
                } else {
                    j2 = u.f12221b;
                }
                this.f12212e = Math.max((int) (j3 >> c), (int) (j2 >> c));
                this.f12213f = Math.max((int) (j3 & j), (int) (j2 & j));
                Q.h[] hVarArr2 = this.f12217l;
                i21 = this.f12211d - 1;
                layout = this.c;
                if (layout.getLineStart(i21) == layout.getLineEnd(i21) || hVarArr2.length == 0) {
                    i22 = i19;
                    fontMetricsInt = null;
                } else {
                    SpannableString spannableString = new SpannableString("\u200b");
                    Q.h hVar2 = (Q.h) kotlin.collections.p.u0(hVarArr2);
                    spannableString.setSpan(new Q.h(hVar2.f4134a, spannableString.length(), (i21 == 0 || !hVar2.f4136d) ? hVar2.f4136d : i19, hVar2.f4136d, hVar2.f4137e), i19, spannableString.length(), i18);
                    i22 = i19;
                    StaticLayout staticLayoutA = kVar.a(new q(spannableString, spannableString.length(), textPaint, Integer.MAX_VALUE, textDirectionHeuristic, f.f12180a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f12209a, 0, 0, 0, 0));
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutA.getLineAscent(i22);
                    fontMetricsInt.descent = staticLayoutA.getLineDescent(i22);
                    fontMetricsInt.top = staticLayoutA.getLineTop(i22);
                    fontMetricsInt.bottom = staticLayoutA.getLineBottom(i22);
                }
                if (fontMetricsInt != null) {
                    iD = fontMetricsInt.bottom - ((int) (d(i24) - f(i24)));
                } else {
                    iD = i22;
                }
                this.k = iD;
                this.j = fontMetricsInt;
                Layout layout2 = this.c;
                this.f12214g = com.ugreen.unisdk.h6magic.custom.ota.a.z(layout2, i24, layout2.getPaint());
                Layout layout3 = this.c;
                this.f12215h = com.ugreen.unisdk.h6magic.custom.ota.a.A(layout3, i24, layout3.getPaint());
                this.f12219n = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final h invoke() {
                        return new h(this.this$0.c);
                    }
                });
            }
            c = ' ';
            j = 4294967295L;
            z11 = true;
            i18 = 33;
            i19 = 0;
            if (layoutA.getText() instanceof Spanned) {
                hVarArr = new Q.h[i19];
            } else {
                CharSequence text3 = layoutA.getText();
                kotlin.jvm.internal.h.e(text3, "null cannot be cast to non-null type android.text.Spanned");
                hVarArr = (Q.h[]) ((Spanned) text3).getSpans(i19, layoutA.getText().length(), Q.h.class);
                if (hVarArr.length == 0) {
                    hVarArr = new Q.h[i19];
                }
            }
            this.f12217l = hVarArr;
            length = hVarArr.length;
            iMax = i19;
            iMax2 = iMax;
            while (i20 < length) {
                Q.h hVar3 = hVarArr[i20];
                int i29 = hVar3.j;
                if (i29 < 0) {
                }
                i23 = hVar3.k;
                if (i23 < 0) {
                    iMax2 = Math.max(iMax, Math.abs(i23));
                }
            }
            if (iMax == 0) {
                j2 = (((long) iMax) << c) | (((long) iMax2) & j);
            } else {
                j2 = (((long) iMax) << c) | (((long) iMax2) & j);
            }
            this.f12212e = Math.max((int) (j3 >> c), (int) (j2 >> c));
            this.f12213f = Math.max((int) (j3 & j), (int) (j2 & j));
            Q.h[] hVarArr3 = this.f12217l;
            i21 = this.f12211d - 1;
            layout = this.c;
            if (layout.getLineStart(i21) == layout.getLineEnd(i21)) {
                i22 = i19;
                fontMetricsInt = null;
            } else {
                i22 = i19;
                fontMetricsInt = null;
            }
            if (fontMetricsInt != null) {
                iD = fontMetricsInt.bottom - ((int) (d(i24) - f(i24)));
            } else {
                iD = i22;
            }
            this.k = iD;
            this.j = fontMetricsInt;
            Layout layout4 = this.c;
            this.f12214g = com.ugreen.unisdk.h6magic.custom.ota.a.z(layout4, i24, layout4.getPaint());
            Layout layout5 = this.c;
            this.f12215h = com.ugreen.unisdk.h6magic.custom.ota.a.A(layout5, i24, layout5.getPaint());
            this.f12219n = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final h invoke() {
                    return new h(this.this$0.c);
                }
            });
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z10 = this.f12210b;
        Layout layout = this.c;
        return (z10 ? layout.getLineBottom(this.f12211d - 1) : layout.getHeight()) + this.f12212e + this.f12213f + this.k;
    }

    public final float b(int i3) {
        return i3 == this.f12211d + (-1) ? this.f12214g + this.f12215h : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final float c(int i3) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f12212e + ((i3 != this.f12211d + (-1) || (fontMetricsInt = this.j) == null) ? this.c.getLineBaseline(i3) : f(i3) - fontMetricsInt.ascent);
    }

    public final float d(int i3) {
        Paint.FontMetricsInt fontMetricsInt;
        int i10 = this.f12211d;
        int i11 = i10 - 1;
        Layout layout = this.c;
        if (i3 != i11 || (fontMetricsInt = this.j) == null) {
            return this.f12212e + layout.getLineBottom(i3) + (i3 == i10 + (-1) ? this.f12213f : 0);
        }
        return layout.getLineBottom(i3 - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i3) {
        Layout layout = this.c;
        return layout.getEllipsisStart(i3) == 0 ? layout.getLineEnd(i3) : layout.getText().length();
    }

    public final float f(int i3) {
        return this.c.getLineTop(i3) + (i3 == 0 ? 0 : this.f12212e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final float g(int i3, boolean z10) {
        return b(this.c.getLineForOffset(i3)) + ((h) this.f12219n.getValue()).b(i3, true, z10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final float h(int i3, boolean z10) {
        return b(this.c.getLineForOffset(i3)) + ((h) this.f12219n.getValue()).b(i3, false, z10);
    }
}
