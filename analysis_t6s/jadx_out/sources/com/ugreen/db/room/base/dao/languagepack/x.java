package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p281x9.l f28108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28109b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f28110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f28112f;

    public x(z zVar, p281x9.l lVar, int i3, boolean z10, double d10, String str) {
        this.f28112f = zVar;
        this.f28108a = lVar;
        this.f28109b = i3;
        this.c = z10;
        this.f28110d = d10;
        this.f28111e = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z zVar = this.f28112f;
        r rVar = zVar.k;
        LanguagePackDB_Impl languagePackDB_Impl = zVar.f28115a;
        T0.e eVarAcquire = rVar.acquire();
        p281x9.l lVar = this.f28108a;
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.L(1, numValueOf.intValue());
        }
        eVarAcquire.L(2, this.f28109b);
        eVarAcquire.L(3, this.c ? 1L : 0L);
        eVarAcquire.V(this.f28110d, 4);
        eVarAcquire.H(5, this.f28111e);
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
