package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TranslationEntity f27900b;
    public final /* synthetic */ a0 c;

    public /* synthetic */ X(a0 a0Var, TranslationEntity translationEntity, int i3) {
        this.f27899a = i3;
        this.c = a0Var;
        this.f27900b = translationEntity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27899a) {
            case 0:
                a0 a0Var = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = a0Var.f27907a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(a0Var.f27908b.insertAndReturnId(this.f27900b));
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 1:
                a0 a0Var2 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = a0Var2.f27907a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle = a0Var2.c.handle(this.f27900b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            default:
                a0 a0Var3 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl3 = a0Var3.f27907a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = a0Var3.f27909d.handle(this.f27900b);
                    dataManagerDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl3.endTransaction();
                }
        }
    }
}
