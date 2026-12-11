package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27843b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f27847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O f27848h;

    public J(O o3, String str, int i3, long j, long j2, String str2, String str3, int i10) {
        this.f27848h = o3;
        this.f27842a = str;
        this.f27843b = i3;
        this.c = j;
        this.f27844d = j2;
        this.f27845e = str2;
        this.f27846f = str3;
        this.f27847g = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        O o3 = this.f27848h;
        C1513k c1513k = o3.f27875h;
        DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
        T0.e eVarAcquire = c1513k.acquire();
        String str = this.f27842a;
        if (str == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.H(1, str);
        }
        eVarAcquire.L(2, this.f27843b);
        eVarAcquire.L(3, this.c);
        eVarAcquire.L(4, this.f27844d);
        eVarAcquire.H(5, this.f27845e);
        eVarAcquire.H(6, this.f27846f);
        eVarAcquire.L(7, this.f27847g);
        try {
            dataManagerDB_Impl.beginTransaction();
            try {
                Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                dataManagerDB_Impl.setTransactionSuccessful();
                dataManagerDB_Impl.endTransaction();
                c1513k.release(eVarAcquire);
                return numValueOf;
            } catch (Throwable th) {
                dataManagerDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            c1513k.release(eVarAcquire);
            throw th2;
        }
    }
}
