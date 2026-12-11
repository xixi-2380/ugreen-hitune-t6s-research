package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.location.service.LocationService;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static f f16973d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f16978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BluetoothAdapter f16979h;
    private String k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16984o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16985p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16986q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16987r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConcurrentMap<String, ScanResult> f16976e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ConcurrentMap<String, List<ScanResult>> f16977f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f16980i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f16974a = false;
    private volatile boolean j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f16981l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f16982m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Object f16983n = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16975b = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16988s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f16989t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f16990u = 0;

    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16992b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16993d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16994e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16995f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16996g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f16997h;

        public a(String str, String str2, int i3, long j) {
            this.f16992b = str;
            this.c = str2;
            this.f16996g = -i3;
            this.f16997h = j / 1000000;
        }

        public String a() {
            return this.f16992b.toUpperCase() + ";" + this.f16996g + ";" + this.f16997h;
        }

        public String toString() {
            return this.c + ";" + this.f16992b + ";" + this.f16993d + ";" + this.f16994e + ";" + this.f16995f + ";" + this.f16996g + ";" + this.f16997h;
        }

        public String b() {
            return this.f16994e + "," + this.f16995f + "," + this.f16996g;
        }

        public void a(int i3) {
            this.f16994e = i3;
        }

        public void b(int i3) {
            this.f16995f = i3;
        }

        public void a(String str) {
            this.f16993d = str;
        }
    }

    public class b implements Comparator<a> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar.f16996g - aVar2.f16996g;
        }
    }

    private f() {
    }

    private boolean f() {
        boolean z10;
        try {
            z10 = this.f16978g.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le") || this.f16978g.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        BluetoothAdapter bluetoothAdapter = this.f16979h;
        if (bluetoothAdapter != null && z10) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @TargetApi(21)
    private void g() {
        if (this.f16979h == null) {
            return;
        }
        try {
            this.f16983n = new g(this);
            this.f16979h.getBluetoothLeScanner().startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), (ScanCallback) this.f16983n);
            this.f16974a = true;
            if (d.a().b() != null || LocationService.a() == null) {
                return;
            }
            LocationService.a().postDelayed(new h(this), com.baidu.location.e.o.aK * 1000);
        } catch (Exception unused) {
        }
    }

    private void h() {
        this.f16976e.clear();
        this.f16984o = "";
        this.f16985p = -1;
        this.f16986q = -1;
        this.f16987r = "";
        this.k = "";
        this.f16975b = -1L;
    }

    private void i() {
        if (System.currentTimeMillis() - this.f16990u <= OkHttpUtils.DEFAULT_MILLISECONDS || d.a().b() == null) {
            return;
        }
        this.f16990u = System.currentTimeMillis();
        Handler handlerA = LocationService.a();
        if (handlerA != null) {
            handlerA.postDelayed(new i(this), 1000L);
            handlerA.postDelayed(new j(this), 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ConcurrentMap<String, ScanResult> concurrentMap = this.f16976e;
        if (concurrentMap == null || concurrentMap.values().size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f16976e.values());
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        c cVarB = d.a().b();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVarA = a((ScanResult) it.next());
            if (aVarA != null) {
                arrayList2.add(aVarA);
            }
        }
        if (arrayList2.size() > 0) {
            Collections.sort(arrayList2, new b());
            sb2.append(((a) arrayList2.get(0)).toString());
            for (int i3 = 1; i3 < arrayList2.size(); i3++) {
                sb2.append("|");
                sb2.append(((a) arrayList2.get(i3)).toString());
            }
            if (cVarB != null) {
                int size = arrayList2.size();
                if (size > cVarB.a()) {
                    size = cVarB.a();
                }
                this.f16985p = size;
                for (int i10 = 0; i10 < size; i10++) {
                    a aVar = (a) arrayList2.get(i10);
                    if (!TextUtils.isEmpty(aVar.f16993d) && cVarB.f16937h != null) {
                        for (int i11 = 0; i11 < cVarB.f16937h.length; i11++) {
                            if (TextUtils.equals(aVar.f16993d, cVarB.f16937h[i11])) {
                                sb3.append(((a) arrayList2.get(i10)).a());
                                sb3.append("|");
                                sb4.append(((a) arrayList2.get(i10)).b());
                                sb4.append("|");
                            }
                        }
                    }
                }
            }
        }
        if (TextUtils.isEmpty(sb3) || TextUtils.isEmpty(sb3.toString())) {
            this.f16984o = "";
        } else {
            this.f16984o = sb3.toString();
        }
        if (TextUtils.isEmpty(sb4) || TextUtils.isEmpty(sb4.toString())) {
            this.f16987r = "";
        } else {
            this.f16987r = sb4.toString();
        }
        this.k = sb2.toString();
        this.f16981l = System.currentTimeMillis();
    }

    private boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f16975b;
        long j2 = jCurrentTimeMillis - j;
        if (j2 > OkHttpUtils.DEFAULT_MILLISECONDS && j > 100000 && this.f16974a) {
            i();
        }
        return Math.abs(j2) <= 5000 && Math.abs(jCurrentTimeMillis - this.f16981l) <= 5000;
    }

    @TargetApi(21)
    public synchronized void c() {
        if (this.f16974a) {
            try {
                this.f16979h.getBluetoothLeScanner().stopScan((ScanCallback) this.f16983n);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f16980i = 0;
            this.f16974a = false;
            this.f16989t = System.currentTimeMillis();
            Context context = this.f16978g;
            if (context != null) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("BluetoothManager", 0).edit();
                editorEdit.putLong("lastStopScanBluetoothTime", this.f16989t);
                editorEdit.apply();
            }
            h();
        }
    }

    public int d() {
        return this.f16986q;
    }

    public synchronized String e() {
        if (!k() || TextUtils.isEmpty(this.f16987r)) {
            return null;
        }
        return this.f16987r;
    }

    @TargetApi(21)
    private a a(ScanResult scanResult) {
        if (TextUtils.isEmpty(scanResult.getDevice().getAddress()) || scanResult.getRssi() > 0) {
            return null;
        }
        a aVar = new a(scanResult.getDevice().getAddress().replaceAll(":", ""), scanResult.getDevice().getName(), scanResult.getRssi(), scanResult.getTimestampNanos());
        if (scanResult.getScanRecord() != null) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            for (int i3 = 2; i3 <= 5; i3++) {
                byte b10 = bytes[i3 + 2];
                if ((b10 & 255) == 2 && (bytes[i3 + 3] & 255) == 21) {
                    int i10 = ((bytes[i3 + 20] & 255) * 256) + (bytes[i3 + 21] & 255);
                    int i11 = ((bytes[i3 + 22] & 255) * 256) + (bytes[i3 + 23] & 255);
                    if (bytes.length > 26) {
                        aVar.a(a(Arrays.copyOfRange(bytes, 9, 25)));
                    }
                    aVar.a(i10);
                    aVar.b(i11);
                    return aVar;
                }
                byte b11 = bytes[i3];
                if (((b11 & 255) != 45 || (bytes[i3 + 1] & 255) != 36 || (b10 & 255) != 191 || (bytes[i3 + 3] & 255) != 22) && (b11 & 255) == 173 && (bytes[i3 + 1] & 255) == 119 && (b10 & 255) == 0) {
                    byte b12 = bytes[i3 + 3];
                }
            }
        }
        return aVar;
    }

    public synchronized void b() {
        if (f()) {
            if (!this.f16974a) {
                g();
            }
        }
    }

    public static synchronized f a() {
        try {
            if (f16973d == null) {
                f16973d = new f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16973d;
    }

    private static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b10 = bArr[i3];
            int i10 = i3 * 2;
            char[] cArr2 = c;
            cArr[i10] = cArr2[(b10 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b10 & 15];
        }
        String str = new String(cArr);
        try {
            return str.toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }
}
