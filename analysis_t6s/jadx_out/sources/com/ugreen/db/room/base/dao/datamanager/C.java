package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27815b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f27816d;

    public /* synthetic */ C(E e10, int i3, long j, int i10) {
        this.f27814a = i10;
        this.f27816d = e10;
        this.f27815b = i3;
        this.c = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27814a) {
            case 0:
                E e10 = this.f27816d;
                C1513k c1513k = e10.k;
                DataManagerDB_Impl dataManagerDB_Impl = e10.f27819a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.L(1, this.f27815b);
                eVarAcquire.L(2, this.c);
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
                E e11 = this.f27816d;
                C1513k c1513k2 = e11.f27827l;
                DataManagerDB_Impl dataManagerDB_Impl2 = e11.f27819a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.L(1, this.f27815b);
                eVarAcquire2.L(2, this.c);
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
