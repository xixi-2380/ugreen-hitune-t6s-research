package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1518p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27957b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.db.room.base.b f27958d;

    public /* synthetic */ CallableC1518p(com.ugreen.db.room.base.b bVar, long j, String str, int i3) {
        this.f27956a = i3;
        this.f27958d = bVar;
        this.f27957b = j;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27956a) {
            case 0:
                r rVar = (r) this.f27958d;
                C1513k c1513k = rVar.f27967h;
                DataManagerDB_Impl dataManagerDB_Impl = rVar.f27961a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.L(1, this.f27957b);
                eVarAcquire.H(2, this.c);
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
            case 1:
                V v3 = (V) this.f27958d;
                C1513k c1513k2 = v3.k;
                DataManagerDB_Impl dataManagerDB_Impl2 = v3.f27887a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.L(1, this.f27957b);
                eVarAcquire2.H(2, this.c);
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
            default:
                com.ugreen.db.room.base.dao.whitenoise.h hVar = (com.ugreen.db.room.base.dao.whitenoise.h) this.f27958d;
                com.ugreen.db.room.base.dao.languagepack.r rVar2 = hVar.f28141f;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = hVar.f28137a;
                T0.e eVarAcquire3 = rVar2.acquire();
                eVarAcquire3.L(1, this.f27957b);
                eVarAcquire3.H(2, this.c);
                try {
                    whiteNoiseDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire3.k());
                        whiteNoiseDB_Impl.setTransactionSuccessful();
                        whiteNoiseDB_Impl.endTransaction();
                        rVar2.release(eVarAcquire3);
                        return numValueOf3;
                    } catch (Throwable th5) {
                        whiteNoiseDB_Impl.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    rVar2.release(eVarAcquire3);
                    throw th6;
                }
        }
    }
}
