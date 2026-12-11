package com.quick.qt.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface b extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements b {
        @Override // com.quick.qt.analytics.pro.b
        public void a(int i3, long j, boolean z10, float f10, double d10, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.quick.qt.analytics.pro.b
        public void a(com.quick.qt.analytics.pro.a aVar) throws RemoteException {
        }

        @Override // com.quick.qt.analytics.pro.b
        public void b(com.quick.qt.analytics.pro.a aVar) throws RemoteException {
        }
    }

    void a(int i3, long j, boolean z10, float f10, double d10, String str) throws RemoteException;

    void a(com.quick.qt.analytics.pro.a aVar) throws RemoteException;

    void b(com.quick.qt.analytics.pro.a aVar) throws RemoteException;

    /* JADX INFO: renamed from: com.quick.qt.analytics.pro.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class AbstractBinderC0121b extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f24073a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f24074b = 2;
        static final int c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f24075d = "com.hihonor.cloudservice.oaid.IOAIDService";

        /* JADX INFO: renamed from: com.quick.qt.analytics.pro.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static b f24076a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f24077b;

            public a(IBinder iBinder) {
                this.f24077b = iBinder;
            }

            public String a() {
                return AbstractBinderC0121b.f24075d;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f24077b;
            }

            @Override // com.quick.qt.analytics.pro.b
            public void b(com.quick.qt.analytics.pro.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0121b.f24075d);
                    parcelObtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (this.f24077b.transact(3, parcelObtain, parcelObtain2, 0) || AbstractBinderC0121b.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        AbstractBinderC0121b.a().b(aVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.quick.qt.analytics.pro.b
            public void a(int i3, long j, boolean z10, float f10, double d10, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0121b.f24075d);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeFloat(f10);
                    parcelObtain.writeDouble(d10);
                    parcelObtain.writeString(str);
                    if (this.f24077b.transact(1, parcelObtain, parcelObtain2, 0) || AbstractBinderC0121b.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        AbstractBinderC0121b.a().a(i3, j, z10, f10, d10, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.quick.qt.analytics.pro.b
            public void a(com.quick.qt.analytics.pro.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0121b.f24075d);
                    parcelObtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (!this.f24077b.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC0121b.a() != null) {
                        AbstractBinderC0121b.a().a(aVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0121b() {
            attachInterface(this, f24075d);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f24075d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i3 == 1) {
                parcel.enforceInterface(f24075d);
                a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i3 == 2) {
                parcel.enforceInterface(f24075d);
                a(com.quick.qt.analytics.pro.a.b.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i3 != 3) {
                if (i3 != 1598968902) {
                    return super.onTransact(i3, parcel, parcel2, i10);
                }
                parcel2.writeString(f24075d);
                return true;
            }
            parcel.enforceInterface(f24075d);
            b(com.quick.qt.analytics.pro.a.b.a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        public static boolean a(b bVar) {
            if (a.f24076a != null || bVar == null) {
                return false;
            }
            a.f24076a = bVar;
            return true;
        }

        public static b a() {
            return a.f24076a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
