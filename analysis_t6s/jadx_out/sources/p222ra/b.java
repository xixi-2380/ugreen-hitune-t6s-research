package p222ra;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.utlis.a;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p265va.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends OnWatchCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f37525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f37526f;

    public b(c cVar, z zVar) {
        this.f37525e = cVar;
        this.f37526f = zVar;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public final void onMandatoryUpgrade(BluetoothDevice device) {
        h.g(device, "device");
        c cVar = this.f37525e;
        cVar.g(true);
        cVar.h(device.getAddress() + " onMandatoryUpgrade 需要强制升级");
        z zVar = this.f37526f;
        ((p185oa.b) zVar.f34331b).getClass();
        p185oa.b.b("onMandatoryUpgrade JL_UPDATE_UN_FINISHED");
        ((a) zVar.c).getClass();
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", "设备升级");
        Log.e("FatFileHelper", "设备升级");
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public final void onRcspInit(BluetoothDevice device, boolean z10) {
        h.g(device, "device");
        if (z10) {
            DeviceInfo deviceInfo = c.e().getDeviceInfo(device);
            h.f(deviceInfo, "getDeviceInfo(...)");
            if (deviceInfo.isSupportExternalFlashTransfer()) {
                return;
            }
            this.f37525e.g(true);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public final void onResourceUpdateUnfinished(BluetoothDevice device) {
        h.g(device, "device");
        c cVar = this.f37525e;
        cVar.g(true);
        cVar.h(device.getAddress() + " onResourceUpdateUnfinished");
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public final void onWatchSystemInit(int i3) {
        c cVar = this.f37525e;
        cVar.h("-onWatchSystemInit- " + i3);
        cVar.g(i3 == 0);
    }
}
