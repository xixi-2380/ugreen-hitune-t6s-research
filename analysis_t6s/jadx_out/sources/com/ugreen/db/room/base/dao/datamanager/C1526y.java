package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1526y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f28006b;
    public final /* synthetic */ RecordingsEntity c;

    public /* synthetic */ C1526y(E e10, RecordingsEntity recordingsEntity, int i3) {
        this.f28005a = i3;
        this.f28006b = e10;
        this.c = recordingsEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f28005a) {
            case 0:
                E e10 = this.f28006b;
                e10.getClass();
                return AbstractC1503a.i(e10, this.c, continuation);
            default:
                E e11 = this.f28006b;
                e11.getClass();
                return com.ugreen.db.room.base.a.a(e11, this.c, continuation);
        }
    }
}
