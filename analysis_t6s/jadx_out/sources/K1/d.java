package K1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import com.aitsuki.swipe.SwipeLayout;
import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.th3rdwave.safeareacontext.g;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g {
    public final /* synthetic */ int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3036l;

    public /* synthetic */ d(Object obj, int i3) {
        this.k = i3;
        this.f3036l = obj;
    }

    @Override // com.th3rdwave.safeareacontext.g
    public int B(View view) {
        switch (this.k) {
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3036l;
                return sideSheetBehavior.f21345l + sideSheetBehavior.f21348o;
            default:
                return super.B(view);
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public int C() {
        switch (this.k) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3036l;
                return bottomSheetBehavior.f21068I ? bottomSheetBehavior.f21079T : bottomSheetBehavior.f21066G;
            default:
                return super.C();
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public void H(int i3, int i10) {
        switch (this.k) {
            case 3:
                if (!((SwipeRevealLayout) this.f3036l).j) {
                    SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) this.f3036l;
                    int i11 = swipeRevealLayout.f19869o;
                    boolean z10 = false;
                    boolean z11 = i11 == 2 && i3 == 1;
                    boolean z12 = i11 == 1 && i3 == 2;
                    boolean z13 = i11 == 8 && i3 == 4;
                    if (i11 == 4 && i3 == 8) {
                        z10 = true;
                    }
                    if (z11 || z12 || z13 || z10) {
                        swipeRevealLayout.f19873s.c(i10, swipeRevealLayout.f19858a);
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void K(int i3) {
        int i10 = this.k;
        Object obj = this.f3036l;
        switch (i10) {
            case 0:
                ThreadLocal threadLocal = SwipeLayout.f14753u;
                ((SwipeLayout) obj).f(i3);
                break;
            case 1:
                if (i3 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                    if (bottomSheetBehavior.f21070K) {
                        bottomSheetBehavior.O(1);
                    }
                }
                break;
            case 2:
                if (i3 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                    if (sideSheetBehavior.f21342g) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
            default:
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) obj;
                Rect rect = swipeRevealLayout.c;
                if (i3 == 0) {
                    int i11 = swipeRevealLayout.f19869o;
                    if (i11 == 1 || i11 == 2) {
                        swipeRevealLayout.f19858a.getLeft();
                        int i12 = rect.left;
                    } else {
                        swipeRevealLayout.f19858a.getTop();
                        int i13 = rect.top;
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void L(View child, int i3, int i10, int i11, int i12) {
        View view;
        float right;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i13 = this.k;
        Object obj = this.f3036l;
        switch (i13) {
            case 0:
                h.g(child, "child");
                SwipeLayout swipeLayout = (SwipeLayout) obj;
                b bVar = swipeLayout.f14768r;
                View view2 = swipeLayout.f14765o;
                if (view2 == null || (view = swipeLayout.f14762l) == null) {
                    return;
                }
                if (view.equals(swipeLayout.f14766p)) {
                    right = (view2.getLeft() - swipeLayout.getPaddingLeft()) / view.getWidth();
                    int paddingLeft = swipeLayout.getPaddingLeft();
                    swipeLayout.getPaddingTop();
                    int left = view2.getLeft();
                    swipeLayout.getBottom();
                    swipeLayout.getPaddingBottom();
                    bVar.b(view, paddingLeft, left);
                } else {
                    right = (((swipeLayout.getRight() - swipeLayout.getLeft()) - swipeLayout.getPaddingRight()) - view2.getRight()) / view.getWidth();
                    int right2 = view2.getRight();
                    swipeLayout.getPaddingTop();
                    int right3 = (swipeLayout.getRight() - swipeLayout.getLeft()) - swipeLayout.getPaddingRight();
                    swipeLayout.getBottom();
                    swipeLayout.getPaddingBottom();
                    bVar.b(view, right2, right3);
                }
                if (swipeLayout.onScreen == right) {
                    return;
                }
                swipeLayout.b(view, right);
                return;
            case 1:
                ((BottomSheetBehavior) obj).A(i10);
                return;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.f21350q;
                View view3 = weakReference != null ? (View) weakReference.get() : null;
                if (view3 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams()) != null) {
                    sideSheetBehavior.f21337a.g0(marginLayoutParams, child.getLeft(), child.getRight());
                    view3.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f21355v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f21337a.i(i3);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC1141j.j(it);
                }
                return;
            default:
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) obj;
                if (swipeRevealLayout.f19866l == 1) {
                    int i14 = swipeRevealLayout.f19869o;
                    if (i14 == 1 || i14 == 2) {
                        swipeRevealLayout.f19859b.offsetLeftAndRight(i11);
                    } else {
                        swipeRevealLayout.f19859b.offsetTopAndBottom(i12);
                    }
                }
                if (swipeRevealLayout.f19858a.getLeft() == swipeRevealLayout.f19867m) {
                    swipeRevealLayout.f19858a.getTop();
                    int i15 = swipeRevealLayout.f19868n;
                }
                swipeRevealLayout.getClass();
                swipeRevealLayout.f19867m = swipeRevealLayout.f19858a.getLeft();
                swipeRevealLayout.f19868n = swipeRevealLayout.f19858a.getTop();
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                swipeRevealLayout.postInvalidateOnAnimation();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x012f  */
    @Override // com.th3rdwave.safeareacontext.g
    public final void M(float f10, float f11, View releasedChild) {
        int i3;
        switch (this.k) {
            case 0:
                h.g(releasedChild, "releasedChild");
                SwipeLayout swipeLayout = (SwipeLayout) this.f3036l;
                int i10 = swipeLayout.f14757e;
                View view = swipeLayout.f14762l;
                if (view != null) {
                    if (!view.equals(swipeLayout.f14766p)) {
                        if (f10 < (-i10)) {
                            swipeLayout.d(true);
                        } else if (f10 > i10) {
                            swipeLayout.a();
                        } else if (swipeLayout.getOnScreen() <= 0.5f) {
                            swipeLayout.a();
                        } else {
                            swipeLayout.d(true);
                        }
                    } else if (f10 > i10) {
                        swipeLayout.d(true);
                    } else if (f10 < (-i10)) {
                        swipeLayout.a();
                    } else if (swipeLayout.getOnScreen() <= 0.5f) {
                        swipeLayout.a();
                    } else {
                        swipeLayout.d(true);
                    }
                    break;
                }
                break;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3036l;
                int i11 = 6;
                if (f11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    if (bottomSheetBehavior.f21087b) {
                        i11 = 3;
                    } else {
                        int top = releasedChild.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        if (top <= bottomSheetBehavior.f21064E) {
                            i11 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.f21068I && bottomSheetBehavior.P(releasedChild, f11)) {
                    if (Math.abs(f10) < Math.abs(f11) && f11 > bottomSheetBehavior.f21090d) {
                        i11 = 5;
                    } else if (releasedChild.getTop() > (bottomSheetBehavior.E() + bottomSheetBehavior.f21079T) / 2) {
                        i11 = 5;
                    } else if (bottomSheetBehavior.f21087b || Math.abs(releasedChild.getTop() - bottomSheetBehavior.E()) < Math.abs(releasedChild.getTop() - bottomSheetBehavior.f21064E)) {
                        i11 = 3;
                    }
                } else if (f11 == CropImageView.DEFAULT_ASPECT_RATIO || Math.abs(f10) > Math.abs(f11)) {
                    int top2 = releasedChild.getTop();
                    if (!bottomSheetBehavior.f21087b) {
                        int i12 = bottomSheetBehavior.f21064E;
                        if (top2 < i12) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.f21066G)) {
                                i11 = 3;
                            } else {
                                bottomSheetBehavior.getClass();
                            }
                        } else if (Math.abs(top2 - i12) < Math.abs(top2 - bottomSheetBehavior.f21066G)) {
                            bottomSheetBehavior.getClass();
                        } else {
                            i11 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.f21063D) < Math.abs(top2 - bottomSheetBehavior.f21066G)) {
                        i11 = 3;
                    } else {
                        i11 = 4;
                    }
                } else if (bottomSheetBehavior.f21087b) {
                    i11 = 4;
                } else {
                    int top3 = releasedChild.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.f21064E) < Math.abs(top3 - bottomSheetBehavior.f21066G)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i11 = 4;
                    }
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.Q(releasedChild, i11, true);
                break;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3036l;
                if (!sideSheetBehavior.f21337a.M(f10)) {
                    if (!sideSheetBehavior.f21337a.a0(releasedChild, f10)) {
                        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO || Math.abs(f10) <= Math.abs(f11)) {
                            int left = releasedChild.getLeft();
                            i3 = Math.abs(left - sideSheetBehavior.f21337a.B()) < Math.abs(left - sideSheetBehavior.f21337a.D()) ? 3 : 5;
                        }
                    } else if (sideSheetBehavior.f21337a.R(f10, f11) || sideSheetBehavior.f21337a.Q(releasedChild)) {
                    }
                }
                sideSheetBehavior.z(releasedChild, i3, true);
                break;
            default:
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) this.f3036l;
                int i13 = (int) f10;
                boolean z10 = SwipeRevealLayout.b(swipeRevealLayout, i13) >= swipeRevealLayout.k;
                boolean z11 = SwipeRevealLayout.b(swipeRevealLayout, i13) <= (-swipeRevealLayout.k);
                int i14 = (int) f11;
                boolean z12 = SwipeRevealLayout.b(swipeRevealLayout, i14) <= (-swipeRevealLayout.k);
                boolean z13 = SwipeRevealLayout.b(swipeRevealLayout, i14) >= swipeRevealLayout.k;
                int halfwayPivotHorizontal = swipeRevealLayout.getHalfwayPivotHorizontal();
                int halfwayPivotVertical = swipeRevealLayout.getHalfwayPivotVertical();
                int i15 = swipeRevealLayout.f19869o;
                if (i15 == 1) {
                    if (z10) {
                        swipeRevealLayout.f(true);
                    } else if (z11) {
                        swipeRevealLayout.e(true);
                    } else if (swipeRevealLayout.f19858a.getLeft() >= halfwayPivotHorizontal) {
                        swipeRevealLayout.f(true);
                    } else {
                        swipeRevealLayout.e(true);
                    }
                    break;
                } else if (i15 == 2) {
                    if (z10) {
                        swipeRevealLayout.e(true);
                    } else if (z11) {
                        swipeRevealLayout.f(true);
                    } else if (swipeRevealLayout.f19858a.getRight() >= halfwayPivotHorizontal) {
                        swipeRevealLayout.e(true);
                    } else {
                        swipeRevealLayout.f(true);
                    }
                    break;
                } else if (i15 == 4) {
                    if (z12) {
                        swipeRevealLayout.e(true);
                    } else if (z13) {
                        swipeRevealLayout.f(true);
                    } else if (swipeRevealLayout.f19858a.getTop() >= halfwayPivotVertical) {
                        swipeRevealLayout.f(true);
                    } else {
                        swipeRevealLayout.e(true);
                    }
                    break;
                } else if (i15 == 8) {
                    if (z12) {
                        swipeRevealLayout.f(true);
                    } else if (z13) {
                        swipeRevealLayout.e(true);
                    } else if (swipeRevealLayout.f19858a.getBottom() >= halfwayPivotVertical) {
                        swipeRevealLayout.e(true);
                    } else {
                        swipeRevealLayout.f(true);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    @Override // com.th3rdwave.safeareacontext.g
    public final boolean a0(int i3, View child) {
        WeakReference weakReference;
        WeakReference weakReference2;
        switch (this.k) {
            case 0:
                h.g(child, "child");
                SwipeLayout swipeLayout = (SwipeLayout) this.f3036l;
                return swipeLayout.getSwipeEnable$library_release() && (child.equals(swipeLayout.f14765o) || child.equals(swipeLayout.f14766p) || child.equals(swipeLayout.f14767q));
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3036l;
                int i10 = bottomSheetBehavior.f21071L;
                if (i10 != 1 && !bottomSheetBehavior.f21088b0) {
                    if (i10 == 3 && bottomSheetBehavior.f21084Z == i3) {
                        WeakReference weakReference3 = bottomSheetBehavior.V;
                        View view = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view == null || !view.canScrollVertically(-1)) {
                            System.currentTimeMillis();
                            weakReference = bottomSheetBehavior.f21080U;
                            if (weakReference == null) {
                            }
                        }
                    } else {
                        System.currentTimeMillis();
                        weakReference = bottomSheetBehavior.f21080U;
                        if (weakReference == null && weakReference.get() == child) {
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3036l;
                return (sideSheetBehavior.f21343h == 1 || (weakReference2 = sideSheetBehavior.f21349p) == null || weakReference2.get() != child) ? false : true;
            default:
                if (((SwipeRevealLayout) this.f3036l).j) {
                    return false;
                }
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) this.f3036l;
                swipeRevealLayout.f19873s.c(i3, swipeRevealLayout.f19858a);
                return false;
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int f(View child, int i3, int i10) {
        int i11 = this.k;
        Object obj = this.f3036l;
        switch (i11) {
            case 0:
                h.g(child, "child");
                SwipeLayout swipeLayout = (SwipeLayout) obj;
                View view = swipeLayout.f14765o;
                if (view == null) {
                    return child.getLeft();
                }
                View view2 = swipeLayout.f14762l;
                if (view2 == null) {
                    return child.getLeft();
                }
                if (child.equals(view)) {
                    if (view2.equals(swipeLayout.f14766p)) {
                        return p000a.a.p(i3, swipeLayout.getPaddingLeft(), swipeLayout.getPaddingLeft() + view2.getWidth());
                    }
                    return p000a.a.p(i3, swipeLayout.getPaddingLeft() - view2.getWidth(), swipeLayout.getPaddingLeft());
                }
                if (child.equals(swipeLayout.f14766p)) {
                    int iP = p000a.a.p(view.getLeft() + i10, swipeLayout.getPaddingLeft(), swipeLayout.getPaddingLeft() + child.getWidth()) - view.getLeft();
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    view.offsetLeftAndRight(iP);
                } else if (child.equals(swipeLayout.f14767q)) {
                    int iP2 = p000a.a.p(view.getLeft() + i10, swipeLayout.getPaddingLeft() - child.getWidth(), swipeLayout.getPaddingLeft()) - view.getLeft();
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    view.offsetLeftAndRight(iP2);
                }
                return child.getLeft();
            case 1:
                return child.getLeft();
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                return com.facebook.imagepipeline.nativecode.b.n(i3, sideSheetBehavior.f21337a.F(), sideSheetBehavior.f21337a.E());
            default:
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) obj;
                int i12 = swipeRevealLayout.f19869o;
                if (i12 != 1) {
                    return i12 != 2 ? child.getLeft() : Math.max(Math.min(i3, swipeRevealLayout.c.left), swipeRevealLayout.c.left - swipeRevealLayout.f19859b.getWidth());
                }
                return Math.max(Math.min(i3, swipeRevealLayout.f19859b.getWidth() + swipeRevealLayout.c.left), swipeRevealLayout.c.left);
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int g(int i3, View child) {
        switch (this.k) {
            case 0:
                h.g(child, "child");
                return child.getTop();
            case 1:
                return com.facebook.imagepipeline.nativecode.b.n(i3, ((BottomSheetBehavior) this.f3036l).E(), C());
            case 2:
                return child.getTop();
            default:
                SwipeRevealLayout swipeRevealLayout = (SwipeRevealLayout) this.f3036l;
                Rect rect = swipeRevealLayout.c;
                int i10 = swipeRevealLayout.f19869o;
                if (i10 != 4) {
                    return i10 != 8 ? child.getTop() : Math.max(Math.min(i3, rect.top), rect.top - swipeRevealLayout.f19859b.getHeight());
                }
                return Math.max(Math.min(i3, swipeRevealLayout.f19859b.getHeight() + rect.top), rect.top);
        }
    }
}
