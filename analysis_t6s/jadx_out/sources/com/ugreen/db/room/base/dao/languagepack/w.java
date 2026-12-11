package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f28105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f28106b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f28107d;

    public w(z zVar, boolean z10, double d10, String str) {
        this.f28107d = zVar;
        this.f28105a = z10;
        this.f28106b = d10;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z zVar = this.f28107d;
        r rVar = zVar.j;
        LanguagePackDB_Impl languagePackDB_Impl = zVar.f28115a;
        T0.e eVarAcquire = rVar.acquire();
        eVarAcquire.L(1, this.f28105a ? 1L : 0L);
        eVarAcquire.V(this.f28106b, 2);
        eVarAcquire.H(3, this.c);
        try {
            languagePackDB_Impl.beginTransaction();
            try {
                Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                languagePackDB_Impl.setTransactionSuccessful();
                languagePackDB_Impl.endTransaction();
                rVar.release(eVarAcquire);
                return numValueOf;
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
