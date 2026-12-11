package A4;

import C4.G;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends View implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f58a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f59b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f60d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f61e;

    public c(Context context, int i3) {
        super(context, null);
        this.f58a = new ArrayList();
        this.f59b = Collections.EMPTY_LIST;
        this.c = 0.0533f;
        this.f60d = d.f62g;
        this.f61e = 0.08f;
    }

    @Override // A4.k
    public final void a(List list, d dVar, float f10, float f11) {
        this.f59b = list;
        this.f60d = dVar;
        this.c = f10;
        this.f61e = f11;
        while (true) {
            ArrayList arrayList = this.f58a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new j(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x0464  */
    /* JADX WARN: Code duplicated, block: B:189:0x0467  */
    /* JADX WARN: Code duplicated, block: B:191:0x046a  */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f10;
        int i3;
        int i10;
        boolean z10;
        int iRound;
        float f11;
        int i11;
        float f12;
        int i12;
        int iMax;
        int iMin;
        int iRound2;
        int i13;
        c cVar = this;
        List list = cVar.f59b;
        if (list.isEmpty()) {
            return;
        }
        int height = cVar.getHeight();
        int paddingLeft = cVar.getPaddingLeft();
        int paddingTop = cVar.getPaddingTop();
        int width = cVar.getWidth() - cVar.getPaddingRight();
        int paddingBottom = height - cVar.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i14 = paddingBottom - paddingTop;
        float fU = J.c.U(0, height, i14, cVar.c);
        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (fU <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int size = list.size();
        int i15 = 0;
        while (i15 < size) {
            p182o4.b bVarA = (p182o4.b) list.get(i15);
            float f14 = f13;
            if (bVarA.f36261p != Integer.MIN_VALUE) {
                p182o4.a aVarA = bVarA.a();
                float f15 = bVarA.f36252e;
                aVarA.f36240h = -3.4028235E38f;
                aVarA.f36241i = Integer.MIN_VALUE;
                aVarA.c = null;
                if (bVarA.f36253f == 0) {
                    aVarA.f36237e = 1.0f - f15;
                    i13 = 0;
                    aVarA.f36238f = 0;
                } else {
                    i13 = 0;
                    aVarA.f36237e = (-f15) - 1.0f;
                    aVarA.f36238f = 1;
                }
                int i16 = bVarA.f36254g;
                if (i16 == 0) {
                    aVarA.f36239g = 2;
                } else if (i16 == 2) {
                    aVarA.f36239g = i13;
                }
                bVarA = aVarA.a();
            }
            float fU2 = J.c.U(bVarA.f36259n, height, i14, bVarA.f36260o);
            j jVar = (j) cVar.f58a.get(i15);
            d dVar = cVar.f60d;
            float f16 = cVar.f61e;
            TextPaint textPaint = jVar.f92f;
            int i17 = height;
            Bitmap bitmap = bVarA.f36251d;
            int i18 = i14;
            float f17 = bVarA.k;
            int i19 = size;
            float f18 = bVarA.j;
            int i20 = i15;
            int i21 = bVarA.f36256i;
            float f19 = bVarA.f36255h;
            int i22 = bVarA.f36254g;
            float f20 = fU;
            int i23 = bVarA.f36253f;
            float f21 = bVarA.f36252e;
            Layout.Alignment alignment = bVarA.f36250b;
            CharSequence charSequence = bVarA.f36249a;
            boolean z11 = bitmap == null;
            if (z11) {
                if (TextUtils.isEmpty(charSequence)) {
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                    z10 = false;
                } else {
                    f10 = f19;
                    i3 = bVarA.f36257l ? bVarA.f36258m : dVar.c;
                }
                i15 = i20 + 1;
                cVar = this;
                f13 = f14;
                list = list;
                height = i17;
                i14 = i18;
                size = i19;
                fU = f20;
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
            } else {
                f10 = f19;
                i3 = -16777216;
            }
            CharSequence charSequence2 = jVar.f95i;
            if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && G.a(jVar.j, alignment) && jVar.k == bitmap && jVar.f96l == f21 && jVar.f97m == i23) {
                i10 = i22;
                if (Integer.valueOf(jVar.f98n).equals(Integer.valueOf(i10)) && jVar.f99o == f10 && Integer.valueOf(jVar.f100p).equals(Integer.valueOf(i21)) && jVar.f101q == f18 && jVar.f102r == f17 && jVar.f103s == dVar.f63a && jVar.f104t == dVar.f64b && jVar.f105u == i3 && jVar.w == dVar.f65d && jVar.f106v == dVar.f66e && G.a(textPaint.getTypeface(), dVar.f67f) && jVar.x == f20 && jVar.f107y == fU2 && jVar.f108z == f16 && jVar.f78A == paddingLeft && jVar.f79B == paddingTop && jVar.f80C == width && jVar.f81D == paddingBottom) {
                    jVar.a(canvas, z11);
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                    z10 = false;
                }
                i15 = i20 + 1;
                cVar = this;
                f13 = f14;
                list = list;
                height = i17;
                i14 = i18;
                size = i19;
                fU = f20;
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
            } else {
                i10 = i22;
            }
            jVar.f95i = charSequence;
            jVar.j = alignment;
            jVar.k = bitmap;
            jVar.f96l = f21;
            jVar.f97m = i23;
            jVar.f98n = i10;
            jVar.f99o = f10;
            jVar.f100p = i21;
            jVar.f101q = f18;
            jVar.f102r = f17;
            jVar.f103s = dVar.f63a;
            jVar.f104t = dVar.f64b;
            jVar.f105u = i3;
            jVar.w = dVar.f65d;
            jVar.f106v = dVar.f66e;
            textPaint.setTypeface(dVar.f67f);
            jVar.x = f20;
            jVar.f107y = fU2;
            jVar.f108z = f16;
            jVar.f78A = paddingLeft;
            jVar.f79B = paddingTop;
            jVar.f80C = width;
            jVar.f81D = paddingBottom;
            if (z11) {
                jVar.f95i.getClass();
                CharSequence charSequence3 = jVar.f95i;
                SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(jVar.f95i);
                int i24 = jVar.f80C - jVar.f78A;
                int i25 = jVar.f81D - jVar.f79B;
                textPaint.setTextSize(jVar.x);
                int i26 = (int) ((jVar.x * 0.125f) + 0.5f);
                int i27 = i26 * 2;
                int i28 = i24 - i27;
                float f22 = jVar.f101q;
                if (f22 != -3.4028235E38f) {
                    i28 = (int) (i28 * f22);
                }
                int i29 = i28;
                if (i29 <= 0) {
                    Log.w("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                    f20 = f20;
                    paddingLeft = paddingLeft;
                    paddingTop = paddingTop;
                } else {
                    if (jVar.f107y > f14) {
                        f20 = f20;
                        i12 = 0;
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) jVar.f107y), 0, spannableStringBuilder.length(), 16711680);
                    } else {
                        f20 = f20;
                        i12 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    if (jVar.w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i12, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                        int i30 = 0;
                        for (int length = foregroundColorSpanArr.length; i30 < length; length = length) {
                            spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i30]);
                            i30++;
                        }
                    }
                    if (Color.alpha(jVar.f104t) > 0) {
                        int i31 = jVar.w;
                        if (i31 == 0 || i31 == 2) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(jVar.f104t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(jVar.f104t), 0, spannableStringBuilder2.length(), 16711680);
                        }
                    }
                    Layout.Alignment alignment2 = jVar.j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder3, r2, i29, alignment3, jVar.f90d, jVar.f91e, true);
                    jVar.f82E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = jVar.f82E.getLineCount();
                    int i32 = 0;
                    int iMax2 = 0;
                    while (i32 < lineCount) {
                        iMax2 = Math.max((int) Math.ceil(jVar.f82E.getLineWidth(i32)), iMax2);
                        i32++;
                        height2 = height2;
                        lineCount = lineCount;
                        spannableStringBuilder2 = spannableStringBuilder2;
                    }
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    int i33 = height2;
                    int i34 = ((jVar.f101q == -3.4028235E38f || iMax2 >= i29) ? iMax2 : i29) + i27;
                    float f23 = jVar.f99o;
                    if (f23 != -3.4028235E38f) {
                        int iRound3 = Math.round(i24 * f23);
                        int i35 = jVar.f78A;
                        int i36 = iRound3 + i35;
                        int i37 = jVar.f100p;
                        if (i37 == 1) {
                            i36 = ((i36 * 2) - i34) / 2;
                        } else if (i37 == 2) {
                            i36 -= i34;
                        }
                        iMax = Math.max(i36, i35);
                        iMin = Math.min(iMax + i34, jVar.f80C);
                    } else {
                        iMax = jVar.f78A + ((i24 - i34) / 2);
                        iMin = iMax + i34;
                    }
                    int i38 = iMin - iMax;
                    if (i38 <= 0) {
                        Log.w("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f24 = jVar.f96l;
                        if (f24 != -3.4028235E38f) {
                            if (jVar.f97m == 0) {
                                iRound2 = Math.round(i25 * f24) + jVar.f79B;
                                int i39 = jVar.f98n;
                                if (i39 == 2) {
                                    iRound2 -= i33;
                                } else if (i39 == 1) {
                                    iRound2 = ((iRound2 * 2) - i33) / 2;
                                }
                                z10 = false;
                            } else {
                                z10 = false;
                                int lineBottom = jVar.f82E.getLineBottom(0) - jVar.f82E.getLineTop(0);
                                float f25 = jVar.f96l;
                                iRound2 = f25 >= f14 ? Math.round(f25 * lineBottom) + jVar.f79B : (Math.round((f25 + 1.0f) * lineBottom) + jVar.f81D) - i33;
                            }
                            int i40 = iRound2 + i33;
                            int i41 = jVar.f81D;
                            if (i40 > i41) {
                                iRound2 = i41 - i33;
                            } else {
                                int i42 = jVar.f79B;
                                if (iRound2 < i42) {
                                    iRound2 = i42;
                                }
                            }
                        } else {
                            z10 = false;
                            iRound2 = (jVar.f81D - i33) - ((int) (i25 * jVar.f108z));
                        }
                        jVar.f82E = new StaticLayout(spannableStringBuilder3, r2, i38, alignment3, jVar.f90d, jVar.f91e, true);
                        jVar.f83F = new StaticLayout(spannableStringBuilder4, textPaint, i38, alignment3, jVar.f90d, jVar.f91e, true);
                        jVar.f84G = iMax;
                        jVar.f85H = iRound2;
                        jVar.f86I = i26;
                    }
                }
                z10 = false;
            } else {
                paddingLeft = paddingLeft;
                paddingTop = paddingTop;
                z10 = false;
                jVar.k.getClass();
                Bitmap bitmap2 = jVar.k;
                int i43 = jVar.f80C;
                int i44 = jVar.f78A;
                int i45 = jVar.f81D;
                int i46 = jVar.f79B;
                float f26 = i43 - i44;
                float f27 = (jVar.f99o * f26) + i44;
                float f28 = i45 - i46;
                float f29 = (jVar.f96l * f28) + i46;
                int iRound4 = Math.round(f26 * jVar.f101q);
                float f30 = jVar.f102r;
                if (f30 != -3.4028235E38f) {
                    f20 = f20;
                    iRound = Math.round(f28 * f30);
                } else {
                    f20 = f20;
                    iRound = Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound4);
                }
                int i47 = jVar.f100p;
                if (i47 == 2) {
                    f11 = iRound4;
                } else {
                    if (i47 == 1) {
                        f11 = iRound4 / 2;
                    }
                    int iRound5 = Math.round(f27);
                    i11 = jVar.f98n;
                    if (i11 == 2) {
                        f12 = iRound;
                    } else {
                        if (i11 == 1) {
                            f12 = iRound / 2;
                        }
                        int iRound6 = Math.round(f29);
                        jVar.f87J = new Rect(iRound5, iRound6, iRound4 + iRound5, iRound + iRound6);
                    }
                    f29 -= f12;
                    int iRound7 = Math.round(f29);
                    jVar.f87J = new Rect(iRound5, iRound7, iRound4 + iRound5, iRound + iRound7);
                }
                f27 -= f11;
                int iRound8 = Math.round(f27);
                i11 = jVar.f98n;
                if (i11 == 2) {
                    f12 = iRound;
                } else {
                    if (i11 == 1) {
                        f12 = iRound / 2;
                    }
                    int iRound9 = Math.round(f29);
                    jVar.f87J = new Rect(iRound8, iRound9, iRound4 + iRound8, iRound + iRound9);
                }
                f29 -= f12;
                int iRound10 = Math.round(f29);
                jVar.f87J = new Rect(iRound8, iRound10, iRound4 + iRound8, iRound + iRound10);
            }
            jVar.a(canvas, z11);
            i15 = i20 + 1;
            cVar = this;
            f13 = f14;
            list = list;
            height = i17;
            i14 = i18;
            size = i19;
            fU = f20;
            paddingLeft = paddingLeft;
            paddingTop = paddingTop;
        }
    }
}
