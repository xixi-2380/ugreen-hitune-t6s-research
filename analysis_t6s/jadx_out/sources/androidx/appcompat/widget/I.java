package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p167n.C2151c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7662b;

    public /* synthetic */ I(Object obj, int i3) {
        this.f7661a = i3;
        this.f7662b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f7661a) {
            case 0:
                S s10 = (S) this.f7662b;
                if (!s10.getInternalPopup().isShowing()) {
                    s10.f7717f.h(s10.getTextDirection(), s10.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = s10.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                O o3 = (O) this.f7662b;
                S s11 = o3.f7701G;
                o3.getClass();
                if (s11.isAttachedToWindow() && s11.getGlobalVisibleRect(o3.f7699E)) {
                    o3.q();
                    o3.show();
                } else {
                    o3.dismiss();
                }
                break;
            case 2:
                p167n.d dVar = (p167n.d) this.f7662b;
                ArrayList arrayList = dVar.f36000h;
                if (dVar.isShowing() && arrayList.size() > 0 && !((C2151c) arrayList.get(0)).f35993a.f7659y) {
                    View view = dVar.f36005o;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((C2151c) it.next()).f35993a.show();
                        }
                    } else {
                        dVar.dismiss();
                    }
                    break;
                }
                break;
            default:
                p167n.A a2 = (p167n.A) this.f7662b;
                L0 l3 = a2.f35967h;
                if (a2.isShowing() && !l3.f7659y) {
                    View view2 = a2.f35970m;
                    if (view2 != null && view2.isShown()) {
                        l3.show();
                    } else {
                        a2.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
