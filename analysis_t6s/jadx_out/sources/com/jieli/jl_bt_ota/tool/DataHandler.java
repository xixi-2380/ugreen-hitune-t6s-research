package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataHandler implements IDataHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f22811e = "DataHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BluetoothOTAManager f22812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f22813b = new Handler(Looper.getMainLooper());
    private WorkThread c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataHandlerThread f22814d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f22815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f22816b;
        private ArrayList<BasePacket> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LinkedBlockingQueue<DataInfo> f22817d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<DataInfo> f22818e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<DataInfo> f22819f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TimerThread f22820g;

        public DataHandlerThread() {
            super("DataHandlerThread");
            this.f22817d = new LinkedBlockingQueue<>();
            this.f22818e = Collections.synchronizedList(new ArrayList());
            this.f22819f = Collections.synchronizedList(new ArrayList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            if (this.f22816b) {
                synchronized (this.f22817d) {
                    try {
                        if (this.f22816b) {
                            JL_Log.i(DataHandler.f22811e, "wakeUpThread:: notifyAll");
                            this.f22817d.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f22817d) {
                while (this.f22815a) {
                    if (this.f22817d.isEmpty()) {
                        this.f22816b = true;
                        c();
                        JL_Log.d(DataHandler.f22811e, "DataHandlerThread is waiting...");
                        try {
                            this.f22817d.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.f22816b = false;
                        c(this.f22817d.poll());
                        c();
                    }
                }
            }
            JL_Log.e(DataHandler.f22811e, "-DataHandlerThread- exit...");
            this.f22818e.clear();
            this.f22819f.clear();
            this.f22817d.clear();
            this.f22815a = false;
            e();
            DataHandler.this.f22814d = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f22815a = true;
            super.start();
            JL_Log.i(DataHandler.f22811e, "DataHandlerThread start....");
        }

        public void stopThread() {
            JL_Log.w(DataHandler.f22811e, "-stopThread-");
            this.f22815a = false;
            f();
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            JL_Log.d(DataHandler.f22811e, "-tryToAddRecvData-  ret : " + a(dataInfo) + ",isWaiting = " + this.f22816b);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            JL_Log.d(DataHandler.f22811e, "-tryToAddSendData-  ret : " + a(dataInfo) + ",isWaiting = " + this.f22816b);
        }

        private int b(BluetoothDevice bluetoothDevice) {
            return DataHandler.this.f22812a.getReceiveMtu(bluetoothDevice);
        }

        private void c() {
            a();
            DataInfo dataInfoD = d();
            if (dataInfoD != null) {
                e(dataInfoD);
                return;
            }
            if (this.f22819f.size() > 0) {
                a(500);
            } else if (this.f22818e.size() > 0) {
                a(500);
            } else {
                e();
            }
        }

        private void d(DataInfo dataInfo) {
            BasePacket basePacket = dataInfo.getBasePacket();
            if (basePacket == null) {
                return;
            }
            if (basePacket.getHasResponse() == 1) {
                this.f22819f.remove(dataInfo);
            } else {
                this.f22818e.remove(dataInfo);
            }
            DataHandler.this.f22813b.post(new i(0, this, basePacket, dataInfo.getCallback()));
        }

        private void e() {
            TimerThread timerThread = this.f22820g;
            if (timerThread == null || !timerThread.f22824b) {
                return;
            }
            JL_Log.i(DataHandler.f22811e, "-stopTimer- >>> ");
            this.f22820g.a();
        }

        private void a(int i3) {
            TimerThread timerThread = this.f22820g;
            if (timerThread != null) {
                if (timerThread.f22824b) {
                    return;
                }
                this.f22820g.f22824b = true;
            } else {
                TimerThread timerThread2 = DataHandler.this.new TimerThread(i3, new ThreadStateListener() { // from class: com.jieli.jl_bt_ota.tool.DataHandler.DataHandlerThread.1
                    @Override // com.jieli.jl_bt_ota.tool.DataHandler.ThreadStateListener
                    public void onFinish(long j) {
                        if (DataHandlerThread.this.f22820g == null || DataHandlerThread.this.f22820g.getId() != j) {
                            return;
                        }
                        DataHandlerThread.this.f22820g = null;
                    }

                    @Override // com.jieli.jl_bt_ota.tool.DataHandler.ThreadStateListener
                    public void onStart(long j) {
                    }
                });
                this.f22820g = timerThread2;
                timerThread2.start();
            }
        }

        private ArrayList<DataInfo> b() {
            if (this.f22819f.size() <= 0) {
                return null;
            }
            ArrayList<DataInfo> arrayList = new ArrayList<>();
            for (DataInfo dataInfo : this.f22819f) {
                if (dataInfo.isSend()) {
                    arrayList.add(dataInfo);
                }
            }
            return arrayList;
        }

        private void e(DataInfo dataInfo) {
            byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(dataInfo.getBasePacket());
            if (bArrPackSendBasePacket == null) {
                JL_Log.i(DataHandler.f22811e, "send data :: pack data error.");
                d(dataInfo);
                return;
            }
            int iA = a(dataInfo.getDevice());
            JL_Log.i(DataHandler.f22811e, "send data : [" + CHexConver.byte2HexStr(bArrPackSendBasePacket) + "], sendMtu = " + iA);
            if (bArrPackSendBasePacket.length > iA + 8) {
                JL_Log.e(DataHandler.f22811e, "send data over communication mtu [" + iA + "] limit.");
                d(dataInfo);
                return;
            }
            boolean zSendDataToDevice = false;
            for (int i3 = 0; i3 < 3; i3++) {
                if (DataHandler.this.f22812a != null) {
                    zSendDataToDevice = DataHandler.this.f22812a.sendDataToDevice(DataHandler.this.f22812a.getConnectedDevice(), bArrPackSendBasePacket);
                }
                if (zSendDataToDevice) {
                    break;
                }
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            JL_Log.i(DataHandler.f22811e, "send ret : " + zSendDataToDevice);
            if (!zSendDataToDevice) {
                d(dataInfo);
                return;
            }
            if (dataInfo.getBasePacket().getHasResponse() == 1) {
                dataInfo.setSend(true);
                dataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                final CommandCallback callback = dataInfo.getCallback();
                if (callback != null) {
                    DataHandler.this.f22813b.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onCommandResponse(null);
                        }
                    });
                }
                this.f22818e.remove(dataInfo);
            }
        }

        private DataInfo d() {
            int i3 = 0;
            if (this.f22818e.size() > 0) {
                while (i3 < this.f22818e.size()) {
                    DataInfo dataInfo = this.f22818e.get(i3);
                    if (!dataInfo.isSend()) {
                        return dataInfo;
                    }
                    i3++;
                }
                return null;
            }
            if (this.f22819f.size() <= 0) {
                return null;
            }
            while (i3 < this.f22819f.size()) {
                DataInfo dataInfo2 = this.f22819f.get(i3);
                if (!dataInfo2.isSend()) {
                    return dataInfo2;
                }
                i3++;
            }
            return null;
        }

        private int a(BluetoothDevice bluetoothDevice) {
            return DataHandler.this.f22812a.getCommunicationMtu(bluetoothDevice);
        }

        private void b(DataInfo dataInfo) {
            CommandCallback callback = dataInfo.getCallback();
            DataHandler.this.f22812a.removeCacheCommand(dataInfo.getDevice(), dataInfo.getBasePacket());
            DataHandler.this.f22813b.post(new h(0, this, callback));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(BasePacket basePacket, CommandCallback commandCallback) {
            BaseError baseErrorBuildError = OTAError.buildError(12290);
            baseErrorBuildError.setOpCode(basePacket.getOpCode());
            if (commandCallback != null) {
                commandCallback.onErrCode(baseErrorBuildError);
            }
            DataHandler.this.f22812a.errorEventCallback(baseErrorBuildError);
        }

        private void c(DataInfo dataInfo) {
            if (dataInfo != null) {
                if (dataInfo.getType() == 1) {
                    ArrayList<BasePacket> arrayListFindPacketData = ParseHelper.findPacketData(dataInfo.getDevice(), b(dataInfo.getDevice()), dataInfo.getRecvData());
                    if (arrayListFindPacketData != null) {
                        ArrayList<BasePacket> arrayList = this.c;
                        if (arrayList != null && arrayList.size() != 0) {
                            this.c.addAll(arrayListFindPacketData);
                        } else {
                            this.c = arrayListFindPacketData;
                        }
                        int size = arrayListFindPacketData.size();
                        int i3 = 0;
                        while (i3 < size) {
                            BasePacket basePacket = arrayListFindPacketData.get(i3);
                            i3++;
                            JL_Log.d(DataHandler.f22811e, "-handlerQueue- opCode : " + basePacket.getOpCode());
                        }
                        f();
                        return;
                    }
                    JL_Log.e(DataHandler.f22811e, "-handlerQueue- findPacketData not found. ");
                    return;
                }
                if (dataInfo.getBasePacket() != null) {
                    if (dataInfo.getBasePacket().getHasResponse() == 1) {
                        if (this.f22819f.size() < 30) {
                            this.f22819f.add(dataInfo);
                            return;
                        } else {
                            JL_Log.i(DataHandler.f22811e, "-handlerQueue- haveResponseDataList is busy. ");
                            DataHandler.this.f22812a.errorEventCallback(OTAError.buildError(12291));
                            return;
                        }
                    }
                    if (this.f22818e.size() < 60) {
                        this.f22818e.add(dataInfo);
                    } else {
                        JL_Log.i(DataHandler.f22811e, "-handlerQueue- noResponseDataList is busy. ");
                        DataHandler.this.f22812a.errorEventCallback(OTAError.buildError(12291));
                    }
                }
            }
        }

        private boolean a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f22817d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                f();
            }
            return zOffer;
        }

        private void a() {
            ArrayList<BasePacket> arrayList = new ArrayList<>();
            ArrayList<BasePacket> arrayList2 = this.c;
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList(this.c);
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList5.get(i3);
                    i3++;
                    BasePacket basePacket = (BasePacket) obj;
                    byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(basePacket);
                    if (bArrPackSendBasePacket != null) {
                        if (DataHandler.this.f22812a != null) {
                            DataHandler.this.f22812a.receiveDataFromDevice(DataHandler.this.f22812a.getConnectedDevice(), bArrPackSendBasePacket);
                        }
                        if (basePacket.getType() == 1) {
                            arrayList3.add(basePacket);
                        } else {
                            arrayList.add(basePacket);
                        }
                    } else {
                        arrayList4.add(basePacket);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    this.c.removeAll(arrayList3);
                }
                if (arrayList4.size() > 0) {
                    this.c.removeAll(arrayList4);
                }
                a(arrayList);
                return;
            }
            a((ArrayList<BasePacket>) null);
        }

        private void a(ArrayList<BasePacket> arrayList) {
            String str;
            int i3;
            if (this.f22819f.size() > 0) {
                ArrayList<DataInfo> arrayListB = b();
                StringBuilder sb2 = new StringBuilder("-checkHaveResponseList- waitList size : ");
                sb2.append(arrayListB == null ? 0 : arrayListB.size());
                JL_Log.w(DataHandler.f22811e, sb2.toString());
                if (arrayListB == null || arrayListB.size() <= 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                String str2 = ", data : ";
                if (arrayList == null || arrayList.size() <= 0) {
                    str = ", data : ";
                } else {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        int i11 = i10 + 1;
                        final BasePacket basePacket = arrayList.get(i10);
                        JL_Log.w(DataHandler.f22811e, "-checkHaveResponseList- opCode : " + basePacket.getOpCode() + ", sn : " + basePacket.getOpCodeSn());
                        int size2 = arrayListB.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size2) {
                                i3 = size;
                                break;
                            }
                            DataInfo dataInfo = arrayListB.get(i12);
                            int i13 = i12 + 1;
                            final DataInfo dataInfo2 = dataInfo;
                            final BasePacket basePacket2 = dataInfo2.getBasePacket();
                            if (basePacket2 != null) {
                                JL_Log.w(DataHandler.f22811e, "-checkHaveResponseList- packet opCode : " + basePacket2.getOpCode() + ", packet sn : " + basePacket2.getOpCodeSn());
                            }
                            if (basePacket2 != null && basePacket2.getOpCode() == basePacket.getOpCode() && basePacket2.getOpCodeSn() == basePacket.getOpCodeSn()) {
                                JL_Log.w(DataHandler.f22811e, "-checkHaveResponseList- callback");
                                int i14 = size;
                                final CommandCallback callback = dataInfo2.getCallback();
                                i3 = i14;
                                DataHandler.this.f22813b.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f22884a.a(callback, basePacket, dataInfo2, basePacket2);
                                    }
                                });
                                arrayList2.add(basePacket);
                                arrayList3.add(dataInfo2);
                                break;
                            }
                            int i15 = size;
                            if (dataInfo2.getTimeoutMs() < 500) {
                                dataInfo2.setTimeoutMs(500);
                            }
                            String str3 = str2;
                            if (timeInMillis - dataInfo2.getSendTime() > dataInfo2.getTimeoutMs()) {
                                int reSendCount = dataInfo2.getReSendCount();
                                JL_Log.e(DataHandler.f22811e, "wait for response timeout !!! reSend count : " + reSendCount + str3 + dataInfo2);
                                if (reSendCount >= 3) {
                                    JL_Log.e(DataHandler.f22811e, "retry count over time, callbackTimeOutError.");
                                    b(dataInfo2);
                                    arrayList2.add(basePacket);
                                    arrayList3.add(dataInfo2);
                                } else {
                                    dataInfo2.setReSendCount(reSendCount + 1);
                                    dataInfo2.setSend(false);
                                }
                            }
                            str2 = str3;
                            size = i15;
                            i12 = i13;
                        }
                        str2 = str2;
                        i10 = i11;
                        size = i3;
                    }
                    str = str2;
                    if (arrayList2.size() > 0 && this.c != null) {
                        arrayList.removeAll(arrayList2);
                        this.c.removeAll(arrayList2);
                    }
                    if (arrayList.size() > 0 && this.c != null) {
                        JL_Log.e(DataHandler.f22811e, "-checkHaveResponseList- remove unused response.");
                        this.c.removeAll(arrayList);
                    }
                    if (arrayList3.size() > 0) {
                        this.f22819f.removeAll(arrayList3);
                        arrayList3.clear();
                        arrayListB = b();
                    }
                }
                if (arrayListB == null || arrayListB.size() <= 0) {
                    return;
                }
                int size3 = arrayListB.size();
                int i16 = 0;
                while (i16 < size3) {
                    DataInfo dataInfo3 = arrayListB.get(i16);
                    i16++;
                    DataInfo dataInfo4 = dataInfo3;
                    if (dataInfo4.getTimeoutMs() < 500) {
                        dataInfo4.setTimeoutMs(500);
                    }
                    if (timeInMillis - dataInfo4.getSendTime() > dataInfo4.getTimeoutMs()) {
                        int reSendCount2 = dataInfo4.getReSendCount();
                        JL_Log.e(DataHandler.f22811e, "wait for response timeout 222222 !!! reSend count : " + reSendCount2 + str + dataInfo4);
                        if (reSendCount2 >= 3) {
                            JL_Log.e(DataHandler.f22811e, "retry count over time 222222, callbackTimeOutError.");
                            b(dataInfo4);
                            arrayList3.add(dataInfo4);
                        } else {
                            dataInfo4.setReSendCount(reSendCount2 + 1);
                            dataInfo4.setSend(false);
                        }
                    }
                }
                if (arrayList3.size() > 0) {
                    this.f22819f.removeAll(arrayList3);
                    return;
                }
                return;
            }
            if (arrayList == null || arrayList.size() <= 0 || this.c == null) {
                return;
            }
            JL_Log.e(DataHandler.f22811e, "-checkHaveResponseList- 22222 remove unused response.");
            this.c.removeAll(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(CommandCallback commandCallback, BasePacket basePacket, DataInfo dataInfo, BasePacket basePacket2) {
            if (commandCallback != null) {
                CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket, DataHandler.this.f22812a.getCacheCommand(dataInfo.getDevice(), basePacket));
                if (commandBaseConvert2Command == null) {
                    commandCallback.onErrCode(OTAError.buildError(12293));
                } else {
                    commandCallback.onCommandResponse(commandBaseConvert2Command);
                }
            }
            DataHandler.this.f22812a.removeCacheCommand(dataInfo.getDevice(), basePacket2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(CommandCallback commandCallback) {
            BaseError baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_SEND_TIMEOUT);
            if (commandCallback != null) {
                commandCallback.onErrCode(baseErrorBuildError);
            }
            DataHandler.this.f22812a.errorEventCallback(baseErrorBuildError);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ThreadStateListener {
        void onFinish(long j);

        void onStart(long j);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f22823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f22824b;
        private final ThreadStateListener c;

        public TimerThread(long j, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f22823a = j;
            this.c = threadStateListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f22824b) {
                try {
                    Thread.sleep(this.f22823a);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                if (DataHandler.this.f22814d == null) {
                    break;
                } else {
                    DataHandler.this.f22814d.f();
                }
            }
            this.f22824b = false;
            JL_Log.w(DataHandler.f22811e, "TimerThread is end....name : " + getName());
            ThreadStateListener threadStateListener = this.c;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f22824b = true;
            super.start();
            JL_Log.w(DataHandler.f22811e, "TimerThread is start....name : " + getName());
            ThreadStateListener threadStateListener = this.c;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }

        public synchronized void a() {
            this.f22824b = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class WorkThread extends HandlerThread implements Handler.Callback {
        private static final int c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f22826d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f22827a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f22827a == null) {
                this.f22827a = new Handler(getLooper(), this);
            }
            return this.f22827a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                DataInfo dataInfo = (DataInfo) message.obj;
                if (DataHandler.this.f22814d == null) {
                    return false;
                }
                DataHandler.this.f22814d.tryToAddSendData(dataInfo);
                return false;
            }
            if (i3 != 2) {
                return false;
            }
            DataInfo dataInfo2 = (DataInfo) message.obj;
            if (DataHandler.this.f22814d == null || dataInfo2 == null) {
                return false;
            }
            DataHandler.this.f22814d.tryToAddRecvData(dataInfo2);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f22827a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            if (this.f22827a == null) {
                this.f22827a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f22827a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = dataInfo;
            this.f22827a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            if (this.f22827a == null) {
                this.f22827a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f22827a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = dataInfo;
            this.f22827a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandler(BluetoothOTAManager bluetoothOTAManager) {
        this.f22812a = bluetoothOTAManager;
        a();
    }

    private void d() {
        WorkThread workThread = this.c;
        if (workThread != null) {
            workThread.quitSafely();
            this.c = null;
        }
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addRecvData(DataInfo dataInfo) {
        if (this.c == null) {
            a();
        }
        this.c.tryToAddRecvData(dataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addSendData(DataInfo dataInfo) {
        if (this.c == null) {
            a();
        }
        this.c.tryToAddSendData(dataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void release() {
        JL_Log.e(f22811e, "-release-");
        c();
    }

    private void b() {
        if (this.c == null) {
            this.c = new WorkThread("Work_Thread");
        }
        this.c.start();
    }

    private void c() {
        DataHandlerThread dataHandlerThread = this.f22814d;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        d();
    }

    private void a() {
        if (this.f22814d == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f22814d = dataHandlerThread;
            dataHandlerThread.start();
            b();
        }
    }
}
