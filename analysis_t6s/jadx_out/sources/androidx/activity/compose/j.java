package androidx.activity.compose;

import androidx.activity.w;
import androidx.compose.runtime.snapshots.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f7457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f7458b;
    public final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f7459d;

    public j(w wVar, p051dc.a aVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f7457a = wVar;
        this.f7458b = aVar;
        u uVar = new u(new Function1() { // from class: androidx.activity.compose.ReportDrawnComposition$snapshotStateObserver$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p051dc.a) obj);
                return m.f33901a;
            }

            public final void invoke(p051dc.a aVar2) {
                aVar2.invoke();
            }
        });
        uVar.e();
        this.c = uVar;
        ReportDrawnComposition$checkReporter$1 reportDrawnComposition$checkReporter$1 = new ReportDrawnComposition$checkReporter$1(this);
        this.f7459d = reportDrawnComposition$checkReporter$1;
        wVar.getClass();
        synchronized (wVar.c) {
            if (wVar.f7508f) {
                z10 = true;
            } else {
                wVar.f7509g.add(this);
                z10 = false;
            }
        }
        if (z10) {
            invoke();
        }
        synchronized (wVar.c) {
            z11 = wVar.f7508f;
        }
        if (z11) {
            return;
        }
        synchronized (wVar.c) {
            if (!wVar.f7508f) {
                wVar.f7506d++;
            }
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        uVar.d(aVar, reportDrawnComposition$checkReporter$1, new ReportDrawnComposition$observeReporter$1(ref$BooleanRef, aVar));
        if (ref$BooleanRef.element) {
            uVar.c(aVar);
            synchronized (wVar.c) {
                z12 = wVar.f7508f;
            }
            if (!z12) {
                wVar.b();
            }
            uVar.b();
            androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    @Override // p051dc.a
    public final Object invoke() {
        u uVar = this.c;
        uVar.b();
        androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
        if (fVar != null) {
            fVar.a();
        }
        return m.f33901a;
    }
}
