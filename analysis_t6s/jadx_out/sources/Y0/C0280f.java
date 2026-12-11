package Y0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: Y0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0280f extends x {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String[] f5987E = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C0276b f5988F = new C0276b("topLeft", 0, PointF.class);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C0276b f5989G = new C0276b("bottomRight", 1, PointF.class);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C0276b f5990H = new C0276b("bottomRight", 2, PointF.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0276b f5991I = new C0276b("topLeft", 3, PointF.class);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0276b f5992J = new C0276b("position", 4, PointF.class);

    public static void O(G g3) {
        View view = g3.f5957b;
        HashMap map = g3.f5956a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // Y0.x
    public final void e(G g3) {
        O(g3);
    }

    @Override // Y0.x
    public final void h(G g3) {
        O(g3);
    }

    @Override // Y0.x
    public final Animator l(ViewGroup viewGroup, G g3, G g10) {
        int i3;
        C0280f c0280f;
        Animator animatorA;
        if (g3 != null) {
            HashMap map = g3.f5956a;
            if (g10 != null) {
                HashMap map2 = g10.f5956a;
                ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = g10.f5957b;
                    Rect rect = (Rect) map.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
                    int i10 = rect.left;
                    int i11 = rect2.left;
                    int i12 = rect.top;
                    int i13 = rect2.top;
                    int i14 = rect.right;
                    int i15 = rect2.right;
                    int i16 = rect.bottom;
                    int i17 = rect2.bottom;
                    int i18 = i14 - i10;
                    int i19 = i16 - i12;
                    int i20 = i15 - i11;
                    int i21 = i17 - i13;
                    Rect rect3 = (Rect) map.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
                    if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
                        i3 = 0;
                    } else {
                        i3 = (i10 == i11 && i12 == i13) ? 0 : 1;
                        if (i14 != i15 || i16 != i17) {
                            i3++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i3++;
                    }
                    int i22 = i3;
                    if (i22 > 0) {
                        I.a(view, i10, i12, i14, i16);
                        if (i22 != 2) {
                            c0280f = this;
                            if (i10 == i11 && i12 == i13) {
                                c0280f.w.getClass();
                                animatorA = AbstractC0289o.a(view, f5990H, p031c5.e.x(i14, i16, i15, i17));
                            } else {
                                c0280f.w.getClass();
                                animatorA = AbstractC0289o.a(view, f5991I, p031c5.e.x(i10, i12, i11, i13));
                            }
                        } else if (i18 == i20 && i19 == i21) {
                            c0280f = this;
                            c0280f.w.getClass();
                            animatorA = AbstractC0289o.a(view, f5992J, p031c5.e.x(i10, i12, i11, i13));
                        } else {
                            c0280f = this;
                            C0279e c0279e = new C0279e(view);
                            c0280f.w.getClass();
                            ObjectAnimator objectAnimatorA = AbstractC0289o.a(c0279e, f5988F, p031c5.e.x(i10, i12, i11, i13));
                            c0280f.w.getClass();
                            ObjectAnimator objectAnimatorA2 = AbstractC0289o.a(c0279e, f5989G, p031c5.e.x(i14, i16, i15, i17));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
                            animatorSet.addListener(new C0277c(c0279e));
                            animatorA = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            p078fc.b.Z(viewGroup4, true);
                            c0280f.p().b(new C0278d(viewGroup4));
                        }
                        return animatorA;
                    }
                }
            }
        }
        return null;
    }

    @Override // Y0.x
    public final String[] r() {
        return f5987E;
    }
}
