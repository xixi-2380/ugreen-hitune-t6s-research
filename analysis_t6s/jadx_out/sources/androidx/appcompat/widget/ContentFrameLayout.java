package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.C0882k0;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f7617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f7618b;
    public TypedValue c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f7619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f7620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f7621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f7622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0333j0 f7623h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f7622g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f7620e == null) {
            this.f7620e = new TypedValue();
        }
        return this.f7620e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f7621f == null) {
            this.f7621f = new TypedValue();
        }
        return this.f7621f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return this.c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f7619d == null) {
            this.f7619d = new TypedValue();
        }
        return this.f7619d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f7617a == null) {
            this.f7617a = new TypedValue();
        }
        return this.f7617a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f7618b == null) {
            this.f7618b = new TypedValue();
        }
        return this.f7618b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0333j0 interfaceC0333j0 = this.f7623h;
        if (interfaceC0333j0 != null) {
            interfaceC0333j0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0338m c0338m;
        super.onDetachedFromWindow();
        InterfaceC0333j0 interfaceC0333j0 = this.f7623h;
        if (interfaceC0333j0 != null) {
            p107i.y yVar = (p107i.y) ((com.ugreen.unisdk.h6magic.utlis.g) interfaceC0333j0).f29948b;
            InterfaceC0335k0 interfaceC0335k0 = yVar.f31040r;
            if (interfaceC0335k0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0335k0;
                actionBarOverlayLayout.e();
                ActionMenuView actionMenuView = ((u1) actionBarOverlayLayout.f7574e).f7967a.f7748a;
                if (actionMenuView != null && (c0338m = actionMenuView.f7597t) != null) {
                    c0338m.l();
                    C0326g c0326g = c0338m.f7906u;
                    if (c0326g != null && c0326g.b()) {
                        c0326g.f36090i.dismiss();
                    }
                }
            }
            if (yVar.w != null) {
                yVar.f31034l.getDecorView().removeCallbacks(yVar.x);
                if (yVar.w.isShowing()) {
                    try {
                        yVar.w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                yVar.w = null;
            }
            C0882k0 c0882k0 = yVar.f31045y;
            if (c0882k0 != null) {
                c0882k0.b();
            }
            p167n.j jVar = yVar.G(0).f30992h;
            if (jVar != null) {
                jVar.c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        int iMakeMeasureSpec;
        boolean z10;
        int iMakeMeasureSpec2;
        int i11;
        int i12;
        float fraction;
        int i13;
        int i14;
        float fraction2;
        int i15;
        int i16;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z11 = true;
        boolean z12 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i10);
        Rect rect = this.f7622g;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i3;
            z10 = false;
        } else {
            TypedValue typedValue = z12 ? this.f7619d : this.c;
            if (typedValue == null || (i15 = typedValue.type) == 0) {
                iMakeMeasureSpec = i3;
                z10 = false;
            } else {
                if (i15 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i15 == 6) {
                        int i17 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i17, i17);
                    } else {
                        i16 = 0;
                    }
                    if (i16 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i16 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), Pow2.MAX_POW2);
                        z10 = true;
                    } else {
                        iMakeMeasureSpec = i3;
                        z10 = false;
                    }
                }
                i16 = (int) fraction3;
                if (i16 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i16 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), Pow2.MAX_POW2);
                    z10 = true;
                } else {
                    iMakeMeasureSpec = i3;
                    z10 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i10;
        } else {
            TypedValue typedValue2 = z12 ? this.f7620e : this.f7621f;
            if (typedValue2 == null || (i13 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i10;
            } else {
                if (i13 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i13 == 6) {
                        int i18 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i18, i18);
                    } else {
                        i14 = 0;
                    }
                    if (i14 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i14 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i10)), Pow2.MAX_POW2);
                    } else {
                        iMakeMeasureSpec2 = i10;
                    }
                }
                i14 = (int) fraction2;
                if (i14 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i14 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i10)), Pow2.MAX_POW2);
                } else {
                    iMakeMeasureSpec2 = i10;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, Pow2.MAX_POW2);
        if (z10 || mode != Integer.MIN_VALUE) {
            z11 = false;
        } else {
            TypedValue typedValue3 = z12 ? this.f7618b : this.f7617a;
            if (typedValue3 == null || (i11 = typedValue3.type) == 0) {
                z11 = false;
            } else {
                if (i11 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i11 == 6) {
                        int i19 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i19, i19);
                    } else {
                        i12 = 0;
                    }
                    if (i12 > 0) {
                        i12 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i12) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i12, Pow2.MAX_POW2);
                    } else {
                        z11 = false;
                    }
                }
                i12 = (int) fraction;
                if (i12 > 0) {
                    i12 -= rect.left + rect.right;
                }
                if (measuredWidth < i12) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i12, Pow2.MAX_POW2);
                } else {
                    z11 = false;
                }
            }
        }
        if (z11) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(InterfaceC0333j0 interfaceC0333j0) {
        this.f7623h = interfaceC0333j0;
    }
}
