package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27810b;
    public final /* synthetic */ E c;

    public /* synthetic */ A(E e10, long j, int i3) {
        this.f27809a = i3;
        this.c = e10;
        this.f27810b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27809a) {
            case 0:
                E e10 = this.c;
                C1513k c1513k = e10.f27822e;
                DataManagerDB_Impl dataManagerDB_Impl = e10.f27819a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.L(1, this.f27810b);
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
            default:
                E e11 = this.c;
                C1513k c1513k2 = e11.f27823f;
                DataManagerDB_Impl dataManagerDB_Impl2 = e11.f27819a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.L(1, this.f27810b);
                try {
                    dataManagerDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire2.k());
                        dataManagerDB_Impl2.setTransactionSuccessful();
                        dataManagerDB_Impl2.endTransaction();
                        c1513k2.release(eVarAcquire2);
                        return numValueOf2;
                    } catch (Throwable th3) {
                        dataManagerDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    c1513k2.release(eVarAcquire2);
                    throw th4;
                }
        }
    }
}
