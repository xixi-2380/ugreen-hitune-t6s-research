package com.baidu.location.d;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.C0740x;
import com.baidu.location.e.o;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f16587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f16588b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f16589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Class<?> f16590n;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f16591A;
    private TelephonyManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TelephonyManager f16592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TelephonyManager f16593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SubscriptionManager f16594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.baidu.location.d.a f16595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.baidu.location.d.a f16596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.baidu.location.d.a> f16597i;
    private d j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16598l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f16599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C0088b f16600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f16601q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16602r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16604t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16605u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f16606v;
    private long w;
    private final Object x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f16607y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f16608z;

    public class a extends TelephonyManager$CellInfoCallback {
        private a() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            b.this.n();
        }

        public void onError(int i3, Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.d.b$b, reason: collision with other inner class name */
    public class C0088b extends TelephonyManager$CellInfoCallback {
        private C0088b() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (b.this.f16603s) {
                b bVar = b.this;
                bVar.f16602r = !bVar.f16602r;
            }
            if (!b.this.f16603s || b.this.f16602r) {
                b.this.n();
            }
        }
    }

    public class c extends TelephonyManager$CellInfoCallback {
        private c() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (b.this.f16603s) {
                b bVar = b.this;
                bVar.f16602r = !bVar.f16602r;
            }
            if (!b.this.f16603s || b.this.f16602r) {
                b.this.n();
            }
        }
    }

    public class d extends PhoneStateListener {
        public d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            b.this.f16607y.post(new com.baidu.location.d.c(this));
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            com.baidu.location.d.a aVar;
            int cdmaDbm;
            if (b.this.f16595g != null) {
                if (b.this.f16595g.f16581i == 'g') {
                    aVar = b.this.f16595g;
                    cdmaDbm = signalStrength.getGsmSignalStrength();
                } else {
                    if (b.this.f16595g.f16581i != 'c') {
                        return;
                    }
                    aVar = b.this.f16595g;
                    cdmaDbm = signalStrength.getCdmaDbm();
                }
                aVar.f16580h = cdmaDbm;
            }
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f16613a = new b();
    }

    public static class f implements Comparator<i> {
        private f() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f16691g - iVar2.f16691g;
        }
    }

    private b() {
        this.c = null;
        this.f16592d = null;
        this.f16593e = null;
        this.f16594f = null;
        this.f16595g = new com.baidu.location.d.a();
        this.f16596h = null;
        this.f16597i = null;
        this.j = null;
        this.k = false;
        this.f16598l = false;
        this.f16602r = true;
        this.f16603s = false;
        this.f16604t = false;
        this.f16605u = -1;
        this.f16606v = -1;
        this.w = 0L;
        this.x = new Object();
        this.f16607y = new Handler();
        this.f16608z = false;
        this.f16591A = 30;
        if (Build.VERSION.SDK_INT >= 30) {
            this.f16608z = o.b("android.telephony.TelephonyManager$CellInfoCallback");
        }
    }

    private static int a(int i3) {
        if (i3 == Integer.MAX_VALUE) {
            return -1;
        }
        return i3;
    }

    private int b(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    private void d(com.baidu.location.d.a aVar) {
        com.baidu.location.d.a aVar2;
        com.baidu.location.d.a aVar3 = this.f16595g;
        if (aVar.b() && ((aVar2 = this.f16595g) == null || !aVar2.a(aVar) || a(this.f16595g, aVar))) {
            this.f16595g = aVar;
        }
        if (aVar.b()) {
            if (aVar3 == null || !aVar3.a(aVar)) {
                if (!aVar.b()) {
                    List<com.baidu.location.d.a> list = this.f16597i;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.f16597i.size();
                com.baidu.location.d.a aVar4 = size == 0 ? null : this.f16597i.get(size - 1);
                if (aVar4 != null) {
                    long j = aVar4.f16575b;
                    com.baidu.location.d.a aVar5 = this.f16595g;
                    if (j == aVar5.f16575b && aVar4.f16574a == aVar5.f16574a) {
                        return;
                    }
                }
                this.f16597i.add(this.f16595g);
                if (this.f16597i.size() > 3) {
                    this.f16597i.remove(0);
                }
                k();
                this.f16598l = false;
            }
        }
    }

    public static String i() {
        String str = f16589m;
        if (str == null || str.length() == 0) {
            return null;
        }
        return f16589m.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "");
    }

    private void j() {
        String strF = o.f();
        if (strF == null) {
            return;
        }
        File file = new File(d1.p(File.separator, "lcvif2.dat", androidx.compose.foundation.text.o.w(strF)));
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                long j = 0;
                randomAccessFile.seek(0L);
                if (System.currentTimeMillis() - randomAccessFile.readLong() > 60000) {
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                int i3 = 0;
                while (i3 < 3) {
                    long j2 = randomAccessFile.readLong();
                    int i10 = randomAccessFile.readInt();
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    long j3 = randomAccessFile.readLong();
                    int i13 = randomAccessFile.readInt();
                    char c10 = i13 == 1 ? 'g' : (char) 0;
                    long j9 = j;
                    if (i13 == 2) {
                        c10 = 'c';
                    }
                    if (j2 != j9) {
                        com.baidu.location.d.a aVar = new com.baidu.location.d.a(i12, j3, i10, i11, 0, c10, -1);
                        aVar.f16579g = j2;
                        if (aVar.b()) {
                            this.f16598l = true;
                            this.f16597i.add(aVar);
                        }
                    }
                    i3++;
                    j = j9;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
                file.delete();
            }
        }
    }

    private void k() {
        List<com.baidu.location.d.a> list = this.f16597i;
        if (list == null && this.f16596h == null) {
            return;
        }
        if (list == null && this.f16596h != null) {
            LinkedList linkedList = new LinkedList();
            this.f16597i = linkedList;
            linkedList.add(this.f16596h);
        }
        String strF = o.f();
        if (strF == null || this.f16597i == null) {
            return;
        }
        File file = new File(d1.p(File.separator, "lcvif2.dat", androidx.compose.foundation.text.o.w(strF)));
        int size = this.f16597i.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.f16597i.get(size - 1).f16579g);
            randomAccessFile.writeInt(size);
            for (int i3 = 0; i3 < 3 - size; i3++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i10 = 0; i10 < size; i10++) {
                randomAccessFile.writeLong(this.f16597i.get(i10).f16579g);
                randomAccessFile.writeInt(this.f16597i.get(i10).c);
                randomAccessFile.writeInt(this.f16597i.get(i10).f16576d);
                randomAccessFile.writeInt(this.f16597i.get(i10).f16574a);
                randomAccessFile.writeLong(this.f16597i.get(i10).f16575b);
                if (this.f16597i.get(i10).f16581i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.f16597i.get(i10).f16581i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private void l() {
        if (this.f16599o == null) {
            this.f16599o = new a();
        }
        this.c.requestCellInfoUpdate(com.baidu.location.f.getServiceContext().getMainExecutor(), this.f16599o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m() {
        CellLocation cellLocation;
        try {
            com.baidu.location.d.a aVarA = a(this.f16595g, this.c, false);
            if (aVarA != null) {
                d(aVarA);
            }
            if (Build.VERSION.SDK_INT <= 28 && (aVarA == null || !aVarA.b())) {
                try {
                    cellLocation = this.c.getCellLocation();
                } catch (Throwable unused) {
                    cellLocation = null;
                }
                if (cellLocation != null) {
                    a(cellLocation);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            m();
            synchronized (this.x) {
                this.x.notifyAll();
            }
        } catch (Exception unused) {
        }
        com.baidu.location.developerextra.b.a().e();
    }

    public String c(com.baidu.location.d.a aVar) {
        int i3;
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(aVar.f16581i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(aVar.c), Integer.valueOf(aVar.f16576d), Integer.valueOf(aVar.f16574a), Long.valueOf(aVar.f16575b), Integer.valueOf(aVar.f16580h)));
        if (aVar.f16577e < Integer.MAX_VALUE && (i3 = aVar.f16578f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(((double) i3) / 14400.0d), Double.valueOf(((double) aVar.f16577e) / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(aVar.f16579g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(aVar.f16582l);
        stringBuffer.append("&clp=");
        stringBuffer.append(aVar.k);
        if (aVar.f16585o != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(aVar.f16585o);
        }
        if (Build.VERSION.SDK_INT >= 28 && aVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(aVar.j);
        }
        try {
            List<com.baidu.location.d.a> list = this.f16597i;
            if (list != null && list.size() > 0) {
                int size = this.f16597i.size();
                stringBuffer.append("&clt=");
                for (int i10 = 0; i10 < size; i10++) {
                    com.baidu.location.d.a aVar2 = this.f16597i.get(i10);
                    if (aVar2 != null) {
                        int i11 = aVar2.c;
                        if (i11 != aVar.c) {
                            stringBuffer.append(i11);
                        }
                        stringBuffer.append("|");
                        int i12 = aVar2.f16576d;
                        if (i12 != aVar.f16576d) {
                            stringBuffer.append(i12);
                        }
                        stringBuffer.append("|");
                        int i13 = aVar2.f16574a;
                        if (i13 != aVar.f16574a) {
                            stringBuffer.append(i13);
                        }
                        stringBuffer.append("|");
                        long j = aVar2.f16575b;
                        if (j != aVar.f16575b) {
                            stringBuffer.append(j);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - aVar2.f16579g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (f16587a > 100) {
            f16587a = 0;
        }
        stringBuffer.append("&cs=" + (f16587a + (f16588b << 8)));
        String str = aVar.f16583m;
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append("&cl_list=");
        stringBuffer.append(i());
        return stringBuffer.toString();
    }

    public int e() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return 0;
        }
        try {
            return telephonyManager.getNetworkType();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b A[Catch: Exception -> 0x0114, TRY_LEAVE, TryCatch #2 {Exception -> 0x0114, blocks: (B:10:0x0017, B:12:0x0020, B:14:0x0024, B:16:0x0031, B:18:0x003b, B:75:0x0102, B:76:0x0104, B:84:0x0113, B:77:0x0105, B:81:0x0110), top: B:108:0x0017, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2 A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x0041, B:23:0x0045, B:24:0x0053, B:26:0x0063, B:28:0x0066, B:31:0x006c, B:33:0x006f, B:34:0x0071, B:36:0x0077, B:38:0x007d, B:40:0x0082, B:42:0x0088, B:44:0x008c, B:45:0x008e, B:49:0x009e, B:51:0x00a2, B:52:0x00a9, B:54:0x00ad, B:56:0x00be, B:58:0x00c4, B:60:0x00c8, B:61:0x00ca, B:65:0x00da, B:67:0x00de, B:68:0x00e5, B:70:0x00e9, B:72:0x00fa, B:62:0x00d1, B:64:0x00d5, B:71:0x00f8, B:46:0x0095, B:48:0x0099, B:55:0x00bc, B:39:0x0080), top: B:104:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x0041, B:23:0x0045, B:24:0x0053, B:26:0x0063, B:28:0x0066, B:31:0x006c, B:33:0x006f, B:34:0x0071, B:36:0x0077, B:38:0x007d, B:40:0x0082, B:42:0x0088, B:44:0x008c, B:45:0x008e, B:49:0x009e, B:51:0x00a2, B:52:0x00a9, B:54:0x00ad, B:56:0x00be, B:58:0x00c4, B:60:0x00c8, B:61:0x00ca, B:65:0x00da, B:67:0x00de, B:68:0x00e5, B:70:0x00e9, B:72:0x00fa, B:62:0x00d1, B:64:0x00d5, B:71:0x00f8, B:46:0x0095, B:48:0x0099, B:55:0x00bc, B:39:0x0080), top: B:104:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00de A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x0041, B:23:0x0045, B:24:0x0053, B:26:0x0063, B:28:0x0066, B:31:0x006c, B:33:0x006f, B:34:0x0071, B:36:0x0077, B:38:0x007d, B:40:0x0082, B:42:0x0088, B:44:0x008c, B:45:0x008e, B:49:0x009e, B:51:0x00a2, B:52:0x00a9, B:54:0x00ad, B:56:0x00be, B:58:0x00c4, B:60:0x00c8, B:61:0x00ca, B:65:0x00da, B:67:0x00de, B:68:0x00e5, B:70:0x00e9, B:72:0x00fa, B:62:0x00d1, B:64:0x00d5, B:71:0x00f8, B:46:0x0095, B:48:0x0099, B:55:0x00bc, B:39:0x0080), top: B:104:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9 A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x0041, B:23:0x0045, B:24:0x0053, B:26:0x0063, B:28:0x0066, B:31:0x006c, B:33:0x006f, B:34:0x0071, B:36:0x0077, B:38:0x007d, B:40:0x0082, B:42:0x0088, B:44:0x008c, B:45:0x008e, B:49:0x009e, B:51:0x00a2, B:52:0x00a9, B:54:0x00ad, B:56:0x00be, B:58:0x00c4, B:60:0x00c8, B:61:0x00ca, B:65:0x00da, B:67:0x00de, B:68:0x00e5, B:70:0x00e9, B:72:0x00fa, B:62:0x00d1, B:64:0x00d5, B:71:0x00f8, B:46:0x0095, B:48:0x0099, B:55:0x00bc, B:39:0x0080), top: B:104:0x0041 }] */
    public com.baidu.location.d.a f() {
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2;
        TelephonyManager telephonyManager3;
        TelephonyManager telephonyManager4;
        com.baidu.location.d.a aVar;
        com.baidu.location.d.a aVar2 = this.f16595g;
        if ((aVar2 == null || !aVar2.a() || !this.f16595g.b()) && this.c != null) {
            try {
                m();
                if (Build.VERSION.SDK_INT >= 29 && this.f16608z && System.currentTimeMillis() - this.w > 30000) {
                    this.w = System.currentTimeMillis();
                    if (this.f16604t) {
                        boolean z10 = false;
                        try {
                            if (this.f16594f == null) {
                                this.f16594f = (SubscriptionManager) com.baidu.location.f.getServiceContext().getSystemService("telephony_subscription_service");
                            }
                            int[] subscriptionIds = this.f16594f.getSubscriptionIds(0);
                            int[] subscriptionIds2 = this.f16594f.getSubscriptionIds(1);
                            int i3 = -1;
                            int i10 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                            if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                                i3 = subscriptionIds2[0];
                            }
                            if (SubscriptionManager.isValidSubscriptionId(i10) && SubscriptionManager.isValidSubscriptionId(i3)) {
                                this.f16603s = true;
                            } else {
                                this.f16603s = false;
                            }
                            if (SubscriptionManager.isValidSubscriptionId(i10)) {
                                if (this.f16592d == null) {
                                    telephonyManager3 = this.c;
                                } else if (this.f16605u != i10) {
                                    this.f16592d = null;
                                    telephonyManager3 = this.c;
                                } else {
                                    if (this.f16600p == null) {
                                        this.f16600p = new C0088b();
                                    }
                                    telephonyManager4 = this.f16592d;
                                    if (telephonyManager4 != null) {
                                        telephonyManager4.requestCellInfoUpdate(com.baidu.location.f.getServiceContext().getMainExecutor(), this.f16600p);
                                        z10 = true;
                                    }
                                }
                                this.f16592d = telephonyManager3.createForSubscriptionId(i10);
                                if (this.f16600p == null) {
                                    this.f16600p = new C0088b();
                                }
                                telephonyManager4 = this.f16592d;
                                if (telephonyManager4 != null) {
                                    telephonyManager4.requestCellInfoUpdate(com.baidu.location.f.getServiceContext().getMainExecutor(), this.f16600p);
                                    z10 = true;
                                }
                            } else {
                                this.f16592d = null;
                            }
                            if (SubscriptionManager.isValidSubscriptionId(i3)) {
                                if (this.f16593e == null) {
                                    telephonyManager = this.c;
                                } else if (this.f16606v != i3) {
                                    this.f16593e = null;
                                    telephonyManager = this.c;
                                } else {
                                    if (this.f16601q == null) {
                                        this.f16601q = new c();
                                    }
                                    telephonyManager2 = this.f16593e;
                                    if (telephonyManager2 != null) {
                                        telephonyManager2.requestCellInfoUpdate(com.baidu.location.f.getServiceContext().getMainExecutor(), this.f16601q);
                                        z10 = true;
                                    }
                                }
                                this.f16593e = telephonyManager.createForSubscriptionId(i3);
                                if (this.f16601q == null) {
                                    this.f16601q = new c();
                                }
                                telephonyManager2 = this.f16593e;
                                if (telephonyManager2 != null) {
                                    telephonyManager2.requestCellInfoUpdate(com.baidu.location.f.getServiceContext().getMainExecutor(), this.f16601q);
                                    z10 = true;
                                }
                            } else {
                                this.f16593e = null;
                            }
                            this.f16605u = i10;
                            this.f16606v = i3;
                        } catch (Exception unused) {
                        }
                        if (!z10) {
                            l();
                        }
                    } else {
                        l();
                    }
                    synchronized (this.x) {
                        try {
                            this.x.wait(100);
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        }
        com.baidu.location.d.a aVar3 = this.f16595g;
        if (aVar3 != null && aVar3.e()) {
            this.f16596h = null;
            this.f16596h = new com.baidu.location.d.a(this.f16595g);
        }
        com.baidu.location.d.a aVar4 = this.f16595g;
        if (aVar4 != null && aVar4.d() && (aVar = this.f16596h) != null) {
            com.baidu.location.d.a aVar5 = this.f16595g;
            if (aVar5.f16581i == 'g') {
                aVar5.f16576d = aVar.f16576d;
                aVar5.c = aVar.c;
            }
        }
        return this.f16595g;
    }

    public String g() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.c;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return B.b(simState, "&sim=");
    }

    public int h() {
        return 0;
    }

    public static int a(CellIdentityNr cellIdentityNr) {
        try {
            return o.a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    public String b(com.baidu.location.d.a aVar) {
        try {
            String strE = e(aVar);
            if (strE == null || strE.equals("")) {
                return strE;
            }
            strE.equals("&nc=");
            return strE;
        } catch (Throwable th) {
            th.printStackTrace();
            if ("".equals("&nc=")) {
                return null;
            }
            return "";
        }
    }

    public synchronized void c() {
        TelephonyManager telephonyManager;
        try {
            if (this.k) {
                d dVar = this.j;
                if (dVar != null && (telephonyManager = this.c) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.j = null;
                this.c = null;
                this.f16592d = null;
                this.f16593e = null;
                this.f16597i.clear();
                this.f16597i = null;
                k();
                this.k = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i3 = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i3 = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i3;
        }
    }

    private static List<i> b(List<i> list) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new f());
        return list.subList(0, list.size());
    }

    @SuppressLint({"NewApi"})
    private String e(com.baidu.location.d.a aVar) {
        com.baidu.location.d.a aVarA;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = null;
        try {
            List<CellInfo> allCellInfo = this.c.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                sb2.append("&nc=");
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (aVarA = a(cellInfo, this.f16595g, this.c)) != null) {
                        if (aVarA.f16574a != -1 && aVarA.f16575b != -1) {
                            sb2.append(aVarA.c);
                            sb2.append("|");
                            sb2.append(aVarA.f16576d);
                            sb2.append("|");
                            sb2.append(aVarA.f16574a);
                            sb2.append("|");
                            sb2.append(aVarA.f16575b);
                            sb2.append("|");
                            sb2.append(aVarA.f16580h);
                            sb2.append(";");
                        }
                        if (Build.VERSION.SDK_INT > 28 && aVarA.k == 6 && aVarA.f16585o != null && aVarA.b()) {
                            if (sb3 == null) {
                                StringBuilder sb4 = new StringBuilder();
                                try {
                                    sb4.append("&ncnr=");
                                    sb3 = sb4;
                                } catch (Throwable unused) {
                                    sb3 = sb4;
                                }
                            }
                            sb3.append(aVarA.h());
                            sb3.append("_");
                            sb3.append(aVarA.f16585o);
                            sb3.append(";");
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        if (sb3 == null) {
            return sb2.toString();
        }
        return sb2.toString() + sb3.toString();
    }

    public boolean d() {
        return this.f16598l;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00b2 A[PHI: r13
  0x00b2: PHI (r13v12 int) = (r13v7 int), (r13v13 int) binds: [B:25:0x00d6, B:14:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x0054  */
    @SuppressLint({"NewApi"})
    public static com.baidu.location.d.a a(CellInfo cellInfo, com.baidu.location.d.a aVar, TelephonyManager telephonyManager) {
        int iIntValue;
        CellIdentityNr cellIdentityNrJ;
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        int i3 = Build.VERSION.SDK_INT;
        com.baidu.location.d.a aVar2 = new com.baidu.location.d.a();
        boolean z10 = true;
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            aVar2.c = a(cellIdentity.getMcc());
            aVar2.f16576d = a(cellIdentity.getMnc());
            aVar2.f16574a = a(cellIdentity.getLac());
            aVar2.f16575b = a(cellIdentity.getCid());
            aVar2.f16581i = 'g';
            aVar2.f16580h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            aVar2.k = 2;
            if (i3 >= 28) {
                aVar2.j = cellInfo.getCellConnectionStatus();
            }
        } else if (cellInfo instanceof CellInfoCdma) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
            aVar2.f16577e = cellIdentity2.getLatitude();
            aVar2.f16578f = cellIdentity2.getLongitude();
            aVar2.f16576d = a(cellIdentity2.getSystemId());
            aVar2.f16574a = a(cellIdentity2.getNetworkId());
            aVar2.f16575b = a(cellIdentity2.getBasestationId());
            aVar2.f16581i = 'c';
            aVar2.f16580h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
            aVar2.k = 1;
            if (i3 >= 28) {
                aVar2.j = cellInfo.getCellConnectionStatus();
            }
            if (aVar == null || (iIntValue = aVar.c) <= 0) {
                try {
                    String networkOperator = telephonyManager.getNetworkOperator();
                    if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3 || (iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue()) < 0) {
                        iIntValue = -1;
                    }
                } catch (Exception unused) {
                }
                if (iIntValue > 0) {
                    aVar2.c = iIntValue;
                }
            } else {
                aVar2.c = iIntValue;
            }
        } else if (cellInfo instanceof CellInfoLte) {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
            aVar2.c = a(cellIdentity3.getMcc());
            aVar2.f16576d = a(cellIdentity3.getMnc());
            aVar2.f16574a = a(cellIdentity3.getTac());
            aVar2.f16575b = a(cellIdentity3.getCi());
            aVar2.f16581i = 'g';
            aVar2.f16580h = cellInfoLte.getCellSignalStrength().getAsuLevel();
            aVar2.k = 3;
            if (i3 >= 28) {
                aVar2.j = cellInfo.getCellConnectionStatus();
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            try {
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    aVar2.c = a(cellIdentity4.getMcc());
                    aVar2.f16576d = a(cellIdentity4.getMnc());
                    aVar2.f16574a = a(cellIdentity4.getLac());
                    aVar2.f16575b = a(cellIdentity4.getCid());
                    aVar2.f16581i = 'g';
                    aVar2.f16580h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    aVar2.k = 4;
                    if (Build.VERSION.SDK_INT >= 28) {
                        aVar2.j = cellInfo.getCellConnectionStatus();
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (C0740x.p(cellInfo)) {
                        CellIdentityTdscdma cellIdentity5 = C0740x.l(cellInfo).getCellIdentity();
                        if (cellIdentity5.getMccString() != null) {
                            try {
                                aVar2.c = Integer.valueOf(cellIdentity5.getMccString()).intValue();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (cellIdentity5.getMncString() != null) {
                            try {
                                aVar2.f16576d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                            } catch (Throwable unused3) {
                            }
                        }
                        aVar2.f16574a = a(cellIdentity5.getLac());
                        aVar2.f16575b = a(cellIdentity5.getCid());
                        aVar2.f16581i = 'g';
                        aVar2.f16580h = C0740x.l(cellInfo).getCellSignalStrength().getAsuLevel();
                        aVar2.k = 5;
                        if (Build.VERSION.SDK_INT >= 28) {
                            aVar2.j = cellInfo.getCellConnectionStatus();
                        }
                    } else if (C0740x.r(cellInfo)) {
                        try {
                            cellIdentityNrJ = C0740x.j(C0740x.k(cellInfo).getCellIdentity());
                        } catch (Throwable th) {
                            th.printStackTrace();
                            cellIdentityNrJ = null;
                        }
                        if (cellIdentityNrJ != null) {
                            if (cellIdentityNrJ.getMccString() != null) {
                                try {
                                    aVar2.c = Integer.valueOf(cellIdentityNrJ.getMccString()).intValue();
                                } catch (Throwable unused4) {
                                }
                            }
                            if (cellIdentityNrJ.getMncString() != null) {
                                try {
                                    aVar2.f16576d = Integer.valueOf(cellIdentityNrJ.getMncString()).intValue();
                                } catch (Throwable unused5) {
                                }
                            }
                            int iA = a(cellIdentityNrJ.getTac());
                            aVar2.f16574a = iA;
                            if (iA == -1) {
                                try {
                                    aVar2.f16574a = a(a(cellIdentityNrJ));
                                } catch (Throwable unused6) {
                                }
                            }
                            if (aVar2.f16574a == -1) {
                                try {
                                    aVar2.f16574a = a(a(cellIdentityNrJ.toString()));
                                } catch (Throwable unused7) {
                                }
                            }
                            if (aVar2.f16574a == -1) {
                                aVar2.f16574a = cellIdentityNrJ.getTac();
                            }
                            if (cellIdentityNrJ.getNci() != Long.MAX_VALUE) {
                                aVar2.f16575b = cellIdentityNrJ.getNci();
                            }
                            aVar2.f16581i = 'g';
                            aVar2.k = 6;
                            if (Build.VERSION.SDK_INT >= 28) {
                                aVar2.j = cellInfo.getCellConnectionStatus();
                            }
                            CellSignalStrengthNr cellSignalStrengthNrM = C0740x.m(C0740x.k(cellInfo).getCellSignalStrength());
                            aVar2.f16580h = cellSignalStrengthNrM.getAsuLevel();
                            if (aVar2.b()) {
                                Locale locale = Locale.US;
                                aVar2.f16585o = cellSignalStrengthNrM.getCsiRsrp() + "|" + cellSignalStrengthNrM.getCsiRsrq() + "|" + cellSignalStrengthNrM.getCsiSinr() + "|" + cellSignalStrengthNrM.getDbm() + "|" + cellSignalStrengthNrM.getLevel() + "|" + cellSignalStrengthNrM.getSsRsrp() + "|" + cellSignalStrengthNrM.getSsRsrq() + "|" + cellSignalStrengthNrM.getSsSinr();
                            }
                        }
                    }
                }
            } catch (Exception unused8) {
            }
        }
        try {
            if (i3 >= 30) {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            aVar2.f16579g = jCurrentTimeMillis - jElapsedRealtimeNanos;
        } catch (Error unused9) {
            aVar2.f16579g = System.currentTimeMillis();
        }
        return aVar2;
    }

    public synchronized void b() {
        d dVar;
        if (this.k) {
            return;
        }
        if (com.baidu.location.f.isServing) {
            this.c = (TelephonyManager) com.baidu.location.f.getServiceContext().getSystemService("phone");
            this.f16597i = new LinkedList();
            this.j = new d();
            j();
            TelephonyManager telephonyManager = this.c;
            if (telephonyManager != null && (dVar = this.j) != null) {
                if (Build.VERSION.SDK_INT < this.f16591A || !this.f16608z) {
                    try {
                        telephonyManager.listen(dVar, 1280);
                    } catch (Exception unused) {
                    }
                }
                this.k = true;
            }
        }
    }

    private com.baidu.location.d.a a(CellLocation cellLocation) {
        return a(cellLocation, false);
    }

    private com.baidu.location.d.a a(CellLocation cellLocation, boolean z10) {
        int iIntValue;
        if (cellLocation == null || this.c == null) {
            return null;
        }
        com.baidu.location.d.a aVar = new com.baidu.location.d.a();
        aVar.f16582l = 1;
        if (z10) {
            aVar.f();
        }
        aVar.f16579g = System.currentTimeMillis();
        try {
            String networkOperator = this.c.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    aVar.c = iIntValue < 0 ? this.f16595g.c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i3 = 0;
                    while (i3 < charArray.length && Character.isDigit(charArray[i3])) {
                        i3++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i3)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.f16595g.f16576d;
                }
                aVar.f16576d = iIntValue;
            }
            f16587a = this.c.getSimState();
        } catch (Exception unused) {
            f16588b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            aVar.f16574a = gsmCellLocation.getLac();
            aVar.f16575b = gsmCellLocation.getCid();
            aVar.f16581i = 'g';
        } else if (cellLocation instanceof CdmaCellLocation) {
            aVar.f16581i = 'c';
            if (f16590n == null) {
                try {
                    f16590n = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused2) {
                    f16590n = null;
                    return aVar;
                }
            }
            Class<?> cls = f16590n;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.f16595g.f16576d;
                    }
                    aVar.f16576d = systemId;
                    aVar.f16575b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    aVar.f16574a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        aVar.f16577e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        aVar.f16578f = baseStationLongitude;
                    }
                } catch (Exception unused3) {
                    f16588b = 3;
                    return aVar;
                }
            }
        }
        d(aVar);
        return aVar;
    }

    @SuppressLint({"NewApi"})
    public static com.baidu.location.d.a a(com.baidu.location.d.a aVar, TelephonyManager telephonyManager, boolean z10) {
        try {
            f16587a = telephonyManager.getSimState();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                ArrayList arrayList = new ArrayList();
                com.baidu.location.d.a aVar2 = null;
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo.isRegistered()) {
                        boolean z11 = aVar2 != null;
                        com.baidu.location.d.a aVarA = a(cellInfo, aVar, telephonyManager);
                        if (aVarA != null) {
                            if (!aVarA.b()) {
                                aVarA = null;
                            } else if (z11 && aVar2 != null) {
                                aVar2.f16583m = aVarA.j();
                                aVar2.f16584n = aVarA.h();
                            }
                            if (aVar2 == null) {
                                aVar2 = aVarA;
                            }
                        }
                    }
                }
                f16589m = a(b(arrayList));
                return aVar2;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static b a() {
        return e.f16613a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.telephony.TelephonyManager] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.baidu.location.d.i] */
    /* JADX WARN: Type inference failed for: r13v13, types: [com.baidu.location.d.i] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    private static i a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis;
        int i3 = Build.VERSION.SDK_INT;
        CellIdentityNr cellIdentityNrJ = null;
        try {
            if (cellInfo instanceof CellInfoGsm) {
                i iVar = new i();
                CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                iVar.f16686a = 1;
                if (cellInfo.isRegistered()) {
                    iVar.f16688d = 1;
                }
                if (i3 >= 28) {
                    iVar.f16687b = cellIdentity.getMccString();
                    iVar.c = cellIdentity.getMncString();
                    iVar.f16690f = cellInfo.getCellConnectionStatus();
                } else {
                    iVar.f16687b = cellIdentity.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity.getMcc());
                    iVar.c = cellIdentity.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity.getMnc()) : null;
                }
                if (i3 >= 30) {
                    jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    telephonyManager = iVar;
                } else {
                    jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    telephonyManager = iVar;
                }
            } else {
                if (cellInfo instanceof CellInfoCdma) {
                    i iVar2 = new i();
                    CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                    iVar2.f16686a = 2;
                    iVar2.c = cellIdentity2.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getSystemId()) : null;
                    if (cellInfo.isRegistered()) {
                        iVar2.f16688d = 1;
                    }
                    if (i3 >= 28) {
                        iVar2.f16690f = cellInfo.getCellConnectionStatus();
                    }
                    try {
                        String networkOperator = telephonyManager.getNetworkOperator();
                        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                            iVar2.f16687b = networkOperator.substring(0, 3);
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        if (i3 >= 30) {
                            iVar2.f16689e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                        } else {
                            iVar2.f16689e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                        }
                    } catch (Error unused2) {
                        iVar2.f16689e = System.currentTimeMillis();
                    }
                    return iVar2;
                }
                if (cellInfo instanceof CellInfoWcdma) {
                    i iVar3 = new i();
                    CellIdentityWcdma cellIdentity3 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    iVar3.f16686a = 4;
                    if (cellInfo.isRegistered()) {
                        iVar3.f16688d = 1;
                    }
                    if (i3 >= 28) {
                        iVar3.f16687b = cellIdentity3.getMccString();
                        iVar3.c = cellIdentity3.getMncString();
                        iVar3.f16690f = cellInfo.getCellConnectionStatus();
                    } else {
                        iVar3.f16687b = cellIdentity3.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity3.getMcc());
                        iVar3.c = cellIdentity3.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity3.getMnc()) : null;
                    }
                    if (i3 >= 30) {
                        jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        telephonyManager = iVar3;
                    } else {
                        jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        telephonyManager = iVar3;
                    }
                } else {
                    if (C0740x.p(cellInfo)) {
                        if (i3 >= 28) {
                            i iVar4 = new i();
                            CellIdentityTdscdma cellIdentity4 = C0740x.l(cellInfo).getCellIdentity();
                            iVar4.f16686a = 5;
                            if (cellInfo.isRegistered()) {
                                iVar4.f16688d = 1;
                            }
                            iVar4.f16687b = cellIdentity4.getMccString();
                            iVar4.c = cellIdentity4.getMncString();
                            iVar4.f16690f = cellInfo.getCellConnectionStatus();
                            if (i3 >= 30) {
                                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                telephonyManager = iVar4;
                            } else {
                                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                telephonyManager = iVar4;
                            }
                        }
                        return null;
                    }
                    if (!(cellInfo instanceof CellInfoLte)) {
                        if (C0740x.r(cellInfo) && i3 >= 29) {
                            k kVar = new k();
                            try {
                                cellIdentityNrJ = C0740x.j(C0740x.k(cellInfo).getCellIdentity());
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            CellSignalStrengthNr cellSignalStrengthNrM = C0740x.m(C0740x.k(cellInfo).getCellSignalStrength());
                            if (cellIdentityNrJ != null) {
                                kVar.f16686a = 6;
                                kVar.f16687b = cellIdentityNrJ.getMccString();
                                kVar.c = cellIdentityNrJ.getMncString();
                                kVar.f16701h = cellIdentityNrJ.getNci();
                                kVar.f16702i = cellIdentityNrJ.getPci();
                                int tac = cellIdentityNrJ.getTac();
                                kVar.j = tac;
                                if (tac == Integer.MAX_VALUE) {
                                    try {
                                        kVar.j = a(cellIdentityNrJ);
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (kVar.j == Integer.MAX_VALUE) {
                                    try {
                                        kVar.j = a(cellIdentityNrJ.toString());
                                    } catch (Throwable unused4) {
                                    }
                                }
                                kVar.k = cellIdentityNrJ.getNrarfcn();
                            }
                            if (cellInfo.isRegistered()) {
                                kVar.f16688d = 1;
                            }
                            kVar.f16690f = cellInfo.getCellConnectionStatus();
                            kVar.f16703l = Math.abs(cellSignalStrengthNrM.getSsRsrp());
                            kVar.f16691g = Math.abs(cellSignalStrengthNrM.getSsRsrp());
                            kVar.f16704m = cellSignalStrengthNrM.getSsRsrq();
                            kVar.f16705n = cellSignalStrengthNrM.getSsSinr();
                            kVar.f16706o = Math.abs(cellSignalStrengthNrM.getCsiRsrp());
                            kVar.f16707p = cellSignalStrengthNrM.getCsiRsrq();
                            kVar.f16708q = cellSignalStrengthNrM.getCsiSinr();
                            if (i3 >= 30) {
                                jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                telephonyManager = kVar;
                            } else {
                                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                telephonyManager = kVar;
                            }
                        }
                        return null;
                    }
                    j jVar = new j();
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity5 = cellInfoLte.getCellIdentity();
                    CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                    jVar.f16686a = 3;
                    if (cellInfo.isRegistered()) {
                        jVar.f16688d = 1;
                    }
                    jVar.f16692h = cellIdentity5.getCi();
                    jVar.f16693i = cellIdentity5.getPci();
                    jVar.j = cellIdentity5.getTac();
                    jVar.f16700r = cellSignalStrength.getTimingAdvance();
                    if (i3 >= 28) {
                        jVar.f16687b = cellIdentity5.getMccString();
                        jVar.c = cellIdentity5.getMncString();
                        jVar.f16690f = cellInfo.getCellConnectionStatus();
                        jVar.f16694l = cellIdentity5.getBandwidth();
                    } else {
                        if (cellIdentity5.getMcc() != Integer.MAX_VALUE) {
                            jVar.f16687b = String.valueOf(cellIdentity5.getMcc());
                        }
                        if (cellIdentity5.getMnc() != Integer.MAX_VALUE) {
                            jVar.c = String.valueOf(cellIdentity5.getMnc());
                        }
                    }
                    jVar.k = cellIdentity5.getEarfcn();
                    if (i3 >= 29) {
                        jVar.f16695m = Math.abs(cellSignalStrength.getRssi());
                    }
                    if (i3 >= 26) {
                        jVar.f16696n = Math.abs(cellSignalStrength.getRsrp());
                        jVar.f16691g = Math.abs(cellSignalStrength.getRsrp());
                        jVar.f16697o = cellSignalStrength.getRsrq();
                        jVar.f16698p = cellSignalStrength.getRssnr();
                        jVar.f16699q = cellSignalStrength.getCqi();
                    }
                    if (i3 >= 30) {
                        jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        telephonyManager = jVar;
                    } else {
                        jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        telephonyManager = jVar;
                    }
                }
            }
            telephonyManager.f16689e = jCurrentTimeMillis - jElapsedRealtimeNanos;
            return telephonyManager;
        } catch (Error unused5) {
            telephonyManager.f16689e = System.currentTimeMillis();
            return telephonyManager;
        }
    }

    private static String a(List<i> list) {
        if (list == null) {
            return null;
        }
        list.size();
        return null;
    }

    public HashSet<String> a(com.baidu.location.d.a aVar) {
        com.baidu.location.d.a aVarA;
        StringBuilder sb2;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<CellInfo> allCellInfo = this.c.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (aVarA = a(cellInfo, this.f16595g, this.c)) != null) {
                        int i3 = aVarA.f16574a;
                        String string = "";
                        if (i3 != -1 && aVarA.f16575b != -1) {
                            if (aVar.f16574a != i3) {
                                sb2 = new StringBuilder();
                                sb2.append(aVarA.f16574a);
                                sb2.append("|");
                                sb2.append(aVarA.f16575b);
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append(aVarA.f16575b);
                                sb2.append("");
                            }
                            string = sb2.toString();
                        }
                        hashSet.add(string);
                    }
                }
            }
            return hashSet;
        } catch (Exception e10) {
            e = e10;
            e.printStackTrace();
            return hashSet;
        } catch (NoSuchMethodError e11) {
            e = e11;
            e.printStackTrace();
            return hashSet;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    public boolean a(com.baidu.location.d.a aVar, com.baidu.location.d.a aVar2) {
        boolean z10;
        if (aVar == null && aVar2 == null) {
            return false;
        }
        if (aVar != null && aVar2 != null) {
            float f10 = o.aH;
            float fAbs = Math.abs(aVar.f16580h - aVar2.f16580h);
            int i3 = aVar.f16580h;
            if (i3 == 0) {
                i3 = -1;
            }
            float f11 = fAbs / i3;
            String str = aVar.f16583m;
            if (str == null || aVar2.f16583m == null) {
                z10 = false;
            } else {
                int iB = b(str);
                if (Math.abs(Math.abs(iB - b(aVar2.f16583m)) / (iB != 0 ? iB : -1)) > f10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (f11 <= f10 && !z10) {
                return false;
            }
        }
        return true;
    }
}
