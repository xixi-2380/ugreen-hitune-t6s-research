package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27858b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O f27860e;

    public L(O o3, int i3, long j, long j2, String str) {
        this.f27860e = o3;
        this.f27857a = i3;
        this.f27858b = j;
        this.c = j2;
        this.f27859d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        O o3 = this.f27860e;
        C1513k c1513k = o3.j;
        DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
        T0.e eVarAcquire = c1513k.acquire();
        eVarAcquire.L(1, this.f27857a);
        eVarAcquire.L(2, this.f27858b);
        eVarAcquire.L(3, this.c);
        eVarAcquire.H(4, this.f27859d);
        try {
            dataManagerDB_Impl.beginTransaction();
            try {
                Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                dataManagerDB_Impl.setTransactionSuccessful();
                dataManagerDB_Impl.endTransaction();
                c1513k.release(eVarAcquire);
                return numValueOf;
            } catch (Throwable th) {
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            c1513k.release(eVarAcquire);
            throw th2;
        }
    }
}
