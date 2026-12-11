package com.ugreen.db.room.base.dao.whitenoise;

import com.ugreen.db.room.base.dao.languagepack.r;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28131b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f28132d;

    public e(h hVar, String str, long j, String str2) {
        this.f28132d = hVar;
        this.f28130a = str;
        this.f28131b = j;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        h hVar = this.f28132d;
        r rVar = hVar.f28140e;
        WhiteNoiseDB_Impl whiteNoiseDB_Impl = hVar.f28137a;
        T0.e eVarAcquire = rVar.acquire();
        eVarAcquire.H(1, this.f28130a);
        eVarAcquire.L(2, this.f28131b);
        eVarAcquire.H(3, this.c);
        try {
            whiteNoiseDB_Impl.beginTransaction();
            try {
                Integer numValueOf = Integer.valueOf(eVarAcquire.k());
                whiteNoiseDB_Impl.setTransactionSuccessful();
                whiteNoiseDB_Impl.endTransaction();
                rVar.release(eVarAcquire);
                return numValueOf;
            } catch (Throwable th) {
                whiteNoiseDB_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            rVar.release(eVarAcquire);
            throw th2;
        }
    }
}
