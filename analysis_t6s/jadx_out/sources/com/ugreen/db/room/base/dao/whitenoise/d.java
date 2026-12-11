package com.ugreen.db.room.base.dao.whitenoise;

import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p293y9.b f28129b;
    public final /* synthetic */ h c;

    public /* synthetic */ d(h hVar, p293y9.b bVar, int i3) {
        this.f28128a = i3;
        this.c = hVar;
        this.f28129b = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28128a) {
            case 0:
                h hVar = this.c;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = hVar.f28137a;
                whiteNoiseDB_Impl.beginTransaction();
                try {
                    int iHandle = hVar.f28139d.handle(this.f28129b);
                    whiteNoiseDB_Impl.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    whiteNoiseDB_Impl.endTransaction();
                }
            case 1:
                h hVar2 = this.c;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl2 = hVar2.f28137a;
                whiteNoiseDB_Impl2.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(hVar2.f28138b.insertAndReturnId(this.f28129b));
                    whiteNoiseDB_Impl2.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    whiteNoiseDB_Impl2.endTransaction();
                }
            default:
                h hVar3 = this.c;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl3 = hVar3.f28137a;
                whiteNoiseDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = hVar3.c.handle(this.f28129b);
                    whiteNoiseDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    whiteNoiseDB_Impl3.endTransaction();
                }
        }
    }
}
