package P1;

import Nb.p;
import Nb.q;
import R1.C0245b;
import R1.InterfaceC0249f;
import R1.r;
import R1.s;
import R1.x;
import Z5.k;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements s, InterfaceC0249f, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3997a;

    public /* synthetic */ d(Context context) {
        this.f3997a = context;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new C0245b(this.f3997a, this);
    }

    @Override // R1.InterfaceC0249f
    public Object F(int i3, Resources.Theme theme, Resources resources) {
        return resources.openRawResourceFd(i3);
    }

    @Override // R1.InterfaceC0249f
    public Class b() {
        return AssetFileDescriptor.class;
    }

    @Override // R1.InterfaceC0249f
    public void close(Object obj) throws IOException {
        ((AssetFileDescriptor) obj).close();
    }

    @Override // Nb.q
    public void o(p pVar) {
        B6.a aVar = new B6.a(pVar, 11);
        this.f3997a.registerReceiver(aVar, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        pVar.setCancellable(new k(0, this, aVar));
    }
}
