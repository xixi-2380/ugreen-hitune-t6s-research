package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27850b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f27852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f27854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f27855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f27856i;

    public K(O o3, String str, String str2, int i3, long j, long j2, String str3, String str4, int i10) {
        this.f27856i = o3;
        this.f27849a = str;
        this.f27850b = str2;
        this.c = i3;
        this.f27851d = j;
        this.f27852e = j2;
        this.f27853f = str3;
        this.f27854g = str4;
        this.f27855h = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        O o3 = this.f27856i;
        C1513k c1513k = o3.f27876i;
        DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
        T0.e eVarAcquire = c1513k.acquire();
        String str = this.f27849a;
        if (str == null) {
            eVarAcquire.W(1);
        } else {
            eVarAcquire.H(1, str);
        }
        String str2 = this.f27850b;
        if (str2 == null) {
            eVarAcquire.W(2);
        } else {
            eVarAcquire.H(2, str2);
        }
        eVarAcquire.L(3, this.c);
        eVarAcquire.L(4, this.f27851d);
        eVarAcquire.L(5, this.f27852e);
        eVarAcquire.H(6, this.f27853f);
        eVarAcquire.H(7, this.f27854g);
        eVarAcquire.L(8, this.f27855h);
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
