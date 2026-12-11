package com.ugreen.db.room.base.dao.languagepack;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f28041b;
    public final /* synthetic */ w9.b c;

    public /* synthetic */ g(p pVar, w9.b bVar, int i3) {
        this.f28040a = i3;
        this.f28041b = pVar;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28040a) {
            case 0:
                p pVar = this.f28041b;
                pVar.getClass();
                return a.e(pVar, this.c, continuation);
            default:
                p pVar2 = this.f28041b;
                pVar2.getClass();
                return com.ugreen.db.room.base.a.a(pVar2, this.c, continuation);
        }
    }
}
