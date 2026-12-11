package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f28053b;
    public final /* synthetic */ double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f28054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f28055e;

    public /* synthetic */ k(p pVar, String str, double d10, long j, int i3) {
        this.f28052a = i3;
        this.f28055e = pVar;
        this.f28053b = str;
        this.c = d10;
        this.f28054d = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28052a) {
            case 0:
                p pVar = this.f28055e;
                U u3 = pVar.j;
                LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
                T0.e eVarAcquire = u3.acquire();
                String str = this.f28053b;
                if (str == null) {
                    eVarAcquire.W(1);
                } else {
                    eVarAcquire.H(1, str);
                }
                eVarAcquire.V(this.c, 2);
                eVarAcquire.L(3, this.f28054d);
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
                p pVar2 = this.f28055e;
                U u5 = pVar2.k;
                LanguagePackDB_Impl languagePackDB_Impl2 = pVar2.f28076a;
                T0.e eVarAcquire2 = u5.acquire();
                String str2 = this.f28053b;
                if (str2 == null) {
                    eVarAcquire2.W(1);
                } else {
                    eVarAcquire2.H(1, str2);
                }
                eVarAcquire2.V(this.c, 2);
                eVarAcquire2.L(3, this.f28054d);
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
                p pVar3 = this.f28055e;
                U u9 = pVar3.f28084l;
                LanguagePackDB_Impl languagePackDB_Impl3 = pVar3.f28076a;
                T0.e eVarAcquire3 = u9.acquire();
                String str3 = this.f28053b;
                if (str3 == null) {
                    eVarAcquire3.W(1);
                } else {
                    eVarAcquire3.H(1, str3);
                }
                eVarAcquire3.V(this.c, 2);
                eVarAcquire3.L(3, this.f28054d);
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
