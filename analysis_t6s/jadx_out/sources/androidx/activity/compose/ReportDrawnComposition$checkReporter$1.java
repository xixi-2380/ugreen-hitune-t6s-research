package androidx.activity.compose;

import androidx.activity.w;
import androidx.compose.runtime.snapshots.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ReportDrawnComposition$checkReporter$1 extends FunctionReferenceImpl implements Function1 {
    public ReportDrawnComposition$checkReporter$1(Object obj) {
        super(1, obj, j.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((p051dc.a) obj);
        return m.f33901a;
    }

    public final void invoke(p051dc.a aVar) {
        boolean z10;
        j jVar = (j) this.receiver;
        jVar.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        jVar.c.d(aVar, jVar.f7459d, new ReportDrawnComposition$observeReporter$1(ref$BooleanRef, aVar));
        if (ref$BooleanRef.element) {
            jVar.c.c(jVar.f7458b);
            w wVar = jVar.f7457a;
            synchronized (wVar.c) {
                z10 = wVar.f7508f;
            }
            if (!z10) {
                wVar.b();
            }
            u uVar = jVar.c;
            uVar.b();
            androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
            if (fVar != null) {
                fVar.a();
            }
        }
    }
}
