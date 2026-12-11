package Ib;

import Db.N;
import Db.Q;
import Db.V;
import Db.l0;
import io.mimi.sdk.testflow.activity.TestType;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TestType f2770b;
    public final io.mimi.sdk.core.internal.analytics.b c;

    public c(TestType testType, int i3) {
        this.f2769a = i3;
        switch (i3) {
            case 1:
                io.mimi.sdk.core.internal.analytics.b bVarG = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG;
                break;
            case 2:
                io.mimi.sdk.core.internal.analytics.b bVarG2 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG2;
                break;
            case 3:
                io.mimi.sdk.core.internal.analytics.b bVarG3 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG3;
                break;
            case 4:
                io.mimi.sdk.core.internal.analytics.b bVarG4 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG4;
                break;
            case 5:
                io.mimi.sdk.core.internal.analytics.b bVarG5 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG5;
                break;
            case 6:
                io.mimi.sdk.core.internal.analytics.b bVarG6 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG6;
                break;
            case 7:
                io.mimi.sdk.core.internal.analytics.b bVarG7 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG7;
                break;
            case 8:
                io.mimi.sdk.core.internal.analytics.b bVarG8 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG8;
                break;
            case 9:
                io.mimi.sdk.core.internal.analytics.b bVarG9 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG9;
                break;
            case 10:
                io.mimi.sdk.core.internal.analytics.b bVarG10 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG10;
                break;
            case 11:
                io.mimi.sdk.core.internal.analytics.b bVarG11 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG11;
                break;
            case 12:
                io.mimi.sdk.core.internal.analytics.b bVarG12 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG12;
                break;
            case 13:
                io.mimi.sdk.core.internal.analytics.b bVarG13 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG13;
                break;
            case 14:
                io.mimi.sdk.core.internal.analytics.b bVarG14 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG14;
                break;
            case 15:
                io.mimi.sdk.core.internal.analytics.b bVarG15 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG15;
                break;
            default:
                io.mimi.sdk.core.internal.analytics.b bVarG16 = D0.c.g(io.mimi.sdk.core.d.f31337b, testType, "testType", "analyticsService");
                this.f2770b = testType;
                this.c = bVarG16;
                break;
        }
    }

    public void a() {
        switch (this.f2769a) {
            case 2:
                ((io.mimi.sdk.core.internal.analytics.d) this.c).a(new N(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), this.f2770b)), null);
                break;
            default:
                ((io.mimi.sdk.core.internal.analytics.d) this.c).a(new Q(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), this.f2770b)), null);
                break;
        }
    }

    public void b(boolean z10) {
        ((io.mimi.sdk.core.internal.analytics.d) this.c).a(new V(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.N(new Pair("granted", Boolean.valueOf(z10))), this.f2770b))), null);
    }
}
