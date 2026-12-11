package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27834b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O f27836e;

    public H(O o3, String str, int i3, long j, String str2) {
        this.f27836e = o3;
        this.f27833a = str;
        this.f27834b = i3;
        this.c = j;
        this.f27835d = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        O o3 = this.f27836e;
        C1513k c1513k = o3.f27873f;
        DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
        T0.e eVarAcquire = c1513k.acquire();
        String str = this.f27833a;
        if (str == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.H(1, str);
        }
        eVarAcquire.L(2, this.f27834b);
        eVarAcquire.L(3, this.c);
        eVarAcquire.H(4, this.f27835d);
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
