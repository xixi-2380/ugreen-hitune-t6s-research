package io.mimi.sdk.testflow.shared.interruption.monitor;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2068b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.testflow.util.f f32187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2068b f32188b = new C2068b(new HeadphoneConnectivityMonitor$events$1(this, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);

    public b(io.mimi.sdk.testflow.util.f fVar) {
        this.f32187a = fVar;
    }
}
