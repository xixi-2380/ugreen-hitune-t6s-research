package com.ugreen.db.room.base.dao.whitenoise;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f28125b;
    public final /* synthetic */ List c;

    public /* synthetic */ b(h hVar, List list, int i3) {
        this.f28124a = i3;
        this.f28125b = hVar;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28124a) {
            case 0:
                h hVar = this.f28125b;
                hVar.getClass();
                return a.c(hVar, this.c, continuation);
            default:
                h hVar2 = this.f28125b;
                hVar2.getClass();
                return a.b(hVar2, this.c, continuation);
        }
    }
}
