package V9;

import android.bluetooth.le.BluetoothLeScanner;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.rnmodule.ear.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothLeScanner f5369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f5370b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f5371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f5372e = new Handler(Looper.getMainLooper());

    public final boolean a() {
        BluetoothLeScanner bluetoothLeScanner;
        if (!this.c) {
            boolean z10 = l.f27667a;
            Log.w("BtScannerManager", "当前没有进行中的扫描");
            return true;
        }
        try {
            b bVar = this.f5370b;
            if (bVar != null && (bluetoothLeScanner = this.f5369a) != null) {
                bluetoothLeScanner.stopScan(bVar);
            }
            this.c = false;
            this.f5370b = null;
            boolean z11 = l.f27667a;
            Log.i("BtScannerManager", "BLE 扫描已停止");
            return true;
        } catch (Exception e10) {
            boolean z12 = l.f27667a;
            AbstractC1141j.z("停止扫描失败: ", e10.getMessage(), "BtScannerManager");
            return false;
        }
    }
}
