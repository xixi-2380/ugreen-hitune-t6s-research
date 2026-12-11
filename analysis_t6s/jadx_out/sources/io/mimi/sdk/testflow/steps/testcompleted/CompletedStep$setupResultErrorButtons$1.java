package io.mimi.sdk.testflow.steps.testcompleted;

import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.g;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class CompletedStep$setupResultErrorButtons$1 extends FunctionReferenceImpl implements p051dc.a {
    public CompletedStep$setupResultErrorButtons$1(Object obj) {
        super(0, obj, c.class, "exitClickedOnResultError", "exitClickedOnResultError()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m695invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m695invoke() {
        c cVar = (c) this.receiver;
        y[] yVarArr = c.f32479u;
        cVar.j.c(Reason.FAILED_SUBMISSION);
        g gVar = cVar.d().f32571d;
        if (gVar != null) {
            gVar.b();
        }
    }
}
