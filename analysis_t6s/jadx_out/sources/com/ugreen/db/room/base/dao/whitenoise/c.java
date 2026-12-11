package com.ugreen.db.room.base.dao.whitenoise;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f28127b;
    public final /* synthetic */ p293y9.b c;

    public /* synthetic */ c(h hVar, p293y9.b bVar, int i3) {
        this.f28126a = i3;
        this.f28127b = hVar;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28126a) {
            case 0:
                h hVar = this.f28127b;
                hVar.getClass();
                return a.d(hVar, this.c, continuation);
            default:
                h hVar2 = this.f28127b;
                hVar2.getClass();
                return com.ugreen.db.room.base.a.a(hVar2, this.c, continuation);
        }
    }
}
