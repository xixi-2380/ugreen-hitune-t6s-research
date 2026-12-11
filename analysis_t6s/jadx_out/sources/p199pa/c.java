package p199pa;

import android.bluetooth.BluetoothDevice;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.bumptech.glide.e;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.jieli.jl_rcsp.impl.RcspAuth;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements RcspAuth.OnRcspAuthListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f37153a;

    public c(d dVar) {
        this.f37153a = dVar;
    }

    @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
    public final void onAuthFailed(BluetoothDevice bluetoothDevice, int i3, String str) {
        StringBuilder sb2 = new StringBuilder("-onAuthFailed- device : ");
        d dVar = this.f37153a;
        sb2.append(BluetoothUtil.printBtDeviceInfo(e.c, bluetoothDevice));
        sb2.append(", code = ");
        sb2.append(i3);
        sb2.append(", message = ");
        sb2.append(str);
        JL_Log.e(LinkFormat.DOMAIN, sb2.toString());
        if (bluetoothDevice != null) {
            dVar.f37158e.put(bluetoothDevice.getAddress(), Boolean.FALSE);
        }
        dVar.d(bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
    public final void onAuthSuccess(BluetoothDevice bluetoothDevice) {
        StringBuilder sb2 = new StringBuilder("-onAuthSuccess- device : ");
        d dVar = this.f37153a;
        sb2.append(BluetoothUtil.printBtDeviceInfo(e.c, bluetoothDevice));
        JL_Log.w(LinkFormat.DOMAIN, sb2.toString());
        if (bluetoothDevice != null) {
            dVar.f37158e.put(bluetoothDevice.getAddress(), Boolean.TRUE);
        }
        d.a(dVar, bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
    public final void onInitResult(boolean z10) {
    }
}
