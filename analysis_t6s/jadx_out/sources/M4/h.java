package M4;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.L0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.Q0;
import androidx.core.view.W;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f3375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0 f3376b;
    public Window c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3377d;

    public h(View view, L0 l3) {
        ColorStateList colorStateListC;
        this.f3376b = l3;
        p031c5.g gVar = BottomSheetBehavior.C(view).f21097i;
        if (gVar != null) {
            colorStateListC = gVar.f14079a.c;
        } else {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            colorStateListC = W.c(view);
        }
        if (colorStateListC != null) {
            this.f3375a = Boolean.valueOf(J.c.K(colorStateListC.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListE = T4.c.e(view.getBackground());
        Integer numValueOf = colorStateListE != null ? Integer.valueOf(colorStateListE.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.f3375a = Boolean.valueOf(J.c.K(numValueOf.intValue()));
        } else {
            this.f3375a = null;
        }
    }

    @Override // M4.a
    public final void a(View view) {
        d(view);
    }

    @Override // M4.a
    public final void b(View view, float f10) {
        d(view);
    }

    @Override // M4.a
    public final void c(int i3, View view) {
        d(view);
    }

    public final void d(View view) {
        AbstractC0880j0 n6;
        AbstractC0880j0 n8;
        int top = view.getTop();
        L0 l3 = this.f3376b;
        if (top < l3.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.f3375a;
                boolean zBooleanValue = bool == null ? this.f3377d : bool.booleanValue();
                G1.b bVar = new G1.b(window.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    n8 = new P0(window, bVar);
                } else if (i3 >= 30) {
                    n8 = new O0(window, bVar);
                } else {
                    n8 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
                }
                n8.j(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), l3.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z10 = this.f3377d;
                G1.b bVar2 = new G1.b(window2.getDecorView());
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 35) {
                    n6 = new P0(window2, bVar2);
                } else if (i10 >= 30) {
                    n6 = new O0(window2, bVar2);
                } else {
                    n6 = i10 >= 26 ? new N0(window2, bVar2) : new M0(window2, bVar2);
                }
                n6.j(z10);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            this.f3377d = new Q0(window, window.getDecorView()).f12727a.g();
        }
    }
}
