package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.alarm.IRTCOp;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.AlarmExpandCmd;
import com.jieli.jl_rcsp.model.device.AlarmBean;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.AuditionParam;
import com.jieli.jl_rcsp.model.device.DefaultAlarmBell;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.DataUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RTCOpImpl implements IRTCOp {
    public static final int WAY_NOTIFY = 1;
    public static final int WAY_REPLY = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f23067f = "RTCOpImpl";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23068g = 6000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f23069h = 41216;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataTransferOpImpl f23071b;
    public OnOperationCallback<Boolean> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f23072d = new Handler(Looper.getMainLooper(), new a(this, 2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnDataTransferListener f23073e;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BigRTCData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23077b;
        public byte[] c;

        public BigRTCData(byte[] bArr) {
            a(bArr);
        }

        public void a(byte[] bArr) {
            int iByteToInt = CHexConver.byteToInt(bArr[0]);
            this.f23076a = iByteToInt;
            if (iByteToInt == 0) {
                this.f23077b = CHexConver.byteToInt(bArr[1]);
                int iMin = Math.min(CHexConver.bytesToInt(bArr, 2, 2), bArr.length - 4);
                byte[] bArr2 = new byte[iMin];
                this.c = bArr2;
                System.arraycopy(bArr, 4, bArr2, 0, iMin);
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BigRTCData{version=");
            sb2.append(this.f23076a);
            sb2.append(", way=");
            sb2.append(this.f23077b);
            sb2.append(", len=");
            byte[] bArr = this.c;
            sb2.append(bArr == null ? 0 : bArr.length);
            sb2.append(", payload=");
            sb2.append(CHexConver.byte2HexStr(this.c));
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ReadAlarmRcspCallback implements RcspCommandCallback<CommandBase> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OnOperationCallback<Boolean> f23078a;

        public ReadAlarmRcspCallback(OnOperationCallback<Boolean> onOperationCallback) {
            this.f23078a = onOperationCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            if (commandBase.getStatus() == 0) {
                OnOperationCallback<Boolean> onOperationCallback = this.f23078a;
                if (onOperationCallback != null) {
                    onOperationCallback.onSuccess(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (commandBase.getStatus() != 8) {
                onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(commandBase.getId(), 12292, commandBase.getStatus(), null));
                return;
            }
            JL_Log.w(RTCOpImpl.f23067f, "STATUS_RESPONSE_DATA_OVER_LIMIT", "start .... MSG_WAIT_ALARM_DATA >> ");
            RTCOpImpl.this.c = this.f23078a;
            RTCOpImpl.this.f23072d.removeMessages(RTCOpImpl.f23069h);
            RTCOpImpl.this.f23072d.sendEmptyMessageDelayed(RTCOpImpl.f23069h, 6000L);
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            OnOperationCallback<Boolean> onOperationCallback = this.f23078a;
            if (onOperationCallback != null) {
                onOperationCallback.onFailed(baseError);
            }
        }
    }

    public RTCOpImpl(RcspOpImpl rcspOpImpl) {
        OnDataTransferListener onDataTransferListener = new OnDataTransferListener() { // from class: com.jieli.jl_rcsp.impl.RTCOpImpl.2
            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onReceiveData(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
                if (i3 == 2) {
                    BigRTCData bigRTCData = new BigRTCData(bArr);
                    if (RTCOpImpl.this.b() && bigRTCData.f23077b == 0) {
                        if (RTCOpImpl.this.c != null) {
                            RTCOpImpl.this.c.onSuccess(Boolean.TRUE);
                            RTCOpImpl.this.c = null;
                        }
                        RTCOpImpl.this.f23072d.removeMessages(RTCOpImpl.f23069h);
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            }
        };
        this.f23073e = onDataTransferListener;
        if (rcspOpImpl == null) {
            throw new NullPointerException("WatchOpImpl can not be null.");
        }
        this.f23070a = rcspOpImpl;
        DataTransferOpImpl dataTransferOpImplInstance = DataTransferOpImpl.instance(rcspOpImpl);
        this.f23071b = dataTransferOpImplInstance;
        dataTransferOpImplInstance.addListener(onDataTransferListener);
    }

    public static void parseRTCBigData(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager, byte[] bArr) {
        if (rcspOpImpl == null) {
            return;
        }
        BigRTCData bigRTCData = new BigRTCData(bArr);
        if (bigRTCData.f23076a == 0) {
            a(rcspOpImpl, rcspEventListenerManager, bigRTCData.c);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void addOrModifyAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnOperationCallback<Boolean> onOperationCallback) {
        if (alarmBean != null) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetAlarmCmd(AlarmBean.toAttrbean(alarmBean, false)), new BooleanRcspActionCallback("addOrModifyAlarm", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmBean is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void auditionAlarmBell(BluetoothDevice bluetoothDevice, AuditionParam auditionParam, OnOperationCallback<Boolean> onOperationCallback) {
        if (auditionParam != null) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildAuditionAlarmBellCmd(auditionParam.getType(), auditionParam.getDev(), auditionParam.getCluster()), new BooleanRcspActionCallback("auditionAlarmBell", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmExpandCmd.BellArg is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void deleteAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnOperationCallback<Boolean> onOperationCallback) {
        if (alarmBean != null) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildDelAlarmCmd(AlarmBean.toAttrbean(alarmBean, true)), new BooleanRcspActionCallback("deleteAlarm", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmBean is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    public void destroy() {
        this.f23072d.removeCallbacksAndMessages(null);
        this.f23071b.removeListener(this.f23073e);
    }

    public BluetoothDevice getConnectedDevice() {
        return this.f23070a.getConnectedDevice();
    }

    public RcspOpImpl getRcspOp() {
        return this.f23070a;
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmBellArgs(BluetoothDevice bluetoothDevice, byte b10, OnOperationCallback<List<AlarmExpandCmd.BellArg>> onOperationCallback) {
        this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildReadBellArgsCmd(b10), new CustomRcspActionCallback("readAlarmBellArgs", onOperationCallback, new IHandleResult<List<AlarmExpandCmd.BellArg>, AlarmExpandCmd>() { // from class: com.jieli.jl_rcsp.impl.RTCOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, AlarmExpandCmd alarmExpandCmd) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public List<AlarmExpandCmd.BellArg> handleResult(BluetoothDevice bluetoothDevice2, AlarmExpandCmd alarmExpandCmd) {
                AlarmExpandCmd.Response response = (AlarmExpandCmd.Response) alarmExpandCmd.getResponse();
                if (response != null && (response instanceof AlarmExpandCmd.ReadRtcBellArgsResponse)) {
                    return ((AlarmExpandCmd.ReadRtcBellArgsResponse) response).getBellArg();
                }
                return null;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmDefaultBellList(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (!b()) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDefaultAlarmBellsCmd(), new ReadAlarmRcspCallback(onOperationCallback));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4352, "Reading alarm data is in progress."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmList(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (!b()) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetAlarmCmd(), new ReadAlarmRcspCallback(onOperationCallback));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4352, "Reading alarm data is in progress."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void setAlarmBellArg(BluetoothDevice bluetoothDevice, AlarmExpandCmd.BellArg bellArg, OnOperationCallback<Boolean> onOperationCallback) {
        if (bellArg != null) {
            this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetBellArgsCmd(bellArg), new BooleanRcspActionCallback("setAlarmBellArg", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmExpandCmd.BellArg is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void stopAlarmBell(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildStopAlarmCmd(), new BooleanRcspActionCallback("stopAlarmBell", onOperationCallback));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void stopPlayAlarmBell(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildStopAuditionAlarmBellCmd(), new BooleanRcspActionCallback("stopPlayAlarmBell", onOperationCallback));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void syncTime(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.f23070a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSyncTimeCmd(Calendar.getInstance()), new BooleanRcspActionCallback("syncTime", onOperationCallback));
    }

    public final boolean b() {
        return this.f23072d.hasMessages(f23069h);
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message.what != 41216) {
            return true;
        }
        JL_Log.w(f23067f, "MSG_WAIT_ALARM_DATA", "");
        OnOperationCallback<Boolean> onOperationCallback = this.c;
        if (onOperationCallback == null) {
            return true;
        }
        onOperationCallback.onFailed(new BaseError(12290, "The device replies to the alarm clock data timeout."));
        this.c = null;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager, byte[] bArr) {
        BluetoothDevice connectedDevice;
        DeviceInfo deviceInfo;
        AlarmBean alarmBean;
        List<AlarmBean> alarmBeans;
        Iterator<LtvBean> it;
        int i3;
        String str;
        String str2;
        int i10;
        byte b10;
        byte b11;
        int iBytesToInt;
        List<LtvBean> lTVData2 = DataUtil.parseLTVData2(bArr);
        if (lTVData2.isEmpty() || (deviceInfo = rcspOpImpl.getDeviceInfo((connectedDevice = rcspOpImpl.getConnectedDevice()))) == null) {
            return;
        }
        int iA = a(lTVData2);
        Iterator<LtvBean> it2 = lTVData2.iterator();
        while (it2.hasNext()) {
            LtvBean next = it2.next();
            byte[] data = next.getData();
            int type = next.getType();
            int i11 = 5;
            int i12 = 1;
            boolean z10 = false;
            if (type == 1) {
                int iByteToInt = CHexConver.byteToInt(data[0]);
                ArrayList arrayList = new ArrayList();
                if (iByteToInt > 0) {
                    int i13 = 1;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= iByteToInt || data.length - i13 <= i11) {
                            i3 = iA;
                            break;
                        }
                        byte b12 = data[i13];
                        int i15 = i13 + 2;
                        boolean z11 = CHexConver.byteToInt(data[i13 + 1]) == i12 ? i12 : z10;
                        byte b13 = data[i15];
                        byte b14 = data[i13 + 3];
                        byte b15 = data[i13 + 4];
                        int i16 = i13 + 6;
                        int iByteToInt2 = CHexConver.byteToInt(data[i13 + 5]);
                        i3 = iA;
                        if (iByteToInt2 > data.length - i16) {
                            break;
                        }
                        if (iByteToInt2 > 0) {
                            try {
                                str = new String(data, i16, iByteToInt2);
                                i16 += iByteToInt2;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        int alarmVersion = i3 == 0 ? deviceInfo.getAlarmVersion() : i3;
                        int length = data.length - i16;
                        int i17 = iByteToInt;
                        if (alarmVersion != 1 || length <= 6) {
                            str2 = "";
                            i10 = i16;
                            b10 = 0;
                            b11 = 0;
                            iBytesToInt = 0;
                            data = data;
                        } else {
                            byte b16 = data[i16];
                            int i18 = i16 + 2;
                            b10 = data[i16 + 1];
                            int i19 = i16;
                            byte[] bArr2 = new byte[4];
                            System.arraycopy(data, i18, bArr2, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr2);
                            int i20 = i19 + 7;
                            int i21 = data[i19 + 6] & 255;
                            if (i21 <= data.length - i20) {
                                try {
                                    str2 = new String(data, i20, i21);
                                    i10 = i20 + i21;
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    str2 = "";
                                    i10 = i20;
                                }
                            } else {
                                str2 = "";
                                i10 = i20;
                            }
                            b11 = b16;
                        }
                        AlarmBean open = new AlarmBean().setVersion(alarmVersion).setIndex(b12).setRepeatMode(b13).setName(str).setDevIndex(b10).setHour(b14).setMin(b15).setBellCluster(iBytesToInt).setBellName(str2).setBellType(b11).setOpen(z11);
                        JL_Log.d(f23067f, "parseRTCDataVersion0", open.toString());
                        arrayList.add(open);
                        i14++;
                        iA = alarmVersion;
                        i13 = i10;
                        data = data;
                        it2 = it2;
                        iByteToInt = i17;
                        i11 = 5;
                        i12 = 1;
                        z10 = false;
                    }
                    it = it2;
                    iA = i3;
                } else {
                    it = it2;
                }
                AlarmListInfo alarmListInfo = new AlarmListInfo(arrayList);
                alarmListInfo.setVersion(iA);
                deviceInfo.setAlarmListInfo(alarmListInfo);
                if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmListChange(connectedDevice, alarmListInfo);
                }
                it2 = it;
            } else if (type == 2 || type == 3) {
                int iByteToInt3 = CHexConver.byteToInt(data[0]);
                if (deviceInfo.getAlarmListInfo() != null && (alarmBeans = deviceInfo.getAlarmListInfo().getAlarmBeans()) != null && !alarmBeans.isEmpty()) {
                    Iterator<AlarmBean> it3 = alarmBeans.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            alarmBean = null;
                            break;
                        }
                        AlarmBean next2 = it3.next();
                        if (iByteToInt3 == next2.getIndex()) {
                            alarmBean = next2.copy();
                            break;
                        }
                    }
                } else {
                    alarmBean = null;
                    break;
                }
                if (alarmBean == null) {
                    alarmBean = new AlarmBean();
                    alarmBean.setIndex((byte) iByteToInt3);
                    alarmBean.setName("Alarm");
                    Calendar calendar = Calendar.getInstance();
                    alarmBean.setHour((byte) calendar.get(11));
                    alarmBean.setMin((byte) calendar.get(12));
                }
                if (next.getType() == 3) {
                    if (rcspEventListenerManager != null) {
                        rcspEventListenerManager.onAlarmStop(connectedDevice, alarmBean);
                    }
                } else if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmNotify(connectedDevice, alarmBean);
                }
            } else if (type == 4) {
                deviceInfo.setAlarmVersion(iA);
                if (deviceInfo.getAlarmListInfo() == null) {
                    deviceInfo.setAlarmListInfo(new AlarmListInfo(iA, new ArrayList()));
                } else {
                    deviceInfo.getAlarmListInfo().setVersion(iA);
                }
            } else if (type == 5) {
                int i22 = data[0] & 15;
                ArrayList arrayList2 = new ArrayList();
                while (i12 < data.length && arrayList2.size() < i22) {
                    int i23 = i12 + 1;
                    byte b17 = data[i12];
                    int i24 = i12 + 2;
                    int i25 = data[i23];
                    byte[] bArr3 = new byte[i25];
                    System.arraycopy(data, i24, bArr3, 0, i25);
                    i12 = i24 + i25;
                    arrayList2.add(new DefaultAlarmBell(b17, new String(bArr3), false));
                }
                deviceInfo.setAlarmDefaultBells(arrayList2);
                if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmDefaultBellListChange(connectedDevice, arrayList2);
                }
            } else if (type == 7) {
                deviceInfo.setAlarmExpandFlag(data[0]);
            }
        }
    }

    public static int a(List<LtvBean> list) {
        for (LtvBean ltvBean : list) {
            if (ltvBean.getType() == 4) {
                return ltvBean.getData()[0] & 7;
            }
        }
        return 0;
    }
}
