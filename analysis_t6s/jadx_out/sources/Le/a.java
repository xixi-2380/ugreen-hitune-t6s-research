package Le;

import Ke.c;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3274a;

    public a(b bVar) {
        this.f3274a = bVar;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar;
        b bVar = this.f3274a;
        int i3 = Ke.b.f3140a;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("rpk.quick.qt.com.zui.deviceidservice.IDeviceidInterface");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) {
                Ke.a aVar = new Ke.a();
                aVar.f3139a = iBinder;
                cVar = aVar;
            } else {
                cVar = (c) iInterfaceQueryLocalInterface;
            }
        }
        bVar.f3276b = cVar;
        this.f3274a.getClass();
        this.f3274a.getClass();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar = this.f3274a;
        bVar.f3276b = null;
        bVar.getClass();
    }
}
