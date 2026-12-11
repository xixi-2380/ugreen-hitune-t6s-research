package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.x;
import io.mimi.sdk.core.model.MimiUser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f31547b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MimiUser f31548d;

    public h(io.mimi.sdk.core.internal.user.b userRepository, x loadPersonalizationVisualizationUseCase, int i3) {
        switch (i3) {
            case 1:
                kotlin.jvm.internal.h.g(userRepository, "userRepository");
                kotlin.jvm.internal.h.g(loadPersonalizationVisualizationUseCase, "loadPersonalizationVisualizationUseCase");
                this.f31546a = userRepository;
                this.f31547b = loadPersonalizationVisualizationUseCase;
                this.c = p095h3.d.B(this);
                break;
            default:
                kotlin.jvm.internal.h.g(userRepository, "userRepository");
                kotlin.jvm.internal.h.g(loadPersonalizationVisualizationUseCase, "loadPersonalizationVisualizationUseCase");
                this.f31546a = userRepository;
                this.f31547b = loadPersonalizationVisualizationUseCase;
                this.c = p095h3.d.B(this);
                break;
        }
    }
}
