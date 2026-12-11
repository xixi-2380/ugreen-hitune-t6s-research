package p001a0;

import Y.c;
import Y.e;
import Y.h;
import Y.l;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f6977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6978b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f6983h;

    public f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f6983h = constraintLayout;
        this.f6977a = constraintLayout2;
    }

    public static boolean a(int i3, int i10, int i11) {
        if (i3 == i10) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i11 == size;
        }
        return false;
    }

    public final void b(e eVar, b bVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        boolean z10;
        int baseline;
        int i3;
        int childMeasureSpec;
        if (eVar == null) {
            return;
        }
        c cVar = eVar.f5812K;
        c cVar2 = eVar.f5810I;
        if (eVar.f5841h0 == 8) {
            bVar.f12570e = 0;
            bVar.f12571f = 0;
            bVar.f12572g = 0;
            return;
        }
        if (eVar.f5822U == null) {
            return;
        }
        r rVar = ConstraintLayout.f12629p;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f12567a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = bVar.f12568b;
        int i10 = bVar.c;
        int i11 = bVar.f12569d;
        int i12 = this.f6978b + this.c;
        int i13 = this.f6979d;
        View view = eVar.f5839g0;
        int[] iArr = c.f6914a;
        int i14 = iArr[constraintWidget$DimensionBehaviour.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f6981f, i13, -2);
            } else if (i14 == 3) {
                int i15 = this.f6981f;
                int i16 = cVar2 != null ? cVar2.f5798g : 0;
                if (cVar != null) {
                    i16 += cVar.f5798g;
                }
                childMeasureSpec = ViewGroup.getChildMeasureSpec(i15, i13 + i16, -1);
            } else if (i14 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f6981f, i13, -2);
                boolean z11 = eVar.f5856r == 1;
                int i17 = bVar.j;
                if (i17 == 1 || i17 == 2) {
                    boolean z12 = view.getMeasuredHeight() == eVar.k();
                    if (bVar.j == 2 || !z11 || ((z11 && z12) || eVar.A())) {
                        childMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.q(), Pow2.MAX_POW2);
                    }
                }
            }
            iMakeMeasureSpec = childMeasureSpec;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, Pow2.MAX_POW2);
        }
        int i18 = iArr[constraintWidget$DimensionBehaviour2.ordinal()];
        if (i18 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, Pow2.MAX_POW2);
        } else if (i18 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f6982g, i12, -2);
        } else if (i18 == 3) {
            int i19 = this.f6982g;
            int i20 = cVar2 != null ? eVar.f5811J.f5798g : 0;
            if (cVar != null) {
                i20 += eVar.f5813L.f5798g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i19, i12 + i20, -1);
        } else if (i18 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f6982g, i12, -2);
            boolean z13 = eVar.f5857s == 1;
            int i21 = bVar.j;
            if (i21 == 1 || i21 == 2) {
                boolean z14 = view.getMeasuredWidth() == eVar.q();
                if (bVar.j == 2 || !z13 || ((z13 && z14) || eVar.B())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.k(), Pow2.MAX_POW2);
                }
            }
        }
        Y.f fVar = (Y.f) eVar.f5822U;
        ConstraintLayout constraintLayout = this.f6983h;
        if (fVar != null && l.c(constraintLayout.f12637i, 256) && view.getMeasuredWidth() == eVar.q() && view.getMeasuredWidth() < fVar.q() && view.getMeasuredHeight() == eVar.k() && view.getMeasuredHeight() < fVar.k() && view.getBaseline() == eVar.f5830b0 && !eVar.z() && a(eVar.f5808G, iMakeMeasureSpec, eVar.q()) && a(eVar.f5809H, iMakeMeasureSpec2, eVar.k())) {
            bVar.f12570e = eVar.q();
            bVar.f12571f = eVar.k();
            bVar.f12572g = eVar.f5830b0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z15 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3;
        boolean z16 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        boolean z17 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z18 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z19 = z15 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        boolean z20 = z16 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        if (view == null) {
            return;
        }
        e eVar2 = (e) view.getLayoutParams();
        int i22 = bVar.j;
        if (i22 != 1 && i22 != 2 && z15 && eVar.f5856r == 0 && z16 && eVar.f5857s == 0) {
            z10 = false;
            i3 = -1;
            baseline = 0;
            iMax = 0;
            iMax2 = 0;
        } else {
            if ((view instanceof s) && (eVar instanceof h)) {
                ((s) view).l((h) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            eVar.f5808G = iMakeMeasureSpec;
            eVar.f5809H = iMakeMeasureSpec2;
            eVar.f5838g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i23 = eVar.f5859u;
            iMax = i23 > 0 ? Math.max(i23, measuredWidth) : measuredWidth;
            int i24 = eVar.f5860v;
            if (i24 > 0) {
                iMax = Math.min(i24, iMax);
            }
            int i25 = eVar.x;
            iMax2 = i25 > 0 ? Math.max(i25, measuredHeight) : measuredHeight;
            int i26 = iMakeMeasureSpec2;
            int i27 = eVar.f5861y;
            if (i27 > 0) {
                iMax2 = Math.min(i27, iMax2);
            }
            if (!l.c(constraintLayout.f12637i, 1)) {
                if (z19 && z17) {
                    iMax = (int) ((iMax2 * eVar.f5824X) + 0.5f);
                } else if (z20 && z18) {
                    iMax2 = (int) ((iMax / eVar.f5824X) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                baseline = baseline2;
                z10 = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, Pow2.MAX_POW2);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, Pow2.MAX_POW2) : i26;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                eVar.f5808G = iMakeMeasureSpec;
                eVar.f5809H = iMakeMeasureSpec3;
                z10 = false;
                eVar.f5838g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
            }
            i3 = -1;
        }
        boolean z21 = baseline != i3 ? true : z10;
        bVar.f12574i = (iMax == bVar.c && iMax2 == bVar.f12569d) ? z10 : true;
        if (eVar2.f6945c0) {
            z21 = true;
        }
        if (z21 && baseline != -1 && eVar.f5830b0 != baseline) {
            bVar.f12574i = true;
        }
        bVar.f12570e = iMax;
        bVar.f12571f = iMax2;
        bVar.f12573h = z21;
        bVar.f12572g = baseline;
    }
}
