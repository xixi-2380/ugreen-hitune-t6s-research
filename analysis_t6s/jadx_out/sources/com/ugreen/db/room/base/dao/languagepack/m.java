package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.dao.datamanager.U;
import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p281x9.y f28065b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f28068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f28069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f28070h;

    public m(p pVar, String str, p281x9.y yVar, long j, String str2, String str3, double d10, long j2) {
        this.f28070h = pVar;
        this.f28064a = str;
        this.f28065b = yVar;
        this.c = j;
        this.f28066d = str2;
        this.f28067e = str3;
        this.f28068f = d10;
        this.f28069g = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        p pVar = this.f28070h;
        U u3 = pVar.f28087o;
        LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
        T0.e eVarAcquire = u3.acquire();
        eVarAcquire.H(1, this.f28064a);
        p281x9.y yVar = this.f28065b;
        String str = yVar != null ? yVar.f38461a : null;
        if (str == null) {
            eVarAcquire.W(2);
        } else {
            eVarAcquire.H(2, str);
        }
        eVarAcquire.L(3, this.c);
        String str2 = this.f28066d;
        if (str2 == null) {
            eVarAcquire.W(4);
        } else {
            eVarAcquire.H(4, str2);
        }
        String str3 = this.f28067e;
        if (str3 == null) {
            eVarAcquire.W(5);
        } else {
            eVarAcquire.H(5, str3);
        }
        eVarAcquire.V(this.f28068f, 6);
        eVarAcquire.L(7, this.f28069g);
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
    }
}
