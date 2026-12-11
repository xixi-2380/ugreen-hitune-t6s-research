package io.mimi.sdk.profile;

import android.app.Application;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.j0;
import io.mimi.sdk.profile.repository.ProfilePreferencesStoreImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0.d f31783g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.profile.repository.b f31784b;
    public final L0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L0 f31785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f31786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U0 f31787f;

    static {
        C0.e eVar = new C0.e();
        eVar.a(kotlin.jvm.internal.k.f33897a.b(k.class), new Function1() { // from class: io.mimi.sdk.profile.MimiSharedProfileViewModel$Companion$Factory$1$1
            @Override // kotlin.jvm.functions.Function1
            public final k invoke(C0.c initializer) {
                kotlin.jvm.internal.h.g(initializer, "$this$initializer");
                Object objA = initializer.a(j0.f13212d);
                kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type android.app.Application");
                return new k(new io.mimi.sdk.profile.repository.b(new ProfilePreferencesStoreImpl((Application) objA)));
            }
        });
        f31783g = eVar.b();
    }

    public k(io.mimi.sdk.profile.repository.b bVar) {
        this.f31784b = bVar;
        L0 l0B = AbstractC2086k.b(0, 0, null, 7);
        this.c = l0B;
        this.f31785d = l0B;
        U0 u0C = AbstractC2086k.c(Oa.b.f3918a);
        this.f31786e = u0C;
        this.f31787f = u0C;
    }

    public final x0 i() {
        return D.A(A.j(this), null, null, new MimiSharedProfileViewModel$startTestFlowNavigation$1(this, null), 3);
    }
}
