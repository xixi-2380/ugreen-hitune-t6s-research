package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27882b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f27883d;

    public /* synthetic */ S(V v3, String str, String str2, int i3) {
        this.f27881a = i3;
        this.f27883d = v3;
        this.f27882b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27881a) {
            case 0:
                V v3 = this.f27883d;
                U u3 = v3.f27893h;
                DataManagerDB_Impl dataManagerDB_Impl = v3.f27887a;
                T0.e eVarAcquire = u3.acquire();
                eVarAcquire.H(1, this.f27882b);
                eVarAcquire.H(2, this.c);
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
            case 1:
                V v8 = this.f27883d;
                U u5 = v8.f27894i;
                DataManagerDB_Impl dataManagerDB_Impl2 = v8.f27887a;
                T0.e eVarAcquire2 = u5.acquire();
                eVarAcquire2.H(1, this.f27882b);
                eVarAcquire2.H(2, this.c);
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
            case 2:
                V v10 = this.f27883d;
                U u9 = v10.j;
                DataManagerDB_Impl dataManagerDB_Impl3 = v10.f27887a;
                T0.e eVarAcquire3 = u9.acquire();
                String str = this.f27882b;
                if (str == null) {
                    eVarAcquire3.W(1);
                } else {
                    eVarAcquire3.H(1, str);
                }
                eVarAcquire3.H(2, this.c);
                try {
                    dataManagerDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire3.k());
                        dataManagerDB_Impl3.setTransactionSuccessful();
                        dataManagerDB_Impl3.endTransaction();
                        u9.release(eVarAcquire3);
                        return numValueOf3;
                    } catch (Throwable th5) {
                        dataManagerDB_Impl3.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    u9.release(eVarAcquire3);
                    throw th6;
                }
            default:
                V v11 = this.f27883d;
                C1513k c1513k = v11.f27895l;
                DataManagerDB_Impl dataManagerDB_Impl4 = v11.f27887a;
                T0.e eVarAcquire4 = c1513k.acquire();
                String str2 = this.f27882b;
                if (str2 == null) {
                    eVarAcquire4.W(1);
                } else {
                    eVarAcquire4.H(1, str2);
                }
                eVarAcquire4.H(2, this.c);
                try {
                    dataManagerDB_Impl4.beginTransaction();
                    try {
                        Integer numValueOf4 = Integer.valueOf(eVarAcquire4.k());
                        dataManagerDB_Impl4.setTransactionSuccessful();
                        dataManagerDB_Impl4.endTransaction();
                        c1513k.release(eVarAcquire4);
                        return numValueOf4;
                    } catch (Throwable th7) {
                        dataManagerDB_Impl4.endTransaction();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    c1513k.release(eVarAcquire4);
                    throw th8;
                }
        }
    }
}
