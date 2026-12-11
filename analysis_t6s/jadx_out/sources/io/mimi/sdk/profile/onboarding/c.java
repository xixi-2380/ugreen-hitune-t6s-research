package io.mimi.sdk.profile.onboarding;

import Db.h0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import java.util.Calendar;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.profile.usecase.s f31801b;
    public final h0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Db.i0 f31802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Na.c f31803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f31804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U0 f31805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f31806h;

    public c() {
        io.mimi.sdk.profile.usecase.s sVar = new io.mimi.sdk.profile.usecase.s(io.mimi.sdk.core.d.f31337b.e());
        h0 h0Var = new h0(8);
        Db.i0 i0Var = new Db.i0(9);
        Na.c cVar = new Na.c(7);
        this.f31801b = sVar;
        this.c = h0Var;
        this.f31802d = i0Var;
        this.f31803e = cVar;
        int i3 = Calendar.getInstance().get(1);
        this.f31804f = new r(i3 - 100, i3 - 30, i3 - 18);
        U0 u0C = AbstractC2086k.c(Oa.b.f3918a);
        this.f31805g = u0C;
        this.f31806h = u0C;
    }

    public final void i(int i3) {
        D.A(A.j(this), null, null, new EstimateHearingCardViewModel$submitYearOfBirth$1(this, i3, null), 3);
    }
}
