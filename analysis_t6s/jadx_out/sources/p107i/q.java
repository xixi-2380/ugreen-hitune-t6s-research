package p107i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.U;
import java.util.WeakHashMap;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC0880j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f30977f;

    public /* synthetic */ q(Object obj, int i3) {
        this.f30976e = i3;
        this.f30977f = obj;
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public final void onAnimationEnd() {
        int i3 = this.f30976e;
        Object obj = this.f30977f;
        switch (i3) {
            case 0:
                y yVar = ((p) obj).f30975b;
                yVar.f31044v.setAlpha(1.0f);
                yVar.f31045y.d(null);
                yVar.f31045y = null;
                break;
            case 1:
                y yVar2 = (y) obj;
                yVar2.f31044v.setAlpha(1.0f);
                yVar2.f31045y.d(null);
                yVar2.f31045y = null;
                break;
            default:
                y yVar3 = (y) ((c) obj).c;
                yVar3.f31044v.setVisibility(8);
                PopupWindow popupWindow = yVar3.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (yVar3.f31044v.getParent() instanceof View) {
                    View view = (View) yVar3.f31044v.getParent();
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    U.c(view);
                }
                yVar3.f31044v.e();
                yVar3.f31045y.d(null);
                yVar3.f31045y = null;
                ViewGroup viewGroup = yVar3.f31002A;
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                U.c(viewGroup);
                break;
        }
    }

    @Override // androidx.core.view.AbstractC0880j0, androidx.core.view.InterfaceC0884l0
    public void onAnimationStart() {
        int i3 = this.f30976e;
        Object obj = this.f30977f;
        switch (i3) {
            case 0:
                ((p) obj).f30975b.f31044v.setVisibility(0);
                break;
            case 1:
                y yVar = (y) obj;
                yVar.f31044v.setVisibility(0);
                if (yVar.f31044v.getParent() instanceof View) {
                    View view = (View) yVar.f31044v.getParent();
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    U.c(view);
                }
                break;
        }
    }
}
