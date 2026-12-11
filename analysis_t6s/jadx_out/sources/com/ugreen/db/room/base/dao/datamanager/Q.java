package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TranscriptionEntity f27880b;
    public final /* synthetic */ V c;

    public /* synthetic */ Q(V v3, TranscriptionEntity transcriptionEntity, int i3) {
        this.f27879a = i3;
        this.c = v3;
        this.f27880b = transcriptionEntity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27879a) {
            case 0:
                V v3 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = v3.f27887a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(v3.f27888b.insertAndReturnId(this.f27880b));
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 1:
                V v8 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = v8.f27887a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle = v8.c.handle(this.f27880b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            default:
                V v10 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl3 = v10.f27887a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = v10.f27889d.handle(this.f27880b);
                    dataManagerDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl3.endTransaction();
                }
        }
    }
}
