package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0933q f12917b;
    public final /* synthetic */ J0 c;

    public /* synthetic */ H0(C0933q c0933q, J0 j2, int i3) {
        this.f12916a = i3;
        this.f12917b = c0933q;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12916a) {
            case 0:
                C0933q c0933q = this.f12917b;
                ArrayList arrayList = c0933q.f13075b;
                J0 j2 = this.c;
                if (arrayList.contains(j2)) {
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = j2.f12924a;
                    View view = j2.c.mView;
                    kotlin.jvm.internal.h.f(view, "operation.fragment.mView");
                    specialEffectsController$Operation$State.applyState(view, c0933q.f13074a);
                }
                break;
            case 1:
                C0933q this$0 = this.f12917b;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                J0 operation = this.c;
                kotlin.jvm.internal.h.g(operation, "$operation");
                this$0.a(operation);
                break;
            default:
                C0933q c0933q2 = this.f12917b;
                ArrayList arrayList2 = c0933q2.f13075b;
                J0 j3 = this.c;
                arrayList2.remove(j3);
                c0933q2.c.remove(j3);
                break;
        }
    }
}
