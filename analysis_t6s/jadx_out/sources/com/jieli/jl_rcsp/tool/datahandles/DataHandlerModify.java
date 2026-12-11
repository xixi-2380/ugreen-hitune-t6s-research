package com.jieli.jl_rcsp.tool.datahandles;

import D4.t;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.DataInfo;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataHandlerModify implements DataHandler {
    public final IBluetoothProxy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BasePacketParse f23391d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HandlerThread f23393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f23394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f23395h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23389a = "DataHandlerModify";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceStatusManager f23390b = DeviceStatusManager.getInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DataInfoCache f23392e = new DataInfoCache();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TimeOutCheck implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInfo f23396a;

        public TimeOutCheck(DataInfo dataInfo) {
            this.f23396a = dataInfo;
            dataInfo.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePacket basePacket;
            DataInfo dataInfo = this.f23396a;
            if (dataInfo == null || (basePacket = dataInfo.getBasePacket()) == null) {
                return;
            }
            BluetoothDevice device = this.f23396a.getDevice();
            int opCode = basePacket.getOpCode();
            int opCodeSn = basePacket.getOpCodeSn();
            int reSendCount = this.f23396a.getReSendCount();
            JL_Log.w(DataHandlerModify.this.f23389a, "TimeOutCheck", RcspUtil.formatString("Waiting for reply command timeout.\ndevice : %s, op : %d(0x%X), sn : %d, reSendCount : %d.", device, Integer.valueOf(opCode), Integer.valueOf(opCode), Integer.valueOf(opCodeSn), Integer.valueOf(reSendCount)));
            if (reSendCount < 3) {
                this.f23396a.setReSendCount(reSendCount + 1);
                DataHandlerModify.this.f23392e.remove(this.f23396a);
                DataHandlerModify.this.addSendData(this.f23396a);
            } else {
                DataHandlerModify.this.f23392e.remove(this.f23396a);
                CommandHelper.getInstance().removeCommandBase(device, basePacket);
                DataHandlerModify.this.a(this.f23396a, new BaseError(12290));
            }
        }
    }

    public DataHandlerModify(IBluetoothProxy iBluetoothProxy) {
        HandlerThread handlerThread = new HandlerThread("DataHandlerModify");
        this.f23393f = handlerThread;
        this.f23395h = new Handler(Looper.getMainLooper());
        if (iBluetoothProxy == null) {
            throw new NullPointerException("IBluetoothProxy can not be null.");
        }
        this.c = iBluetoothProxy;
        this.f23391d = new BasePacketParse();
        handlerThread.start();
        this.f23394g = new Handler(handlerThread.getLooper(), new a());
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addRecvData(DataInfo dataInfo) {
        this.f23394g.post(new b(this, dataInfo, 1));
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addSendData(DataInfo dataInfo) {
        dataInfo.setSendTime(a());
        this.f23394g.post(new b(this, dataInfo, 0));
    }

    public final boolean c(DataInfo dataInfo) {
        byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(dataInfo.getBasePacket());
        if (bArrPackSendBasePacket == null) {
            JL_Log.i(this.f23389a, "sendData", "Packing data failed.");
            return false;
        }
        int iA = a(dataInfo.getDevice());
        if (bArrPackSendBasePacket.length > iA) {
            JL_Log.e(this.f23389a, "sendData", "The length of the sent data exceeds the limit[" + iA + "].");
            return false;
        }
        boolean zSendDataToDevice = false;
        for (int i3 = 0; i3 < 3 && !(zSendDataToDevice = this.c.sendDataToDevice(dataInfo.getDevice(), bArrPackSendBasePacket)); i3++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        JL_Log.d(this.f23389a, "sendData", RcspUtil.formatString("result : %s, data : [%s]", Boolean.valueOf(zSendDataToDevice), CHexConver.byte2HexStr(bArrPackSendBasePacket)));
        return zSendDataToDevice;
    }

    public final int d(DataInfo dataInfo) {
        if (dataInfo == null) {
            return Integer.MAX_VALUE;
        }
        return dataInfo.getBasePacket().getOpCode() | (dataInfo.getBasePacket().getOpCodeSn() << 16);
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void release() {
        JL_Log.i(this.f23389a, "release", "=====>>>");
        this.f23394g.removeCallbacksAndMessages(null);
        this.f23391d.release();
        CommandHelper.getInstance().release();
        if (!this.f23392e.isEmpty()) {
            ArrayList<DataInfo> arrayList = new ArrayList(this.f23392e);
            this.f23392e.clear();
            for (DataInfo dataInfo : arrayList) {
                RcspCommandCallback rcspCmdCallback = dataInfo.getRcspCmdCallback();
                if (rcspCmdCallback != null) {
                    rcspCmdCallback.onErrCode(dataInfo.getDevice(), new BaseError(8192));
                }
            }
        }
        this.f23393f.quitSafely();
    }

    public final /* synthetic */ void b(DataInfo dataInfo) {
        if (!c(dataInfo)) {
            a(dataInfo, new BaseError(12288));
            return;
        }
        if (dataInfo.getBasePacket().getHasResponse() == 1) {
            this.f23392e.add(dataInfo);
            Handler handler = this.f23394g;
            handler.sendMessageDelayed(handler.obtainMessage(d(dataInfo), new TimeOutCheck(dataInfo)), dataInfo.getTimeoutMs());
            return;
        }
        BasePacket basePacket = dataInfo.getBasePacket();
        int opCodeSn = basePacket.getOpCodeSn();
        basePacket.setOpCodeSn(256);
        CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(dataInfo.getDevice(), basePacket);
        if (commandBaseConvert2Command != null) {
            commandBaseConvert2Command.setOpCodeSn(opCodeSn);
        }
        a(dataInfo, commandBaseConvert2Command);
    }

    public static /* synthetic */ boolean a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    public final /* synthetic */ void a(DataInfo dataInfo) {
        ArrayList<BasePacket> arrayListFindPacketData = this.f23391d.findPacketData(b(dataInfo.getDevice()), dataInfo.getRecvData());
        if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
            for (BasePacket basePacket : arrayListFindPacketData) {
                if (basePacket.getType() == 1) {
                    this.c.receiveDataFromDevice(dataInfo.getDevice(), basePacket);
                } else {
                    DataInfo dataInfo2 = this.f23392e.getDataInfo(basePacket);
                    if (dataInfo2 == null) {
                        JL_Log.w(this.f23389a, "addRecvData", "No cached command found. " + basePacket);
                    } else {
                        CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(dataInfo2.getDevice(), basePacket);
                        if (commandBaseConvert2Command == null) {
                            a(dataInfo2, new BaseError(12289));
                        } else {
                            this.c.receiveDataFromDevice(dataInfo.getDevice(), basePacket);
                        }
                        this.f23392e.remove(dataInfo2);
                        this.f23394g.removeMessages(d(dataInfo2));
                        a(dataInfo2, commandBaseConvert2Command);
                        CommandHelper.getInstance().removeCommandBase(dataInfo2.getDevice(), basePacket);
                    }
                }
            }
            return;
        }
        JL_Log.w(this.f23389a, "addRecvData", "Not found command.");
    }

    public final int b(BluetoothDevice bluetoothDevice) {
        return this.f23390b.getMaxReceiveMtu(bluetoothDevice);
    }

    public final /* synthetic */ void b(DataInfo dataInfo, BaseError baseError) {
        JL_Log.w(this.f23389a, "callError", "device : " + dataInfo.getDevice() + ", " + baseError);
        dataInfo.getRcspCmdCallback().onErrCode(dataInfo.getDevice(), baseError);
        this.c.callbackErrorEvent(baseError);
    }

    public final long a() {
        return System.currentTimeMillis();
    }

    public final int a(BluetoothDevice bluetoothDevice) {
        return this.f23390b.getMaxCommunicationMtu(bluetoothDevice);
    }

    public final void a(DataInfo dataInfo, BaseError baseError) {
        if (dataInfo == null || dataInfo.getRcspCmdCallback() == null || baseError == null) {
            return;
        }
        if (dataInfo.getBasePacket() != null) {
            baseError.setOpCode(dataInfo.getBasePacket().getOpCode());
        }
        this.f23395h.post(new t(13, this, dataInfo, baseError));
    }

    public final void a(DataInfo dataInfo, CommandBase commandBase) {
        if (dataInfo == null || dataInfo.getRcspCmdCallback() == null || commandBase == null) {
            return;
        }
        this.f23395h.post(new t(12, dataInfo.getRcspCmdCallback(), dataInfo, commandBase));
    }

    public static /* synthetic */ void a(RcspCommandCallback rcspCommandCallback, DataInfo dataInfo, CommandBase commandBase) {
        if (rcspCommandCallback != null) {
            rcspCommandCallback.onCommandResponse(dataInfo.getDevice(), commandBase);
        }
    }
}
