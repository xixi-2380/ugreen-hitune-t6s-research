package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchCallbackManager extends OnWatchCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<OnWatchCallback> f23349a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f23350b = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class OnWatchRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WatchCallbackImpl f23351a;

        public OnWatchRunnable(WatchCallbackImpl watchCallbackImpl) {
            this.f23351a = watchCallbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WatchCallbackManager.this.f23349a.isEmpty() || this.f23351a == null) {
                return;
            }
            Iterator it = new ArrayList(WatchCallbackManager.this.f23349a).iterator();
            while (it.hasNext()) {
                this.f23351a.onCallback((OnWatchCallback) it.next());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface WatchCallbackImpl {
        void onCallback(OnWatchCallback onWatchCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onBigDataError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        a(new k(bluetoothDevice, baseError, 1));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        a(new l(bluetoothDevice, i3, 1));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onCurrentWatchInfo(BluetoothDevice bluetoothDevice, String str) {
        a(new f(bluetoothDevice, str, 2));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onDevicePower(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
        a(new f(bluetoothDevice, batteryInfo, 0));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onExternalFlashMsg(BluetoothDevice bluetoothDevice, ExternalFlashMsgResponse externalFlashMsgResponse) {
        a(new f(bluetoothDevice, externalFlashMsgResponse, 3));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onExternalFlashWriteFlag(BluetoothDevice bluetoothDevice, boolean z10) {
        a(new m(bluetoothDevice, z10, 0));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
        a(new j(1, bluetoothDevice));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onNetworkModuleException(BluetoothDevice bluetoothDevice, NetworkInfo networkInfo) {
        a(new f(bluetoothDevice, networkInfo, 1));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(new i(bluetoothDevice, commandBase, 1));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(new i(bluetoothDevice, commandBase, 0));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        a(new k(bluetoothDevice, baseError, 0));
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
        a(new m(bluetoothDevice, z10, 1));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onReceiveBigData(final BluetoothDevice bluetoothDevice, final int i3, final byte[] bArr) {
        a(new WatchCallbackImpl() { // from class: com.jieli.jl_rcsp.tool.h
            @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
            public final void onCallback(OnWatchCallback onWatchCallback) {
                onWatchCallback.onReceiveBigData(bluetoothDevice, i3, bArr);
            }
        });
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onResourceUpdateUnfinished(BluetoothDevice bluetoothDevice) {
        a(new j(0, bluetoothDevice));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onWatchSystemException(BluetoothDevice bluetoothDevice, int i3) {
        a(new l(bluetoothDevice, i3, 0));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public void onWatchSystemInit(final int i3) {
        a(new WatchCallbackImpl() { // from class: com.jieli.jl_rcsp.tool.g
            @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
            public final void onCallback(OnWatchCallback onWatchCallback) {
                onWatchCallback.onWatchSystemInit(i3);
            }
        });
    }

    public void registerWatchCallback(OnWatchCallback onWatchCallback) {
        if (onWatchCallback == null || this.f23349a.contains(onWatchCallback)) {
            return;
        }
        this.f23349a.add(onWatchCallback);
    }

    public void release() {
        this.f23349a.clear();
        this.f23350b.removeCallbacksAndMessages(null);
    }

    public void unregisterWatchCallback(OnWatchCallback onWatchCallback) {
        if (onWatchCallback != null) {
            this.f23349a.remove(onWatchCallback);
        }
    }

    public final void a(WatchCallbackImpl watchCallbackImpl) {
        if (watchCallbackImpl == null) {
            return;
        }
        OnWatchRunnable onWatchRunnable = new OnWatchRunnable(watchCallbackImpl);
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            this.f23350b.post(onWatchRunnable);
        } else {
            onWatchRunnable.run();
        }
    }
}
