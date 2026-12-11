package Ge;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2348a;

    public a(c cVar) {
        this.f2348a = cVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Fe.c cVar;
        c cVar2 = this.f2348a;
        int i3 = Fe.b.f2088a;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Fe.c)) {
                Fe.a aVar = new Fe.a();
                aVar.f2087a = iBinder;
                cVar = aVar;
            } else {
                cVar = (Fe.c) iInterfaceQueryLocalInterface;
            }
        }
        cVar2.f2350a = cVar;
        synchronized (this.f2348a.f2352d) {
            this.f2348a.f2352d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f2348a.f2350a = null;
    }
}
