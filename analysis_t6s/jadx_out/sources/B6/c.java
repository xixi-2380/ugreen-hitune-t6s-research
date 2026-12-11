package B6;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelUuid;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p270w6.d;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ParcelUuid f325q = ParcelUuid.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");
    public Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ve.a f329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HandlerThread f330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BluetoothAdapter f332h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f326a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f327b = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f333i = 0;
    public boolean j = false;
    public long k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ConcurrentHashMap f334l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f335m = new a(this, 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f336n = new b(this, 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f337o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f338p = new b(this, 1);

    public static boolean d(c cVar) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis < cVar.k) {
            cVar.k = 0L;
        }
        long j = timeInMillis - cVar.k;
        f fVar = cVar.f328d;
        long j2 = fVar.j;
        boolean z10 = j > j2;
        if (!z10) {
            return fVar.f38183i == 1;
        }
        boolean z11 = cVar.f326a;
        Locale locale = Locale.US;
        F6.b.e("exceed " + j2 + " ms , no scan response received since last time", z11);
        return z10;
    }

    public final void a(int i3) {
        int i10 = this.f333i;
        if (i10 != i3) {
            if (this.f326a) {
                F6.b.d(String.format(Locale.US, "ScanState 0x%02X >> 0x%02X", Integer.valueOf(i10), Integer.valueOf(i3)));
            }
            this.f333i = i3;
            ve.a aVar = this.f329e;
            if (aVar != null) {
                aVar.O(i3);
            } else {
                F6.b.j("no callback registered", this.f327b);
            }
        }
        int i11 = this.f333i;
        if (i11 == 0 || i11 == 3) {
            Handler handler = this.f331g;
            b bVar = this.f338p;
            if (handler != null) {
                handler.removeCallbacks(this.f336n);
                this.f331g.removeCallbacks(bVar);
            }
            if (!this.f337o || this.f331g == null) {
                return;
            }
            F6.b.j("wait to start auto scan", this.f326a);
            this.f331g.postDelayed(bVar, this.f328d.f38184l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0248  */
    /* JADX WARN: Code duplicated, block: B:105:0x024c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x0281  */
    /* JADX WARN: Code duplicated, block: B:121:0x0285  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02de  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0180  */
    /* JADX WARN: Code duplicated, block: B:92:0x0205  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0234  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x02b7, please report this as an issue */
    public final void b(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        boolean z10;
        long j;
        BluetoothClass bluetoothClass;
        boolean zE;
        int majorDeviceClass;
        int i10;
        int i11;
        ve.a aVar;
        byte[] bArr2;
        this.k = Calendar.getInstance().getTimeInMillis();
        int i12 = this.f333i;
        if (i12 == 1) {
            a(2);
        } else if (i12 != 2) {
            F6.b.i(String.format("stop to calibration state: 0x%04X", Integer.valueOf(i12)));
            g();
            return;
        }
        if (bluetoothDevice == null) {
            F6.b.d("ignore, device is null");
            return;
        }
        String address = bluetoothDevice.getAddress();
        String name = bluetoothDevice.getName();
        bluetoothDevice.getBondState();
        d dVar = new d();
        dVar.f38173e = 0L;
        dVar.f38170a = bluetoothDevice;
        dVar.f38171b = name;
        dVar.c = bArr;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVarH = com.bumptech.glide.load.engine.bitmap_recycle.f.h(bArr);
        dVar.f38172d = fVarH;
        if (fVarH != null) {
            ArrayList arrayList = (ArrayList) fVarH.f19368d;
            if (arrayList != null) {
                arrayList.contains(p254u6.b.f37808a);
            }
            byte[] bArr3 = d.f38168g;
            byte[] bArr4 = d.f38169h;
            com.bumptech.glide.load.engine.bitmap_recycle.f fVar = dVar.f38172d;
            ParcelUuid parcelUuid = d.f38167f;
            if (parcelUuid == null) {
                fVar.getClass();
                bArr2 = null;
            } else {
                bArr2 = (byte[]) fVar.f19370f.get(parcelUuid);
            }
            if (bArr2 != null && bArr2.length >= bArr3.length) {
                if (bArr4 == null) {
                    for (int i13 = 0; i13 < bArr3.length && bArr2[i13] == bArr3[i13]; i13++) {
                    }
                } else {
                    for (int i14 = 0; i14 < bArr3.length; i14++) {
                        byte b10 = bArr4[i14];
                        if ((bArr2[i14] & b10) != (b10 & bArr3[i14])) {
                            break;
                        }
                    }
                }
            }
            if (!p078fc.b.I((String) dVar.f38172d.f19371g)) {
                dVar.f38171b = (String) dVar.f38172d.f19371g;
            }
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        dVar.f38173e = timeInMillis;
        boolean z11 = this.f328d.f38192t;
        ConcurrentHashMap concurrentHashMap = this.f334l;
        if (z11 && concurrentHashMap.containsKey(address)) {
            d dVar2 = (d) concurrentHashMap.get(address);
            f fVar2 = this.f328d;
            if (!fVar2.f38193u) {
                concurrentHashMap.put(address, dVar);
                Locale locale = Locale.US;
                F6.b.j("ignore duplicate device:" + p058e3.a.j(address) + "(" + timeInMillis + ")", false);
                return;
            }
            if (dVar2 != null) {
                long j2 = fVar2.f38194v;
                long timeInMillis2 = Calendar.getInstance().getTimeInMillis();
                j = timeInMillis;
                long j3 = dVar2.f38173e;
                if (timeInMillis2 >= j3 && timeInMillis2 - j3 > j2) {
                    BluetoothClass bluetoothClass2 = dVar2.f38170a.getBluetoothClass();
                    BluetoothClass bluetoothClass3 = dVar.f38170a.getBluetoothClass();
                    if (bluetoothClass2 == null || bluetoothClass3 == null || bluetoothClass3.getMajorDeviceClass() != 7936 || bluetoothClass2.getMajorDeviceClass() == bluetoothClass3.getMajorDeviceClass()) {
                        z10 = false;
                    } else {
                        F6.b.i(String.format("major device class change from 0x%04X to 0x%04X", Integer.valueOf(bluetoothClass2.getMajorDeviceClass()), Integer.valueOf(bluetoothClass3.getMajorDeviceClass())));
                    }
                }
                concurrentHashMap.put(address, dVar);
                long timeInMillis3 = Calendar.getInstance().getTimeInMillis() - j;
                Locale locale2 = Locale.US;
                F6.b.j("ignore not expired device:" + p058e3.a.j(address) + "(" + timeInMillis3 + ")", false);
                return;
            }
            z10 = false;
            j = timeInMillis;
        } else {
            z10 = false;
            j = timeInMillis;
        }
        F6.b.j(p058e3.a.h(bluetoothDevice), z10);
        int i15 = this.f328d.f38182h;
        if (i15 <= -1000 || i15 <= i3) {
            String name2 = bluetoothDevice.getName();
            if (TextUtils.isEmpty(this.f328d.f38178d)) {
                if (!TextUtils.isEmpty(name2) || this.f328d.f38180f) {
                    if (TextUtils.isEmpty(this.f328d.f38181g)) {
                        bluetoothClass = bluetoothDevice.getBluetoothClass();
                        if (7936 != this.f328d.f38189q) {
                            majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                            i10 = this.f328d.f38189q;
                            if (majorDeviceClass != i10) {
                                if (i10 == 1024) {
                                    if (ve.a.x(bluetoothClass, 0)) {
                                    }
                                } else if (this.f327b) {
                                    F6.b.i(" not matched");
                                    F6.b.i(String.format("major device class(0x%04X) not matched(0x%04X)", Integer.valueOf(bluetoothClass.getMajorDeviceClass()), Integer.valueOf(this.f328d.f38189q)));
                                }
                            }
                        }
                        zE = e(bluetoothDevice);
                    } else {
                        bluetoothClass = bluetoothDevice.getBluetoothClass();
                        if (7936 != this.f328d.f38189q) {
                            majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                            i10 = this.f328d.f38189q;
                            if (majorDeviceClass != i10) {
                                if (i10 == 1024) {
                                    if (ve.a.x(bluetoothClass, 0)) {
                                    }
                                } else if (this.f327b) {
                                    F6.b.i(" not matched");
                                    F6.b.i(String.format("major device class(0x%04X) not matched(0x%04X)", Integer.valueOf(bluetoothClass.getMajorDeviceClass()), Integer.valueOf(this.f328d.f38189q)));
                                }
                            }
                        }
                        zE = e(bluetoothDevice);
                    }
                }
                if (zE) {
                    concurrentHashMap.put(address, dVar);
                    if (this.f327b) {
                        Locale locale3 = Locale.US;
                        F6.b.i("notifyNewDeviceFound(" + j + "): " + p058e3.a.h(dVar.f38170a));
                    }
                    aVar = this.f329e;
                    if (aVar != null) {
                        aVar.N(dVar);
                    } else {
                        F6.b.j("no callback registered", false);
                    }
                    if (this.f328d.f38177b == 1) {
                        F6.b.e("SCAN_MECHANISM_FILTER_ONE > scanDevice(false)", this.f326a);
                        g();
                    }
                }
                return;
            }
            if (!TextUtils.isEmpty(name2)) {
                if (!Objects.equals(this.f328d.f38178d, name2)) {
                    f fVar3 = this.f328d;
                    if (fVar3.f38179e && name2.contains(fVar3.f38178d)) {
                        if (TextUtils.isEmpty(this.f328d.f38181g)) {
                            bluetoothClass = bluetoothDevice.getBluetoothClass();
                            if (7936 != this.f328d.f38189q) {
                                majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                                i10 = this.f328d.f38189q;
                                if (majorDeviceClass != i10) {
                                    if (i10 == 1024) {
                                        if (ve.a.x(bluetoothClass, 0)) {
                                        }
                                    } else if (this.f327b) {
                                        F6.b.i(" not matched");
                                        F6.b.i(String.format("major device class(0x%04X) not matched(0x%04X)", Integer.valueOf(bluetoothClass.getMajorDeviceClass()), Integer.valueOf(this.f328d.f38189q)));
                                    }
                                }
                            }
                            zE = e(bluetoothDevice);
                        } else {
                            bluetoothClass = bluetoothDevice.getBluetoothClass();
                            if (7936 != this.f328d.f38189q) {
                                majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                                i10 = this.f328d.f38189q;
                                if (majorDeviceClass != i10) {
                                    if (i10 == 1024) {
                                        if (ve.a.x(bluetoothClass, 0)) {
                                        }
                                    } else if (this.f327b) {
                                        F6.b.i(" not matched");
                                        F6.b.i(String.format("major device class(0x%04X) not matched(0x%04X)", Integer.valueOf(bluetoothClass.getMajorDeviceClass()), Integer.valueOf(this.f328d.f38189q)));
                                    }
                                }
                            }
                            zE = e(bluetoothDevice);
                        }
                    } else if (this.f327b) {
                        F6.b.i("conflict name: " + name2);
                    }
                } else if (TextUtils.isEmpty(this.f328d.f38181g) || Objects.equals(this.f328d.f38181g, bluetoothDevice.getAddress())) {
                    bluetoothClass = bluetoothDevice.getBluetoothClass();
                    if (7936 != this.f328d.f38189q) {
                        majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                        i10 = this.f328d.f38189q;
                        if (majorDeviceClass != i10) {
                            if (i10 == 1024) {
                                if (ve.a.x(bluetoothClass, 0) && !ve.a.x(bluetoothClass, 1) && (i11 = this.f328d.f38176a) != 17 && i11 != 18 && !p254u6.b.a(bluetoothDevice.getUuids(), new ParcelUuid[]{f325q})) {
                                    if (this.f327b) {
                                        F6.b.i("device feature uuid filter failed");
                                    }
                                }
                            } else if (this.f327b) {
                                F6.b.i(" not matched");
                                F6.b.i(String.format("major device class(0x%04X) not matched(0x%04X)", Integer.valueOf(bluetoothClass.getMajorDeviceClass()), Integer.valueOf(this.f328d.f38189q)));
                            }
                        }
                    }
                    zE = e(bluetoothDevice);
                } else if (this.f327b) {
                    F6.b.i("address not match:".concat(p058e3.a.j(bluetoothDevice.getAddress())));
                }
                if (zE) {
                    return;
                }
                concurrentHashMap.put(address, dVar);
                if (this.f327b) {
                    Locale locale4 = Locale.US;
                    F6.b.i("notifyNewDeviceFound(" + j + "): " + p058e3.a.h(dVar.f38170a));
                }
                aVar = this.f329e;
                if (aVar != null) {
                    aVar.N(dVar);
                } else {
                    F6.b.j("no callback registered", false);
                }
                if (this.f328d.f38177b == 1) {
                    F6.b.e("SCAN_MECHANISM_FILTER_ONE > scanDevice(false)", this.f326a);
                    g();
                }
            }
        } else {
            Locale locale5 = Locale.US;
            F6.b.j("low rssi:(" + i3 + ") < " + i15, false);
        }
        zE = false;
        if (zE) {
            return;
        }
        concurrentHashMap.put(address, dVar);
        if (this.f327b) {
            Locale locale6 = Locale.US;
            F6.b.i("notifyNewDeviceFound(" + j + "): " + p058e3.a.h(dVar.f38170a));
        }
        aVar = this.f329e;
        if (aVar != null) {
            aVar.N(dVar);
        } else {
            F6.b.j("no callback registered", false);
        }
        if (this.f328d.f38177b == 1) {
            F6.b.e("SCAN_MECHANISM_FILTER_ONE > scanDevice(false)", this.f326a);
            g();
        }
    }

    public final boolean c() {
        if (this.j) {
            F6.b.k("please call ScannerPresenter.onDestroy() method first");
            return false;
        }
        this.f326a = p195p6.a.c;
        this.f327b = p195p6.a.f37125d;
        this.f332h = p195p6.a.t(this.c);
        if (this.f328d == null) {
            F6.b.j("create new ScannerParams", this.f327b);
            this.f328d = new f(0);
        }
        if (this.f331g == null) {
            HandlerThread handlerThread = new HandlerThread("ScannerPresenter");
            this.f330f = handlerThread;
            handlerThread.start();
            this.f331g = new Handler(this.f330f.getLooper());
        }
        if (this.f329e == null) {
            F6.b.j("callback is null", this.f327b);
        }
        A6.a.i(this.c, this.f335m, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.j = true;
        F6.b.j("scan presenter initialized", this.f326a);
        return true;
    }

    public abstract boolean e(BluetoothDevice bluetoothDevice);

    public final void f() {
        Handler handler = this.f331g;
        if (handler == null) {
            F6.b.j("mHandler == null", false);
            return;
        }
        b bVar = this.f336n;
        handler.removeCallbacks(bVar);
        this.f331g.postDelayed(bVar, this.f328d.j);
    }

    public abstract boolean g();

    public abstract boolean h();

    public void i() {
        F6.b.e("onDestroy", this.f326a);
        Context context = this.c;
        if (context != null) {
            try {
                context.unregisterReceiver(this.f335m);
            } catch (Exception unused) {
            }
        }
        this.f329e = null;
        l();
        Handler handler = this.f331g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f331g = null;
        }
        HandlerThread handlerThread = this.f330f;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f330f = null;
        }
        this.j = false;
        F6.b.i("scan presenter destroyed");
    }

    public final synchronized boolean j() {
        if (!this.j) {
            F6.b.k("presenter not initialized");
            return false;
        }
        BluetoothAdapter bluetoothAdapter = this.f332h;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            F6.b.k("Bluetooth not enabled, ignore scan process.");
            return false;
        }
        int i3 = this.f333i;
        if (i3 != 1 && i3 != 2) {
            a(1);
            Handler handler = this.f331g;
            if (handler != null) {
                handler.removeCallbacks(this.f336n);
                this.f331g.removeCallbacks(this.f338p);
            }
            this.k = 0L;
            f fVar = this.f328d;
            if (fVar != null) {
                if (this.f326a) {
                    F6.b.i(fVar.toString());
                }
                this.f337o = this.f328d.k;
            } else {
                this.f337o = false;
            }
            this.f334l.clear();
            if (k()) {
                f();
                return true;
            }
            F6.b.i("scanLeDevice failed");
            l();
            return false;
        }
        F6.b.l("scan procedure is already started.", this.f326a);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis < this.k) {
            this.k = 0L;
        }
        long j = timeInMillis - this.k;
        long j2 = this.f328d.j;
        if (j > j2) {
            Locale locale = Locale.US;
            F6.b.d("exceed " + j2 + " ms , no scan response received since last time");
            g();
        } else {
            f();
        }
        return true;
    }

    public abstract boolean k();

    public abstract boolean l();
}
