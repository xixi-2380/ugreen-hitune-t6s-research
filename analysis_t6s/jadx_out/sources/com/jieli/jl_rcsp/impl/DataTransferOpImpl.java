package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.data.IDataTransferOp;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataTransferCmd;
import com.jieli.jl_rcsp.model.data.DataParams;
import com.jieli.jl_rcsp.model.data.ReadDataCache;
import com.jieli.jl_rcsp.model.data.ReadParams;
import com.jieli.jl_rcsp.model.data.SendDataCache;
import com.jieli.jl_rcsp.model.data.SendParams;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class DataTransferOpImpl implements IDataTransferOp {
    public static int WAITING_FOR_DATA_TIMEOUT = 20000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f22991h = "DataTransferOpImpl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile DataTransferOpImpl f22992i = null;
    public static final int j = 5237;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f22993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceStatusManager f22994b;
    public final CallbackManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile SendDataCache f22995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ReadDataCache f22996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f22997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnRcspCallback f22998g;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CallbackManager extends BaseCallbackManager<OnDataTransferListener> implements OnDataTransferListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
        public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            callbackEvent(new b(bluetoothDevice, baseError, 0));
        }

        @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
        public void onReceiveData(final BluetoothDevice bluetoothDevice, final int i3, final byte[] bArr) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.c
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnDataTransferListener) obj).onReceiveData(bluetoothDevice, i3, bArr);
                }
            });
        }
    }

    public DataTransferOpImpl(RcspOpImpl rcspOpImpl) {
        Handler handler = new Handler(Looper.getMainLooper(), new a(this, 0));
        this.f22997f = handler;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.7
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 != 1) {
                    BaseError baseError = new BaseError(8192, "Device is not connected.");
                    DataTransferOpImpl.this.a(baseError);
                    DataTransferOpImpl.this.a(bluetoothDevice, baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null || commandBase.getId() != 48) {
                    return;
                }
                DataTransferCmd dataTransferCmd = (DataTransferCmd) commandBase;
                JL_Log.d(DataTransferOpImpl.f22991h, "onRcspCommand", "" + dataTransferCmd);
                if (dataTransferCmd.getParam() instanceof DataTransferCmd.SendDataParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.SendDataParam) dataTransferCmd.getParam());
                } else if (dataTransferCmd.getParam() instanceof DataTransferCmd.ReadDataParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) dataTransferCmd.getParam());
                } else if (dataTransferCmd.getParam() instanceof DataTransferCmd.DataTransferParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) dataTransferCmd.getParam());
                }
            }
        };
        this.f22998g = onRcspCallback;
        if (rcspOpImpl == null) {
            throw new NullPointerException("RcspOpImpl can not be null.");
        }
        this.f22993a = rcspOpImpl;
        this.f22994b = DeviceStatusManager.getInstance();
        this.c = new CallbackManager(handler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static DataTransferOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f22992i == null) {
            synchronized (DataTransferOpImpl.class) {
                try {
                    if (f22992i == null) {
                        f22992i = new DataTransferOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22992i;
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void addListener(OnDataTransferListener onDataTransferListener) {
        this.c.registerCallback(onDataTransferListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void cancelDataTransfer(OnOperationCallback<Boolean> onOperationCallback) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(Boolean.FALSE);
        }
    }

    public void destroy() {
        this.f22997f.removeMessages(j);
        this.f22997f.removeCallbacksAndMessages(null);
        this.f22993a.unregisterOnRcspCallback(this.f22998g);
        a(new BaseError(4098, "Cancel send data task."));
        this.c.release();
        f22992i = null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public boolean isDataTransfer() {
        return this.f22994b.isDataTransfer(b());
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void readLargeData(DataParams dataParams, final OnDataEventCallback onDataEventCallback) {
        if (dataParams == null) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4097, "ReadParams can not be null."));
            }
        } else if (isDataTransfer() || d() || c()) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4352, "Data task is in progress."));
            }
        } else {
            DataTransferCmd.ReadDataParam readDataParam = new DataTransferCmd.ReadDataParam(dataParams.getDataType(), dataParams.getVersion(), dataParams.getSendLimit(), dataParams.getReceiveLimit());
            final BluetoothDevice connectedDevice = this.f22993a.getConnectedDevice();
            a(readDataParam, new OnOperationCallback<DataTransferCmd.ReadDataResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    OnDataEventCallback onDataEventCallback2 = onDataEventCallback;
                    if (onDataEventCallback2 != null) {
                        onDataEventCallback2.onError(baseError);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(DataTransferCmd.ReadDataResponse readDataResponse) {
                    if (readDataResponse.getResult() != 0) {
                        onFailed(RcspErrorCode.buildJsonError(48, 12293, readDataResponse.getResult(), null));
                        return;
                    }
                    int maxReceiveMtu = DeviceStatusManager.getInstance().getMaxReceiveMtu(DataTransferOpImpl.this.f22993a.getConnectedDevice());
                    if (readDataResponse.getSendDataLimit() >= maxReceiveMtu) {
                        onFailed(new BaseError(4097, RcspUtil.formatString("Data sending limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxReceiveMtu))));
                        return;
                    }
                    DataTransferOpImpl.this.f22996e = new ReadDataCache(new ReadParams(readDataResponse.getType(), readDataResponse.getVersion(), readDataResponse.getSendDataLimit(), readDataResponse.getReceiveDataLimit(), readDataResponse.getDataLen(), readDataResponse.getCrc()));
                    DataTransferOpImpl.this.f22996e.setCallback(onDataEventCallback);
                    DataTransferOpImpl.this.f22994b.updateDataTransfer(DataTransferOpImpl.this.b(), true);
                    if (DataTransferOpImpl.this.f22996e.getCallback() != null) {
                        DataTransferOpImpl.this.f22996e.getCallback().onBegin(0);
                    }
                    DataTransferOpImpl.this.f22997f.sendMessageDelayed(DataTransferOpImpl.this.f22997f.obtainMessage(DataTransferOpImpl.j, connectedDevice), DataTransferOpImpl.WAITING_FOR_DATA_TIMEOUT);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void removeListener(OnDataTransferListener onDataTransferListener) {
        this.c.unregisterCallback(onDataTransferListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void sendLargeData(SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        if (sendParams == null) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4097, "SendDataParam can not be null."));
            }
        } else if (isDataTransfer() || d()) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4352, WatchError.getErrorDesc(4352)));
            }
        } else {
            this.f22995d = new SendDataCache(sendParams, onDataEventCallback);
            this.f22994b.updateDataTransfer(b(), true);
            a(new DataTransferCmd.SendDataParam(sendParams.getDataType(), sendParams.getVersion(), sendParams.getDataLen(), sendParams.getDataCrc(), sendParams.getSendLimit(), sendParams.getReceiveLimit()), new OnOperationCallback<DataTransferCmd.SendDataResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    DataTransferOpImpl.this.a(baseError);
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(DataTransferCmd.SendDataResponse sendDataResponse) {
                    if (sendDataResponse.getResult() != 0) {
                        onFailed(RcspErrorCode.buildJsonError(48, 12293, sendDataResponse.getResult(), null));
                        return;
                    }
                    if (DataTransferOpImpl.this.isDataTransfer() && DataTransferOpImpl.this.d()) {
                        int maxReceiveMtu = DeviceStatusManager.getInstance().getMaxReceiveMtu(DataTransferOpImpl.this.f22993a.getConnectedDevice());
                        if (sendDataResponse.getReceiveDataLimit() >= maxReceiveMtu) {
                            onFailed(new BaseError(4097, RcspUtil.formatString("Data Receiving limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxReceiveMtu))));
                            return;
                        }
                        DataTransferOpImpl.this.f22995d.setSendLimit(sendDataResponse.getSendDataLimit());
                        DataTransferOpImpl.this.f22995d.setReceiveLimit(sendDataResponse.getReceiveDataLimit());
                        DataTransferOpImpl.this.f22995d.setOffset(0);
                        DataTransferOpImpl.this.f22995d.setSeq(-1);
                        if (DataTransferOpImpl.this.f22995d.getCallback() != null) {
                            DataTransferOpImpl.this.f22995d.getCallback().onBegin(1);
                        }
                        DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                        dataTransferOpImpl.a(dataTransferOpImpl.f22995d);
                    }
                }
            });
        }
    }

    public final boolean c() {
        return this.f22996e != null;
    }

    public final boolean d() {
        return this.f22995d != null;
    }

    public final BluetoothDevice b() {
        return this.f22993a.getConnectedDevice();
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message == null) {
            return false;
        }
        if (5237 != message.what) {
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof BluetoothDevice)) {
            return true;
        }
        a((BluetoothDevice) obj, new BaseError(12290, "Waiting for data timeout."));
        return true;
    }

    public final void a(BaseError baseError) {
        if (baseError != null && d()) {
            OnDataEventCallback callback = this.f22995d.getCallback();
            this.f22995d.release();
            this.f22995d = null;
            this.f22994b.updateDataTransfer(b(), false);
            JL_Log.w(f22991h, "onSendError", "device : " + b() + ", " + baseError);
            if (callback != null) {
                callback.onError(baseError);
            }
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (baseError != null && c()) {
            OnDataEventCallback callback = this.f22996e.getCallback();
            this.f22997f.removeMessages(j);
            this.f22996e.release();
            this.f22996e = null;
            this.f22994b.updateDataTransfer(b(), false);
            JL_Log.w(f22991h, "onReadError", "device : " + bluetoothDevice + ", " + baseError);
            if (callback != null) {
                callback.onError(baseError);
            }
            this.c.onError(bluetoothDevice, baseError);
        }
    }

    public final void a(SendDataCache sendDataCache) {
        if (sendDataCache == null || !isDataTransfer()) {
            return;
        }
        int receiveLimit = sendDataCache.getReceiveLimit();
        boolean z10 = sendDataCache.getOffset() + receiveLimit >= sendDataCache.getDataLen();
        int iMin = Math.min(sendDataCache.getDataLen() - sendDataCache.getOffset(), receiveLimit);
        byte[] bArr = new byte[iMin];
        System.arraycopy(sendDataCache.getData(), sendDataCache.getOffset(), bArr, 0, iMin);
        short sCRC16 = CryptoUtil.CRC16(bArr, (short) 0);
        sendDataCache.setSeq(sendDataCache.getSeq() + 1);
        DataTransferCmd.DataTransferParam dataTransferParam = new DataTransferCmd.DataTransferParam(sendDataCache.getDataType(), z10, sendDataCache.getSeq(), sCRC16, sendDataCache.getOffset(), bArr);
        sendDataCache.setOffset(sendDataCache.getOffset() + iMin);
        a(dataTransferParam, new OnOperationCallback<DataTransferCmd.DataTransferResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                DataTransferOpImpl.this.a(baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(DataTransferCmd.DataTransferResponse dataTransferResponse) {
                String str;
                if (dataTransferResponse.getResult() != 0) {
                    try {
                        str = (dataTransferResponse.getMessage() == null || dataTransferResponse.getMessage().length <= 0) ? "" : new String(dataTransferResponse.getMessage());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    onFailed(RcspErrorCode.buildJsonError(48, 12293, dataTransferResponse.getResult(), str));
                    return;
                }
                if (DataTransferOpImpl.this.isDataTransfer() && DataTransferOpImpl.this.d()) {
                    if (!dataTransferResponse.isEnd()) {
                        if (DataTransferOpImpl.this.f22995d.getDataLen() > 0) {
                            float offset = (DataTransferOpImpl.this.f22995d.getOffset() * 100.0f) / DataTransferOpImpl.this.f22995d.getDataLen();
                            if (DataTransferOpImpl.this.f22995d.getCallback() != null) {
                                DataTransferOpImpl.this.f22995d.getCallback().onProgress(offset);
                            }
                        }
                        DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                        dataTransferOpImpl.a(dataTransferOpImpl.f22995d);
                        return;
                    }
                    OnDataEventCallback callback = DataTransferOpImpl.this.f22995d.getCallback();
                    int dataType = DataTransferOpImpl.this.f22995d.getDataType();
                    byte[] data = DataTransferOpImpl.this.f22995d.getData();
                    DataTransferOpImpl.this.f22995d.release();
                    DataTransferOpImpl.this.f22995d = null;
                    DataTransferOpImpl.this.f22994b.updateDataTransfer(DataTransferOpImpl.this.b(), false);
                    if (callback != null) {
                        callback.onProgress(100.0f);
                        callback.onStop(dataType, data);
                    }
                }
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.SendDataParam sendDataParam) {
        if (dataTransferCmd == null || sendDataParam == null) {
            return;
        }
        if (c()) {
            dataTransferCmd.setParam(null);
            dataTransferCmd.setStatus(3);
            this.f22993a.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        String str = f22991h;
        JL_Log.d(str, "handleDataParam", "" + sendDataParam);
        DataTransferCmd.SendDataResponse sendDataResponse = new DataTransferCmd.SendDataResponse(sendDataParam.getWay(), sendDataParam.getType(), sendDataParam.getVersion(), 0, sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit());
        JL_Log.d(str, "handleDataParam", sendDataResponse + "\n data = " + CHexConver.byte2HexStr(sendDataResponse.getParamData()));
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(sendDataResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.f22993a.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        this.f22996e = new ReadDataCache(new ReadParams(sendDataParam.getType(), sendDataParam.getVersion(), sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit(), sendDataParam.getDataLen(), sendDataParam.getCrc()));
        this.f22994b.updateDataTransfer(b(), true);
        Handler handler = this.f22997f;
        handler.sendMessageDelayed(handler.obtainMessage(j, bluetoothDevice), WAITING_FOR_DATA_TIMEOUT);
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.DataTransferParam dataTransferParam) {
        int i3;
        if (dataTransferCmd == null || dataTransferParam == null) {
            return;
        }
        if (!c()) {
            dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), true, dataTransferParam.getSeq(), 7, a(7).getBytes()).getParamData()));
            dataTransferCmd.setStatus(0);
            this.f22993a.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        this.f22997f.removeMessages(j);
        byte[] data = dataTransferParam.getData();
        short sCRC16 = CryptoUtil.CRC16(data, (short) 0);
        String str = f22991h;
        JL_Log.d(str, "handleDataEvent", RcspUtil.formatString("device give crc = %d, hex --> %s, app count crc = %d, hex --> %s", Short.valueOf(dataTransferParam.getCrc()), Integer.toHexString(dataTransferParam.getCrc()), Short.valueOf(sCRC16), Integer.toHexString(sCRC16)));
        int i10 = 1;
        if (sCRC16 == dataTransferParam.getCrc()) {
            JL_Log.d(str, "handleDataEvent", RcspUtil.formatString("device give seq = %d, app count seq = %d", Integer.valueOf(dataTransferParam.getSeq()), Integer.valueOf(this.f22996e.getSeq() + 1)));
            if (this.f22996e.getSeq() + 1 == dataTransferParam.getSeq()) {
                boolean zPutData = this.f22996e.putData(data);
                JL_Log.d(str, "handleDataEvent", "write data result : " + zPutData + ", data size = " + data.length);
                if (zPutData) {
                    this.f22996e.setOffset(dataTransferParam.getOffset());
                    this.f22996e.setSeq(dataTransferParam.getSeq());
                    if (dataTransferParam.isEnd()) {
                        short sCRC17 = CryptoUtil.CRC16(this.f22996e.getOutputData(), (short) 0);
                        JL_Log.i(str, "handleDataEvent", RcspUtil.formatString("Checking Data Integrity. totalCrc : %d, hex --> %s, device give data crc = %d, hex --> %s.", Short.valueOf(sCRC17), Integer.toHexString(sCRC17), Short.valueOf(this.f22996e.getCrc()), Integer.toHexString(this.f22996e.getCrc())));
                        if (sCRC17 != this.f22996e.getCrc()) {
                        }
                    }
                    i3 = 0;
                } else {
                    i10 = 6;
                }
            } else {
                i10 = 2;
            }
            i3 = i10;
        } else {
            i3 = i10;
        }
        DataTransferCmd.DataTransferResponse dataTransferResponse = new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), dataTransferParam.isEnd(), dataTransferParam.getSeq(), i3, a(i3).getBytes());
        int i11 = i3;
        JL_Log.d(str, "handleDataEvent", "result = " + i11);
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(dataTransferResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.f22993a.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        if (i11 == 0) {
            OnDataEventCallback callback = this.f22996e.getCallback();
            if (dataTransferParam.isEnd()) {
                byte[] bArr = (byte[]) this.f22996e.getOutputData().clone();
                this.f22996e.release();
                this.f22996e = null;
                this.f22994b.updateDataTransfer(b(), false);
                if (callback != null) {
                    callback.onProgress(100.0f);
                    callback.onStop(dataTransferParam.getType(), bArr);
                }
                this.c.onReceiveData(bluetoothDevice, dataTransferParam.getType(), bArr);
                return;
            }
            if (this.f22996e.getDataLen() > 0) {
                float offset = ((this.f22996e.getOffset() + data.length) * 100.0f) / this.f22996e.getDataLen();
                if (callback != null) {
                    callback.onProgress(offset);
                }
            }
            Handler handler = this.f22997f;
            handler.sendMessageDelayed(handler.obtainMessage(j, bluetoothDevice), WAITING_FOR_DATA_TIMEOUT);
            return;
        }
        a(bluetoothDevice, RcspErrorCode.buildJsonError(48, 12293, i11, null));
    }

    public final void a(DataTransferCmd.SendDataParam sendDataParam, OnOperationCallback<DataTransferCmd.SendDataResponse> onOperationCallback) {
        if (sendDataParam != null) {
            this.f22993a.sendRcspCommand(b(), new DataTransferCmd(sendDataParam), new CustomRcspActionCallback("sendDataParam", onOperationCallback, new IHandleResult<DataTransferCmd.SendDataResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.4
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.SendDataResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.SendDataResponse)) {
                        return (DataTransferCmd.SendDataResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "SendDataParam can not be null."));
        }
    }

    public final void a(DataTransferCmd.ReadDataParam readDataParam, OnOperationCallback<DataTransferCmd.ReadDataResponse> onOperationCallback) {
        if (readDataParam != null) {
            this.f22993a.sendRcspCommand(b(), new DataTransferCmd(readDataParam), new CustomRcspActionCallback("readDataParam", onOperationCallback, new IHandleResult<DataTransferCmd.ReadDataResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.5
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.ReadDataResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.ReadDataResponse)) {
                        return (DataTransferCmd.ReadDataResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "ReadDataParam can not be null."));
        }
    }

    public final void a(DataTransferCmd.DataTransferParam dataTransferParam, OnOperationCallback<DataTransferCmd.DataTransferResponse> onOperationCallback) {
        if (dataTransferParam != null) {
            this.f22993a.sendRcspCommand(b(), new DataTransferCmd(dataTransferParam), new CustomRcspActionCallback("sendDataBlock", onOperationCallback, new IHandleResult<DataTransferCmd.DataTransferResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.6
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.DataTransferResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.DataTransferResponse)) {
                        return (DataTransferCmd.DataTransferResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "DataTransferParam can not be null."));
        }
    }

    public final void a(int i3, OnOperationCallback<Boolean> onOperationCallback) {
        this.f22993a.sendRcspCommand(b(), new DataTransferCmd(new DataTransferCmd.CancelTransferParam(i3)), new BooleanRcspActionCallback("cancelTransfer", onOperationCallback));
    }

    public static String a(int i3) {
        switch (i3) {
            case 0:
                return "Successful.";
            case 1:
                return "CRC error.";
            case 2:
                return "Sequence error.";
            case 3:
                return "Data type is not supported.";
            case 4:
                return "Transfer way is not supported.";
            case 5:
                return "Data length is out of bounds.";
            case 6:
                return "Read/write Data Exception.";
            case 7:
                return "Missing parameter configuration.";
            default:
                return "";
        }
    }
}
