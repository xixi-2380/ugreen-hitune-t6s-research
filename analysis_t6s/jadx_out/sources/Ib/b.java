package Ib;

import Db.C0179g;
import Db.C0180h;
import Db.l0;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import kotlin.collections.E;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TestType f2767b;
    public final io.mimi.sdk.core.internal.analytics.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2768d;

    public b(TestType testType, int i3, int i10) {
        this.f2766a = i10;
        switch (i10) {
            case 1:
                io.mimi.sdk.core.internal.analytics.b analyticsService = io.mimi.sdk.core.d.f31337b.a();
                int i11 = (i3 & 4) != 0 ? 1 : 2;
                h.g(testType, "testType");
                h.g(analyticsService, "analyticsService");
                this.f2767b = testType;
                this.c = analyticsService;
                this.f2768d = i11;
                break;
            case 2:
                io.mimi.sdk.core.internal.analytics.b analyticsService2 = io.mimi.sdk.core.d.f31337b.a();
                int i12 = (i3 & 4) != 0 ? 1 : 2;
                h.g(testType, "testType");
                h.g(analyticsService2, "analyticsService");
                this.f2767b = testType;
                this.c = analyticsService2;
                this.f2768d = i12;
                break;
            default:
                io.mimi.sdk.core.internal.analytics.b analyticsService3 = io.mimi.sdk.core.d.f31337b.a();
                int i13 = (i3 & 4) != 0 ? 1 : 2;
                h.g(testType, "testType");
                h.g(analyticsService3, "analyticsService");
                this.f2767b = testType;
                this.c = analyticsService3;
                this.f2768d = i13;
                break;
        }
    }

    public void a(Reason reason) {
        switch (this.f2766a) {
            case 1:
                ((io.mimi.sdk.core.internal.analytics.d) this.c).a(new C0179g(l0.d(l0.c(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), this.f2767b), reason), this.f2768d)), null);
                break;
            default:
                C0180h c0180h = new C0180h(l0.d(l0.c(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), this.f2767b), reason), this.f2768d));
                io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) this.c;
                dVar.getClass();
                dVar.a(c0180h, c0180h.c);
                break;
        }
    }
}
