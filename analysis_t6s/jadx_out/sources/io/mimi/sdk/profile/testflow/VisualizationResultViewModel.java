package io.mimi.sdk.profile.testflow;

import androidx.p011lifecycle.i0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.c;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2114y0;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class VisualizationResultViewModel extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f32009d = {k.f33897a.h(new PropertyReference1Impl(VisualizationResultViewModel.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32010b;
    public final C2114y0 c;

    public VisualizationResultViewModel() {
        e eVar = Qa.b.f4319b;
        c cVarA = l.a(1, 4, BufferOverflow.DROP_OLDEST);
        this.f32010b = cVarA;
        this.c = new C2114y0(AbstractC2086k.q(cVarA), new VisualizationResultViewModel$visualizationResult$1(this, null));
    }
}
