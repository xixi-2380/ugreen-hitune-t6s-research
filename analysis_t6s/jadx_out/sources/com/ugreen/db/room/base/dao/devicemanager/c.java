package com.ugreen.db.room.base.dao.devicemanager;

import com.ugreen.db.room.base.db.DeviceManagerDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p264v9.a f28016b;
    public final /* synthetic */ e c;

    public /* synthetic */ c(e eVar, p264v9.a aVar, int i3) {
        this.f28015a = i3;
        this.c = eVar;
        this.f28016b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28015a) {
            case 0:
                e eVar = this.c;
                DeviceManagerDB_Impl deviceManagerDB_Impl = eVar.f28019a;
                deviceManagerDB_Impl.beginTransaction();
                try {
                    int iHandle = eVar.f28021d.handle(this.f28016b);
                    deviceManagerDB_Impl.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    deviceManagerDB_Impl.endTransaction();
                }
            case 1:
                e eVar2 = this.c;
                DeviceManagerDB_Impl deviceManagerDB_Impl2 = eVar2.f28019a;
                deviceManagerDB_Impl2.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(eVar2.f28020b.insertAndReturnId(this.f28016b));
                    deviceManagerDB_Impl2.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    deviceManagerDB_Impl2.endTransaction();
                }
            case 2:
                e eVar3 = this.c;
                DeviceManagerDB_Impl deviceManagerDB_Impl3 = eVar3.f28019a;
                deviceManagerDB_Impl3.beginTransaction();
                try {
                    Long lValueOf2 = Long.valueOf(eVar3.f28020b.insertAndReturnId(this.f28016b));
                    deviceManagerDB_Impl3.setTransactionSuccessful();
                    return lValueOf2;
                } finally {
                    deviceManagerDB_Impl3.endTransaction();
                }
            default:
                e eVar4 = this.c;
                DeviceManagerDB_Impl deviceManagerDB_Impl4 = eVar4.f28019a;
                deviceManagerDB_Impl4.beginTransaction();
                try {
                    int iHandle2 = eVar4.c.handle(this.f28016b);
                    deviceManagerDB_Impl4.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    deviceManagerDB_Impl4.endTransaction();
                }
        }
    }
}
