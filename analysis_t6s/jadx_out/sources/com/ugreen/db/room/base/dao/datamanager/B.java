package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27812b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.db.room.base.b f27813d;

    public /* synthetic */ B(com.ugreen.db.room.base.b bVar, long j, long j2, int i3) {
        this.f27811a = i3;
        this.f27813d = bVar;
        this.f27812b = j;
        this.c = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27811a) {
            case 0:
                E e10 = (E) this.f27813d;
                C1513k c1513k = e10.f27826i;
                DataManagerDB_Impl dataManagerDB_Impl = e10.f27819a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.L(1, this.f27812b);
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
            case 1:
                E e11 = (E) this.f27813d;
                C1513k c1513k2 = e11.j;
                DataManagerDB_Impl dataManagerDB_Impl2 = e11.f27819a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.L(1, this.f27812b);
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
            default:
                com.ugreen.db.room.base.dao.languagepack.f fVar = (com.ugreen.db.room.base.dao.languagepack.f) this.f27813d;
                U u3 = fVar.f28038h;
                LanguagePackDB_Impl languagePackDB_Impl = fVar.f28032a;
                T0.e eVarAcquire3 = u3.acquire();
                eVarAcquire3.L(1, this.f27812b);
                eVarAcquire3.L(2, this.c);
                try {
                    languagePackDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire3.k());
                        languagePackDB_Impl.setTransactionSuccessful();
                        languagePackDB_Impl.endTransaction();
                        u3.release(eVarAcquire3);
                        return numValueOf3;
                    } catch (Throwable th5) {
                        languagePackDB_Impl.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    u3.release(eVarAcquire3);
                    throw th6;
                }
        }
    }
}
