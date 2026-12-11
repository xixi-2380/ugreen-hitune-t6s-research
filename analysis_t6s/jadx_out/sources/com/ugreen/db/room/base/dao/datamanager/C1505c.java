package com.ugreen.db.room.base.dao.datamanager;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1505c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1514l f27925b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27927e;

    public /* synthetic */ C1505c(C1514l c1514l, String str, String str2, String str3, int i3) {
        this.f27924a = i3;
        this.f27925b = c1514l;
        this.c = str;
        this.f27926d = str2;
        this.f27927e = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f27924a) {
            case 0:
                C1514l c1514l = this.f27925b;
                c1514l.getClass();
                return AbstractC1503a.n(c1514l, this.c, this.f27926d, this.f27927e, continuation);
            case 1:
                C1514l c1514l2 = this.f27925b;
                c1514l2.getClass();
                return AbstractC1503a.k(c1514l2, this.c, this.f27926d, this.f27927e, continuation);
            default:
                C1514l c1514l3 = this.f27925b;
                c1514l3.getClass();
                return AbstractC1503a.j(c1514l3, this.c, this.f27926d, this.f27927e, continuation);
        }
    }
}
