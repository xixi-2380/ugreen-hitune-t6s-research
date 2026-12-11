package Na;

import Ja.r;
import Q3.l;
import io.mimi.sdk.core.d;
import io.mimi.sdk.testflow.activity.TestType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import p176nb.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.analytics.b f3825a;

    public c(int i3) {
        switch (i3) {
            case 1:
                io.mimi.sdk.core.internal.analytics.b analyticsService = d.f31337b.a();
                h.g(analyticsService, "analyticsService");
                this.f3825a = analyticsService;
                break;
            case 2:
                io.mimi.sdk.core.internal.analytics.b analyticsService2 = d.f31337b.a();
                h.g(analyticsService2, "analyticsService");
                this.f3825a = analyticsService2;
                break;
            case 3:
                io.mimi.sdk.core.internal.analytics.b analyticsService3 = d.f31337b.a();
                h.g(analyticsService3, "analyticsService");
                this.f3825a = analyticsService3;
                break;
            case 4:
                io.mimi.sdk.core.internal.analytics.b analyticsService4 = d.f31337b.a();
                h.g(analyticsService4, "analyticsService");
                this.f3825a = analyticsService4;
                break;
            case 5:
                io.mimi.sdk.core.internal.analytics.b analyticsService5 = d.f31337b.a();
                h.g(analyticsService5, "analyticsService");
                this.f3825a = analyticsService5;
                break;
            case 6:
                io.mimi.sdk.core.internal.analytics.b analyticsService6 = d.f31337b.a();
                h.g(analyticsService6, "analyticsService");
                this.f3825a = analyticsService6;
                break;
            case 7:
                io.mimi.sdk.core.internal.analytics.b analyticsService7 = d.f31337b.a();
                h.g(analyticsService7, "analyticsService");
                this.f3825a = analyticsService7;
                break;
            case 8:
                io.mimi.sdk.core.internal.analytics.b analyticsService8 = d.f31337b.a();
                h.g(analyticsService8, "analyticsService");
                this.f3825a = analyticsService8;
                break;
            case 9:
                io.mimi.sdk.core.internal.analytics.b analyticsService9 = d.f31337b.a();
                h.g(analyticsService9, "analyticsService");
                this.f3825a = analyticsService9;
                break;
            case 10:
                io.mimi.sdk.core.internal.analytics.b analyticsService10 = d.f31337b.a();
                h.g(analyticsService10, "analyticsService");
                this.f3825a = analyticsService10;
                break;
            default:
                io.mimi.sdk.core.internal.analytics.b analyticsService11 = d.f31337b.a();
                h.g(analyticsService11, "analyticsService");
                this.f3825a = analyticsService11;
                break;
        }
    }

    public void a(l lVar) {
        HashMap map = new HashMap();
        if (lVar.equals(b.f3823b)) {
            map.put("fields", "email");
        } else if (lVar.equals(b.c)) {
            map.put("fields", "password");
        } else if (lVar.equals(b.f3824d)) {
            map.put("fields", "passwordValidation");
        }
        ((io.mimi.sdk.core.internal.analytics.d) this.f3825a).a(new r(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", map)), null);
    }

    public void b(TestType testType) {
        h.g(testType, "testType");
        ((io.mimi.sdk.core.internal.analytics.d) this.f3825a).a(new e(com.bumptech.glide.e.V(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J()), testType)), null);
    }

    public void c(boolean z10) {
        ((io.mimi.sdk.core.internal.analytics.d) this.f3825a).a(new io.mimi.sdk.authflow.fragment.connectdevice.c(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("granted", Boolean.valueOf(z10))))), null);
    }
}
