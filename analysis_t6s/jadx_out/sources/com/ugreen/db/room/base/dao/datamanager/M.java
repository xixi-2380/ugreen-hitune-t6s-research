package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f27862b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f27865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O f27866g;

    public M(O o3, int i3, long j, long j2, String str, String str2, int i10) {
        this.f27866g = o3;
        this.f27861a = i3;
        this.f27862b = j;
        this.c = j2;
        this.f27863d = str;
        this.f27864e = str2;
        this.f27865f = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        O o3 = this.f27866g;
        C1513k c1513k = o3.k;
        DataManagerDB_Impl dataManagerDB_Impl = o3.f27869a;
        T0.e eVarAcquire = c1513k.acquire();
        eVarAcquire.L(1, this.f27861a);
        eVarAcquire.L(2, this.f27862b);
        eVarAcquire.L(3, this.c);
        eVarAcquire.H(4, this.f27863d);
        eVarAcquire.H(5, this.f27864e);
        eVarAcquire.L(6, this.f27865f);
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
