package io.mimi.sdk.testflow.hte;

import androidx.p011lifecycle.C0963v;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f32113d = {k.f33897a.h(new PropertyReference1Impl(i.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f32114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0963v f32115b;
    public x0 c;

    public i(h hVar, C0963v c0963v) {
        this.f32114a = hVar;
        this.f32115b = c0963v;
        p031c5.e eVar = Qa.b.f4319b;
    }

    public final Qa.b a() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32113d[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Wa.a aVar, ContinuationImpl continuationImpl) {
        HtSequenceExecutorOrchestrator$performHtStartSequence$1 htSequenceExecutorOrchestrator$performHtStartSequence$1;
        if (continuationImpl instanceof HtSequenceExecutorOrchestrator$performHtStartSequence$1) {
            htSequenceExecutorOrchestrator$performHtStartSequence$1 = (HtSequenceExecutorOrchestrator$performHtStartSequence$1) continuationImpl;
            int i3 = htSequenceExecutorOrchestrator$performHtStartSequence$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                htSequenceExecutorOrchestrator$performHtStartSequence$1.label = i3 - Integer.MIN_VALUE;
            } else {
                htSequenceExecutorOrchestrator$performHtStartSequence$1 = new HtSequenceExecutorOrchestrator$performHtStartSequence$1(this, continuationImpl);
            }
        } else {
            htSequenceExecutorOrchestrator$performHtStartSequence$1 = new HtSequenceExecutorOrchestrator$performHtStartSequence$1(this, continuationImpl);
        }
        Object obj = htSequenceExecutorOrchestrator$performHtStartSequence$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = htSequenceExecutorOrchestrator$performHtStartSequence$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        p031c5.e.t(a().f4320a, 3, "Cancelling end sequence job if it exists. - Job: " + this.c, null);
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = null;
        p031c5.e.t(a().f4320a, 3, "Performing HtStartSequence.", null);
        htSequenceExecutorOrchestrator$performHtStartSequence$1.label = 1;
        Object objC = this.f32114a.c(aVar, htSequenceExecutorOrchestrator$performHtStartSequence$1);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
