package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f17004a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f17005b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BluetoothAdapter f17007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f17009g;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17006d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17010h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f17011i = null;
    private String j = null;
    private int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17012l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f17013m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ConcurrentMap<String, ScanResult> f17014n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Object f17015o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f17016p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17017q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f17018r = -1;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17020b;
        public long c;

        public a(String str, int i3, long j) {
            this.f17019a = str;
            this.f17020b = i3;
            this.c = j / 1000000;
        }

        public String toString() {
            return this.f17019a.toUpperCase() + ";" + this.f17020b + ";" + this.c;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17023b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f17024d;

        public b(String str, int i3, int i10, int i11) {
            this.f17022a = Integer.toHexString(i3);
            this.f17023b = Integer.toHexString(i10);
            this.c = i11;
            this.f17024d = str;
        }

        public String toString() {
            return this.f17024d + "," + this.f17022a + "," + this.f17023b + "," + this.c;
        }
    }

    public interface c {
        void a(boolean z10, String str, String str2, String str3);
    }

    public class d implements Comparator<b> {
        public d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.c - bVar2.c;
        }
    }

    public class e implements Comparator<a> {
        public e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar2.f17020b - aVar.f17020b;
        }
    }

    @TargetApi(21)
    public l(Context context) {
        this.f17008f = false;
        this.f17005b = context;
        if (this.f17007e == null) {
            try {
                this.f17007e = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
                this.f17008f = this.f17005b.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private String b(List<b> list, int i3) {
        if (list == null || list.size() <= 0) {
            this.f17012l = 0;
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Collections.sort(list, new d());
        sb2.append(list.get(0).toString());
        for (int i10 = 1; i10 < list.size() && i10 < i3; i10++) {
            sb2.append("|");
            sb2.append(list.get(i10).toString());
        }
        this.f17012l = list.size();
        return sb2.toString();
    }

    private boolean h() {
        return System.currentTimeMillis() - this.f17013m > 5000;
    }

    private boolean i() {
        return System.currentTimeMillis() - this.f17018r > 5000;
    }

    private void j() {
        this.f17011i = "";
        this.j = "";
        this.f17012l = -1;
        this.k = -1;
        this.f17013m = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[RETURN] */
    private boolean k() {
        Exception e10;
        String line;
        File file = new File(this.f17005b.getCacheDir(), "ibct");
        if (!file.exists()) {
            return false;
        }
        String str = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            line = null;
            str = "";
            while (true) {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    str = str + line;
                } catch (Exception e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    str = line;
                }
                e10.printStackTrace();
                str = line;
                if (str != null && !str.trim().equals("")) {
                    try {
                        if (System.currentTimeMillis() - Long.valueOf(str).longValue() < 259200) {
                            return true;
                        }
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            bufferedReader.close();
        } catch (Exception e12) {
            String str2 = str;
            e10 = e12;
            line = str2;
        }
        if (str != null) {
            if (System.currentTimeMillis() - Long.valueOf(str).longValue() < 259200) {
                return true;
            }
        }
        return false;
    }

    private void l() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f17005b.getCacheDir(), "ibct"));
            fileWriter.write(System.currentTimeMillis() + "");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    public b a(byte[] bArr, int i3, String str) {
        com.baidu.location.indoor.c cVarB;
        int i10 = -i3;
        if (str == null || i10 < 0 || (cVarB = com.baidu.location.indoor.d.a().b()) == null) {
            return null;
        }
        for (int i11 = 2; i11 <= 5; i11++) {
            byte b10 = bArr[i11 + 2];
            if ((b10 & 255) == 2 && (bArr[i11 + 3] & 255) == 21) {
                String strA = a(Arrays.copyOfRange(bArr, 9, 25));
                String[] strArrB = cVarB.b();
                if (strArrB != null && strArrB.length > 0) {
                    for (String str2 : strArrB) {
                        if (strA.equalsIgnoreCase(str2)) {
                            return new b(strA, ((bArr[i11 + 20] & 255) * 256) + (bArr[i11 + 21] & 255), ((bArr[i11 + 22] & 255) * 256) + (bArr[i11 + 23] & 255), i10);
                        }
                    }
                }
                return null;
            }
            byte b11 = bArr[i11];
            if (((b11 & 255) != 45 || (bArr[i11 + 1] & 255) != 36 || (b10 & 255) != 191 || (bArr[i11 + 3] & 255) != 22) && (b11 & 255) == 173 && (bArr[i11 + 1] & 255) == 119 && (b10 & 255) == 0) {
                byte b12 = bArr[i11 + 3];
            }
        }
        return null;
    }

    @TargetApi(21)
    public void c() {
        if (this.f17010h) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.f17007e.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan((ScanCallback) this.f17015o);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f17010h = false;
            this.f17017q = false;
            this.f17018r = -1L;
            j();
        }
    }

    public String d() {
        a(this.f17014n);
        return this.f17011i;
    }

    public long e() {
        return this.f17013m;
    }

    public boolean f() {
        return System.currentTimeMillis() - this.f17013m <= 20000;
    }

    private String a(List<a> list, int i3) {
        StringBuilder sb2 = new StringBuilder();
        Collections.sort(list, new e());
        sb2.append(list.get(0).toString());
        for (int i10 = 1; i10 < list.size() && i10 < i3; i10++) {
            sb2.append("|");
            sb2.append(list.get(i10).toString());
        }
        this.k = list.size();
        return sb2.toString();
    }

    public void b() {
        this.f17006d = false;
        this.c = false;
        this.f17017q = false;
        this.f17018r = -1L;
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b10 = bArr[i3];
            int i10 = i3 * 2;
            char[] cArr2 = f17004a;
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

    @TargetApi(21)
    private void a(ConcurrentMap<String, ScanResult> concurrentMap) {
        ArrayList<ScanResult> arrayList = new ArrayList(concurrentMap.values());
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ScanResult scanResult : arrayList) {
            arrayList3.add(new a(scanResult.getDevice().getAddress().replaceAll(":", ""), scanResult.getRssi(), scanResult.getTimestampNanos()));
            if (this.c) {
                scanResult.getScanRecord().getAdvertiseFlags();
                byte[] bytes = scanResult.getScanRecord().getBytes();
                if (bytes.length >= 26) {
                    b bVarA = a(bytes, scanResult.getRssi(), scanResult.getDevice().getAddress().replaceAll(":", ""));
                    if (bVarA != null) {
                        arrayList4.add(bVarA);
                    }
                    String strA = a(Arrays.copyOfRange(bytes, 9, 25));
                    arrayList2.add(strA);
                    map.put(strA, scanResult.getDevice().getName());
                    map2.put(strA, a(Arrays.copyOfRange(bytes, 0, 9)));
                    if (map3.get(strA) == null) {
                        map3.put(strA, 0);
                    }
                    map3.put(strA, Integer.valueOf(((Integer) map3.get(strA)).intValue() + 1));
                }
            }
        }
        String str = null;
        int iIntValue = 0;
        for (String str2 : map3.keySet()) {
            if (((Integer) map3.get(str2)).intValue() > iIntValue) {
                iIntValue = ((Integer) map3.get(str2)).intValue();
                str = str2;
            }
        }
        boolean z10 = iIntValue > 3;
        c cVar = this.f17009g;
        if (cVar != null && this.c) {
            cVar.a(z10, str, (String) map.get(str), (String) map2.get(str));
            this.c = false;
        }
        if (arrayList3.size() > 2) {
            this.f17011i = a(arrayList3, 32);
            this.j = b(arrayList4, 32);
        } else {
            this.f17011i = "";
            this.j = "";
        }
        if (this.f17010h && com.baidu.location.indoor.d.a().b() != null && h() && !this.f17017q && i()) {
            g();
        }
    }

    public boolean a() {
        BluetoothAdapter bluetoothAdapter = this.f17007e;
        if (bluetoothAdapter != null && this.f17008f) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public boolean a(c cVar) {
        if (this.c || this.f17006d) {
            return false;
        }
        this.f17006d = true;
        if (!a() || k()) {
            return false;
        }
        l();
        this.f17009g = cVar;
        return true;
    }

    private void g() {
    }
}
