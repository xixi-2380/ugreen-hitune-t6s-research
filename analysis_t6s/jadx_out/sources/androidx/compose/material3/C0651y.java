package androidx.compose.material3;

import android.view.View;

/* JADX INFO: renamed from: androidx.compose.material3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0651y implements androidx.compose.runtime.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10558b;

    public /* synthetic */ C0651y(Object obj, int i3) {
        this.f10557a = i3;
        this.f10558b = obj;
    }

    @Override // androidx.compose.runtime.F
    public final void dispose() {
        switch (this.f10557a) {
            case 0:
                ((InterfaceC0643w) this.f10558b).a();
                break;
            case 1:
                ViewOnAttachStateChangeListenerC0558e1 viewOnAttachStateChangeListenerC0558e1 = (ViewOnAttachStateChangeListenerC0558e1) this.f10558b;
                View view = viewOnAttachStateChangeListenerC0558e1.f10149b;
                if (viewOnAttachStateChangeListenerC0558e1.f10148a) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(viewOnAttachStateChangeListenerC0558e1);
                    viewOnAttachStateChangeListenerC0558e1.f10148a = false;
                }
                view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0558e1);
                break;
            default:
                S1 s10 = (S1) this.f10558b;
                s10.c();
                s10.getClass();
                androidx.p011lifecycle.A.m(s10, null);
                androidx.p012savedstate.i.b(s10, null);
                s10.k.getViewTreeObserver().removeOnGlobalLayoutListener(s10);
                s10.f10005m.removeViewImmediate(s10);
                break;
        }
    }
}
