package com.ugreen.iot.viewModel;

import com.ugreen.data.EnvData;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1640y extends AbstractC1616f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0.d f29289l;
    public final com.ugreen.care.domain.repo.e j;
    public final U0 k;

    static {
        C0.e eVar = new C0.e();
        eVar.a(kotlin.jvm.internal.k.f33897a.b(C1640y.class), new B(1));
        f29289l = eVar.b();
    }

    public C1640y(com.ugreen.care.domain.repo.e eVar) {
        super(new C1638w(null, "", EmptyList.INSTANCE));
        this.j = eVar;
        U0 u0C = AbstractC2086k.c("");
        this.k = u0C;
        i(kotlin.reflect.full.a.H(new EnvViewModel$initData$1(this, null)));
        AbstractC2086k.p(new C2114y0(new C2114y0(new InterfaceC2082i[]{u0C, eVar.h(), eVar.d()}, new EnvViewModel$1(null), 0), new EnvViewModel$2(this, null)), androidx.p011lifecycle.A.j(this));
    }

    public final void n(EnvData env) {
        kotlin.jvm.internal.h.g(env, "env");
        i(kotlin.reflect.full.a.H(new EnvViewModel$selectEnv$1(this, env, null)));
    }

    public final void o(String keyword) {
        kotlin.jvm.internal.h.g(keyword, "keyword");
        U0 u3 = this.k;
        u3.getClass();
        u3.l(null, keyword);
    }
}
