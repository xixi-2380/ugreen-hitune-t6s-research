package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12872b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0 f12874e;

    public A0(C0 c10, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f12874e = c10;
        this.f12871a = obj;
        this.f12872b = arrayList;
        this.c = obj2;
        this.f12873d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        C0 c10 = this.f12874e;
        Object obj = this.f12871a;
        if (obj != null) {
            c10.A(obj, this.f12872b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            c10.A(obj2, this.f12873d, null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }
}
