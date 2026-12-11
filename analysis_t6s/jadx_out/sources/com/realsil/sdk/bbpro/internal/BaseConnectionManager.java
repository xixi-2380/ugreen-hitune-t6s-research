package com.realsil.sdk.bbpro.internal;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.realsil.sdk.bbpro.BeeProParams;
import com.realsil.sdk.bbpro.BumblebeeCallback;
import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothGattPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.ConnectionParameters;
import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralManager;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.d.d;
import com.realsil.sdk.bbpro.equalizer.EqModelClient;
import com.realsil.sdk.bbpro.j.e;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.bbpro.profile.GetCfgSettingsReq;
import com.realsil.sdk.bbpro.profile.GetStatusReq;
import com.realsil.sdk.bbpro.profile.MmiReq;
import com.realsil.sdk.bbpro.profile.SetCfgSettingsReq;
import com.realsil.sdk.bbpro.vendor.VendorModelCallback;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseConnectionManager {
    public static final int STATE_DATA_PREPARED = 264;
    public static final int STATE_DATA_SYNC_FAILED = 265;
    public static final int STATE_DATA_SYNC_MASK = 512;
    public static final int STATE_DATA_SYNC_PROCESSING = 513;
    public static final int STATE_DEVICE_CONNECTED = 263;
    public static final int STATE_DEVICE_CONNECTING = 261;
    public static final int STATE_DEVICE_DISCONNECTED = 260;
    public static final int STATE_DEVICE_DISCONNECTING = 262;
    public static final int STATE_IDLE_MASK = 256;
    public static final int STATE_INIT = 257;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f25527p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f25528q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f25529r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static BeeProParams f25530s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothAdapter f25531a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25533d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BluetoothPeripheral f25537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VendorModelClient f25538i;
    public EqModelClient j;
    public ConcurrentHashMap k;

    @p080g.a
    protected Context mContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f25541n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25532b = false;
    public int c = 257;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25534e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f25535f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PeripheralCallback f25539l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final VendorModelCallback f25540m = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25542o = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends PeripheralCallback {
        public a() {
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onAckReceive(Peripheral peripheral, AckPacket ackPacket) {
            super.onAckReceive(peripheral, ackPacket);
            BaseConnectionManager.this.processAckPacket(peripheral, ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i3) {
            super.onConnectionStateChanged(peripheral, i3);
            BaseConnectionManager.this.a(peripheral, i3);
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onDataReceive(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
            super.onDataReceive(peripheral, transportLayerPacket);
            BaseConnectionManager.this.processEventPacket(peripheral, transportLayerPacket);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends VendorModelCallback {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:8:0x000e  */
        @Override // com.realsil.sdk.bbpro.vendor.VendorModelCallback
        public void onDeviceInfoChanged(int i3, DeviceInfo deviceInfo) {
            super.onDeviceInfoChanged(i3, deviceInfo);
            if (i3 != 2 && i3 != 58) {
                switch (i3) {
                    case 11:
                    case 12:
                    case 13:
                        BaseConnectionManager.this.a();
                        break;
                }
            } else {
                BaseConnectionManager.this.a();
            }
            BaseConnectionManager.this.notifyDeviceInfoChanged(deviceInfo, i3);
        }

        @Override // com.realsil.sdk.bbpro.internal.ModelClientCallback
        public void onOperationComplete(int i3, byte b10) {
            super.onOperationComplete(i3, b10);
            if (i3 == 23) {
                if (b10 != 0) {
                    BaseConnectionManager.this.a();
                    return;
                }
                return;
            }
            if (i3 == 34) {
                if (b10 != 0) {
                    BaseConnectionManager.this.a();
                    return;
                }
                return;
            }
            switch (i3) {
                case 29:
                    if (b10 != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
                case 30:
                    if (b10 != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
                case 31:
                    if (b10 != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c extends Thread {
        public c() {
        }

        public final boolean a() {
            if (BaseConnectionManager.this.isConnected()) {
                return true;
            }
            BaseConnectionManager.this.a(260, false);
            F6.b.i("sync interrupted, because of connection disconnected");
            return false;
        }

        public final boolean b() {
            return a(new GetCfgSettingsReq.Builder((byte) 1).build().encode());
        }

        public final boolean c() {
            return a(CommandFactory.fromCommandIdWithParameters(12, new byte[]{1}));
        }

        public final boolean d() {
            return a(CommandFactory.fromCommandId(CommandContract.CMD_GET_PACKAGE_ID));
        }

        public final boolean e() {
            return a(new e.b().a(262).b(d.a()).a().encode());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BaseConnectionManager.this.a(513, true);
            BaseConnectionManager.this.f25542o = true;
            if (d() && e() && c()) {
                if (BaseConnectionManager.this.getChannelType() != 1 || b()) {
                    F6.b.j(">> no more data to sync", BaseConnectionManager.f25528q);
                    DeviceInfo deviceInfo = BaseConnectionManager.this.getDeviceInfo();
                    if (BaseConnectionManager.f25527p) {
                        F6.b.i(deviceInfo.toString());
                    }
                    if (deviceInfo.isIcBindingSupported()) {
                        F6.b.j("auto start authentication", BaseConnectionManager.f25528q);
                        BaseConnectionManager.this.getVendorClient().autoAuth();
                    }
                    BaseConnectionManager baseConnectionManager = BaseConnectionManager.this;
                    baseConnectionManager.f25542o = false;
                    baseConnectionManager.a(264, true);
                }
            }
        }

        public /* synthetic */ c(BaseConnectionManager baseConnectionManager, a aVar) {
            this();
        }

        public final boolean a(Command command) {
            if (!a()) {
                BaseConnectionManager.this.f25542o = false;
                return false;
            }
            BaseConnectionManager baseConnectionManager = BaseConnectionManager.this;
            baseConnectionManager.f25534e = true;
            if (baseConnectionManager.sendVendorCommand(command).code == 0) {
                BaseConnectionManager.this.c();
                return true;
            }
            BaseConnectionManager baseConnectionManager2 = BaseConnectionManager.this;
            baseConnectionManager2.f25542o = false;
            baseConnectionManager2.a(265, true);
            return false;
        }
    }

    public BaseConnectionManager(Context context, String str) {
        this.f25533d = new Object();
        F6.b.j("create BaseConnectionManager:" + str, f25527p);
        this.mContext = context;
        this.f25536g = str;
        this.f25531a = BluetoothAdapter.getDefaultAdapter();
        this.f25533d = new Object();
        f25527p = p195p6.a.c;
        f25528q = p195p6.a.f37125d;
        if (t6.d.f37742e == null) {
            t6.d.b(context);
        }
        if (t6.b.k == null) {
            t6.b.g(context);
        }
    }

    public static BeeProParams getBeeProParams() {
        if (f25530s == null) {
            f25530s = new BeeProParams();
        }
        return f25530s;
    }

    public boolean addIgnoreAckEvent(int i3) {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral == null) {
            return false;
        }
        bluetoothPeripheral.addIgnoreAckEvent(i3);
        return true;
    }

    public void addManagerCallback(BumblebeeCallback bumblebeeCallback) {
        if (this.f25535f == null) {
            this.f25535f = new CopyOnWriteArrayList();
        }
        if (!this.f25535f.contains(bumblebeeCallback)) {
            this.f25535f.add(bumblebeeCallback);
        }
        F6.b.j("mManagerCallback.size=" + this.f25535f.size(), f25529r);
    }

    public void authentication(AuthenticationConfigure authenticationConfigure) {
        getVendorClient().authentication(authenticationConfigure);
    }

    public final void b() {
        c cVar = this.f25541n;
        if (cVar != null) {
            cVar.interrupt();
            this.f25541n = null;
        }
        this.f25542o = false;
    }

    public void c() {
        synchronized (this.f25533d) {
            if (this.f25534e) {
                try {
                    this.f25533d.wait(5000L);
                } catch (InterruptedException e10) {
                    F6.b.k(e10.toString());
                }
            }
        }
    }

    public BeeError changeDeviceName(byte b10, String str) {
        return sendVendorCommand(new SetCfgSettingsReq.Builder(b10).cfgData(str.getBytes()).assembleDataLength(true).build().encode());
    }

    public BeeError changeRwsChannelSetting() {
        return sendMmiReq(Mmi.AU_MMI_RWS_SWITCH_CHANNEL);
    }

    public void clearDeviceInfo() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            String deviceAddress = bluetoothPeripheral.getDeviceAddress();
            if (this.k.containsKey(deviceAddress)) {
                this.k.put(deviceAddress, new DeviceInfo());
            }
        }
    }

    public void clearManagerCallback() {
        List list = this.f25535f;
        if (list != null) {
            list.clear();
            this.f25535f = null;
        }
    }

    public void destroy() {
        F6.b.j("destroy...", f25528q);
        VendorModelClient vendorModelClient = this.f25538i;
        if (vendorModelClient != null) {
            vendorModelClient.destroy();
            this.f25538i = null;
        }
        EqModelClient eqModelClient = this.j;
        if (eqModelClient != null) {
            eqModelClient.destroy();
            this.j = null;
        }
        removePeripheral();
        clearManagerCallback();
        a(257, false);
        this.f25532b = false;
    }

    public BeeError disconnect() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.disconnect();
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return new BeeError(17);
    }

    public BeeError enterPairingMode() {
        return sendMmiReq((byte) 81);
    }

    public BeeError exitPairingMode() {
        return sendVendorCommand(new MmiReq.Builder((byte) 82).build().encode());
    }

    public int getChannelType() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getChannelType();
        }
        return 1;
    }

    public int getCmdSetVersion() {
        return getDeviceInfo().getCmdSetVersion();
    }

    public int getConnectState() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getConnectState();
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return 0;
    }

    public BluetoothDevice getConnectedDevice() {
        return getConnectedDevice(1);
    }

    @Deprecated
    public BluetoothDevice getCurDevice() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return a(bluetoothPeripheral.getDeviceAddress());
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return null;
    }

    public String getDeviceAddress() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getDeviceAddress();
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return "";
    }

    public DeviceInfo getDeviceInfo() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            String deviceAddress = bluetoothPeripheral.getDeviceAddress();
            if (this.k.containsKey(deviceAddress)) {
                return (DeviceInfo) this.k.get(deviceAddress);
            }
        }
        return new DeviceInfo();
    }

    public EqModelClient getEqModelClient() {
        if (this.j == null) {
            this.j = com.realsil.sdk.bbpro.d.c.a().b(this.f25536g);
        }
        return this.j;
    }

    public BeeError getLeAddr() {
        return sendVendorCommand(CommandFactory.fromCommandId(261));
    }

    @Deprecated
    public BeeError getName(byte b10) {
        return reqDeviceName(b10);
    }

    public BeeError getOtaDeviceInfo() {
        return sendVendorCommand(CommandFactory.fromCommandId(1536));
    }

    public int getState() {
        return this.c;
    }

    public BeeError getStatus(byte b10) {
        return sendVendorCommand(new GetStatusReq.Builder(b10).build().encode());
    }

    public VendorModelClient getVendorClient() {
        if (this.f25538i == null) {
            VendorModelClient vendorModelClientB = com.realsil.sdk.bbpro.k.c.a().b(this.f25536g);
            this.f25538i = vendorModelClientB;
            vendorModelClientB.registerCallback(this.f25540m);
        }
        return this.f25538i;
    }

    public boolean initialize(BeeProParams beeProParams) {
        f25530s = beeProParams;
        this.k = new ConcurrentHashMap();
        a(this.c, true);
        this.f25532b = true;
        F6.b.j("initialize success", f25528q);
        return true;
    }

    public boolean isConnected(String str) {
        BluetoothPeripheral peripheral = PeripheralManager.getInstance().getPeripheral(str);
        if (peripheral == null) {
            return false;
        }
        return peripheral.isConnected();
    }

    public boolean isConnectionStateChanged() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.isConnectionStateChanged();
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return false;
    }

    public boolean isDeviceAuthenticationVerified() {
        return getVendorClient().isDeviceAuthenticationVerified();
    }

    public boolean isDisconnected() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.isDisConnected();
        }
        F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
        return false;
    }

    public void notifyDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
        List list = this.f25535f;
        if (list == null || list.isEmpty()) {
            F6.b.j("no callback registered", f25529r);
            return;
        }
        if (f25528q) {
            F6.b.j(String.format(Locale.US, "notifyDeviceInfoChanged: indicator=0x%02X to %d subscribers", Integer.valueOf(i3), Integer.valueOf(this.f25535f.size())), f25529r);
        }
        Iterator it = this.f25535f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onDeviceInfoChanged(deviceInfo, i3);
        }
    }

    public BeeError powerOff() {
        return sendMmiReq(Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS);
    }

    public boolean processAckPacket(Peripheral peripheral, AckPacket ackPacket) {
        List list = this.f25535f;
        if (list == null || list.isEmpty()) {
            F6.b.j("no callback registered", f25529r);
            return false;
        }
        Iterator it = this.f25535f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onAckReceived(peripheral, ackPacket);
        }
        return false;
    }

    public boolean processEventPacket(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
        List list = this.f25535f;
        if (list == null || list.isEmpty()) {
            if (!f25529r) {
                return false;
            }
            F6.b.i("no callback registered");
            return false;
        }
        Iterator it = this.f25535f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onDataReceived(peripheral, transportLayerPacket);
        }
        return false;
    }

    public boolean registerModel(ModelClient modelClient) {
        if (modelClient == null) {
            F6.b.k("model can not be null");
            return false;
        }
        modelClient.setup(this);
        return true;
    }

    public void registerPeripheralCallback(PeripheralCallback peripheralCallback) {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.registerPeripheralCallback(peripheralCallback);
        }
    }

    public void registerVendorModelCallback(VendorModelCallback vendorModelCallback) {
        getVendorClient().registerCallback(vendorModelCallback);
    }

    public boolean removeIgnoreAckEvent(int i3) {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral == null) {
            return false;
        }
        bluetoothPeripheral.removeIgnoreAckEvent(i3);
        return true;
    }

    public void removeManagerCallback(BumblebeeCallback bumblebeeCallback) {
        List list = this.f25535f;
        if (list != null) {
            list.remove(bumblebeeCallback);
            F6.b.j("mManagerCallback.size=" + this.f25535f.size(), f25529r);
        }
    }

    public void removePeripheral() {
        F6.b.j("removePeripheral...", f25528q);
        this.f25534e = false;
        b();
        disconnect();
        PeripheralManager.getInstance().unregisterPeripheral(this.f25536g);
        this.f25537h = null;
    }

    @Deprecated
    public BeeError reqBrEdrName(byte b10) {
        return reqDeviceName((byte) 1);
    }

    public BeeError reqCapability() {
        return sendVendorPayload(CommandContract.reqCmdInfo((byte) 1));
    }

    public BeeError reqCmdSetVersion() {
        return sendVendorCommand(new e.b().a(262).b(d.a()).a().encode());
    }

    public BeeError reqDeviceName(byte b10) {
        return sendVendorCommand(new GetCfgSettingsReq.Builder(b10).build().encode());
    }

    @Deprecated
    public BeeError reqLeName() {
        return reqDeviceName((byte) 0);
    }

    public BeeError reqPackageId() {
        return sendVendorCommand(CommandFactory.fromCommandId(CommandContract.CMD_GET_PACKAGE_ID));
    }

    public BeeError sendATone(int i3) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(8, new byte[]{(byte) i3}));
    }

    public BeeError sendAppReq(AppReq appReq) {
        return getVendorClient().sendAppReq(appReq);
    }

    public BeeError sendMmiReq(byte b10) {
        return sendVendorCommand(new MmiReq.Builder(b10).build().encode());
    }

    @Deprecated
    public BeeError sendUserCommand(byte[] bArr) {
        return sendVendorPayload(bArr);
    }

    @Deprecated
    public BeeError sendVendorCommand(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public BeeError sendVendorPayload(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public void setupAuthenticationConfigure(AuthenticationConfigure authenticationConfigure) {
        getVendorClient().setupAuthenticationConfigure(authenticationConfigure);
    }

    public int startConnect(ConnectionParameters connectionParameters) {
        F6.b.i(connectionParameters.toString());
        String deviceAddress = connectionParameters.getDeviceAddress();
        String str = this.f25536g;
        if (str == null || !str.equalsIgnoreCase(deviceAddress)) {
            F6.b.j("device changed, clear vendor and eq client", f25528q);
            this.f25538i = null;
            this.j = null;
        }
        if (!this.k.containsKey(deviceAddress)) {
            this.k.put(deviceAddress, new DeviceInfo());
        }
        this.f25536g = deviceAddress;
        BluetoothPeripheral bluetoothPeripheralRegisterPeripheral = PeripheralManager.getInstance().registerPeripheral(this.mContext, connectionParameters.getChannelType(), deviceAddress, connectionParameters.getPeripheralParameters(), this.f25539l);
        this.f25537h = bluetoothPeripheralRegisterPeripheral;
        if (bluetoothPeripheralRegisterPeripheral instanceof BluetoothSppPeripheral) {
            return ((BluetoothSppPeripheral) bluetoothPeripheralRegisterPeripheral).startConnect(connectionParameters.getSppTransportConnParams());
        }
        if (bluetoothPeripheralRegisterPeripheral instanceof BluetoothGattPeripheral) {
            return ((BluetoothGattPeripheral) bluetoothPeripheralRegisterPeripheral).startConnect(connectionParameters.getGattTransportConnParams());
        }
        F6.b.k("not support this peripheral for channel:" + connectionParameters.getChannelType());
        return 1;
    }

    public synchronized boolean syncData() {
        try {
            if (this.c != 513 && !this.f25542o) {
                F6.b.j("sync data ...", f25528q);
                a aVar = null;
                try {
                    if (this.f25541n == null) {
                        c cVar = new c(this, aVar);
                        this.f25541n = cVar;
                        cVar.start();
                    } else {
                        F6.b.j("sync thread isAlive:" + this.f25541n.isAlive(), f25528q);
                        if (this.f25541n.isAlive()) {
                            F6.b.j("sync thread is already started", f25527p);
                        } else {
                            F6.b.j("restart sync thread when it's dead", f25528q);
                            this.f25541n.start();
                        }
                    }
                } catch (Exception e10) {
                    F6.b.k(e10.toString());
                    c cVar2 = new c(this, aVar);
                    this.f25541n = cVar2;
                    cVar2.start();
                }
                return true;
            }
            F6.b.i("already in syncing data");
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public BeeError toggleDspPassthrough() {
        return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH);
    }

    public BeeError triggerBleAdvertising() {
        return sendMmiReq((byte) -96);
    }

    public void unregisterPeripheralCallback(PeripheralCallback peripheralCallback) {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.unregisterPeripheralCallback(peripheralCallback);
        }
    }

    public void unregisterVendorModelCallback(VendorModelCallback vendorModelCallback) {
        VendorModelClient vendorModelClient = this.f25538i;
        if (vendorModelClient != null) {
            vendorModelClient.unregisterCallback(vendorModelCallback);
        }
    }

    public final String a(int i3) {
        if (i3 == 257) {
            return "STATE_INIT";
        }
        if (i3 == 513) {
            return "STATE_DATA_SYNC_PROCESSING";
        }
        switch (i3) {
            case 260:
                return "STATE_DEVICE_DISCONNECTED";
            case 261:
                return "STATE_DEVICE_CONNECTING";
            case 262:
                return "STATE_DEVICE_DISCONNECTING";
            case 263:
                return "STATE_DEVICE_CONNECTED";
            case 264:
                return "STATE_DATA_PREPARED";
            case 265:
                return "STATE_DATA_SYNC_FAILED";
            default:
                return "";
        }
    }

    public BluetoothDevice getConnectedDevice(int i3) {
        BluetoothDevice bluetoothDeviceA = a(getDeviceAddress());
        if (bluetoothDeviceA != null) {
            return bluetoothDeviceA;
        }
        List<BluetoothDevice> connectedDevices = PeripheralManager.getConnectedDevices(i3, getBeeProParams().getTransport(), getBeeProParams().getUuid());
        if (connectedDevices.isEmpty()) {
            return null;
        }
        return connectedDevices.get(0);
    }

    public boolean isConnected() {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral == null) {
            F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
            return false;
        }
        return bluetoothPeripheral.isConnected();
    }

    public BeeError sendVendorCommand(Command command) {
        BluetoothPeripheral bluetoothPeripheral = this.f25537h;
        if (bluetoothPeripheral == null) {
            F6.b.j("peripheral(" + this.f25536g + ") not registered", f25527p);
            return new BeeError(17);
        }
        return bluetoothPeripheral.sendVendorCommand(command);
    }

    public void a(int i3, boolean z10) {
        int i10 = this.c;
        if (i3 != i10) {
            F6.b.e(String.format("state 0x%04X > 0x%04X(%s)", Integer.valueOf(i10), Integer.valueOf(i3), a(i3)), f25527p);
            this.c = i3;
        }
        if (z10) {
            List list = this.f25535f;
            if (list != null && !list.isEmpty()) {
                Iterator it = this.f25535f.iterator();
                while (it.hasNext()) {
                    ((BumblebeeCallback) it.next()).onStateChanged(this.c);
                }
                return;
            }
            F6.b.j("no callback registered", f25529r);
        }
    }

    public final void a(Peripheral peripheral, int i3) {
        BluetoothPeripheral bluetoothPeripheral;
        F6.b.j(String.format("notifyConnectionStateChanged:%s, state=%04X", peripheral.mDeviceAddress, Integer.valueOf(i3)), f25527p);
        if (i3 == 2) {
            if (peripheral.getPeripheralParameters().isConnectA2dp() && (bluetoothPeripheral = this.f25537h) != null) {
                bluetoothPeripheral.autoConnectA2dp();
            }
            a(263, true);
            if (isConnectionStateChanged()) {
                if (peripheral.getPeripheralParameters().isSyncDataWhenConnected()) {
                    syncData();
                } else {
                    if (f25528q) {
                        F6.b.i(getDeviceInfo().toString());
                    }
                    a(264, true);
                }
            } else {
                F6.b.i("connection state no changed");
                if (f25528q) {
                    F6.b.i(getDeviceInfo().toString());
                }
                a(264, false);
            }
        } else if (i3 == 0) {
            clearDeviceInfo();
            a(260, true);
            b();
        } else if (i3 == 3) {
            a(262, true);
        } else {
            a(261, true);
        }
        List list = this.f25535f;
        if (list != null && list.size() > 0) {
            Iterator it = this.f25535f.iterator();
            while (it.hasNext()) {
                ((BumblebeeCallback) it.next()).onConnectionStateChanged(peripheral, i3);
            }
            return;
        }
        F6.b.j("no callback registered", f25529r);
    }

    public final BluetoothDevice a(String str) {
        BluetoothAdapter bluetoothAdapter;
        if (TextUtils.isEmpty(str) || (bluetoothAdapter = this.f25531a) == null) {
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return null;
        }
    }

    public void a() {
        synchronized (this.f25533d) {
            this.f25534e = false;
            this.f25533d.notifyAll();
        }
    }
}
