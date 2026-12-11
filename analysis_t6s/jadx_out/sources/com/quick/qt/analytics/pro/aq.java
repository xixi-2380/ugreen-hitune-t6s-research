package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class aq implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f24010a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Le.b f24011b;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24012d = false;

    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) {
        boolean z10;
        if (context != null) {
            if (!this.c) {
                Le.b bVar = new Le.b();
                this.f24011b = bVar;
                bVar.f3275a = context;
                bVar.c = new Le.a(bVar);
                Intent intent = new Intent();
                intent.setClassName("rpk.quick.qt.com.zui.deviceidservice", "rpk.quick.qt.com.zui.deviceidservice.DeviceidService");
                this.f24012d = bVar.f3275a.bindService(intent, bVar.c, 1);
                this.c = true;
            }
            ay.a("getOAID", "isSupported", Boolean.valueOf(this.f24012d));
            if (this.f24012d) {
                Le.b bVar2 = this.f24011b;
                bVar2.getClass();
                try {
                    Ke.c cVar = bVar2.f3276b;
                    if (cVar != null) {
                        Ke.a aVar = (Ke.a) cVar;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("rpk.quick.qt.com.zui.deviceidservice.IDeviceidInterface");
                            aVar.f3139a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            z10 = parcelObtain2.readInt() != 0;
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } catch (Throwable th) {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            throw th;
                        }
                    } else {
                        z10 = false;
                    }
                } catch (RemoteException unused) {
                }
                if (z10) {
                    Le.b bVar3 = this.f24011b;
                    if (bVar3.f3275a == null) {
                        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
                    }
                    try {
                        Ke.c cVar2 = bVar3.f3276b;
                        if (cVar2 == null) {
                            return null;
                        }
                        Ke.a aVar2 = (Ke.a) cVar2;
                        Parcel parcelObtain3 = Parcel.obtain();
                        Parcel parcelObtain4 = Parcel.obtain();
                        try {
                            parcelObtain3.writeInterfaceToken("rpk.quick.qt.com.zui.deviceidservice.IDeviceidInterface");
                            aVar2.f3139a.transact(1, parcelObtain3, parcelObtain4, 0);
                            parcelObtain4.readException();
                            return parcelObtain4.readString();
                        } finally {
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                        }
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                        return null;
                    }
                }
            }
        }
        return null;
    }
}
