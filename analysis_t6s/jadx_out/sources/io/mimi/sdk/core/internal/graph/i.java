package io.mimi.sdk.core.internal.graph;

import io.mimi.sdk.core.internal.usecase.C;
import io.mimi.sdk.core.internal.usecase.InterfaceC1850l;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f31412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31413b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f31418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f31419i;

    public i(final h hVar, final d dVar, final l lVar, final a aVar, final io.mimi.sdk.core.internal.debug.b bVar) {
        this.f31412a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$startScenariosUseCase$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final C invoke() {
                return (C) lVar.c.getValue();
            }
        });
        this.f31413b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$userController$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Sa.f invoke() {
                return (Sa.f) dVar.c.getValue();
            }
        });
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$testsController$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Sa.e invoke() {
                return (Sa.e) dVar.f31402d.getValue();
            }
        });
        this.f31414d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$processingController$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Sa.c invoke() {
                return (Sa.c) dVar.f31403e.getValue();
            }
        });
        this.f31415e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$personalizationController$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Sa.b invoke() {
                return (Sa.b) dVar.f31401b.getValue();
            }
        });
        this.f31416f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$groupController$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Sa.a invoke() {
                return (Sa.a) dVar.f31404f.getValue();
            }
        });
        this.f31417g = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$clearCoreDataUseCase$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final InterfaceC1850l invoke() {
                return (InterfaceC1850l) hVar.f31411a.getValue();
            }
        });
        this.f31418h = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$analyticsServiceFactory$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.analytics.c invoke() {
                return (io.mimi.sdk.core.internal.analytics.c) aVar.f31387e.getValue();
            }
        });
        this.f31419i = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.MsdkMimiCoreGraph$debugControls$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.debug.c invoke() {
                return (io.mimi.sdk.core.internal.debug.c) bVar.f31383b.getValue();
            }
        });
    }
}
