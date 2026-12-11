package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p281x9.l f28095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f28096b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f28097d;

    public t(z zVar, p281x9.l lVar, double d10, String str) {
        this.f28097d = zVar;
        this.f28095a = lVar;
        this.f28096b = d10;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z zVar = this.f28097d;
        r rVar = zVar.f28120g;
        LanguagePackDB_Impl languagePackDB_Impl = zVar.f28115a;
        T0.e eVarAcquire = rVar.acquire();
        p281x9.l lVar = this.f28095a;
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.L(1, numValueOf.intValue());
        }
        eVarAcquire.V(this.f28096b, 2);
        eVarAcquire.H(3, this.c);
        try {
            languagePackDB_Impl.beginTransaction();
            try {
                Integer numValueOf2 = Integer.valueOf(eVarAcquire.k());
                languagePackDB_Impl.setTransactionSuccessful();
                languagePackDB_Impl.endTransaction();
                rVar.release(eVarAcquire);
                return numValueOf2;
            } catch (Throwable th) {
                languagePackDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            rVar.release(eVarAcquire);
            throw th2;
        }
    }
}
