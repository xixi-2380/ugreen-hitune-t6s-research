package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27902b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f27904e;

    public /* synthetic */ Y(a0 a0Var, String str, String str2, String str3, int i3) {
        this.f27901a = i3;
        this.f27904e = a0Var;
        this.f27902b = str;
        this.c = str2;
        this.f27903d = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27901a) {
            case 0:
                a0 a0Var = this.f27904e;
                U u3 = a0Var.f27913h;
                DataManagerDB_Impl dataManagerDB_Impl = a0Var.f27907a;
                T0.e eVarAcquire = u3.acquire();
                eVarAcquire.H(1, this.f27902b);
                eVarAcquire.H(2, this.c);
                eVarAcquire.H(3, this.f27903d);
                try {
                    dataManagerDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                        dataManagerDB_Impl.setTransactionSuccessful();
                        dataManagerDB_Impl.endTransaction();
                        u3.release(eVarAcquire);
                        return numValueOf;
                    } catch (Throwable th) {
                        dataManagerDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    u3.release(eVarAcquire);
                    throw th2;
                }
            default:
                a0 a0Var2 = this.f27904e;
                U u5 = a0Var2.f27914i;
                DataManagerDB_Impl dataManagerDB_Impl2 = a0Var2.f27907a;
                T0.e eVarAcquire2 = u5.acquire();
                eVarAcquire2.H(1, this.f27902b);
                eVarAcquire2.H(2, this.c);
                eVarAcquire2.H(3, this.f27903d);
                try {
                    dataManagerDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire2.k());
                        dataManagerDB_Impl2.setTransactionSuccessful();
                        dataManagerDB_Impl2.endTransaction();
                        u5.release(eVarAcquire2);
                        return numValueOf2;
                    } catch (Throwable th3) {
                        dataManagerDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    u5.release(eVarAcquire2);
                    throw th4;
                }
        }
    }
}
