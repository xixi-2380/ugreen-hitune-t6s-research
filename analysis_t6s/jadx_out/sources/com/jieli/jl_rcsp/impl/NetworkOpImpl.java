package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import com.jieli.jl_rcsp.interfaces.network.INetworkOp;
import com.jieli.jl_rcsp.interfaces.network.OnNetworkListener;
import com.jieli.jl_rcsp.interfaces.network.OnNetworkOTACallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.data.SendParams;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkFunction;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTA;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTAState;
import com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction;
import com.jieli.jl_rcsp.model.network.OTAParam;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkOpImpl implements INetworkOp {
    public static long WAITING_END_STATE_TIMEOUT = 240000;
    public static long WAITING_START_STATE_TIMEOUT = 60000;
    public static volatile NetworkOpImpl j = null;
    public static final int k = 4112;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23011a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspOpImpl f23012b;
    public final SettingFunctionImpl c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DataTransferOpImpl f23013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CallbackManager f23014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Param f23015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f23016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OnRcspCallback f23017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OnSettingFunctionListener f23018i;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CallbackManager extends BaseCallbackManager<OnNetworkListener> implements OnNetworkListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.jl_rcsp.interfaces.network.OnNetworkListener
        public void onNetworkInfo(BluetoothDevice bluetoothDevice, NetworkInfo networkInfo) {
            callbackEvent(new b(bluetoothDevice, networkInfo, 1));
        }

        @Override // com.jieli.jl_rcsp.interfaces.network.OnNetworkListener
        public void onNetworkOTAState(BluetoothDevice bluetoothDevice, NetworkOTAState networkOTAState) {
            callbackEvent(new b(bluetoothDevice, networkOTAState, 2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BluetoothDevice f23029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OnNetworkOTACallback f23030b;
        public byte[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f23031d;

        public Param(BluetoothDevice bluetoothDevice, OnNetworkOTACallback onNetworkOTACallback) {
            this.f23029a = bluetoothDevice;
            this.f23030b = onNetworkOTACallback;
        }

        public OnNetworkOTACallback getCallback() {
            return this.f23030b;
        }

        public BluetoothDevice getDevice() {
            return this.f23029a;
        }

        public byte[] getOtaData() {
            return this.c;
        }

        public boolean isNetworkOTA() {
            return this.f23031d;
        }

        public Param setNetworkOTA(boolean z10) {
            this.f23031d = z10;
            return this;
        }

        public Param setOtaData(byte[] bArr) {
            this.c = bArr;
            return this;
        }
    }

    public NetworkOpImpl(RcspOpImpl rcspOpImpl) {
        Handler handler = new Handler(Looper.getMainLooper(), new a(this, 1));
        this.f23016g = handler;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.6
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (!NetworkOpImpl.this.isNetworkOTA() || i3 == 1) {
                    return;
                }
                NetworkOpImpl.this.a(8192);
            }
        };
        this.f23017h = onRcspCallback;
        OnSettingFunctionListener onSettingFunctionListener = new OnSettingFunctionListener() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.7
            @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
            public void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
                NetworkBase networkBase;
                if (!(settingFunction instanceof NetworkFunction) || (networkBase = ((NetworkFunction) settingFunction).getNetworkBase()) == null) {
                    return;
                }
                if (networkBase instanceof NetworkInfo) {
                    NetworkInfo networkInfo = (NetworkInfo) networkBase;
                    DeviceInfo deviceInfo = NetworkOpImpl.this.f23012b.getDeviceInfo(bluetoothDevice);
                    if (deviceInfo != null) {
                        deviceInfo.setNetworkInfo(networkInfo);
                    }
                    NetworkOpImpl.this.f23014e.onNetworkInfo(bluetoothDevice, networkInfo);
                    return;
                }
                if (networkBase instanceof NetworkOTAState) {
                    NetworkOTAState networkOTAState = (NetworkOTAState) networkBase;
                    NetworkOpImpl.this.f23014e.onNetworkOTAState(bluetoothDevice, networkOTAState);
                    JL_Log.d(NetworkOpImpl.this.f23011a, "onSettingFunction", networkOTAState + ", isNetworkOTA = " + NetworkOpImpl.this.isNetworkOTA());
                    if (NetworkOpImpl.this.isNetworkOTA()) {
                        NetworkOpImpl.this.f23016g.removeMessages(4112);
                        int state = networkOTAState.getState();
                        if (state != 0) {
                            if (state != 1) {
                                return;
                            }
                            NetworkOpImpl networkOpImpl = NetworkOpImpl.this;
                            networkOpImpl.a(networkOpImpl.f23015f.c);
                            return;
                        }
                        int code = networkOTAState.getCode();
                        if (code == 0) {
                            NetworkOpImpl.this.f23015f.setNetworkOTA(false);
                            OnNetworkOTACallback onNetworkOTACallback = NetworkOpImpl.this.f23015f.f23030b;
                            if (onNetworkOTACallback != null) {
                                onNetworkOTACallback.onProgress(100);
                                onNetworkOTACallback.onStop();
                                return;
                            }
                            return;
                        }
                        if (code == 1) {
                            NetworkOpImpl.this.a(20481);
                        } else if (code == 2) {
                            NetworkOpImpl.this.a(WatchError.ERR_NETWORK_OTA_TIMEOUT);
                        } else {
                            BaseError baseErrorBuildJsonError = RcspErrorCode.buildJsonError(51, WatchError.ERR_NETWORK_OTA_UNKNOWN, networkOTAState.getCode(), "");
                            NetworkOpImpl.this.a(baseErrorBuildJsonError.getSubCode(), baseErrorBuildJsonError.getMessage());
                        }
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
            public void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData) {
            }
        };
        this.f23018i = onSettingFunctionListener;
        if (rcspOpImpl == null) {
            throw new NullPointerException("WatchOpImpl can not be null.");
        }
        this.f23012b = rcspOpImpl;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
        SettingFunctionImpl settingFunctionImplInstance = SettingFunctionImpl.instance(rcspOpImpl);
        this.c = settingFunctionImplInstance;
        this.f23013d = DataTransferOpImpl.instance(rcspOpImpl);
        this.f23014e = new CallbackManager(handler);
        settingFunctionImplInstance.addOnSettingFunctionListener(onSettingFunctionListener);
    }

    public static NetworkOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (j == null) {
            synchronized (NetworkOpImpl.class) {
                try {
                    if (j == null) {
                        j = new NetworkOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void addOnNetworkListener(OnNetworkListener onNetworkListener) {
        this.f23014e.registerCallback(onNetworkListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void cancelNetworkOTA(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(Boolean.FALSE);
        }
    }

    public void destroy() {
        cancelNetworkOTA(b(), null);
        this.f23012b.unregisterOnRcspCallback(this.f23017h);
        this.c.removeOnSettingFunctionListener(this.f23018i);
        this.c.destroy();
        this.f23013d.destroy();
        this.f23014e.release();
        j = null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public boolean isNetworkOTA() {
        Param param = this.f23015f;
        return param != null && param.isNetworkOTA();
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void queryNetworkInfo(final BluetoothDevice bluetoothDevice, final OnOperationCallback<Boolean> onOperationCallback) {
        this.c.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new NetworkFunction(0, new NetworkBase(0))), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                if (response.getResult() == 0 && (response.getSettingData() instanceof NetworkFunction)) {
                    NetworkFunction networkFunction = (NetworkFunction) response.getSettingData();
                    if (networkFunction.getNetworkBase() instanceof NetworkInfo) {
                        NetworkInfo networkInfo = (NetworkInfo) networkFunction.getNetworkBase();
                        DeviceInfo deviceInfo = NetworkOpImpl.this.f23012b.getDeviceInfo();
                        if (deviceInfo != null) {
                            deviceInfo.setNetworkInfo(networkInfo);
                        }
                        OnOperationCallback onOperationCallback2 = onOperationCallback;
                        if (onOperationCallback2 != null) {
                            onOperationCallback2.onSuccess(Boolean.TRUE);
                        }
                        NetworkOpImpl.this.f23014e.onNetworkInfo(bluetoothDevice, networkInfo);
                        return;
                    }
                }
                onFailed(RcspErrorCode.buildJsonError(51, 12293, response.getResult(), null));
            }
        });
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void removeOnNetworkListener(OnNetworkListener onNetworkListener) {
        this.f23014e.unregisterCallback(onNetworkListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void startNetworkOTA(BluetoothDevice bluetoothDevice, OTAParam oTAParam, OnNetworkOTACallback onNetworkOTACallback) {
        if (isNetworkOTA()) {
            if (onNetworkOTACallback != null) {
                onNetworkOTACallback.onError(4352, WatchError.getErrorDesc(4352));
                return;
            }
            return;
        }
        this.f23015f = new Param(bluetoothDevice, onNetworkOTACallback).setNetworkOTA(true);
        if (onNetworkOTACallback != null) {
            onNetworkOTACallback.onStart();
        }
        if (oTAParam.getOtaData() == null || oTAParam.getOtaData().length <= 0) {
            b(oTAParam.getOtaFilePath(), new OnOperationCallback<byte[]>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    NetworkOpImpl.this.a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(byte[] bArr) {
                    NetworkOpImpl.this.f23015f.setOtaData(bArr);
                    NetworkOpImpl networkOpImpl = NetworkOpImpl.this;
                    networkOpImpl.b(networkOpImpl.f23015f.getOtaData().length);
                }
            });
        } else {
            this.f23015f.setOtaData(oTAParam.getOtaData());
            b(this.f23015f.getOtaData().length);
        }
    }

    public final BluetoothDevice b() {
        return this.f23012b.getConnectedDevice();
    }

    public final void b(String str, OnOperationCallback<byte[]> onOperationCallback) {
        new Thread(new e(1, this, str, onOperationCallback)).start();
    }

    public final /* synthetic */ boolean a(Message message) {
        if (4112 != message.what) {
            return true;
        }
        a(WatchError.ERR_NETWORK_OTA_WAITING_COMMAND_TIMEOUT);
        return true;
    }

    public final void b(int i3) {
        if (isNetworkOTA()) {
            a(this.f23015f.f23029a, i3, new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    NetworkOpImpl.this.a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    if (NetworkOpImpl.this.isNetworkOTA()) {
                        NetworkInfo networkInfoA = NetworkOpImpl.this.a();
                        long startOtaTimeout = networkInfoA == null ? NetworkOpImpl.WAITING_START_STATE_TIMEOUT : ((long) networkInfoA.getStartOtaTimeout()) * 1000;
                        JL_Log.d(NetworkOpImpl.this.f23011a, "prepareOta", "start OTA timeout = " + startOtaTimeout);
                        NetworkOpImpl.this.f23016g.removeMessages(4112);
                        NetworkOpImpl.this.f23016g.sendEmptyMessageDelayed(4112, startOtaTimeout);
                    }
                }
            });
        }
    }

    public final NetworkInfo a() {
        DeviceInfo deviceInfo = this.f23012b.getDeviceInfo();
        if (deviceInfo == null) {
            return null;
        }
        return deviceInfo.getNetworkInfo();
    }

    public final void a(int i3) {
        a(i3, WatchError.getErrorDesc(i3));
    }

    public final void a(int i3, String str) {
        if (isNetworkOTA()) {
            this.f23016g.removeMessages(4112);
            this.f23015f.setNetworkOTA(false);
            OnNetworkOTACallback onNetworkOTACallback = this.f23015f.f23030b;
            if (onNetworkOTACallback != null) {
                if (i3 == 4098) {
                    onNetworkOTACallback.onCancel();
                } else {
                    onNetworkOTACallback.onError(i3, str);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [byte[], java.io.Serializable] */
    public final /* synthetic */ void a(final String str, final OnOperationCallback onOperationCallback) {
        int i3;
        File file = new File(str);
        if (file.exists() && file.isFile() && file.length() != 0) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                do {
                    i3 = fileInputStream.read(bArr);
                    if (i3 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i3);
                    }
                } while (i3 != -1);
                fileInputStream.close();
                final ?? byteArray = byteArrayOutputStream.toByteArray();
                final int i10 = 0;
                this.f23016g.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                NetworkOpImpl.a(onOperationCallback, (byte[]) byteArray);
                                break;
                            case 1:
                                NetworkOpImpl.a(onOperationCallback, (IOException) byteArray);
                                break;
                            default:
                                NetworkOpImpl.a(onOperationCallback, (String) byteArray);
                                break;
                        }
                    }
                });
                byteArrayOutputStream.close();
                return;
            } catch (IOException e10) {
                e10.printStackTrace();
                final int i11 = 1;
                this.f23016g.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                NetworkOpImpl.a(onOperationCallback, (byte[]) e10);
                                break;
                            case 1:
                                NetworkOpImpl.a(onOperationCallback, (IOException) e10);
                                break;
                            default:
                                NetworkOpImpl.a(onOperationCallback, (String) e10);
                                break;
                        }
                    }
                });
                return;
            }
        }
        final int i12 = 2;
        this.f23016g.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.d
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        NetworkOpImpl.a(onOperationCallback, (byte[]) str);
                        break;
                    case 1:
                        NetworkOpImpl.a(onOperationCallback, (IOException) str);
                        break;
                    default:
                        NetworkOpImpl.a(onOperationCallback, (String) str);
                        break;
                }
            }
        });
    }

    public static /* synthetic */ void a(OnOperationCallback onOperationCallback, String str) {
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, WatchError.getErrorDesc(4097) + " Error Path : " + str));
        }
    }

    public static /* synthetic */ void a(OnOperationCallback onOperationCallback, byte[] bArr) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(bArr);
        }
    }

    public static /* synthetic */ void a(OnOperationCallback onOperationCallback, IOException iOException) {
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(16389, WatchError.getErrorDesc(16389) + ", " + iOException.getMessage()));
        }
    }

    public final void a(byte[] bArr) {
        if (isNetworkOTA()) {
            final OnNetworkOTACallback onNetworkOTACallback = this.f23015f.f23030b;
            this.f23013d.sendLargeData(new SendParams(7, 0, 4096, 4096, bArr), new OnDataEventCallback() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.4
                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onError(BaseError baseError) {
                    NetworkOpImpl.this.a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onProgress(float f10) {
                    int i3 = (int) f10;
                    if (i3 >= 100) {
                        i3 = 99;
                    }
                    OnNetworkOTACallback onNetworkOTACallback2 = onNetworkOTACallback;
                    if (onNetworkOTACallback2 != null) {
                        onNetworkOTACallback2.onProgress(i3);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onStop(int i3, byte[] bArr2) {
                    NetworkInfo networkInfoA = NetworkOpImpl.this.a();
                    long stopOtaTimeout = networkInfoA == null ? NetworkOpImpl.WAITING_END_STATE_TIMEOUT : ((long) networkInfoA.getStopOtaTimeout()) * 1000;
                    JL_Log.d(NetworkOpImpl.this.f23011a, "prepareOta", "stop OTA timeout = " + stopOtaTimeout);
                    NetworkOpImpl.this.f23016g.removeMessages(4112);
                    NetworkOpImpl.this.f23016g.sendEmptyMessageDelayed(4112, stopOtaTimeout);
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onBegin(int i3) {
                }
            });
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, final OnOperationCallback<Boolean> onOperationCallback) {
        this.c.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new NetworkFunction(1, new NetworkOTA(i3))), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.5
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onFailed(RcspErrorCode.buildJsonError(51, 12293, response.getResult(), null));
                    return;
                }
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
    }
}
