package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1516n implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FilesEntity f27953b;
    public final /* synthetic */ r c;

    public /* synthetic */ CallableC1516n(r rVar, FilesEntity filesEntity, int i3) {
        this.f27952a = i3;
        this.c = rVar;
        this.f27953b = filesEntity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27952a) {
            case 0:
                r rVar = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = rVar.f27961a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(rVar.f27962b.insertAndReturnId(this.f27953b));
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 1:
                r rVar2 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = rVar2.f27961a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle = rVar2.c.handle(this.f27953b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            default:
                r rVar3 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl3 = rVar3.f27961a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = rVar3.f27963d.handle(this.f27953b);
                    dataManagerDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl3.endTransaction();
                }
        }
    }
}
