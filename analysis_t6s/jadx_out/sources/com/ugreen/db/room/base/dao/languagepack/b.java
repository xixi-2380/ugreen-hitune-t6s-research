package com.ugreen.db.room.base.dao.languagepack;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f28025b;
    public final /* synthetic */ w9.a c;

    public /* synthetic */ b(f fVar, w9.a aVar, int i3) {
        this.f28024a = i3;
        this.f28025b = fVar;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28024a) {
            case 0:
                f fVar = this.f28025b;
                fVar.getClass();
                return a.d(fVar, this.c, continuation);
            default:
                f fVar2 = this.f28025b;
                fVar2.getClass();
                return com.ugreen.db.room.base.a.a(fVar2, this.c, continuation);
        }
    }
}
