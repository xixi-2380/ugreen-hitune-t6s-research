package Y0;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: Y0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0282h extends x {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final String[] f5995F = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f5996E;

    public C0282h(int i3) {
        this();
        this.f5996E = i3;
    }

    public static void O(G g3) {
        View view = g3.f5957b;
        int visibility = view.getVisibility();
        HashMap map = g3.f5956a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    public static float Q(G g3, float f10) {
        Float f11;
        return (g3 == null || (f11 = (Float) g3.f5956a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static S R(G g3, G g10) {
        S s10 = new S();
        s10.f5973a = false;
        s10.f5974b = false;
        if (g3 != null) {
            HashMap map = g3.f5956a;
            if (map.containsKey("android:visibility:visibility")) {
                s10.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                s10.f5976e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                s10.c = -1;
                s10.f5976e = null;
            }
        } else {
            s10.c = -1;
            s10.f5976e = null;
        }
        if (g10 != null) {
            HashMap map2 = g10.f5956a;
            if (map2.containsKey("android:visibility:visibility")) {
                s10.f5975d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                s10.f5977f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                s10.f5975d = -1;
                s10.f5977f = null;
            }
        } else {
            s10.f5975d = -1;
            s10.f5977f = null;
        }
        if (g3 != null && g10 != null) {
            int i3 = s10.c;
            int i10 = s10.f5975d;
            if (i3 != i10 || s10.f5976e != s10.f5977f) {
                if (i3 != i10) {
                    if (i3 == 0) {
                        s10.f5974b = false;
                        s10.f5973a = true;
                        return s10;
                    }
                    if (i10 == 0) {
                        s10.f5974b = true;
                        s10.f5973a = true;
                        return s10;
                    }
                } else {
                    if (s10.f5977f == null) {
                        s10.f5974b = false;
                        s10.f5973a = true;
                        return s10;
                    }
                    if (s10.f5976e == null) {
                        s10.f5974b = true;
                        s10.f5973a = true;
                        return s10;
                    }
                }
            }
        } else {
            if (g3 == null && s10.f5975d == 0) {
                s10.f5974b = true;
                s10.f5973a = true;
                return s10;
            }
            if (g10 == null && s10.c == 0) {
                s10.f5974b = false;
                s10.f5973a = true;
            }
        }
        return s10;
    }

    public final ObjectAnimator P(float f10, float f11, View view) {
        if (f10 == f11) {
            return null;
        }
        I.f5958a.T(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, I.f5959b, f11);
        C0281g c0281g = new C0281g(view);
        objectAnimatorOfFloat.addListener(c0281g);
        p().b(c0281g);
        return objectAnimatorOfFloat;
    }

    @Override // Y0.x
    public final void e(G g3) {
        O(g3);
    }

    @Override // Y0.x
    public final void h(G g3) {
        O(g3);
        View view = g3.f5957b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(I.f5958a.D(view)) : Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        g3.f5956a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0214  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (R(o(r3, false), s(r3, false)).f5973a != false) goto L9;
     */
    @Override // Y0.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r24, Y0.G r25, Y0.G r26) {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.C0282h.l(android.view.ViewGroup, Y0.G, Y0.G):android.animation.Animator");
    }

    @Override // Y0.x
    public final String[] r() {
        return f5995F;
    }

    @Override // Y0.x
    public final boolean u() {
        return true;
    }

    @Override // Y0.x
    public final boolean v(G g3, G g10) {
        if (g3 == null && g10 == null) {
            return false;
        }
        if (g3 != null && g10 != null && g10.f5956a.containsKey("android:visibility:visibility") != g3.f5956a.containsKey("android:visibility:visibility")) {
            return false;
        }
        S sR = R(g3, g10);
        if (sR.f5973a) {
            return sR.c == 0 || sR.f5975d == 0;
        }
        return false;
    }

    public C0282h() {
        this.f5996E = 3;
    }
}
