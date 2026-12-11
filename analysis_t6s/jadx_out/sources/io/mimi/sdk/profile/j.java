package io.mimi.sdk.profile;

import android.app.Application;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.j0;
import io.mimi.sdk.profile.repository.ProfilePreferencesStoreImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2114y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p192p2.c f31777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f31778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0.d f31779h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.profile.repository.b f31780b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f31781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2114y0 f31782e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(j.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f31778g = new y[]{lVar.h(propertyReference1Impl)};
        f31777f = new p192p2.c();
        C0.e eVar = new C0.e();
        eVar.a(lVar.b(j.class), new Function1() { // from class: io.mimi.sdk.profile.MimiProfileRootNavigationViewModel$Companion$Factory$1$1
            @Override // kotlin.jvm.functions.Function1
            public final j invoke(C0.c initializer) {
                kotlin.jvm.internal.h.g(initializer, "$this$initializer");
                Object objA = initializer.a(j0.f13212d);
                kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type android.app.Application");
                return new j(new io.mimi.sdk.profile.repository.b(new ProfilePreferencesStoreImpl((Application) objA)));
            }
        });
        f31779h = eVar.b();
    }

    public j(io.mimi.sdk.profile.repository.b bVar) {
        io.mimi.sdk.core.c mimiConfiguration = io.mimi.sdk.core.d.f31337b.b();
        kotlin.jvm.internal.h.g(mimiConfiguration, "mimiConfiguration");
        this.f31780b = bVar;
        p031c5.e eVar = Qa.b.f4319b;
        mimiConfiguration.c.getClass();
        this.c = true;
        kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(1, 6, null);
        this.f31781d = cVarA;
        this.f31782e = new C2114y0(AbstractC2086k.q(cVarA), new MimiProfileRootNavigationViewModel$profileRootScreenFlow$1(this, null));
        D.A(A.j(this), null, null, new MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1(this, null), 3);
    }
}
