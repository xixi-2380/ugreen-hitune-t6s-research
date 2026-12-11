package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.x;
import io.mimi.sdk.core.model.tests.MimiTestResults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fb.b f31542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f31543b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MimiTestResults f31544d;

    public f(fb.b testRepository, x loadPersonalizationVisualizationUseCase) {
        kotlin.jvm.internal.h.g(testRepository, "testRepository");
        kotlin.jvm.internal.h.g(loadPersonalizationVisualizationUseCase, "loadPersonalizationVisualizationUseCase");
        this.f31542a = testRepository;
        this.f31543b = loadPersonalizationVisualizationUseCase;
        this.c = p095h3.d.B(this);
    }
}
