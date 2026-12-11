package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.graphics.I;
import androidx.compose.ui.platform.L;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0857d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.r f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f12299b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12305i;
    public w j;
    public androidx.compose.ui.text.z k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f12306l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public F.d f12308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public F.d f12309o;
    public final Object c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Lambda f12307m = new Function1() { // from class: androidx.compose.ui.text.input.CursorAnchorInfoController$textFieldToRootTransform$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            m357invoke58bKbWc(((I) obj).f11124a);
            return kotlin.m.f33901a;
        }

        /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
        public final void m357invoke58bKbWc(float[] fArr) {
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f12310p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f12311q = I.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f12312r = new Matrix();

    public C0857d(androidx.compose.ui.platform.r rVar, m mVar) {
        this.f12298a = rVar;
        this.f12299b = mVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void a() {
        m mVar = this.f12299b;
        ?? r3 = mVar.f12326b;
        InputMethodManager inputMethodManager = (InputMethodManager) r3.getValue();
        View view = mVar.f12325a;
        if (inputMethodManager.isActive(view)) {
            ?? r5 = this.f12307m;
            float[] fArr = this.f12311q;
            r5.invoke(new I(fArr));
            androidx.compose.ui.platform.r rVar = this.f12298a;
            rVar.y();
            I.e(fArr, rVar.f11996J);
            float fD = F.c.d(rVar.f12000N);
            float fE = F.c.e(rVar.f12000N);
            float[] fArr2 = rVar.f11995I;
            Function1 function1 = L.f11848a;
            I.d(fArr2);
            I.f(fArr2, fD, fE);
            L.b(fArr, fArr2);
            Matrix matrix = this.f12312r;
            androidx.compose.ui.graphics.C.p(matrix, fArr);
            w wVar = this.j;
            kotlin.jvm.internal.h.d(wVar);
            long j = wVar.f12345b;
            q qVar = this.f12306l;
            kotlin.jvm.internal.h.d(qVar);
            androidx.compose.ui.text.z zVar = this.k;
            kotlin.jvm.internal.h.d(zVar);
            F.d dVar = this.f12308n;
            kotlin.jvm.internal.h.d(dVar);
            F.d dVar2 = this.f12309o;
            kotlin.jvm.internal.h.d(dVar2);
            boolean z10 = this.f12302f;
            boolean z11 = this.f12303g;
            boolean z12 = this.f12304h;
            boolean z13 = this.f12305i;
            CursorAnchorInfo.Builder builder = this.f12310p;
            builder.reset();
            builder.setMatrix(matrix);
            androidx.compose.ui.text.A a2 = wVar.c;
            int iF = androidx.compose.ui.text.A.f(j);
            builder.setSelectionRange(iF, androidx.compose.ui.text.A.e(j));
            if (z10 && iF >= 0) {
                int iG = qVar.g(iF);
                F.d dVarC = zVar.c(iG);
                float fO = p000a.a.o(dVarC.f1555a, CropImageView.DEFAULT_ASPECT_RATIO, (int) (zVar.c >> 32));
                boolean zP = F0.a.p(dVar, fO, dVarC.f1556b);
                boolean zP2 = F0.a.p(dVar, fO, dVarC.f1557d);
                boolean z14 = zVar.a(iG) == ResolvedTextDirection.Rtl;
                int i3 = (zP || zP2) ? 1 : 0;
                if (!zP || !zP2) {
                    i3 |= 2;
                }
                if (z14) {
                    i3 |= 4;
                }
                int i10 = i3;
                float f10 = dVarC.f1556b;
                float f11 = dVarC.f1557d;
                builder.setInsertionMarkerLocation(fO, f10, f11, f11, i10);
            }
            if (z11) {
                int iF2 = a2 != null ? androidx.compose.ui.text.A.f(a2.f12168a) : -1;
                int iE = a2 != null ? androidx.compose.ui.text.A.e(a2.f12168a) : -1;
                if (iF2 >= 0 && iF2 < iE) {
                    builder.setComposingText(iF2, wVar.f12344a.f12237a.subSequence(iF2, iE));
                    int iG2 = qVar.g(iF2);
                    int iG3 = qVar.g(iE);
                    float[] fArr3 = new float[(iG3 - iG2) * 4];
                    zVar.f12469b.a(androidx.compose.ui.text.x.b(iG2, iG3), fArr3);
                    int i11 = iF2;
                    while (i11 < iE) {
                        int iG4 = qVar.g(i11);
                        int i12 = (iG4 - iG2) * 4;
                        float f12 = fArr3[i12];
                        int i13 = iE;
                        float f13 = fArr3[i12 + 1];
                        int i14 = iG2;
                        float f14 = fArr3[i12 + 2];
                        float f15 = fArr3[i12 + 3];
                        int i15 = i11;
                        int i16 = (dVar.c <= f12 || f14 <= dVar.f1555a || dVar.f1557d <= f13 || f15 <= dVar.f1556b) ? 0 : 1;
                        if (!F0.a.p(dVar, f12, f13) || !F0.a.p(dVar, f14, f15)) {
                            i16 |= 2;
                        }
                        if (zVar.a(iG4) == ResolvedTextDirection.Rtl) {
                            i16 |= 4;
                        }
                        builder.addCharacterBounds(i15, f12, f13, f14, f15, i16);
                        i11 = i15 + 1;
                        iE = i13;
                        iG2 = i14;
                    }
                }
            }
            int i17 = Build.VERSION.SDK_INT;
            if (i17 >= 33 && z12) {
                AbstractC0855b.a(builder, dVar2);
            }
            if (i17 >= 34 && z13) {
                AbstractC0856c.a(builder, zVar, dVar);
            }
            ((InputMethodManager) r3.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f12301e = false;
        }
    }
}
