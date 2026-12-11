package androidx.compose.ui.text;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.M;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.text.BreakIterator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f12468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f12469b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f12470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f12471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12472f;

    public z(y yVar, i iVar, long j) {
        this.f12468a = yVar;
        this.f12469b = iVar;
        this.c = j;
        ArrayList arrayList = iVar.f12277h;
        boolean zIsEmpty = arrayList.isEmpty();
        float fC = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f12470d = zIsEmpty ? 0.0f : ((k) arrayList.get(0)).f12354a.f12224d.c(0);
        if (!arrayList.isEmpty()) {
            k kVar = (k) kotlin.collections.s.K0(arrayList);
            androidx.compose.ui.text.android.t tVar = kVar.f12354a.f12224d;
            fC = tVar.c(tVar.f12211d - 1) + kVar.f12358f;
        }
        this.f12471e = fC;
        this.f12472f = iVar.f12276g;
    }

    public final ResolvedTextDirection a(int i3) {
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        iVar.f(i3);
        k kVar = (k) arrayList.get(i3 == iVar.f12271a.f12350a.f12237a.length() ? kotlin.collections.t.a0(arrayList) : x.f(i3, arrayList));
        return kVar.f12354a.f12224d.c.isRtlCharAt(kVar.a(i3)) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }

    public final F.d b(int i3) {
        float fH;
        float fH2;
        float fG;
        float fG2;
        i iVar = this.f12469b;
        iVar.e(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.f(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int iA = kVar.a(i3);
        CharSequence charSequence = c0846b.f12225e;
        if (iA < 0 || iA >= charSequence.length()) {
            StringBuilder sbP = D0.c.p(iA, "offset(", ") is out of bounds [0,");
            sbP.append(charSequence.length());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        Layout layout = tVar.c;
        int lineForOffset = layout.getLineForOffset(iA);
        float f10 = tVar.f(lineForOffset);
        float fD = tVar.d(lineForOffset);
        boolean z10 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fG = tVar.h(iA, false);
                fG2 = tVar.h(iA + 1, true);
            } else if (zIsRtlCharAt) {
                fG = tVar.g(iA, false);
                fG2 = tVar.g(iA + 1, true);
            } else {
                fH = tVar.h(iA, false);
                fH2 = tVar.h(iA + 1, true);
            }
            float f11 = fG;
            fH = fG2;
            fH2 = f11;
        } else {
            fH = tVar.g(iA, false);
            fH2 = tVar.g(iA + 1, true);
        }
        RectF rectF = new RectF(fH, f10, fH2, fD);
        float f12 = rectF.left;
        float f13 = rectF.top;
        float f14 = rectF.right;
        float f15 = rectF.bottom;
        long jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12358f);
        return new F.d(F.c.d(jB) + f12, F.c.e(jB) + f13, F.c.d(jB) + f14, F.c.e(jB) + f15);
    }

    public final F.d c(int i3) {
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        iVar.f(i3);
        k kVar = (k) arrayList.get(i3 == iVar.f12271a.f12350a.f12237a.length() ? kotlin.collections.t.a0(arrayList) : x.f(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int iA = kVar.a(i3);
        CharSequence charSequence = c0846b.f12225e;
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        if (iA < 0 || iA > charSequence.length()) {
            StringBuilder sbP = D0.c.p(iA, "offset(", ") is out of bounds [0,");
            sbP.append(charSequence.length());
            sbP.append(']');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        float fG = tVar.g(iA, false);
        int lineForOffset = tVar.c.getLineForOffset(iA);
        float f10 = tVar.f(lineForOffset);
        float fD = tVar.d(lineForOffset);
        long jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12358f);
        return new F.d(F.c.d(jB) + fG, F.c.e(jB) + f10, F.c.d(jB) + fG, F.c.e(jB) + fD);
    }

    public final boolean d() {
        long j = this.c;
        float f10 = (int) (j >> 32);
        i iVar = this.f12469b;
        return f10 < iVar.f12273d || iVar.c || ((float) ((int) (j & 4294967295L))) < iVar.f12274e;
    }

    public final float e(int i3) {
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        return c0846b.f12224d.d(i3 - kVar.f12356d) + kVar.f12358f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f12468a.equals(zVar.f12468a) && this.f12469b.equals(zVar.f12469b) && T.k.a(this.c, zVar.c) && this.f12470d == zVar.f12470d && this.f12471e == zVar.f12471e && kotlin.jvm.internal.h.b(this.f12472f, zVar.f12472f);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.Lazy] */
    public final int f(int i3, boolean z10) {
        int iE;
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int i10 = i3 - kVar.f12356d;
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        if (z10) {
            Layout layout = tVar.c;
            if (layout.getEllipsisStart(i10) == 0) {
                androidx.compose.ui.text.android.h hVar = (androidx.compose.ui.text.android.h) tVar.f12219n.getValue();
                Layout layout2 = hVar.f12183a;
                iE = hVar.c(layout2.getLineEnd(i10), layout2.getLineStart(i10));
            } else {
                iE = layout.getEllipsisStart(i10) + layout.getLineStart(i10);
            }
        } else {
            iE = tVar.e(i10);
        }
        return iE + kVar.f12355b;
    }

    public final int g(int i3) {
        int iF;
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        if (i3 >= iVar.f12271a.f12350a.f12237a.length()) {
            iF = kotlin.collections.t.a0(arrayList);
        } else {
            iF = i3 < 0 ? 0 : x.f(i3, arrayList);
        }
        k kVar = (k) arrayList.get(iF);
        return kVar.f12354a.f12224d.c.getLineForOffset(kVar.a(i3)) + kVar.f12356d;
    }

    public final int h(float f10) {
        int iA0;
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            iA0 = 0;
        } else {
            iA0 = f10 >= iVar.f12274e ? kotlin.collections.t.a0(arrayList) : x.h(arrayList, f10);
        }
        k kVar = (k) arrayList.get(iA0);
        int i3 = kVar.c - kVar.f12355b;
        int i10 = kVar.f12356d;
        if (i3 == 0) {
            return i10;
        }
        C0846b c0846b = kVar.f12354a;
        float f11 = f10 - kVar.f12358f;
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        return tVar.c.getLineForVertical(((int) f11) - tVar.f12212e) + i10;
    }

    public final int hashCode() {
        return this.f12472f.hashCode() + d1.b(d1.b(d1.d((this.f12469b.hashCode() + (this.f12468a.hashCode() * 31)) * 31, 31, this.c), this.f12470d, 31), this.f12471e, 31);
    }

    public final float i(int i3) {
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int i10 = i3 - kVar.f12356d;
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        return tVar.c.getLineLeft(i10) + (i10 == tVar.f12211d + (-1) ? tVar.f12214g : CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public final float j(int i3) {
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int i10 = i3 - kVar.f12356d;
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        return tVar.c.getLineRight(i10) + (i10 == tVar.f12211d + (-1) ? tVar.f12215h : CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public final int k(int i3) {
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        return c0846b.f12224d.c.getLineStart(i3 - kVar.f12356d) + kVar.f12355b;
    }

    public final float l(int i3) {
        i iVar = this.f12469b;
        iVar.g(i3);
        ArrayList arrayList = iVar.f12277h;
        k kVar = (k) arrayList.get(x.g(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        return c0846b.f12224d.f(i3 - kVar.f12356d) + kVar.f12358f;
    }

    public final ResolvedTextDirection m(int i3) {
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        iVar.f(i3);
        k kVar = (k) arrayList.get(i3 == iVar.f12271a.f12350a.f12237a.length() ? kotlin.collections.t.a0(arrayList) : x.f(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int iA = kVar.a(i3);
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        return tVar.c.getParagraphDirection(tVar.c.getLineForOffset(iA)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final C0726i n(final int i3, final int i10) {
        i iVar = this.f12469b;
        f fVar = iVar.f12271a.f12350a;
        if (i3 < 0 || i3 > i10 || i10 > fVar.f12237a.length()) {
            StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "Start(", ") or End(", ") is out of range [0..");
            sbL.append(fVar.f12237a.length());
            sbL.append("), or start > end!");
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (i3 == i10) {
            return androidx.compose.ui.graphics.C.g();
        }
        final C0726i c0726iG = androidx.compose.ui.graphics.C.g();
        x.i(iVar.f12277h, x.b(i3, i10), new Function1() { // from class: androidx.compose.ui.text.MultiParagraph$getPathForRange$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((k) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(k kVar) {
                M m2 = c0726iG;
                int i11 = i3;
                int i12 = i10;
                C0846b c0846b = kVar.f12354a;
                int iA = kVar.a(i11);
                int iA2 = kVar.a(i12);
                CharSequence charSequence = c0846b.f12225e;
                if (iA < 0 || iA > iA2 || iA2 > charSequence.length()) {
                    StringBuilder sbL2 = androidx.media3.common.d.l(iA, iA2, "start(", ") or end(", ") is out of range [0..");
                    sbL2.append(charSequence.length());
                    sbL2.append("], or start > end!");
                    throw new IllegalArgumentException(sbL2.toString().toString());
                }
                Path path = new Path();
                androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
                tVar.c.getSelectionPath(iA, iA2, path);
                int i13 = tVar.f12212e;
                if (i13 != 0 && !path.isEmpty()) {
                    path.offset(CropImageView.DEFAULT_ASPECT_RATIO, i13);
                }
                long jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12358f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(F.c.d(jB), F.c.e(jB));
                path.transform(matrix);
                long j = F.c.f1550b;
                ((C0726i) m2).f11241a.addPath(path, F.c.d(j), F.c.e(j));
            }
        });
        return c0726iG;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlin.Lazy] */
    public final long o(int i3) {
        int iPreceding;
        int iPreceding2;
        int iFollowing;
        int iFollowing2;
        i iVar = this.f12469b;
        ArrayList arrayList = iVar.f12277h;
        iVar.f(i3);
        k kVar = (k) arrayList.get(i3 == iVar.f12271a.f12350a.f12237a.length() ? kotlin.collections.t.a0(arrayList) : x.f(i3, arrayList));
        ?? r3 = kVar.f12354a.f12227g;
        int iA = kVar.a(i3);
        C4.D d10 = ((P.a) r3.getValue()).f3959a;
        d10.b(iA);
        BreakIterator breakIterator = (BreakIterator) d10.f569e;
        if (d10.i(breakIterator.preceding(iA))) {
            d10.b(iA);
            iPreceding = iA;
            while (iPreceding != -1 && (!d10.i(iPreceding) || d10.g(iPreceding))) {
                d10.b(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            d10.b(iA);
            if (d10.h(iA)) {
                if (!breakIterator.isBoundary(iA) || d10.f(iA)) {
                    iPreceding2 = breakIterator.preceding(iA);
                    iPreceding = iPreceding2;
                } else {
                    iPreceding = iA;
                }
            } else if (d10.f(iA)) {
                iPreceding2 = breakIterator.preceding(iA);
                iPreceding = iPreceding2;
            } else {
                iPreceding = -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iA;
        }
        C4.D d11 = ((P.a) r3.getValue()).f3959a;
        d11.b(iA);
        BreakIterator breakIterator2 = (BreakIterator) d11.f569e;
        if (d11.g(breakIterator2.following(iA))) {
            d11.b(iA);
            iFollowing = iA;
            while (iFollowing != -1 && (d11.i(iFollowing) || !d11.g(iFollowing))) {
                d11.b(iFollowing);
                iFollowing = breakIterator2.following(iFollowing);
            }
        } else {
            d11.b(iA);
            if (d11.f(iA)) {
                if (!breakIterator2.isBoundary(iA) || d11.h(iA)) {
                    iFollowing2 = breakIterator2.following(iA);
                    iFollowing = iFollowing2;
                } else {
                    iFollowing = iA;
                }
            } else if (d11.h(iA)) {
                iFollowing2 = breakIterator2.following(iA);
                iFollowing = iFollowing2;
            } else {
                iFollowing = -1;
            }
        }
        if (iFollowing != -1) {
            iA = iFollowing;
        }
        long jB = x.b(iPreceding, iA);
        int i10 = A.c;
        int i11 = kVar.f12355b;
        return x.b(((int) (jB >> 32)) + i11, ((int) (jB & 4294967295L)) + i11);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f12468a + ", multiParagraph=" + this.f12469b + ", size=" + ((Object) T.k.b(this.c)) + ", firstBaseline=" + this.f12470d + ", lastBaseline=" + this.f12471e + ", placeholderRects=" + this.f12472f + ')';
    }
}
