package io.mimi.sdk.testflow.steps.volumeadjustmentinfo;

import B4.C0165e;
import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.testflow.shared.interruption.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.C2114y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements io.mimi.sdk.testflow.shared.interruption.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f32528f = {k.f33897a.h(new PropertyReference1Impl(f.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f32530b;
    public final Ac.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f32531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2114y0 f32532e;

    public f(int i3, P mediaVolumeProvider, C0165e c0165e, G1.b bVar, Ac.e eVar) {
        h.g(mediaVolumeProvider, "mediaVolumeProvider");
        this.f32529a = i3;
        this.f32530b = mediaVolumeProvider;
        this.c = eVar;
        this.f32531d = new g((io.mimi.sdk.testflow.shared.interruption.h) bVar.f2102b, f.class.getSimpleName());
        p031c5.e eVar2 = Qa.b.f4319b;
        this.f32532e = new C2114y0(new C1834b(((io.mimi.sdk.testflow.shared.interruption.h) c0165e.f234b).f32182i, this, 14), new SetUpVolumeAdjustmentInfoStepViewModel$uiState$2(this, null));
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void pause() {
        this.f32531d.pause();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void resume() {
        this.f32531d.resume();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void start() {
        this.f32531d.start();
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void stop() {
        this.f32531d.stop();
    }
}
