package androidx.compose.animation.core;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.s0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements androidx.compose.runtime.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8146b;
    public final /* synthetic */ Object c;

    public /* synthetic */ E(int i3, Object obj, Object obj2) {
        this.f8145a = i3;
        this.f8146b = obj;
        this.c = obj2;
    }

    @Override // androidx.compose.runtime.F
    public final void dispose() {
        int i3 = this.f8145a;
        Object obj = this.c;
        Object obj2 = this.f8146b;
        switch (i3) {
            case 0:
                ((D) obj2).f8142a.l((C) obj);
                break;
            case 1:
                ((W) obj2).f8196i.remove((W) obj);
                break;
            case 2:
                W w = (W) obj2;
                w.getClass();
                Q q3 = (Q) ((S) obj).f8178b.getValue();
                if (q3 != null) {
                    w.f8195h.remove(q3.f8174a);
                }
                break;
            case 3:
                ((W) obj2).f8195h.remove((V) obj);
                break;
            case 4:
                s0 s0Var = (s0) obj2;
                View view = (View) obj;
                int i10 = s0Var.f8774v - 1;
                s0Var.f8774v = i10;
                if (i10 == 0) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    androidx.core.view.W.m(view, null);
                    AbstractC0872f0.q(view, null);
                    view.removeOnAttachStateChangeListener(s0Var.w);
                }
                break;
            case 5:
                ((androidx.compose.foundation.lazy.layout.H) obj2).c.add(obj);
                break;
            case 6:
                InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) obj2;
                androidx.compose.foundation.interaction.p pVar = (androidx.compose.foundation.interaction.p) interfaceC0662b0.getValue();
                if (pVar != null) {
                    androidx.compose.foundation.interaction.o oVar = new androidx.compose.foundation.interaction.o(pVar);
                    androidx.compose.foundation.interaction.m mVar = (androidx.compose.foundation.interaction.m) obj;
                    if (mVar != null) {
                        ((androidx.compose.foundation.interaction.n) mVar).c(oVar);
                    }
                    interfaceC0662b0.setValue(null);
                }
                break;
            default:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((androidx.compose.ui.platform.M) obj);
                break;
        }
    }
}
