package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.tests.TestsApiClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TestsApiClient f31570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fb.b f31571b;
    public final p103hb.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31572d;

    public F(TestsApiClient testsApiClient, fb.b testsRepository, p103hb.d dVar) {
        kotlin.jvm.internal.h.g(testsApiClient, "testsApiClient");
        kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
        this.f31570a = testsApiClient;
        this.f31571b = testsRepository;
        this.c = dVar;
        this.f31572d = p095h3.d.B(this);
    }
}
