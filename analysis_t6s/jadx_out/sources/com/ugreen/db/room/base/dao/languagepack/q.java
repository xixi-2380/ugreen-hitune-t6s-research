package com.ugreen.db.room.base.dao.languagepack;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f28091b;
    public final /* synthetic */ w9.c c;

    public /* synthetic */ q(z zVar, w9.c cVar, int i3) {
        this.f28090a = i3;
        this.f28091b = zVar;
        this.c = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28090a) {
            case 0:
                z zVar = this.f28091b;
                zVar.getClass();
                return a.j(zVar, this.c, continuation);
            case 1:
                z zVar2 = this.f28091b;
                zVar2.getClass();
                return a.f(zVar2, this.c, continuation);
            default:
                z zVar3 = this.f28091b;
                zVar3.getClass();
                return com.ugreen.db.room.base.a.a(zVar3, this.c, continuation);
        }
    }
}
