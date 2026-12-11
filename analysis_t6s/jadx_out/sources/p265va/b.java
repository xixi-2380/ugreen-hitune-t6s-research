package p265va;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.facebook.imagepipeline.cache.m;
import com.jieli.jl_rcsp.impl.RTCOpImpl;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.util.JL_Log;
import kotlinx.coroutines.rx3.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends OnWatchCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RTCOpImpl f37962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f37963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f37964g;

    public b(c cVar) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f37964g = handler;
        this.f37963f = cVar;
        this.f37962e = new RTCOpImpl(cVar);
        handler.postDelayed(new j(this, 6), 10L);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public final void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 1) {
            this.f37964g.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public final void onWatchSystemInit(int i3) {
        JL_Log.e("sen", "----------onWatchSystemInit--------" + i3);
        if (i3 == 0) {
            c cVar = this.f37963f;
            DeviceInfo deviceInfo = cVar.getDeviceInfo(cVar.f37967i);
            if (deviceInfo == null || !deviceInfo.isRTCEnable()) {
                return;
            }
            this.f37962e.syncTime(cVar.f37967i, new m(26));
        }
    }
}
