package io.mimi.sdk.testflow.activity.usecase;

import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.model.headphones.MimiHeadphoneIdentifier;
import io.mimi.sdk.core.model.tests.MimiTestType;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sa.e f32056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p082g1.a f32057b;
    public final Function1 c;

    static {
        kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(e.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0));
    }

    public e(Sa.e testsController) {
        p082g1.a aVar = new p082g1.a(testsController);
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f32056a = testsController;
        this.f32057b = aVar;
        p031c5.e eVar = Qa.b.f4319b;
        this.c = new Function1() { // from class: io.mimi.sdk.testflow.activity.usecase.LoadTestTypeConfigurationsUseCaseImpl$pttAllowedFromApiLevel23$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(MimiTestType testType) {
                kotlin.jvm.internal.h.g(testType, "testType");
                int i3 = d.f32055a[testType.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
        };
    }

    public final Object a(Continuation continuation) {
        String model;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = ((fb.b) ((fb.a) ((Sa.e) this.f32057b.f30455b)).f30393d.f26121b).f30397a;
        MimiHeadphoneIdentifier mimiHeadphoneIdentifier = cVar != null ? (MimiHeadphoneIdentifier) cVar.f29910b : null;
        p095h3.c cVar2 = ((fb.a) this.f32056a).f30395f;
        p082g1.c cVar3 = (p082g1.c) cVar2.c;
        TestsApiClient testsApiClient = (TestsApiClient) cVar2.f30783b;
        String str = (mimiHeadphoneIdentifier == null || (model = mimiHeadphoneIdentifier.getModel()) == null || q.N0(model)) ? null : model;
        String str2 = (String) cVar3.f30465b;
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = ((String) cVar3.f30464a).toLowerCase(locale);
        kotlin.jvm.internal.h.f(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return testsApiClient.testTypeConfiguration(str, lowerCase, lowerCase2, this.c, continuation);
    }
}
