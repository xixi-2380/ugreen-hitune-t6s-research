package androidx.core.view;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends B0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f12803e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f12804f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f12805g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f12806h = false;
    public WindowInsets c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p093h0.c f12807d;

    public x0() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f12804f) {
            try {
                f12803e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
            }
            f12804f = true;
        }
        Field field = f12803e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e11) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
            }
        }
        if (!f12806h) {
            try {
                f12805g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e12) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
            }
            f12806h = true;
        }
        Constructor constructor = f12805g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e13) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
            }
        }
        return null;
    }

    @Override // androidx.core.view.B0
    public L0 b() {
        a();
        L0 l0G = L0.g(null, this.c);
        p093h0.c[] cVarArr = this.f12688b;
        I0 i3 = l0G.f12715a;
        i3.r(cVarArr);
        i3.u(this.f12807d);
        return l0G;
    }

    @Override // androidx.core.view.B0
    public void e(p093h0.c cVar) {
        this.f12807d = cVar;
    }

    @Override // androidx.core.view.B0
    public void g(p093h0.c cVar) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(cVar.f30715a, cVar.f30716b, cVar.c, cVar.f30717d);
        }
    }

    public x0(L0 l3) {
        super(l3);
        this.c = l3.f();
    }
}
