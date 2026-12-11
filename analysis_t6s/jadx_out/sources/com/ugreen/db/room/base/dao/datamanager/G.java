package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SummaryDetailEntity f27832b;
    public final /* synthetic */ O c;

    public /* synthetic */ G(O o3, SummaryDetailEntity summaryDetailEntity, int i3) {
        this.f27831a = i3;
        this.c = o3;
        this.f27832b = summaryDetailEntity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27831a) {
            case 0:
                O o3 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(o3.f27870b.insertAndReturnId(this.f27832b));
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            case 1:
                O o5 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl2 = o5.f27869a;
                dataManagerDB_Impl2.beginTransaction();
                try {
                    int iHandle = o5.c.handle(this.f27832b);
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
            default:
                O o8 = this.c;
                DataManagerDB_Impl dataManagerDB_Impl3 = o8.f27869a;
                dataManagerDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = o8.f27871d.handle(this.f27832b);
                    dataManagerDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    dataManagerDB_Impl3.endTransaction();
                }
        }
    }
}
