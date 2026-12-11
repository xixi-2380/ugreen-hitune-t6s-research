package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p281x9.l f28098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28099b;
    public final /* synthetic */ double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f28101e;

    public u(z zVar, p281x9.l lVar, int i3, double d10, String str) {
        this.f28101e = zVar;
        this.f28098a = lVar;
        this.f28099b = i3;
        this.c = d10;
        this.f28100d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        z zVar = this.f28101e;
        r rVar = zVar.f28121h;
        LanguagePackDB_Impl languagePackDB_Impl = zVar.f28115a;
        T0.e eVarAcquire = rVar.acquire();
        p281x9.l lVar = this.f28098a;
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.L(1, numValueOf.intValue());
        }
        eVarAcquire.L(2, this.f28099b);
        eVarAcquire.V(this.c, 3);
        eVarAcquire.H(4, this.f28100d);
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
