package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0929n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13052b;

    public /* synthetic */ RunnableC0929n(Object obj, int i3) {
        this.f13051a = i3;
        this.f13052b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13051a) {
            case 0:
                DefaultSpecialEffectsController$TransitionEffect$onStart$4.AnonymousClass1.invoke$lambda$4((C0931o) this.f13052b);
                break;
            case 1:
                H h10 = (H) this.f13052b;
                F0 f10 = h10.mViewLifecycleOwner;
                f10.f12908f.b(h10.mSavedViewRegistryState);
                h10.mSavedViewRegistryState = null;
                break;
            case 2:
                Ref$ObjectRef seekCancelLambda = (Ref$ObjectRef) this.f13052b;
                kotlin.jvm.internal.h.g(seekCancelLambda, "$seekCancelLambda");
                p051dc.a aVar = (p051dc.a) seekCancelLambda.element;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            case 3:
                x0.a(4, (ArrayList) this.f13052b);
                break;
            default:
                Iterator it = ((AbstractC0924k0) this.f13052b).f13030o.iterator();
                while (it.hasNext()) {
                    ((com.ugreen.mimi.presentation.b) it.next()).getClass();
                }
                break;
        }
    }
}
