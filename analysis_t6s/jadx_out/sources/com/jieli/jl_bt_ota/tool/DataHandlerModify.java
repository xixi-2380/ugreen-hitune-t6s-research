package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataHandlerModify implements IDataHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BluetoothOTAManager f22830b;
    private final RcspParser c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HandlerThread f22832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f22833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f22834g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22829a = "DataHandlerModify";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DataInfoCache f22831d = new DataInfoCache();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TimeOutCheck implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataInfo f22835a;

        public TimeOutCheck(DataInfo dataInfo) {
            this.f22835a = dataInfo;
            dataInfo.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePacket basePacket = this.f22835a.getBasePacket();
            JL_Log.w(DataHandlerModify.this.f22829a, "send data timeout  --> opCode : " + basePacket.getOpCode() + ", sn : " + basePacket.getOpCodeSn() + ", resend Count : " + this.f22835a.getReSendCount());
            if (this.f22835a.getReSendCount() < 3) {
                DataInfo dataInfo = this.f22835a;
                dataInfo.setReSendCount(dataInfo.getReSendCount() + 1);
                DataHandlerModify.this.f22831d.remove(this.f22835a);
                DataHandlerModify.this.addSendData(this.f22835a);
                return;
            }
            DataHandlerModify.this.f22831d.remove(this.f22835a);
            DataHandlerModify.this.f22830b.removeCacheCommand(this.f22835a.getDevice(), this.f22835a.getBasePacket());
            DataHandlerModify.this.a(this.f22835a, OTAError.buildError(ErrorCode.SUB_ERR_SEND_TIMEOUT));
        }
    }

    public DataHandlerModify(BluetoothOTAManager bluetoothOTAManager) {
        HandlerThread handlerThread = new HandlerThread("DataHandlerModify");
        this.f22832e = handlerThread;
        this.f22834g = new Handler(Looper.getMainLooper());
        this.f22830b = bluetoothOTAManager;
        this.c = new RcspParser();
        handlerThread.start();
        this.f22833f = new Handler(handlerThread.getLooper(), new k());
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addRecvData(DataInfo dataInfo) {
        this.f22833f.post(new j(this, dataInfo, 0));
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addSendData(DataInfo dataInfo) {
        dataInfo.setSendTime(a());
        this.f22833f.post(new j(this, dataInfo, 1));
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void release() {
        this.f22833f.removeCallbacksAndMessages(null);
        this.c.release();
        this.f22831d.clear();
        if (this.f22832e.isInterrupted()) {
            return;
        }
        this.f22832e.quitSafely();
    }

    private int d(DataInfo dataInfo) {
        if (dataInfo == null) {
            return Integer.MAX_VALUE;
        }
        return dataInfo.getBasePacket().getOpCode() | (dataInfo.getBasePacket().getOpCodeSn() << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DataInfo dataInfo) {
        if (!c(dataInfo)) {
            a(dataInfo, OTAError.buildError(12290));
            return;
        }
        if (dataInfo.getBasePacket().getHasResponse() == 1) {
            this.f22831d.add(dataInfo);
            Handler handler = this.f22833f;
            handler.sendMessageDelayed(handler.obtainMessage(d(dataInfo), new TimeOutCheck(dataInfo)), dataInfo.getTimeoutMs());
            return;
        }
        BasePacket basePacket = dataInfo.getBasePacket();
        int opCodeSn = basePacket.getOpCodeSn();
        basePacket.setOpCodeSn(256);
        CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket, this.f22830b.getCacheCommand(dataInfo.getDevice(), basePacket));
        if (commandBaseConvert2Command != null) {
            commandBaseConvert2Command.setOpCodeSn(opCodeSn);
        }
        a(dataInfo, commandBaseConvert2Command);
    }

    private boolean c(DataInfo dataInfo) {
        byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(dataInfo.getBasePacket());
        if (bArrPackSendBasePacket == null) {
            JL_Log.i(this.f22829a, "send data :: pack data error.");
            return false;
        }
        int iA = a(dataInfo.getDevice());
        if (bArrPackSendBasePacket.length > iA) {
            JL_Log.e(this.f22829a, "send data over communication mtu [" + iA + "] limit.");
            return false;
        }
        boolean zSendDataToDevice = false;
        for (int i3 = 0; i3 < 3 && !(zSendDataToDevice = this.f22830b.sendDataToDevice(dataInfo.getDevice(), bArrPackSendBasePacket)); i3++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        JL_Log.i(this.f22829a, "send ret : " + zSendDataToDevice);
        return zSendDataToDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DataInfo dataInfo) {
        ArrayList<BasePacket> arrayListFindPacketData = this.c.findPacketData(b(dataInfo.getDevice()), dataInfo.getRecvData());
        if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
            int size = arrayListFindPacketData.size();
            int i3 = 0;
            while (i3 < size) {
                BasePacket basePacket = arrayListFindPacketData.get(i3);
                i3++;
                BasePacket basePacket2 = basePacket;
                byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(basePacket2);
                if (basePacket2.getType() == 1) {
                    this.f22830b.receiveDataFromDevice(dataInfo.getDevice(), bArrPackSendBasePacket);
                } else {
                    DataInfo dataInfo2 = this.f22831d.getDataInfo(basePacket2);
                    if (dataInfo2 == null) {
                        JL_Log.w(this.f22829a, "addRecvData : not found cache data info. " + basePacket2);
                    } else {
                        CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket2, this.f22830b.getCacheCommand(dataInfo.getDevice(), basePacket2));
                        if (commandBaseConvert2Command == null) {
                            BaseError baseErrorBuildError = OTAError.buildError(12293);
                            baseErrorBuildError.setOpCode(basePacket2.getOpCode());
                            a(dataInfo2, baseErrorBuildError);
                        } else {
                            this.f22830b.receiveDataFromDevice(dataInfo.getDevice(), bArrPackSendBasePacket);
                        }
                        this.f22831d.remove(dataInfo2);
                        this.f22833f.removeMessages(d(dataInfo2));
                        a(dataInfo2, commandBaseConvert2Command);
                        this.f22830b.removeCacheCommand(dataInfo.getDevice(), basePacket2);
                    }
                }
            }
            return;
        }
        JL_Log.w(this.f22829a, "addRecvData : not found cmd. " + CHexConver.byte2HexStr(dataInfo.getRecvData()));
    }

    private int b(BluetoothDevice bluetoothDevice) {
        return this.f22830b.getReceiveMtu(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DataInfo dataInfo, BaseError baseError) {
        if (dataInfo.getCallback() != null) {
            dataInfo.getCallback().onErrCode(baseError);
        }
        this.f22830b.errorEventCallback(baseError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DataInfo dataInfo, CommandBase commandBase) {
        dataInfo.getCallback().onCommandResponse(commandBase);
    }

    private long a() {
        return System.currentTimeMillis();
    }

    private int a(BluetoothDevice bluetoothDevice) {
        return this.f22830b.getCommunicationMtu(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(DataInfo dataInfo, BaseError baseError) {
        if (dataInfo == null) {
            JL_Log.d(this.f22829a, "callError : param is null");
            return;
        }
        if (dataInfo.getBasePacket() != null) {
            baseError.setOpCode(dataInfo.getBasePacket().getOpCode());
        }
        JL_Log.w(this.f22829a, "callError : " + baseError);
        this.f22834g.post(new i(1, this, dataInfo, baseError));
    }

    private void a(DataInfo dataInfo, CommandBase commandBase) {
        if (dataInfo != null && dataInfo.getCallback() != null && commandBase != null) {
            this.f22834g.post(new h(1, dataInfo, commandBase));
            return;
        }
        JL_Log.d(this.f22829a, " callbackCmd : param is null. " + dataInfo);
    }
}
