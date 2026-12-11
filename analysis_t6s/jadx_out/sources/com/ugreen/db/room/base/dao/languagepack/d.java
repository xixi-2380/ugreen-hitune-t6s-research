package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28029b;
    public final /* synthetic */ f c;

    public /* synthetic */ d(f fVar, long j, int i3) {
        this.f28028a = i3;
        this.c = fVar;
        this.f28029b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28028a) {
            case 0:
                f fVar = this.c;
                U u3 = fVar.f28035e;
                LanguagePackDB_Impl languagePackDB_Impl = fVar.f28032a;
                T0.e eVarAcquire = u3.acquire();
                eVarAcquire.L(1, this.f28029b);
                try {
                    languagePackDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                        languagePackDB_Impl.setTransactionSuccessful();
                        languagePackDB_Impl.endTransaction();
                        u3.release(eVarAcquire);
                        return numValueOf;
                    } catch (Throwable th) {
                        languagePackDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    u3.release(eVarAcquire);
                    throw th2;
                }
            case 1:
                f fVar2 = this.c;
                U u5 = fVar2.f28036f;
                LanguagePackDB_Impl languagePackDB_Impl2 = fVar2.f28032a;
                T0.e eVarAcquire2 = u5.acquire();
                eVarAcquire2.L(1, this.f28029b);
                try {
                    languagePackDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire2.k());
                        languagePackDB_Impl2.setTransactionSuccessful();
                        languagePackDB_Impl2.endTransaction();
                        u5.release(eVarAcquire2);
                        return numValueOf2;
                    } catch (Throwable th3) {
                        languagePackDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    u5.release(eVarAcquire2);
                    throw th4;
                }
            default:
                f fVar3 = this.c;
                U u9 = fVar3.f28037g;
                LanguagePackDB_Impl languagePackDB_Impl3 = fVar3.f28032a;
                T0.e eVarAcquire3 = u9.acquire();
                eVarAcquire3.L(1, this.f28029b);
                try {
                    languagePackDB_Impl3.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire3.k());
                        languagePackDB_Impl3.setTransactionSuccessful();
                        languagePackDB_Impl3.endTransaction();
                        u9.release(eVarAcquire3);
                        return numValueOf3;
                    } catch (Throwable th5) {
                        languagePackDB_Impl3.endTransaction();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    u9.release(eVarAcquire3);
                    throw th6;
                }
        }
    }
}
