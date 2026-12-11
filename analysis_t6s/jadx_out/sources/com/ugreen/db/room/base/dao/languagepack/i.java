package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28044a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28045b;
    public final /* synthetic */ double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.db.room.base.b f28047e;

    public i(p pVar, p281x9.l lVar, double d10, long j) {
        this.f28047e = pVar;
        this.f28046d = lVar;
        this.c = d10;
        this.f28045b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28044a) {
            case 0:
                p pVar = (p) this.f28047e;
                U u3 = pVar.f28082h;
                LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
                T0.e eVarAcquire = u3.acquire();
                p281x9.l lVar = (p281x9.l) this.f28046d;
                Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
                if (numValueOf == null) {
                    eVarAcquire.W(1);
                } else {
                    eVarAcquire.L(1, numValueOf.intValue());
                }
                eVarAcquire.V(this.c, 2);
                eVarAcquire.L(3, this.f28045b);
                try {
                    languagePackDB_Impl.beginTransaction();
                    try {
                        Integer numValueOf2 = Integer.valueOf(eVarAcquire.k());
                        languagePackDB_Impl.setTransactionSuccessful();
                        languagePackDB_Impl.endTransaction();
                        u3.release(eVarAcquire);
                        return numValueOf2;
                    } catch (Throwable th) {
                        languagePackDB_Impl.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    u3.release(eVarAcquire);
                    throw th2;
                }
            default:
                z zVar = (z) this.f28047e;
                r rVar = zVar.f28123l;
                LanguagePackDB_Impl languagePackDB_Impl2 = zVar.f28115a;
                T0.e eVarAcquire2 = rVar.acquire();
                eVarAcquire2.L(1, this.f28045b);
                eVarAcquire2.V(this.c, 2);
                eVarAcquire2.H(3, (String) this.f28046d);
                try {
                    languagePackDB_Impl2.beginTransaction();
                    try {
                        Integer numValueOf3 = Integer.valueOf(eVarAcquire2.k());
                        languagePackDB_Impl2.setTransactionSuccessful();
                        languagePackDB_Impl2.endTransaction();
                        rVar.release(eVarAcquire2);
                        return numValueOf3;
                    } catch (Throwable th3) {
                        languagePackDB_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    rVar.release(eVarAcquire2);
                    throw th4;
                }
        }
    }

    public i(z zVar, long j, double d10, String str) {
        this.f28047e = zVar;
        this.f28045b = j;
        this.c = d10;
        this.f28046d = str;
    }
}
