package com.realsil.sdk.bbpro.internal;

import android.content.Context;
import com.realsil.sdk.bbpro.BumblebeeCallback;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p254u6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ModelClient<MCB extends ModelClientCallback> {
    public static boolean DBG = true;
    public static final int STATUS_SUCCESS = 0;
    public static boolean TDBG = false;
    public static boolean VDBG = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseConnectionManager f25546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ThreadPoolExecutor f25547b;
    public ConcurrentMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BumblebeeCallback f25548d;
    public String deviceAddress;
    public List<MCB> mCallbacks;
    public Context mContext;
    public static final UUID UUID_QUERY_LISTENING_MODE_INFO = b.b(256);
    public static final UUID UUID_TTS_REGISTER_MODEL = b.b(257);
    public static final UUID UUID_EQ_QUERY_BASIC_INFO = b.b(258);
    public static final UUID UUID_QUERY_BUD_INFO = b.b(259);
    public static final UUID UUID_IC_AUTHENTICATION = b.b(260);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends BumblebeeCallback {
        public a() {
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onAckReceived(Peripheral peripheral, AckPacket ackPacket) {
            super.onAckReceived(peripheral, ackPacket);
            ModelClient.this.processAckPacket(ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i3) {
            super.onConnectionStateChanged(peripheral, i3);
            ModelClient.this.processConnectionStateChanged(peripheral.getDeviceAddress(), i3);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onDataReceived(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
            super.onDataReceived(peripheral, transportLayerPacket);
            ModelClient.this.processEventPacket(transportLayerPacket);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
            super.onDeviceInfoChanged(deviceInfo, i3);
            ModelClient.this.processDeviceInfoChanged(deviceInfo, i3);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onStateChanged(int i3) {
            super.onStateChanged(i3);
            ModelClient.this.notifyStateChanged(i3);
            if (i3 == 264) {
                ModelClient.this.registerModel();
            }
        }
    }

    @Deprecated
    public ModelClient(Context context) {
        this(context, "");
    }

    public final void a(UserTask userTask) {
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.get(Integer.valueOf(userTask.getOpcode()));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (!copyOnWriteArrayList.contains(userTask)) {
            copyOnWriteArrayList.add(userTask);
        }
        boolean z10 = VDBG;
        Locale locale = Locale.US;
        F6.b.j("contains " + copyOnWriteArrayList.size() + " sub tasks", z10);
        this.c.put(Integer.valueOf(userTask.getOpcode()), copyOnWriteArrayList);
    }

    public boolean addIgnoreAckEvent(int i3) {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return false;
        }
        baseConnectionManager.addIgnoreAckEvent(i3);
        return true;
    }

    public void close() {
        F6.b.j("close model", VDBG);
        List<MCB> list = this.mCallbacks;
        if (list != null) {
            list.clear();
            this.mCallbacks = null;
        }
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager != null) {
            baseConnectionManager.removeManagerCallback(this.f25548d);
        }
    }

    public void destroy() {
        close();
        ThreadPoolExecutor threadPoolExecutor = this.f25547b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    public BeeError execute(UserTask userTask) {
        if (this.f25547b == null) {
            return new BeeError(48, "Executor has not been initialized");
        }
        if (userTask == null) {
            return new BeeError(48, "task can not be null");
        }
        a(userTask);
        this.f25547b.execute(userTask);
        return new BeeError(0);
    }

    public int getChannelType() {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return 1;
        }
        return baseConnectionManager.getChannelType();
    }

    public int getCmdSetVersion() {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return 0;
        }
        return baseConnectionManager.getCmdSetVersion();
    }

    public BaseConnectionManager getConnectionManager() {
        return this.f25546a;
    }

    public UserTask getUserTask(int i3, UUID uuid) {
        List<UserTask> list = (List) this.c.get(Integer.valueOf(i3));
        if (list != null && !list.isEmpty()) {
            for (UserTask userTask : list) {
                if (uuid.equals(userTask.getUuid())) {
                    return userTask;
                }
            }
        }
        return null;
    }

    public List<UserTask> getUserTasks(int i3) {
        return (List) this.c.get(Integer.valueOf(i3));
    }

    @Deprecated
    public BaseConnectionManager getVendorClient() {
        return this.f25546a;
    }

    @Deprecated
    public int getVendorCmd() {
        return 0;
    }

    public DeviceInfo getVendorDeviceInfo() {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return null;
        }
        return baseConnectionManager.getDeviceInfo();
    }

    @Deprecated
    public int getVendorEvent() {
        return 0;
    }

    public void notifyModelRegistered() {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            F6.b.j("no callback registered", VDBG);
            return;
        }
        Iterator<MCB> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onModelClientRegistered();
        }
    }

    public void notifyOperationComplete(int i3, byte b10) {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            if (TDBG) {
                F6.b.i("no callback registered");
            }
        } else {
            Iterator<MCB> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onOperationComplete(i3, b10);
            }
        }
    }

    public void notifyStateChanged(int i3) {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            if (TDBG) {
                F6.b.i("no callback registered");
            }
        } else {
            Iterator<MCB> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onStateChanged(i3);
            }
        }
    }

    public boolean processAckPacket(AckPacket ackPacket) {
        return false;
    }

    @Deprecated
    public boolean processEvent(byte[] bArr) {
        return false;
    }

    public boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        return false;
    }

    public boolean processStatusReport(byte b10, byte[] bArr) {
        return false;
    }

    public void registerCallback(MCB mcb) {
        if (mcb == null) {
            return;
        }
        if (this.mCallbacks == null) {
            this.mCallbacks = new CopyOnWriteArrayList();
        }
        if (!this.mCallbacks.contains(mcb)) {
            this.mCallbacks.add(mcb);
        }
        F6.b.j("mCallbacks.size=" + this.mCallbacks.size(), VDBG);
    }

    public BeeError registerModel() {
        return new BeeError(0);
    }

    public boolean removeIgnoreAckEvent(int i3) {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return false;
        }
        baseConnectionManager.removeIgnoreAckEvent(i3);
        return true;
    }

    public void removeTask(UserTask userTask) {
        userTask.stopSubTask();
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.get(Integer.valueOf(userTask.getOpcode()));
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(userTask);
            this.c.put(Integer.valueOf(userTask.getOpcode()), copyOnWriteArrayList);
        }
    }

    public BeeError sendAppReq(AppReq appReq) {
        if (VDBG) {
            F6.b.i(appReq.toString());
        }
        return this.f25546a.sendVendorCommand(appReq.encode(getCmdSetVersion()));
    }

    public BeeError sendVendorCommand(Command command) {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        return baseConnectionManager == null ? new BeeError(16) : baseConnectionManager.sendVendorCommand(command);
    }

    public BeeError sendVendorData(byte[] bArr) {
        if (bArr == null) {
            return new BeeError(48);
        }
        BaseConnectionManager baseConnectionManager = this.f25546a;
        return baseConnectionManager == null ? new BeeError(16) : baseConnectionManager.sendVendorPayload(bArr);
    }

    public void setup(BaseConnectionManager baseConnectionManager) {
        this.f25546a = baseConnectionManager;
        if (baseConnectionManager != null) {
            baseConnectionManager.addManagerCallback(this.f25548d);
        }
    }

    public void unregisterCallback(MCB mcb) {
        List<MCB> list = this.mCallbacks;
        if (list != null) {
            list.remove(mcb);
        }
    }

    public synchronized void updateUserTasks(UUID uuid, byte b10) {
        UserTask userTask = getUserTask(uuid);
        if (userTask != null) {
            userTask.notifyTaskUpdate(b10);
            if (userTask.isLastAction()) {
                removeTask(userTask);
            }
        }
    }

    public ModelClient(Context context, String str) {
        this.mCallbacks = new CopyOnWriteArrayList();
        this.c = new ConcurrentHashMap();
        this.f25548d = new a();
        this.mContext = context;
        this.deviceAddress = str;
        DBG = p195p6.a.c;
        VDBG = p195p6.a.f37125d;
        TDBG = false;
        this.c = new ConcurrentHashMap();
        this.f25547b = new ThreadPoolExecutor(10, 10, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());
    }

    public boolean processStatusReport(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        return processStatusReport(bArr[0], bArr);
    }

    public UserTask getUserTask(UUID uuid) {
        ConcurrentMap concurrentMap = this.c;
        if (concurrentMap == null) {
            return null;
        }
        Iterator it = concurrentMap.keySet().iterator();
        while (it.hasNext()) {
            UserTask userTask = getUserTask(((Integer) it.next()).intValue(), uuid);
            if (userTask != null) {
                return userTask;
            }
        }
        return null;
    }

    @Deprecated
    public BeeError sendVendorData(Command command) {
        BaseConnectionManager baseConnectionManager = this.f25546a;
        if (baseConnectionManager == null) {
            return new BeeError(16);
        }
        return baseConnectionManager.sendVendorCommand(command);
    }

    public void processConnectionStateChanged(String str, int i3) {
    }

    public void processDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
    }
}
