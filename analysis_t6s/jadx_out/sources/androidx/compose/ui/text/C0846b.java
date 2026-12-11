package androidx.compose.ui.text;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;

/* JADX INFO: renamed from: androidx.compose.ui.text.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0846b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.c f12222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12223b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.android.t f12224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f12225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f12227g;

    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x012e  */
    public C0846b(androidx.compose.ui.text.platform.c cVar, int i3, boolean z10, long j) {
        CharSequence charSequence;
        int i10;
        int i11;
        TextUtils.TruncateAt truncateAt;
        androidx.compose.ui.text.platform.style.b[] bVarArr;
        Object obj;
        F.d dVar;
        float fG;
        int i12;
        Spannable spannableString;
        this.f12222a = cVar;
        this.f12223b = i3;
        this.c = j;
        if (T.a.j(j) != 0 || T.a.k(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i3 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        B b10 = cVar.f12376b;
        CharSequence charSequence2 = cVar.f12381h;
        if (z10 && !T.m.a(b10.f12170a.f12449h, G2.a.w(0)) && !T.m.a(b10.f12170a.f12449h, T.m.c) && (i12 = b10.f12171b.f12362a) != Integer.MIN_VALUE && i12 != 5 && i12 != 4 && charSequence2.length() != 0) {
            if (charSequence2 instanceof Spannable) {
                charSequence = charSequence2;
                spannableString = (Spannable) charSequence2;
            } else {
                charSequence = charSequence2;
                spannableString = new SpannableString(charSequence2);
            }
            spannableString.setSpan(new Q.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
            charSequence = spannableString;
        }
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        charSequence = charSequence2;
        this.f12225e = charSequence;
        n nVar = b10.f12171b;
        v vVar = b10.f12170a;
        int i13 = nVar.f12362a;
        int i14 = 3;
        int i15 = i13 == 1 ? 3 : i13 == 2 ? 4 : i13 == 3 ? 2 : (i13 != 5 && i13 == 6) ? 1 : 0;
        int i16 = i13 == 4 ? 1 : 0;
        int i17 = nVar.f12368h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i18 = nVar.f12367g;
        int i19 = i18 & 255;
        if (i19 == 1) {
            i10 = 0;
        } else if (i19 == 2) {
            i10 = 1;
        } else if (i19 == 3) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        int i20 = (i18 >> 8) & 255;
        if (i20 == 1) {
            i14 = 0;
        } else if (i20 == 2) {
            i14 = 1;
        } else if (i20 == 3) {
            i14 = 2;
        } else if (i20 != 4) {
            i14 = 0;
        }
        int i21 = (i18 >> 16) & 255;
        int i22 = (i21 != 1 && i21 == 2) ? 1 : 0;
        if (z10) {
            int i23 = i15;
            truncateAt = TextUtils.TruncateAt.END;
            i11 = i23;
        } else {
            i11 = i15;
            truncateAt = null;
        }
        androidx.compose.ui.text.android.t tVarA = a(i11, i16, truncateAt, i3, i17, i10, i14, i22);
        int i24 = tVarA.f12211d;
        if (z10) {
            int i25 = i11;
            if (tVarA.a() <= T.a.h(j) || i3 <= 1) {
                this.f12224d = tVarA;
            } else {
                int iH = T.a.h(j);
                for (int i26 = 0; i26 < i24; i26++) {
                    if (tVarA.d(i26) > iH) {
                        i24 = i26;
                        break;
                    }
                }
                if (i24 >= 0 && i24 != this.f12223b) {
                    tVarA = a(i25, i16, truncateAt, i24 < 1 ? 1 : i24, i17, i10, i14, i22);
                }
                this.f12224d = tVarA;
            }
        } else {
            this.f12224d = tVarA;
        }
        this.f12222a.f12380g.a(vVar.f12443a.d(), com.bumptech.glide.d.a(c(), b()), vVar.f12443a.a());
        Layout layout = this.f12224d.c;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            kotlin.jvm.internal.h.e(text, "null cannot be cast to non-null type android.text.Spanned");
            bVarArr = (androidx.compose.ui.text.platform.style.b[]) ((Spanned) text).getSpans(0, layout.getText().length(), androidx.compose.ui.text.platform.style.b.class);
            if (bVarArr.length == 0) {
                bVarArr = new androidx.compose.ui.text.platform.style.b[0];
            }
        } else {
            bVarArr = new androidx.compose.ui.text.platform.style.b[0];
        }
        for (androidx.compose.ui.text.platform.style.b bVar : bVarArr) {
            bVar.c.setValue(new F.f(com.bumptech.glide.d.a(c(), b())));
        }
        CharSequence charSequence3 = this.f12225e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence3;
            Object[] spans = spanned.getSpans(0, charSequence3.length(), Q.i.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                Q.i iVar = (Q.i) obj2;
                int spanStart = spanned.getSpanStart(iVar);
                int spanEnd = spanned.getSpanEnd(iVar);
                int lineForOffset = this.f12224d.c.getLineForOffset(spanStart);
                boolean z11 = lineForOffset >= this.f12223b;
                boolean z12 = this.f12224d.c.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f12224d.c.getEllipsisStart(lineForOffset);
                boolean z13 = spanEnd > this.f12224d.e(lineForOffset);
                if (z12 || z13 || z11) {
                    dVar = null;
                } else {
                    int i27 = AbstractC0845a.f12175a[(this.f12224d.c.isRtlCharAt(spanStart) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr).ordinal()];
                    if (i27 == 1) {
                        fG = this.f12224d.g(spanStart, false);
                    } else {
                        if (i27 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        float fG2 = this.f12224d.g(spanStart, false);
                        if (!iVar.f4144d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fG = fG2 - iVar.f4143b;
                    }
                    if (!iVar.f4144d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f10 = iVar.f4143b + fG;
                    float fC = this.f12224d.c(lineForOffset) - iVar.b();
                    dVar = new F.d(fG, fC, f10, iVar.b() + fC);
                }
                arrayList.add(dVar);
            }
            obj = arrayList;
        } else {
            obj = EmptyList.INSTANCE;
        }
        this.f12226f = obj;
        this.f12227g = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.text.AndroidParagraph$wordBoundary$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final P.a invoke() {
                return new P.a(this.this$0.f12222a.f12380g.getTextLocale(), this.this$0.f12224d.c.getText());
            }
        });
    }

    public final androidx.compose.ui.text.android.t a(int i3, int i10, TextUtils.TruncateAt truncateAt, int i11, int i12, int i13, int i14, int i15) {
        p pVar;
        float fC = c();
        androidx.compose.ui.text.platform.c cVar = this.f12222a;
        androidx.compose.ui.text.platform.d dVar = cVar.f12380g;
        int i16 = cVar.f12383l;
        androidx.compose.ui.text.android.i iVar = cVar.f12382i;
        B b10 = cVar.f12376b;
        androidx.compose.ui.text.platform.a aVar = androidx.compose.ui.text.platform.b.f12374a;
        r rVar = b10.c;
        return new androidx.compose.ui.text.android.t(this.f12225e, fC, dVar, i3, truncateAt, i16, (rVar == null || (pVar = rVar.f12400b) == null) ? false : pVar.f12373a, i11, i13, i14, i15, i12, i10, iVar);
    }

    public final float b() {
        return this.f12224d.a();
    }

    public final float c() {
        return T.a.i(this.c);
    }

    public final void d(InterfaceC0735s interfaceC0735s) {
        Canvas canvasA = AbstractC0722e.a(interfaceC0735s);
        androidx.compose.ui.text.android.t tVar = this.f12224d;
        if (tVar.f12210b) {
            canvasA.save();
            canvasA.clipRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, c(), b());
        }
        int i3 = tVar.f12212e;
        if (canvasA.getClipBounds(tVar.f12218m)) {
            if (i3 != 0) {
                canvasA.translate(CropImageView.DEFAULT_ASPECT_RATIO, i3);
            }
            androidx.compose.ui.text.android.s sVar = androidx.compose.ui.text.android.u.f12220a;
            sVar.f12208a = canvasA;
            tVar.c.draw(sVar);
            if (i3 != 0) {
                canvasA.translate(CropImageView.DEFAULT_ASPECT_RATIO, (-1) * i3);
            }
        }
        if (tVar.f12210b) {
            canvasA.restore();
        }
    }

    public final void e(InterfaceC0735s interfaceC0735s, long j, V v3, androidx.compose.ui.text.style.i iVar, G.f fVar) {
        androidx.compose.ui.text.platform.d dVar = this.f12222a.f12380g;
        C4.u uVar = dVar.f12384a;
        int i3 = uVar.c;
        if (j != C0737u.f11263f) {
            uVar.p(j);
            uVar.t(null);
        }
        dVar.c(v3);
        dVar.d(iVar);
        dVar.b(fVar);
        dVar.f12384a.o(3);
        d(interfaceC0735s);
        dVar.f12384a.o(i3);
    }

    public final void f(InterfaceC0735s interfaceC0735s, AbstractC0734q abstractC0734q, float f10, V v3, androidx.compose.ui.text.style.i iVar, G.f fVar) {
        androidx.compose.ui.text.platform.d dVar = this.f12222a.f12380g;
        int i3 = dVar.f12384a.c;
        dVar.a(abstractC0734q, com.bumptech.glide.d.a(c(), b()), f10);
        dVar.c(v3);
        dVar.d(iVar);
        dVar.b(fVar);
        dVar.f12384a.o(3);
        d(interfaceC0735s);
        dVar.f12384a.o(i3);
    }
}
