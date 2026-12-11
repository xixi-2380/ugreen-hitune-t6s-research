package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28049b;
    public final /* synthetic */ double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f28050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f28051e;

    public /* synthetic */ j(p pVar, long j, double d10, long j2, int i3) {
        this.f28048a = i3;
        this.f28051e = pVar;
        this.f28049b = j;
        this.c = d10;
        this.f28050d = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28048a) {
            case 0:
                p pVar = this.f28051e;
                U u3 = pVar.f28083i;
                LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
                T0.e eVarAcquire = u3.acquire();
                eVarAcquire.L(1, this.f28049b);
                eVarAcquire.V(this.c, 2);
                eVarAcquire.L(3, this.f28050d);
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
            default:
                p pVar2 = this.f28051e;
                U u5 = pVar2.f28085m;
                LanguagePackDB_Impl languagePackDB_Impl2 = pVar2.f28076a;
                T0.e eVarAcquire2 = u5.acquire();
                eVarAcquire2.L(1, this.f28049b);
                eVarAcquire2.V(this.c, 2);
                eVarAcquire2.L(3, this.f28050d);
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
        }
    }
}
