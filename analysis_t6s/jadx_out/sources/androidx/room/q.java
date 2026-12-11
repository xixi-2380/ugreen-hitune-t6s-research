package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends Binder implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f13631a;

    public q(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f13631a = multiInstanceInvalidationService;
        attachInterface(this, n.f13616f);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i10) {
        String str = n.f13616f;
        if (i3 >= 1 && i3 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i3 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        m callback = null;
        m callback2 = null;
        if (i3 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(m.f13615e);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof m)) {
                    l lVar = new l();
                    lVar.f13614a = strongBinder;
                    callback = lVar;
                } else {
                    callback = (m) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            kotlin.jvm.internal.h.g(callback, "callback");
            int i11 = 0;
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f13631a;
                synchronized (multiInstanceInvalidationService.c) {
                    try {
                        int i12 = multiInstanceInvalidationService.f13595a + 1;
                        multiInstanceInvalidationService.f13595a = i12;
                        if (multiInstanceInvalidationService.c.register(callback, Integer.valueOf(i12))) {
                            multiInstanceInvalidationService.f13596b.put(Integer.valueOf(i12), string);
                            i11 = i12;
                        } else {
                            multiInstanceInvalidationService.f13595a--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i11);
            return true;
        }
        if (i3 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(m.f13615e);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof m)) {
                    l lVar2 = new l();
                    lVar2.f13614a = strongBinder2;
                    callback2 = lVar2;
                } else {
                    callback2 = (m) iInterfaceQueryLocalInterface2;
                }
            }
            int i13 = parcel.readInt();
            kotlin.jvm.internal.h.g(callback2, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f13631a;
            synchronized (multiInstanceInvalidationService2.c) {
                multiInstanceInvalidationService2.c.unregister(callback2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i3 != 3) {
            return super.onTransact(i3, parcel, parcel2, i10);
        }
        int i14 = parcel.readInt();
        String[] tables = parcel.createStringArray();
        kotlin.jvm.internal.h.g(tables, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f13631a;
        synchronized (multiInstanceInvalidationService3.c) {
            try {
                String str2 = (String) multiInstanceInvalidationService3.f13596b.get(Integer.valueOf(i14));
                if (str2 == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                } else {
                    int iBeginBroadcast = multiInstanceInvalidationService3.c.beginBroadcast();
                    for (int i15 = 0; i15 < iBeginBroadcast; i15++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService3.c.getBroadcastCookie(i15);
                            kotlin.jvm.internal.h.e(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.f13596b.get(num);
                            if (i14 != iIntValue && str2.equals(str3)) {
                                try {
                                    ((m) multiInstanceInvalidationService3.c.getBroadcastItem(i15)).a(tables);
                                } catch (RemoteException e10) {
                                    Log.w("ROOM", "Error invoking a remote callback", e10);
                                }
                            }
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService3.c.finishBroadcast();
                            throw th2;
                        }
                    }
                    multiInstanceInvalidationService3.c.finishBroadcast();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
