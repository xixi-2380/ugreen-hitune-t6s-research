package com.realsil.sdk.bbpro.core.transportlayer;

import F6.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.th3rdwave.safeareacontext.g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p233s6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class TransportLayer {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static boolean f25385D = true;
    public static boolean TDBG = false;
    public static boolean TTDBG = false;
    public static boolean VDBG = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothAdapter f25387b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f25388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f25389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CommandThread f25390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f25391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f25392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AckThread f25393i;
    public ThreadRx j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TransportLayerConfig f25394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f25395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Command f25396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f25397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f25398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f25399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f25400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f25401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public DataParser f25402t;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AckThread extends a {
        public AckThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("AckThread");
            if (TransportLayer.VDBG) {
                b.i("AckThread is running...");
            }
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                Command command = (Command) take();
                if (command != null) {
                    TransportLayer.this.b(command);
                    TransportLayer.this.f25391g = !isEmpty();
                    b.j("hasPendingAck=" + TransportLayer.this.f25391g, TransportLayer.VDBG);
                    TransportLayer.this.d();
                }
            }
            if (TransportLayer.VDBG) {
                b.i("AckThread stopped");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class CommandThread extends a {
        public CommandThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("CommandThread");
            if (TransportLayer.VDBG) {
                b.i("CommandThread is running...");
            }
            TransportLayer.this.f25396n = null;
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                Command command = (Command) take();
                if (command != null) {
                    TransportLayer.this.sendPacket(command);
                }
            }
            if (TransportLayer.VDBG) {
                b.i("CommandThread stopped");
            }
        }
    }

    public TransportLayer(Context context) {
        this(context, new TransportLayerConfig.Builder().build());
    }

    public void addIgnoreAckEvent(int i3) {
        this.f25395m.add(Integer.valueOf(i3));
    }

    public void appendRxData(byte[] bArr) {
        if (this.j == null || bArr == null) {
            return;
        }
        b.j("append rx data", TTDBG);
        this.j.addQueue(bArr);
    }

    public void destroy() {
        if (VDBG) {
            b.i("destroy transport layer");
        }
        synchronized (this.k) {
            try {
                List list = this.k;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a();
    }

    public void disconnect() {
        if (VDBG) {
            b.i("disconnect");
        }
        a();
    }

    public void dispatchConnectionStateChange(String str, int i3) {
        try {
            synchronized (this.k) {
                try {
                    List list = this.k;
                    if (list != null && !list.isEmpty()) {
                        Iterator it = this.k.iterator();
                        while (it.hasNext()) {
                            ((TransportLayerCallback) it.next()).onConnectionStateChanged(str, i3);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            b.k(e10.toString());
        }
    }

    public int getConnectionState() {
        return 0;
    }

    public TransportLayerConfig getTransportLayerConfig() {
        return this.f25394l;
    }

    public void initConnector() {
        this.f25389e = 0;
        this.f25388d = 1;
        g();
        e();
        f();
    }

    public boolean isConnected() {
        return false;
    }

    public boolean isDisConnected() {
        return true;
    }

    public void register(TransportLayerCallback transportLayerCallback) {
        if (transportLayerCallback == null) {
            b.l("callback should not be null", f25385D);
            return;
        }
        synchronized (this.k) {
            try {
                if (this.k == null) {
                    this.k = new CopyOnWriteArrayList();
                }
                if (!this.k.contains(transportLayerCallback)) {
                    this.k.add(transportLayerCallback);
                }
                if (VDBG) {
                    b.i("callback's size=" + this.k.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeIgnoreAckEvent(int i3) {
        this.f25395m.remove(Integer.valueOf(i3));
    }

    public synchronized boolean sendAck(Command command) {
        try {
            if (this.f25393i == null) {
                e();
            }
            if (this.f25393i == null) {
                return false;
            }
            if (TDBG) {
                Locale locale = Locale.US;
                b.i("<< writeType=" + command.getWriteType() + ", (" + command.getPayloadLength() + ")" + g.d(command.getPayload()));
            }
            this.f25391g = true;
            this.f25393i.addQueue(command);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public boolean sendCmd(byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public synchronized boolean sendCommand(Command command) {
        if (command == null) {
            return false;
        }
        try {
            if (this.f25390f == null) {
                g();
            }
            CommandThread commandThread = this.f25390f;
            if (commandThread == null) {
                return false;
            }
            commandThread.addQueue(command);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean sendData(byte[] bArr) {
        b.i("sendData");
        return false;
    }

    public boolean sendPacket(Command command) {
        boolean zTransmitCommand;
        if (TDBG) {
            b.i(String.format(Locale.US, "<< writeType=%d,(0x%04X -> 0x%04X) (%d)%s", Integer.valueOf(command.getWriteType()), Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getEventId()), Integer.valueOf(command.getPayloadLength()), g.d(command.getPayload())));
        }
        a(command);
        if (command.getWriteType() == 1) {
            return transmitCommand(command);
        }
        synchronized (this.f25397o) {
            try {
                if (command.isCommandIdAvailable()) {
                    this.f25396n = command;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i3 = 0;
        this.f25398p = false;
        this.f25400r = false;
        boolean z10 = false;
        do {
            if (this.f25391g) {
                b.j("wait ack transmitter", TTDBG);
                synchronized (this.f25392h) {
                    if (this.f25391g) {
                        try {
                            this.f25392h.wait(1000L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    b.j("hasPendingAck=" + this.f25391g, TTDBG);
                }
            }
            zTransmitCommand = transmitCommand(command);
            if (!zTransmitCommand) {
                break;
            }
            synchronized (this.f25399q) {
                if (!this.f25398p) {
                    try {
                        this.f25399q.wait(command.getTimeout());
                    } catch (InterruptedException unused2) {
                    }
                    boolean z11 = this.f25398p;
                    boolean z12 = !z11;
                    boolean z13 = this.f25398p;
                    if (z11) {
                        b.j(String.format(Locale.US, "ACK(0x%04X) complete, writeType=%d times=%d", Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getWriteType()), Integer.valueOf(i3)), TTDBG);
                    } else {
                        b.j(String.format(Locale.US, "ACK(0x%04X), writeType=%d timeout for %d ms, times=%d", Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getWriteType()), Long.valueOf(command.getTimeout()), Integer.valueOf(i3)), TDBG);
                    }
                    z10 = z12;
                    zTransmitCommand = z13;
                }
            }
            i3++;
            if (i3 > command.getRetransmitCount()) {
                break;
            }
        } while (z10);
        if (command.getWriteType() == 3) {
            synchronized (this.f25401s) {
                if (!this.f25400r) {
                    b.j(String.format("wait response for command 0x%04X", Integer.valueOf(command.getCommandId())), TTDBG);
                    try {
                        this.f25401s.wait(command.getResponseTimeout());
                    } catch (InterruptedException unused3) {
                    }
                    if (!this.f25400r) {
                        b.e(String.format(Locale.US, "Event(0x%04X), timeout for %d ms", Integer.valueOf(command.getEventId()), Long.valueOf(command.getResponseTimeout())), VDBG);
                    }
                }
            }
        }
        return zTransmitCommand;
    }

    public void setDataParser(DataParser dataParser) {
        b.i("setDataParser");
        this.f25402t = dataParser;
    }

    public boolean transmitCommand(Command command) {
        return sendData(command.encode());
    }

    public synchronized boolean transmitCommandSync(Command command) {
        return sendData(command.encode());
    }

    public void unregister(TransportLayerCallback transportLayerCallback) {
        synchronized (this.k) {
            try {
                List list = this.k;
                if (list != null) {
                    list.remove(transportLayerCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public TransportLayer(Context context, TransportLayerConfig transportLayerConfig) {
        this.c = new Object();
        this.f25388d = 1;
        this.f25389e = 0;
        this.f25391g = false;
        this.f25392h = new Object();
        this.f25395m = new HashSet();
        this.f25397o = new Object();
        this.f25399q = new Object();
        this.f25401s = new Object();
        this.f25402t = null;
        this.f25386a = context;
        this.f25394l = transportLayerConfig;
        f25385D = p195p6.a.c;
        VDBG = p195p6.a.f37125d;
        this.k = new CopyOnWriteArrayList();
        this.f25387b = p195p6.a.t(this.f25386a);
    }

    public final void c() {
        synchronized (this.f25399q) {
            this.f25398p = true;
            this.f25399q.notifyAll();
        }
    }

    public final void d() {
        synchronized (this.f25392h) {
            this.f25392h.notifyAll();
        }
    }

    public final void e() {
        AckThread ackThread = this.f25393i;
        if (ackThread != null) {
            ackThread.cancel(true);
        }
        if (VDBG) {
            b.i("startAckThread.");
        }
        this.f25391g = false;
        AckThread ackThread2 = new AckThread();
        this.f25393i = ackThread2;
        ackThread2.start();
    }

    public final void f() {
        b.j("startRxSchedule.", TTDBG);
        ThreadRx threadRx = this.j;
        if (threadRx != null) {
            threadRx.cancel(true);
        }
        ThreadRx threadRx2 = new ThreadRx();
        this.j = threadRx2;
        threadRx2.start();
    }

    public final void g() {
        CommandThread commandThread = this.f25390f;
        if (commandThread != null) {
            commandThread.cancel(true);
        }
        if (VDBG) {
            b.i("startTxSchedule.");
        }
        CommandThread commandThread2 = new CommandThread();
        this.f25390f = commandThread2;
        commandThread2.start();
    }

    public final boolean b(Command command) {
        if (command.getPayload() == null) {
            b.i("payload == null");
            return false;
        }
        a(command);
        return transmitCommand(command);
    }

    public BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.f25387b;
        if (bluetoothAdapter == null) {
            b.l("mBluetoothAdapter == null", f25385D);
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            b.k(e10.toString());
            return null;
        }
    }

    @Deprecated
    public boolean sendCommand(short s10, short s11, byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).packet(s10, bArr).eventId(s11).build());
    }

    @Deprecated
    public boolean sendCmd(short s10, byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).packet(s10, bArr).build());
    }

    public void b() {
        a();
    }

    public final synchronized void a(Command command) {
        command.setSn(this.f25388d);
        b.j(String.format("increaseSequenceId:0x%02X", Integer.valueOf(this.f25388d)), TTDBG);
        if (this.f25388d != 255) {
            this.f25388d++;
        } else {
            this.f25388d = 1;
        }
    }

    public boolean sendAck(int i3, byte b10) {
        return b(new Command.Builder().writeType(1).commandId(i3).payload(AckPacket.encode(i3, b10)).build());
    }

    public final void a(boolean z10) {
        synchronized (this.f25401s) {
            this.f25400r = z10;
            this.f25401s.notifyAll();
        }
    }

    public final void a() {
        if (this.j != null) {
            if (TTDBG) {
                b.i("clearRx");
            }
            this.j.clearQueue();
            this.j.cancel(true);
        }
        if (this.f25390f != null) {
            if (TTDBG) {
                b.i("clearTx.");
            }
            this.f25390f.clearQueue();
            c();
        }
        if (this.f25393i != null) {
            this.f25391g = false;
            if (TTDBG) {
                b.i("clearAck.hasPendingAck=" + this.f25391g);
            }
            this.f25393i.clearQueue();
            c();
            d();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ThreadRx extends a {
        public byte[] c;

        public ThreadRx() {
            this.c = new byte[0];
        }

        public final void a(byte[] bArr, boolean z10) {
            if (TransportLayer.this.f25402t != null) {
                b.j("use customize data parser to parse decode", TransportLayer.VDBG);
                DataRarserResult dataRarserResultDecodeRxData = TransportLayer.this.f25402t.decodeRxData(bArr, z10);
                List<TransportLayerPacket> list = dataRarserResultDecodeRxData.transportLayerPacketList;
                if (list == null || list.isEmpty()) {
                    b.i("no packet found");
                } else {
                    Iterator<TransportLayerPacket> it = list.iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                }
                this.c = dataRarserResultDecodeRxData.cacheBuffer;
                return;
            }
            int length = bArr.length;
            boolean z11 = TransportLayer.TTDBG;
            Locale locale = Locale.US;
            b.j("decodeRxData,totalLength=" + length + ", containsCache=" + z10, z11);
            int packetLength = 0;
            do {
                int i3 = length - packetLength;
                if (i3 <= 0) {
                    break;
                }
                try {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, packetLength, bArr2, 0, i3);
                    TransportLayerPacket transportLayerPacketBuilderPacket = TransportLayerPacket.builderPacket(bArr2);
                    if (transportLayerPacketBuilderPacket == null) {
                        break;
                    }
                    b(transportLayerPacketBuilderPacket);
                    packetLength += transportLayerPacketBuilderPacket.getPacketLength();
                } catch (Exception e10) {
                    b.k(e10.toString());
                }
            } while (packetLength < length);
            int i10 = length - packetLength;
            if (i10 <= 0) {
                this.c = new byte[0];
                return;
            }
            boolean z12 = TransportLayer.TTDBG;
            Locale locale2 = Locale.US;
            b.j("decodeRxData,remainLength=" + i10, z12);
            if (!z10 || i10 <= 2024) {
                byte[] bArr3 = new byte[i10];
                this.c = bArr3;
                System.arraycopy(bArr, packetLength, bArr3, 0, i10);
            } else {
                this.c = new byte[0];
                b.j("auto clean cache:" + i10, TransportLayer.VDBG);
            }
        }

        public final void b(TransportLayerPacket transportLayerPacket) {
            int opcode = transportLayerPacket.getOpcode();
            transportLayerPacket.getPayload();
            byte[] parameters = transportLayerPacket.getParameters();
            boolean z10 = transportLayerPacket.getSeqNum() == TransportLayer.this.f25389e;
            TransportLayer.this.f25389e = transportLayerPacket.getSeqNum();
            b.j("processPacket:isAck=" + transportLayerPacket.isAckPkt(), TransportLayer.TTDBG);
            if (!transportLayerPacket.isAckPkt()) {
                TransportLayer transportLayer = TransportLayer.this;
                if (transportLayer.f25394l.ackRequired && !transportLayer.f25395m.contains(Integer.valueOf(transportLayerPacket.getOpcode()))) {
                    TransportLayer.this.sendAck(transportLayerPacket.getOpcode(), (byte) 0);
                }
                if (TransportLayer.TDBG) {
                    b.i(String.format(Locale.US, ">> [0x%02X(%b) PACK->0x%04X] %s", Byte.valueOf(transportLayerPacket.getSeqNum()), Boolean.valueOf(z10), Integer.valueOf(opcode), g.d(parameters)));
                }
                if (z10) {
                    return;
                }
                a(transportLayerPacket);
                return;
            }
            if (z10) {
                return;
            }
            AckPacket ackPacket = transportLayerPacket.toAckPacket();
            if (ackPacket != null) {
                if (TransportLayer.TDBG) {
                    b.i(String.format(Locale.US, ">> [0x%02X ACK->0x%04X] 0x%02X", Byte.valueOf(transportLayerPacket.getSeqNum()), Integer.valueOf(ackPacket.getToAckId()), Byte.valueOf(ackPacket.getStatus())));
                }
                a(ackPacket);
            } else if (TransportLayer.VDBG) {
                b.d(String.format(Locale.US, ">> [0x%02X NA->0x%04X] %s", Byte.valueOf(transportLayerPacket.getSeqNum()), Integer.valueOf(opcode), g.d(parameters)));
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (TransportLayer.VDBG) {
                b.d("RxThread is running");
            }
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                byte[] bArr = (byte[]) take();
                if (bArr != null) {
                    b.j("decode rx data", TransportLayer.TTDBG);
                    byte[] bArr2 = this.c;
                    if (bArr2.length > 0) {
                        byte[] bArr3 = new byte[bArr2.length + bArr.length];
                        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                        System.arraycopy(bArr, 0, bArr3, this.c.length, bArr.length);
                        a(bArr3, true);
                    } else {
                        a(bArr, false);
                    }
                }
            }
            if (TransportLayer.TTDBG) {
                b.d("RxThread stopped");
            }
        }

        public final void a(AckPacket ackPacket) {
            synchronized (TransportLayer.this.f25397o) {
                try {
                    if (TransportLayer.this.f25396n != null) {
                        if (TransportLayer.this.f25396n.getCommandId() == ackPacket.getToAckId()) {
                            if (TransportLayer.this.f25396n.getWriteType() == 2) {
                                b.j(String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.f25396n.getCommandId())), TransportLayer.TTDBG);
                                TransportLayer.this.f25396n = null;
                            } else if (ackPacket.getStatus() == 2) {
                                b.j(String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.f25396n.getCommandId())), TransportLayer.TTDBG);
                                TransportLayer.this.f25396n = null;
                                TransportLayer.this.a(true);
                            }
                            TransportLayer.this.c();
                        } else {
                            b.j(String.format("ignore ACK, expect is 0x%04X", Integer.valueOf(TransportLayer.this.f25396n.getCommandId())), TransportLayer.VDBG);
                        }
                    } else {
                        b.j(String.format("no process command for ACK 0x%04X", Integer.valueOf(ackPacket.getToAckId())), TransportLayer.TTDBG);
                        TransportLayer.this.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                synchronized (TransportLayer.this.k) {
                    try {
                        List list = TransportLayer.this.k;
                        if (list != null && !list.isEmpty()) {
                            Iterator it = TransportLayer.this.k.iterator();
                            while (it.hasNext()) {
                                ((TransportLayerCallback) it.next()).onAckReceive(ackPacket);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                b.k(e10.toString());
            }
        }

        public final void a(TransportLayerPacket transportLayerPacket) {
            synchronized (TransportLayer.this.f25397o) {
                try {
                    if (TransportLayer.this.f25396n != null) {
                        if (TransportLayer.this.f25396n.getEventId() == transportLayerPacket.getOpcode()) {
                            b.j(String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.f25396n.getCommandId())), TransportLayer.TTDBG);
                            TransportLayer.this.f25396n = null;
                            TransportLayer.this.c();
                            TransportLayer.this.a(true);
                        } else {
                            b.j(String.format("processCommand.eventId(0x%04X) != packet.opcode(0x%04X)", Integer.valueOf(TransportLayer.this.f25396n.getEventId()), Integer.valueOf(transportLayerPacket.getOpcode())), TransportLayer.TTDBG);
                        }
                    } else {
                        b.j("no command is processing", TransportLayer.TTDBG);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                synchronized (TransportLayer.this.k) {
                    try {
                        List list = TransportLayer.this.k;
                        if (list != null && !list.isEmpty()) {
                            Iterator it = TransportLayer.this.k.iterator();
                            while (it.hasNext()) {
                                ((TransportLayerCallback) it.next()).onDataReceive(transportLayerPacket);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                b.k(e10.toString());
            }
        }
    }
}
