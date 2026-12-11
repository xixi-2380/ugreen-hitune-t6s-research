package io.mimi.sdk.testflow.steps.explanation;

import B4.C0165e;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.C2114y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements io.mimi.sdk.testflow.shared.interruption.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f32269d = {k.f33897a.h(new PropertyReference1Impl(h.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ac.e f32270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.mimi.sdk.testflow.shared.interruption.g f32271b;
    public final C2114y0 c;

    public h(C0165e c0165e, G1.b bVar, Ac.e eVar) {
        this.f32270a = eVar;
        this.f32271b = new io.mimi.sdk.testflow.shared.interruption.g((io.mimi.sdk.testflow.shared.interruption.h) bVar.f2102b, h.class.getSimpleName());
        p031c5.e eVar2 = Qa.b.f4319b;
        this.c = new C2114y0(new C1834b(((io.mimi.sdk.testflow.shared.interruption.h) c0165e.f234b).f32182i, this, 13), new TestExplanationStepViewModel$uiState$2(this, null));
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void pause() {
        this.f32271b.pause();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void resume() {
        this.f32271b.resume();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void start() {
        this.f32271b.start();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void stop() {
        this.f32271b.stop();
    }
}
