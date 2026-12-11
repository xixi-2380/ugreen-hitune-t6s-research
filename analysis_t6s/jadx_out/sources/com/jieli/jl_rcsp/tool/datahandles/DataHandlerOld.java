package com.jieli.jl_rcsp.tool.datahandles;

import D4.t;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.impl.e;
import com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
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
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DataHandlerOld implements DataHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23398g = "jl_rcsp";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothProxy f23399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f23400b;
    public WorkThread c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DataHandlerThread f23401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile byte[] f23402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f23403f = 0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f23404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f23405b;
        public final List<DataInfo> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedBlockingQueue<DataInfo> f23406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<DataInfo> f23407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<DataInfo> f23408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TimerThread f23409g;

        public DataHandlerThread() {
            super("DataHandlerThread");
            this.c = Collections.synchronizedList(new ArrayList());
            this.f23406d = new LinkedBlockingQueue<>();
            this.f23407e = Collections.synchronizedList(new ArrayList());
            this.f23408f = Collections.synchronizedList(new ArrayList());
        }

        public final DataInfo c(DataInfo dataInfo) {
            BasePacket basePacket = dataInfo.getBasePacket();
            if (basePacket == null) {
                return null;
            }
            for (DataInfo dataInfo2 : new ArrayList(this.f23408f)) {
                BasePacket basePacket2 = dataInfo2.getBasePacket();
                if (basePacket2 != null && basePacket.getOpCode() == basePacket2.getOpCode() && basePacket.getOpCodeSn() == basePacket2.getOpCodeSn() && RcspUtil.deviceEquals(dataInfo.getDevice(), dataInfo2.getDevice())) {
                    return dataInfo2;
                }
            }
            return null;
        }

        public final void d() {
            b();
            DataInfo dataInfoE = e();
            if (dataInfoE != null) {
                f(dataInfoE);
            } else if (this.f23408f.isEmpty() && this.f23407e.isEmpty()) {
                f();
            } else {
                a(500);
            }
        }

        public final void e(DataInfo dataInfo) {
            BasePacket basePacket = dataInfo.getBasePacket();
            if (basePacket == null) {
                return;
            }
            if (basePacket.getHasResponse() == 1) {
                this.f23408f.remove(dataInfo);
            } else {
                this.f23407e.remove(dataInfo);
            }
            DataHandlerOld.this.a(dataInfo, new BaseError(12288).setOpCode(basePacket.getOpCode()));
        }

        public final void f() {
            TimerThread timerThread = this.f23409g;
            if (timerThread == null || !timerThread.f23413b) {
                return;
            }
            JL_Log.i("jl_rcsp", "stopTimer", "");
            this.f23409g.a();
        }

        public final void g() {
            if (this.f23405b) {
                synchronized (this.f23406d) {
                    this.f23406d.notify();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f23406d) {
                while (this.f23404a) {
                    if (this.f23406d.isEmpty()) {
                        this.f23405b = true;
                        d();
                        try {
                            this.f23406d.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.f23405b = false;
                        d(this.f23406d.poll());
                        d();
                    }
                }
            }
            this.f23407e.clear();
            this.f23408f.clear();
            this.f23406d.clear();
            this.f23404a = false;
            f();
            DataHandlerOld.this.f23401d = null;
            JL_Log.e("jl_rcsp", "DataHandlerThread", "exit");
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f23404a = true;
            super.start();
            JL_Log.i("jl_rcsp", "DataHandlerThread", "start");
        }

        public void stopThread() {
            JL_Log.w("jl_rcsp", "DataHandlerThread", "stopThread");
            this.f23404a = false;
            g();
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            JL_Log.d("jl_rcsp", "tryToAddRecvData", a(dataInfo) + ", isWaiting : " + this.f23405b);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            JL_Log.d("jl_rcsp", "tryToAddSendData", a(dataInfo) + ", isWaiting : " + this.f23405b);
        }

        public final void b() {
            if (!this.c.isEmpty()) {
                JL_Log.d("jl_rcsp", "checkResponseListModify", "start --> size = " + this.c.size());
                ArrayList<DataInfo> arrayList = new ArrayList(this.c);
                this.c.clear();
                for (DataInfo dataInfo : arrayList) {
                    BasePacket basePacket = dataInfo.getBasePacket();
                    JL_Log.d("jl_rcsp", "checkResponseListModify", "Receive command --> " + dataInfo);
                    if (basePacket != null) {
                        if (basePacket.getType() == 1) {
                            DataHandlerOld.this.f23399a.receiveDataFromDevice(dataInfo.getDevice(), basePacket);
                        } else {
                            DataInfo dataInfoC = c(dataInfo);
                            JL_Log.i("jl_rcsp", "checkResponseListModify", "Cache Command --> size = " + this.f23408f.size() + "\t" + dataInfoC);
                            if (dataInfoC == null) {
                                JL_Log.w("jl_rcsp", "checkResponseListModify", "No cached command found.");
                            } else {
                                this.f23408f.remove(dataInfoC);
                                CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(dataInfoC.getDevice(), basePacket);
                                if (commandBaseConvert2Command == null) {
                                    BaseError baseError = new BaseError(12289);
                                    baseError.setOpCode(basePacket.getOpCode());
                                    DataHandlerOld.this.a(dataInfoC, baseError);
                                } else {
                                    DataHandlerOld.this.f23399a.receiveDataFromDevice(dataInfo.getDevice(), basePacket);
                                    DataHandlerOld.this.a(dataInfoC, commandBaseConvert2Command);
                                }
                                CommandHelper.getInstance().removeCommandBase(dataInfoC.getDevice(), basePacket);
                            }
                        }
                    }
                }
            }
            if (!this.f23408f.isEmpty()) {
                for (DataInfo dataInfo2 : new ArrayList(this.f23408f)) {
                    if (dataInfo2.isSend()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - dataInfo2.getSendTime();
                        if (dataInfo2.getTimeoutMs() < 500) {
                            dataInfo2.setTimeoutMs(500);
                        }
                        if (jCurrentTimeMillis >= dataInfo2.getTimeoutMs()) {
                            if (dataInfo2.getReSendCount() > 3) {
                                JL_Log.e("jl_rcsp", "checkResponseListModify", "Command timeout --> " + dataInfo2);
                                b(dataInfo2);
                                this.f23408f.remove(dataInfo2);
                            } else {
                                dataInfo2.setReSendCount(dataInfo2.getReSendCount() + 1);
                                dataInfo2.setSend(false);
                            }
                        }
                    }
                }
            }
            JL_Log.d("jl_rcsp", "checkResponseListModify", "end --> size = " + this.c.size());
        }

        public final void a(int i3) {
            TimerThread timerThread = this.f23409g;
            if (timerThread != null) {
                if (timerThread.f23413b) {
                    return;
                }
                this.f23409g.f23413b = true;
            } else {
                TimerThread timerThread2 = DataHandlerOld.this.new TimerThread(i3, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.tool.datahandles.DataHandlerOld.DataHandlerThread.1
                    @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                    public void onFinish(long j) {
                        if (DataHandlerThread.this.f23409g == null || DataHandlerThread.this.f23409g.getId() != j) {
                            return;
                        }
                        DataHandlerThread.this.f23409g = null;
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                    public void onStart(long j) {
                    }
                });
                this.f23409g = timerThread2;
                timerThread2.start();
            }
        }

        public final void f(DataInfo dataInfo) {
            if (dataInfo == null) {
                return;
            }
            byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(dataInfo.getBasePacket());
            if (bArrPackSendBasePacket == null) {
                JL_Log.i("jl_rcsp", "sendData", "pack data error.");
                e(dataInfo);
                return;
            }
            JL_Log.v("jl_rcsp", "sendData", "[" + CHexConver.byte2HexStr(bArrPackSendBasePacket) + "]");
            if (bArrPackSendBasePacket.length > DataHandlerOld.b(dataInfo.getDevice()) + 8) {
                JL_Log.e("jl_rcsp", "sendData", "Data over communication mtu [" + DataHandlerOld.b(dataInfo.getDevice()) + "] limit.");
                e(dataInfo);
                return;
            }
            boolean zSendDataToDevice = false;
            for (int i3 = 0; i3 < 3 && !(zSendDataToDevice = DataHandlerOld.this.f23399a.sendDataToDevice(dataInfo.getDevice(), bArrPackSendBasePacket)); i3++) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            JL_Log.i("jl_rcsp", "sendData", "" + zSendDataToDevice);
            if (!zSendDataToDevice) {
                e(dataInfo);
            } else if (dataInfo.getBasePacket().getHasResponse() != 1) {
                DataHandlerOld.this.a(dataInfo, ParseHelper.convert2Command(dataInfo.getDevice(), dataInfo.getBasePacket()));
                this.f23407e.remove(dataInfo);
            } else {
                dataInfo.setSend(true);
                dataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            }
        }

        public final DataInfo e() {
            int i3 = 0;
            if (!this.f23407e.isEmpty()) {
                while (i3 < this.f23407e.size()) {
                    DataInfo dataInfo = this.f23407e.get(i3);
                    if (!dataInfo.isSend()) {
                        return dataInfo;
                    }
                    i3++;
                }
                return null;
            }
            if (this.f23408f.isEmpty()) {
                return null;
            }
            while (i3 < this.f23408f.size()) {
                DataInfo dataInfo2 = this.f23408f.get(i3);
                if (!dataInfo2.isSend()) {
                    return dataInfo2;
                }
                i3++;
            }
            return null;
        }

        public final ArrayList<DataInfo> c() {
            if (this.f23408f.isEmpty()) {
                return null;
            }
            ArrayList<DataInfo> arrayList = new ArrayList<>();
            for (DataInfo dataInfo : this.f23408f) {
                if (dataInfo.isSend()) {
                    arrayList.add(dataInfo);
                }
            }
            return arrayList;
        }

        public final void d(DataInfo dataInfo) {
            if (dataInfo != null) {
                if (dataInfo.getType() == 1) {
                    ArrayList<BasePacket> arrayListFindPacketData = DataHandlerOld.this.findPacketData(dataInfo.getDevice(), dataInfo.getRecvData());
                    if (arrayListFindPacketData != null) {
                        ArrayList arrayList = new ArrayList();
                        for (BasePacket basePacket : arrayListFindPacketData) {
                            JL_Log.d("jl_rcsp", "handlerQueue", "opCode : " + basePacket.getOpCode());
                            arrayList.add(new DataInfo().setType(1).setDevice(dataInfo.getDevice()).setBasePacket(basePacket));
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        this.c.addAll(arrayList);
                        g();
                        return;
                    }
                    JL_Log.e("jl_rcsp", "handlerQueue", "findPacketData not found. ");
                    return;
                }
                if (dataInfo.getBasePacket() != null) {
                    if (dataInfo.getBasePacket().getHasResponse() == 1) {
                        if (this.f23408f.size() < 30) {
                            this.f23408f.add(dataInfo);
                            return;
                        } else {
                            JL_Log.i("jl_rcsp", "handlerQueue", "haveResponseDataList is busy. ");
                            DataHandlerOld.this.f23399a.callbackErrorEvent(new BaseError(12291));
                            return;
                        }
                    }
                    if (this.f23407e.size() < 60) {
                        this.f23407e.add(dataInfo);
                    } else {
                        JL_Log.i("jl_rcsp", "handlerQueue", "noResponseDataList is busy. ");
                        DataHandlerOld.this.f23399a.callbackErrorEvent(new BaseError(12291));
                    }
                }
            }
        }

        public final boolean a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f23406d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                g();
            }
            return zOffer;
        }

        @Deprecated
        public final void a() {
            ArrayList<DataInfo> arrayList = new ArrayList<>();
            if (!this.c.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (DataInfo dataInfo : new ArrayList(this.c)) {
                    BasePacket basePacket = dataInfo.getBasePacket();
                    if (basePacket != null) {
                        DataHandlerOld.this.f23399a.receiveDataFromDevice(dataInfo.getDevice(), basePacket);
                        if (basePacket.getType() == 1) {
                            arrayList2.add(dataInfo);
                        } else {
                            arrayList.add(dataInfo);
                        }
                    } else {
                        arrayList3.add(dataInfo);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    this.c.removeAll(arrayList2);
                }
                if (!arrayList3.isEmpty()) {
                    this.c.removeAll(arrayList3);
                }
                a(arrayList);
                return;
            }
            a((ArrayList<DataInfo>) null);
        }

        @Deprecated
        public final void a(ArrayList<DataInfo> arrayList) {
            ArrayList<DataInfo> arrayList2;
            long j;
            ArrayList<DataInfo> arrayListC;
            if (!this.f23408f.isEmpty()) {
                ArrayList<DataInfo> arrayListC2 = c();
                StringBuilder sb2 = new StringBuilder("waitList size : ");
                sb2.append(arrayListC2 == null ? 0 : arrayListC2.size());
                JL_Log.i("jl_rcsp", "checkHaveResponseList", sb2.toString());
                if (arrayListC2 == null || arrayListC2.isEmpty()) {
                    return;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                long jA = DataHandlerOld.this.a();
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (DataInfo dataInfo : arrayList) {
                        final BasePacket basePacket = dataInfo.getBasePacket();
                        if (basePacket != null) {
                            JL_Log.d("jl_rcsp", "checkHaveResponseList", "opCode : " + basePacket.getOpCode() + ", sn : " + basePacket.getOpCodeSn() + ", device : " + dataInfo.getDevice());
                            Iterator<DataInfo> it = arrayListC2.iterator();
                            while (it.hasNext()) {
                                final DataInfo next = it.next();
                                final BasePacket basePacket2 = next.getBasePacket();
                                ArrayList<DataInfo> arrayList5 = arrayListC2;
                                if (basePacket2 != null) {
                                    JL_Log.i("jl_rcsp", "checkHaveResponseList", "packet opCode : " + basePacket2.getOpCode() + ", packet sn : " + basePacket2.getOpCodeSn());
                                }
                                if (basePacket2 != null && basePacket2.getOpCode() == basePacket.getOpCode() && basePacket2.getOpCodeSn() == basePacket.getOpCodeSn() && RcspUtil.deviceEquals(next.getDevice(), dataInfo.getDevice())) {
                                    JL_Log.w("jl_rcsp", "checkHaveResponseList", "callback");
                                    DataHandlerOld.this.f23400b.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.c
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f23422a.a(next, basePacket, basePacket2);
                                        }
                                    });
                                    arrayList3.add(dataInfo);
                                    arrayList4.add(next);
                                    arrayListC2 = arrayList5;
                                    break;
                                }
                                if (next.getTimeoutMs() < 500) {
                                    next.setTimeoutMs(500);
                                }
                                long j2 = jA;
                                if (jA - next.getSendTime() > next.getTimeoutMs()) {
                                    int reSendCount = next.getReSendCount();
                                    JL_Log.e("jl_rcsp", "checkHaveResponseList", "wait for response timeout !!! reSend count : " + reSendCount + ", data : " + next);
                                    if (reSendCount >= 3) {
                                        JL_Log.e("jl_rcsp", "checkHaveResponseList", "retry count over time, callbackTimeOutError.");
                                        b(next);
                                        arrayList3.add(dataInfo);
                                        arrayList4.add(next);
                                    } else {
                                        next.setReSendCount(reSendCount + 1);
                                        next.setSend(false);
                                    }
                                }
                                arrayListC2 = arrayList5;
                                it = it;
                                jA = j2;
                            }
                        }
                    }
                    arrayList2 = arrayListC2;
                    j = jA;
                    if (!arrayList3.isEmpty()) {
                        arrayList.removeAll(arrayList3);
                        this.c.removeAll(arrayList3);
                    }
                    if (!arrayList.isEmpty()) {
                        JL_Log.e("jl_rcsp", "checkHaveResponseList", "remove unused response.");
                        this.c.removeAll(arrayList);
                    }
                    if (!arrayList4.isEmpty()) {
                        this.f23408f.removeAll(arrayList4);
                        arrayList4.clear();
                        arrayListC = c();
                    }
                    if (arrayListC != null || arrayListC.isEmpty()) {
                        return;
                    }
                    for (DataInfo dataInfo2 : arrayListC) {
                        if (dataInfo2.getTimeoutMs() < 500) {
                            dataInfo2.setTimeoutMs(500);
                        }
                        if (j - dataInfo2.getSendTime() > dataInfo2.getTimeoutMs()) {
                            int reSendCount2 = dataInfo2.getReSendCount();
                            JL_Log.e("jl_rcsp", "checkHaveResponseList", "wait for response timeout 222222 !!! reSend count : " + reSendCount2 + ", data : " + dataInfo2);
                            if (reSendCount2 >= 3) {
                                JL_Log.e("jl_rcsp", "checkHaveResponseList", "retry count over time 222222, callbackTimeOutError.");
                                b(dataInfo2);
                                arrayList4.add(dataInfo2);
                            } else {
                                dataInfo2.setReSendCount(reSendCount2 + 1);
                                dataInfo2.setSend(false);
                            }
                        }
                    }
                    if (arrayList4.isEmpty()) {
                        return;
                    }
                    this.f23408f.removeAll(arrayList4);
                    return;
                }
                arrayList2 = arrayListC2;
                j = jA;
                arrayListC = arrayList2;
                if (arrayListC != null) {
                    return;
                } else {
                    return;
                }
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            JL_Log.e("jl_rcsp", "checkHaveResponseList", "22222 remove unused response.");
            this.c.removeAll(arrayList);
        }

        public final void b(DataInfo dataInfo) {
            CommandHelper.getInstance().removeCommandBase(dataInfo.getDevice(), dataInfo.getBasePacket());
            BaseError baseError = new BaseError(12290);
            if (dataInfo.getBasePacket() != null) {
                baseError.setOpCode(dataInfo.getBasePacket().getOpCode());
            }
            DataHandlerOld.this.a(dataInfo, baseError);
        }

        public final /* synthetic */ void a(DataInfo dataInfo, BasePacket basePacket, BasePacket basePacket2) {
            CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(dataInfo.getDevice(), basePacket);
            if (commandBaseConvert2Command != null) {
                DataHandlerOld.this.a(dataInfo, commandBaseConvert2Command);
            } else {
                BaseError baseError = new BaseError(12289);
                baseError.setOpCode(basePacket.getOpCode());
                DataHandlerOld.this.a(dataInfo, baseError);
            }
            CommandHelper.getInstance().removeCommandBase(dataInfo.getDevice(), basePacket2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f23413b;
        public final ThreadStateListener c;

        public TimerThread(long j, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f23412a = j;
            this.c = threadStateListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f23413b) {
                try {
                    Thread.sleep(this.f23412a);
                    if (DataHandlerOld.this.f23401d == null) {
                        break;
                    } else {
                        DataHandlerOld.this.f23401d.g();
                    }
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            this.f23413b = false;
            JL_Log.w("jl_rcsp", "TimerThread", "end. thread id : " + getId());
            ThreadStateListener threadStateListener = this.c;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f23413b = true;
            super.start();
            JL_Log.w("jl_rcsp", "TimerThread", "start. thread id : " + getId());
            ThreadStateListener threadStateListener = this.c;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }

        public synchronized void a() {
            this.f23413b = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class WorkThread extends HandlerThread implements Handler.Callback {
        public static final int c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f23415d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Handler f23416a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f23416a == null) {
                this.f23416a = new Handler(getLooper(), this);
            }
            return this.f23416a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null) {
                return false;
            }
            int i3 = message.what;
            if (i3 == 1) {
                DataInfo dataInfo = (DataInfo) message.obj;
                if (DataHandlerOld.this.f23401d != null) {
                    DataHandlerOld.this.f23401d.tryToAddSendData(dataInfo);
                }
            } else if (i3 == 2) {
                DataInfo dataInfo2 = (DataInfo) message.obj;
                if (DataHandlerOld.this.f23401d != null && dataInfo2 != null) {
                    DataHandlerOld.this.f23401d.tryToAddRecvData(dataInfo2);
                }
            }
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f23416a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            if (this.f23416a == null) {
                this.f23416a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f23416a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = dataInfo;
            this.f23416a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            if (this.f23416a == null) {
                this.f23416a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f23416a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = dataInfo;
            this.f23416a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandlerOld(IBluetoothProxy iBluetoothProxy) {
        if (iBluetoothProxy == null) {
            throw new NullPointerException("IBluetoothProxy can not be null.");
        }
        this.f23399a = iBluetoothProxy;
        this.f23400b = new Handler(Looper.getMainLooper());
        b();
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addRecvData(DataInfo dataInfo) {
        if (this.c == null) {
            b();
        }
        WorkThread workThread = this.c;
        if (workThread != null) {
            workThread.tryToAddRecvData(dataInfo);
        }
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addSendData(DataInfo dataInfo) {
        if (this.c == null) {
            b();
        }
        WorkThread workThread = this.c;
        if (workThread != null) {
            workThread.tryToAddSendData(dataInfo);
        }
    }

    public final void e() {
        WorkThread workThread = this.c;
        if (workThread != null) {
            workThread.quitSafely();
            this.c = null;
        }
    }

    public ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ArrayList<BasePacket> arrayList;
        byte[] bArr2;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            if (this.f23403f > 0) {
                bArr2 = new byte[this.f23403f + length];
                System.arraycopy(this.f23402e, 0, bArr2, 0, this.f23403f);
                System.arraycopy(bArr, 0, bArr2, this.f23403f, length);
                length += this.f23403f;
                this.f23403f = 0;
            } else {
                bArr2 = (byte[]) bArr.clone();
            }
            arrayList = new ArrayList<>();
            int i3 = 0;
            int i10 = -1;
            while (i3 < length) {
                for (int i11 = i3; i11 < length; i11++) {
                    if (bArr2[i11] == -2) {
                        int i12 = i11 + 1;
                        if (i12 >= length) {
                            a(bArr2, i11, length - i11);
                            break;
                        }
                        if (bArr2[i12] == -36) {
                            int i13 = i11 + 2;
                            if (i13 >= length) {
                                a(bArr2, i11, length - i11);
                                break;
                            }
                            if (bArr2[i13] == -70) {
                                int i14 = i11 + 3;
                                if (i14 >= length) {
                                    a(bArr2, i11, length - i11);
                                    break;
                                }
                                i10 = i14;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (i10 <= 0) {
                    JL_Log.w("jl_rcsp", "findPacketData", "No header data found.");
                    break;
                }
                int i15 = i10 + 4;
                if (i15 <= length) {
                    byte[] bArr3 = new byte[2];
                    System.arraycopy(bArr2, i10 + 2, bArr3, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr3[0], bArr3[1]);
                    if (iBytesToInt > c(bluetoothDevice)) {
                        JL_Log.e("jl_rcsp", "findPacketData", RcspUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(c(bluetoothDevice))));
                        i3 += i10;
                    } else {
                        int i16 = i15 + iBytesToInt;
                        int i17 = i16 + 1;
                        if (i17 > length) {
                            int i18 = i10 - 3;
                            a(bArr2, i18, length - i18);
                        } else if (bArr2[i16] == -17) {
                            int i19 = iBytesToInt + 4;
                            byte[] bArr4 = new byte[i19];
                            System.arraycopy(bArr2, i10, bArr4, 0, i19);
                            BasePacket basePacketA = a(bluetoothDevice, bArr4);
                            if (basePacketA != null) {
                                arrayList.add(basePacketA);
                            }
                            if (i17 == length) {
                                break;
                            }
                            i10 = -1;
                            i3 = i17;
                        } else {
                            i3++;
                        }
                    }
                } else {
                    int i20 = i10 - 3;
                    a(bArr2, i20, length - i20);
                }
                i3 = length;
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void release() {
        JL_Log.i("jl_rcsp", "release", "=====>>>");
        CommandHelper.getInstance().release();
        d();
    }

    public final void b() {
        if (this.f23401d == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f23401d = dataHandlerThread;
            dataHandlerThread.start();
            c();
        }
    }

    public final void c() {
        if (this.c == null) {
            this.c = new WorkThread("Work_Thread");
        }
        this.c.start();
    }

    public final void d() {
        DataHandlerThread dataHandlerThread = this.f23401d;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        e();
    }

    public static int c(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxReceiveMtu(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }

    public final void a(byte[] bArr, int i3, int i10) {
        if (bArr == null || bArr.length <= 0 || i3 < 0 || i10 <= 0 || i3 + i10 > bArr.length) {
            return;
        }
        this.f23402e = new byte[i10];
        System.arraycopy(bArr, i3, this.f23402e, 0, i10);
        this.f23403f = i10;
    }

    public final /* synthetic */ void b(DataInfo dataInfo, BaseError baseError) {
        if (dataInfo.getRcspCmdCallback() != null) {
            dataInfo.getRcspCmdCallback().onErrCode(dataInfo.getDevice(), baseError);
        }
        this.f23399a.callbackErrorEvent(baseError);
    }

    public static BasePacket a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, 2, bArr2, 0, 2);
        int iBytesToInt = CHexConver.bytesToInt(bArr2[0], bArr2[1]);
        BasePacket basePacket = new BasePacket();
        int i3 = 7;
        int iByteToInt2 = CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                byte[] bArr3 = new byte[1];
                System.arraycopy(bArr, 4, bArr3, 0, 1);
                basePacket.setStatus(CHexConver.byteToInt(bArr3[0]));
                byte[] bArr4 = new byte[1];
                System.arraycopy(bArr, 5, bArr4, 0, 1);
                basePacket.setOpCodeSn(CHexConver.byteToInt(bArr4[0]));
                if (iByteToInt == 1) {
                    byte[] bArr5 = new byte[1];
                    System.arraycopy(bArr, 6, bArr5, 0, 1);
                    basePacket.setXmOpCode(CHexConver.byteToInt(bArr5[0]));
                } else {
                    i3 = 6;
                }
            } else {
                byte[] bArr6 = new byte[1];
                System.arraycopy(bArr, 4, bArr6, 0, 1);
                basePacket.setOpCodeSn(CHexConver.byteToInt(bArr6[0]));
                if (iByteToInt == 1) {
                    byte[] bArr7 = new byte[1];
                    System.arraycopy(bArr, 5, bArr7, 0, 1);
                    basePacket.setXmOpCode(CHexConver.byteToInt(bArr7[0]));
                    i3 = 6;
                } else {
                    i3 = 5;
                }
            }
            int i10 = iBytesToInt - (i3 - 4);
            byte[] bArr8 = new byte[i10];
            System.arraycopy(bArr, i3, bArr8, 0, i10);
            basePacket.setParamData(bArr8);
            JL_Log.d("jl_rcsp", "parsePacketData", RcspUtil.formatString("packet type : %d, opCode : %d, sn :%d, device : %s", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn()), bluetoothDevice));
        }
        return basePacket;
    }

    public static /* synthetic */ void b(DataInfo dataInfo, CommandBase commandBase) {
        if (dataInfo.getRcspCmdCallback() != null) {
            dataInfo.getRcspCmdCallback().onCommandResponse(dataInfo.getDevice(), commandBase);
        }
    }

    public final long a() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public final void a(DataInfo dataInfo, BaseError baseError) {
        if (dataInfo == null || baseError == null) {
            return;
        }
        this.f23400b.post(new t(14, this, dataInfo, baseError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(DataInfo dataInfo, CommandBase commandBase) {
        if (dataInfo == null) {
            return;
        }
        this.f23400b.post(new e(3, dataInfo, commandBase));
    }
}
