package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import com.ugreen.db.room.base.db.DeviceManagerDB_Impl;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1508f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27935b;
    public final /* synthetic */ Object c;

    public /* synthetic */ CallableC1508f(long j, int i3, Object obj) {
        this.f27934a = i3;
        this.c = obj;
        this.f27935b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27934a) {
            case 0:
                C1514l c1514l = (C1514l) this.c;
                C1513k c1513k = c1514l.f27949h;
                DataManagerDB_Impl dataManagerDB_Impl = c1514l.f27943a;
                T0.e eVarAcquire = c1513k.acquire();
                eVarAcquire.L(1, this.f27935b);
                try {
                    dataManagerDB_Impl.beginTransaction();
                    try {
                        eVarAcquire.k();
                        dataManagerDB_Impl.setTransactionSuccessful();
                        dataManagerDB_Impl.endTransaction();
                        c1513k.release(eVarAcquire);
                        return kotlin.m.f33901a;
                    } catch (Throwable th) {
                        dataManagerDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    c1513k.release(eVarAcquire);
                    throw th2;
                }
            case 1:
                O o3 = (O) this.c;
                C1513k c1513k2 = o3.f27872e;
                DataManagerDB_Impl dataManagerDB_Impl2 = o3.f27869a;
                T0.e eVarAcquire2 = c1513k2.acquire();
                eVarAcquire2.L(1, this.f27935b);
                try {
                    dataManagerDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(eVarAcquire2.k());
                        dataManagerDB_Impl2.setTransactionSuccessful();
                        dataManagerDB_Impl2.endTransaction();
                        c1513k2.release(eVarAcquire2);
                        return numValueOf;
                    } catch (Throwable th3) {
                        dataManagerDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    c1513k2.release(eVarAcquire2);
                    throw th4;
                }
            case 2:
                V v3 = (V) this.c;
                C1513k c1513k3 = v3.f27890e;
                DataManagerDB_Impl dataManagerDB_Impl3 = v3.f27887a;
                T0.e eVarAcquire3 = c1513k3.acquire();
                eVarAcquire3.L(1, this.f27935b);
                try {
                    dataManagerDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire3.k());
                        dataManagerDB_Impl3.setTransactionSuccessful();
                        dataManagerDB_Impl3.endTransaction();
                        c1513k3.release(eVarAcquire3);
                        return numValueOf2;
                    } catch (Throwable th5) {
                        dataManagerDB_Impl3.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    c1513k3.release(eVarAcquire3);
                    throw th6;
                }
            case 3:
                a0 a0Var = (a0) this.c;
                U u3 = a0Var.f27910e;
                DataManagerDB_Impl dataManagerDB_Impl4 = a0Var.f27907a;
                T0.e eVarAcquire4 = u3.acquire();
                eVarAcquire4.L(1, this.f27935b);
                try {
                    dataManagerDB_Impl4.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire4.k());
                        dataManagerDB_Impl4.setTransactionSuccessful();
                        dataManagerDB_Impl4.endTransaction();
                        u3.release(eVarAcquire4);
                        return numValueOf3;
                    } catch (Throwable th7) {
                        dataManagerDB_Impl4.endTransaction();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    u3.release(eVarAcquire4);
                    throw th8;
                }
            case 4:
                com.ugreen.db.room.base.dao.devicemanager.e eVar = (com.ugreen.db.room.base.dao.devicemanager.e) this.c;
                U u5 = eVar.f28022e;
                DeviceManagerDB_Impl deviceManagerDB_Impl = eVar.f28019a;
                T0.e eVarAcquire5 = u5.acquire();
                eVarAcquire5.L(1, this.f27935b);
                try {
                    deviceManagerDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf4 = Integer.valueOf(eVarAcquire5.k());
                        deviceManagerDB_Impl.setTransactionSuccessful();
                        deviceManagerDB_Impl.endTransaction();
                        u5.release(eVarAcquire5);
                        return numValueOf4;
                    } catch (Throwable th9) {
                        deviceManagerDB_Impl.endTransaction();
                        throw th9;
                    }
                } catch (Throwable th10) {
                    u5.release(eVarAcquire5);
                    throw th10;
                }
            case 5:
                com.ugreen.db.room.base.dao.languagepack.p pVar = (com.ugreen.db.room.base.dao.languagepack.p) this.c;
                U u9 = pVar.f28079e;
                LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
                T0.e eVarAcquire6 = u9.acquire();
                eVarAcquire6.L(1, this.f27935b);
                try {
                    languagePackDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf5 = Integer.valueOf(eVarAcquire6.k());
                        languagePackDB_Impl.setTransactionSuccessful();
                        languagePackDB_Impl.endTransaction();
                        u9.release(eVarAcquire6);
                        return numValueOf5;
                    } catch (Throwable th11) {
                        languagePackDB_Impl.endTransaction();
                        throw th11;
                    }
                } catch (Throwable th12) {
                    u9.release(eVarAcquire6);
                    throw th12;
                }
            default:
                com.ugreen.db.room.base.dao.languagepack.z zVar = (com.ugreen.db.room.base.dao.languagepack.z) this.c;
                com.ugreen.db.room.base.dao.languagepack.r rVar = zVar.f28118e;
                LanguagePackDB_Impl languagePackDB_Impl2 = zVar.f28115a;
                T0.e eVarAcquire7 = rVar.acquire();
                eVarAcquire7.L(1, this.f27935b);
                try {
                    languagePackDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf6 = Integer.valueOf(eVarAcquire7.k());
                        languagePackDB_Impl2.setTransactionSuccessful();
                        languagePackDB_Impl2.endTransaction();
                        rVar.release(eVarAcquire7);
                        return numValueOf6;
                    } catch (Throwable th13) {
                        languagePackDB_Impl2.endTransaction();
                        throw th13;
                    }
                } catch (Throwable th14) {
                    rVar.release(eVarAcquire7);
                    throw th14;
                }
        }
    }
}
