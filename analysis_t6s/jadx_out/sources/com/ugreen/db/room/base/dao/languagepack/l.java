package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p281x9.y f28057b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f28060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p281x9.l f28061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f28062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f28063i;
    public final /* synthetic */ long j;
    public final /* synthetic */ p k;

    public l(p pVar, String str, p281x9.y yVar, long j, String str2, String str3, long j2, p281x9.l lVar, String str4, double d10, long j3) {
        this.k = pVar;
        this.f28056a = str;
        this.f28057b = yVar;
        this.c = j;
        this.f28058d = str2;
        this.f28059e = str3;
        this.f28060f = j2;
        this.f28061g = lVar;
        this.f28062h = str4;
        this.f28063i = d10;
        this.j = j3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        p pVar = this.k;
        U u3 = pVar.f28086n;
        LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
        T0.e eVarAcquire = u3.acquire();
        eVarAcquire.H(1, this.f28056a);
        p281x9.y yVar = this.f28057b;
        String str = yVar != null ? yVar.f38461a : null;
        if (str == null) {
            eVarAcquire.W(2);
        } else {
            eVarAcquire.H(2, str);
        }
        eVarAcquire.L(3, this.c);
        String str2 = this.f28058d;
        if (str2 == null) {
            eVarAcquire.W(4);
        } else {
            eVarAcquire.H(4, str2);
        }
        String str3 = this.f28059e;
        if (str3 == null) {
            eVarAcquire.W(5);
        } else {
            eVarAcquire.H(5, str3);
        }
        eVarAcquire.L(6, this.f28060f);
        p281x9.l lVar = this.f28061g;
        Integer numValueOf = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
        if (numValueOf == null) {
            eVarAcquire.W(7);
        } else {
            eVarAcquire.L(7, numValueOf.intValue());
        }
        String str4 = this.f28062h;
        if (str4 == null) {
            eVarAcquire.W(8);
        } else {
            eVarAcquire.H(8, str4);
        }
        eVarAcquire.V(this.f28063i, 9);
        eVarAcquire.L(10, this.j);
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
    }
}
