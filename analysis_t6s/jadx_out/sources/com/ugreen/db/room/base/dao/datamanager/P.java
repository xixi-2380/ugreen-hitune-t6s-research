package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f27878b;
    public final /* synthetic */ TranscriptionEntity c;

    public /* synthetic */ P(V v3, TranscriptionEntity transcriptionEntity, int i3) {
        this.f27877a = i3;
        this.f27878b = v3;
        this.c = transcriptionEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f27877a) {
            case 0:
                V v3 = this.f27878b;
                v3.getClass();
                return AbstractC1503a.g(v3, this.c, continuation);
            default:
                V v8 = this.f27878b;
                v8.getClass();
                return com.ugreen.db.room.base.a.a(v8, this.c, continuation);
        }
    }
}
