package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class F implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f27830b;
    public final /* synthetic */ SummaryDetailEntity c;

    public /* synthetic */ F(O o3, SummaryDetailEntity summaryDetailEntity, int i3) {
        this.f27829a = i3;
        this.f27830b = o3;
        this.c = summaryDetailEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f27829a) {
            case 0:
                O o3 = this.f27830b;
                o3.getClass();
                return AbstractC1503a.p(o3, this.c, continuation);
            default:
                O o5 = this.f27830b;
                o5.getClass();
                return com.ugreen.db.room.base.a.a(o5, this.c, continuation);
        }
    }
}
