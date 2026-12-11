package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1527z implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecordingsEntity f28008b;
    public final /* synthetic */ E c;

    public /* synthetic */ CallableC1527z(E e10, RecordingsEntity recordingsEntity, int i3) {
        this.f28007a = i3;
        this.c = e10;
        this.f28008b = recordingsEntity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28007a) {
            case 0:
                E e10 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = e10.f27819a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(e10.f27820b.insertAndReturnId(this.f28008b));
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 1:
                E e11 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = e11.f27819a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle = e11.c.handle(this.f28008b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            default:
                E e12 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl3 = e12.f27819a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = e12.f27821d.handle(this.f28008b);
                    dataManagerDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl3.endTransaction();
                }
        }
    }
}
