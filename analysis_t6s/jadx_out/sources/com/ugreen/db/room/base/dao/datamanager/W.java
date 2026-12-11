package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f27898b;
    public final /* synthetic */ TranslationEntity c;

    public /* synthetic */ W(a0 a0Var, TranslationEntity translationEntity, int i3) {
        this.f27897a = i3;
        this.f27898b = a0Var;
        this.c = translationEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f27897a) {
            case 0:
                a0 a0Var = this.f27898b;
                a0Var.getClass();
                return AbstractC1503a.h(a0Var, this.c, continuation);
            default:
                a0 a0Var2 = this.f27898b;
                a0Var2.getClass();
                return com.ugreen.db.room.base.a.a(a0Var2, this.c, continuation);
        }
    }
}
