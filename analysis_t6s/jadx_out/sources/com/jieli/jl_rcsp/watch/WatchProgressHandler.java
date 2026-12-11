package com.jieli.jl_rcsp.watch;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchProgressHandler implements OnFatFileProgressListener {
    public static final int OP_CREATE_FILE = 1;
    public static final int OP_DELETE_FILE = 2;
    public static final int OP_REPLACE_FILE = 3;
    public static final int OP_RESTORE_SYS = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23497i = "WatchProgressHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IWatchManager f23499b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnFatFileProgressListener f23500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f23501e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23502f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CustomRcspActionCallback<Boolean, ExternalFlashIOCtrlCmd> f23503g = new CustomRcspActionCallback<>("handleStopEvent", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.3
        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onFailed(BaseError baseError) {
            WatchProgressHandler.this.a(baseError.getSubCode());
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onSuccess(Boolean bool) {
            if (!(WatchProgressHandler.this.f23499b instanceof RcspWatch) || WatchProgressHandler.this.c != 1) {
                WatchProgressHandler.this.f23499b.jumpToUpdateResource(true, WatchProgressHandler.this.f23504h);
            } else {
                WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
                watchProgressHandler.a(watchProgressHandler.f23502f);
            }
        }
    }, new IHandleResult<Boolean, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.4
        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            return Boolean.TRUE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
        public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
            ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse;
            if (externalFlashIOCtrlCmd == null || (externalFlashIOCtrlResponse = (ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()) == null) {
                return -1;
            }
            return externalFlashIOCtrlResponse.getResult();
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OnWatchOpCallback<Boolean> f23504h = new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.5
        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onFailed(BaseError baseError) {
            WatchProgressHandler.this.a(baseError.getSubCode());
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onSuccess(Boolean bool) {
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.a(watchProgressHandler.f23502f);
        }
    };

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.watch.WatchProgressHandler$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnonymousClass2 implements OnOperationCallback<ExternalFlashMsgResponse> {
        public AnonymousClass2() {
        }

        public final /* synthetic */ void a(int i3) {
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.a(watchProgressHandler.f23502f);
            WatchProgressHandler.this.f23499b.getCallback().onWatchSystemException(WatchProgressHandler.this.f23498a.getTargetDevice(), i3);
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onFailed(BaseError baseError) {
            JL_Log.w(WatchProgressHandler.f23497i, "handleWatchSysException", "onFailed = " + baseError);
            WatchProgressHandler watchProgressHandler = WatchProgressHandler.this;
            watchProgressHandler.a(watchProgressHandler.f23502f);
        }

        @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
        public void onSuccess(ExternalFlashMsgResponse externalFlashMsgResponse) {
            final int sysStatus = externalFlashMsgResponse.getSysStatus();
            JL_Log.w(WatchProgressHandler.f23497i, "handleWatchSysException", "SysStatus = " + sysStatus);
            if (sysStatus == 0) {
                WatchProgressHandler.this.b();
                return;
            }
            if (WatchProgressHandler.this.f23499b instanceof FatFsWatch) {
                ((FatFsWatch) WatchProgressHandler.this.f23499b).destroyFatFileSystem();
            }
            WatchProgressHandler.this.f23501e.postDelayed(new Runnable() { // from class: com.jieli.jl_rcsp.watch.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23510a.a(sysStatus);
                }
            }, 1000L);
        }
    }

    public WatchProgressHandler(IWatchManager iWatchManager, int i3, OnFatFileProgressListener onFatFileProgressListener) {
        this.f23499b = iWatchManager;
        this.f23498a = (RcspOpImpl) iWatchManager.getRcspOp();
        this.c = i3;
        this.f23500d = onFatFileProgressListener;
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onProgress(float f10) {
        OnFatFileProgressListener onFatFileProgressListener = this.f23500d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onProgress(f10);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStart(String str) {
        OnFatFileProgressListener onFatFileProgressListener = this.f23500d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStart(str);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStop(int i3) {
        this.f23502f = i3;
        if (i3 != 0 && this.f23499b.isSysException()) {
            a(i3, this.f23499b.isSysException());
        } else if (this.f23499b instanceof RcspWatch) {
            a(this.f23502f);
        } else {
            b();
        }
    }

    public final void b() {
        int i3 = this.c;
        if (i3 == 1) {
            RcspOpImpl rcspOpImpl = this.f23498a;
            rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashInsertNewFileEndCmd(), this.f23503g);
        } else if (i3 != 2) {
            this.f23499b.jumpToUpdateResource(true, this.f23504h);
        } else {
            RcspOpImpl rcspOpImpl2 = this.f23498a;
            rcspOpImpl2.sendRcspCommand(rcspOpImpl2.getTargetDevice(), CommandBuilder.buildExternalFlashDeleteFileEndCmd(), this.f23503g);
        }
    }

    public final void c() {
        JL_Log.d(f23497i, "handleWatchSysException", "query system status by device.");
        WatchBase.queryExtFlashMsgForDevice(this.f23498a, new AnonymousClass2());
    }

    public final void a(int i3) {
        int iFatfsToWatchErr = WatchError.fatfsToWatchErr(i3);
        JL_Log.w(f23497i, "callbackOpStop", RcspUtil.formatString("result : %d(0x%X), code = %d(0x%X)", Integer.valueOf(i3), Integer.valueOf(i3), Integer.valueOf(iFatfsToWatchErr), Integer.valueOf(iFatfsToWatchErr)));
        OnFatFileProgressListener onFatFileProgressListener = this.f23500d;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(iFatfsToWatchErr);
        }
    }

    public final void a(int i3, boolean z10) {
        String str = f23497i;
        JL_Log.i(str, "handleStopEventBySysException", "result = " + i3 + ", isSysException : " + z10);
        DeviceInfo deviceInfo = this.f23498a.getDeviceInfo();
        if (this.c != 4 && z10 && deviceInfo != null) {
            JL_Log.d(str, "handleStopEventBySysException", "Obtain the current phone Status : " + deviceInfo.getPhoneStatus());
            if (deviceInfo.getPhoneStatus() == 1) {
                JL_Log.d(str, "handleStopEventBySysException", "add OnRcspEventListener, waiting for phone status.");
                this.f23498a.registerOnRcspEventListener(new OnRcspEventListener() { // from class: com.jieli.jl_rcsp.watch.WatchProgressHandler.1
                    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener
                    public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i10) {
                        JL_Log.i(WatchProgressHandler.f23497i, "handleStopEventBySysException", "onPhoneCallStatusChange : " + i10);
                        if (i10 == 0) {
                            WatchProgressHandler.this.f23498a.unregisterOnRcspEventListener(this);
                            WatchProgressHandler.this.c();
                        }
                    }
                });
                return;
            } else {
                c();
                return;
            }
        }
        a(i3);
    }
}
