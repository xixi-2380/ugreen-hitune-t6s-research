package com.baidu.location.d;

import android.annotation.SuppressLint;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.e.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<ScanResult> f16709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16710b;
    private long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16711d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16712e;

    public l(List<ScanResult> list, long j) {
        this.c = 0L;
        this.f16710b = j;
        this.f16709a = list;
        this.c = System.currentTimeMillis();
        try {
            o();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private int n() {
        List<ScanResult> list = this.f16709a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void o() {
        /*
            r7 = this;
            int r0 = r7.n()
            r1 = 1
            if (r0 >= r1) goto L8
            goto L5e
        L8:
            java.util.List<android.net.wifi.ScanResult> r0 = r7.f16709a
            int r0 = r0.size()
            int r0 = r0 - r1
            r2 = r1
        L10:
            if (r0 < r1) goto L5e
            if (r2 == 0) goto L5e
            r2 = 0
            r3 = r2
        L16:
            if (r2 >= r0) goto L5a
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f16709a
            java.lang.Object r4 = r4.get(r2)
            if (r4 == 0) goto L57
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f16709a
            int r5 = r2 + 1
            java.lang.Object r4 = r4.get(r5)
            if (r4 == 0) goto L57
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f16709a
            java.lang.Object r4 = r4.get(r2)
            android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
            int r4 = r4.level
            java.util.List<android.net.wifi.ScanResult> r6 = r7.f16709a
            java.lang.Object r6 = r6.get(r5)
            android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
            int r6 = r6.level
            if (r4 >= r6) goto L57
            java.util.List<android.net.wifi.ScanResult> r3 = r7.f16709a
            java.lang.Object r3 = r3.get(r5)
            android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f16709a
            java.lang.Object r6 = r4.get(r2)
            r4.set(r5, r6)
            java.util.List<android.net.wifi.ScanResult> r4 = r7.f16709a
            r4.set(r2, r3)
            r3 = r1
        L57:
            int r2 = r2 + 1
            goto L16
        L5a:
            int r0 = r0 + (-1)
            r2 = r3
            goto L10
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.d.l.o():void");
    }

    public int a() {
        List<ScanResult> list = this.f16709a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String b() {
        try {
            return a(o.f16876N, true, true);
        } catch (Exception unused) {
            return null;
        }
    }

    public String c() {
        try {
            return a(o.f16876N, true, false);
        } catch (Exception unused) {
            return null;
        }
    }

    public String d() {
        try {
            return a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean e() {
        return a(o.af);
    }

    @SuppressLint({"NewApi"})
    public long f() {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = this.f16709a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z10 = jElapsedRealtimeNanos > 0;
        if (!z10) {
            return 0L;
        }
        int size = this.f16709a.size();
        if (size > 16) {
            size = 16;
        }
        long j2 = 2147483647L;
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f16709a.get(i3) != null && this.f16709a.get(i3).level != 0 && z10) {
                try {
                    j = (jElapsedRealtimeNanos - this.f16709a.get(i3).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j = 0;
                }
                if (j < j2) {
                    j2 = j;
                }
            }
        }
        if (!z10) {
            j2 = 0;
        }
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    @SuppressLint({"NewApi"})
    public long g() {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = this.f16709a;
        if (list != null && list.size() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            boolean z10 = jElapsedRealtimeNanos > 0;
            if (z10) {
                int size = this.f16709a.size();
                if (size > 16) {
                    size = 16;
                }
                long j2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    if (this.f16709a.get(i3) != null && this.f16709a.get(i3).level != 0 && z10) {
                        try {
                            j = (jElapsedRealtimeNanos - this.f16709a.get(i3).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j = 0;
                        }
                        if (j > j2) {
                            j2 = j;
                        }
                    }
                }
                return j2;
            }
        }
        return 0L;
    }

    @SuppressLint({"NewApi"})
    public long h() {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = this.f16709a;
        long j2 = 0;
        if (list != null && list.size() != 0) {
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            } catch (Error | Exception unused) {
                jElapsedRealtimeNanos = 0;
            }
            int i3 = 0;
            boolean z10 = jElapsedRealtimeNanos > 0;
            if (z10) {
                int size = this.f16709a.size();
                if (size > 16) {
                    size = 16;
                }
                long j3 = 0;
                long j9 = 0;
                long j10 = 0;
                while (i3 < size) {
                    long j11 = j2;
                    if (this.f16709a.get(i3) != null && this.f16709a.get(i3).level != 0 && z10) {
                        try {
                            j = (jElapsedRealtimeNanos - this.f16709a.get(i3).timestamp) / 1000000;
                        } catch (Error | Exception unused2) {
                            j = j11;
                        }
                        j10 += j;
                        j3++;
                        if (j > j9) {
                            j9 = j;
                        }
                    }
                    i3++;
                    j2 = j11;
                }
                return j3 > 1 ? (j10 - j9) / (j3 - 1) : j9;
            }
        }
        return 0L;
    }

    public int i() {
        int i3;
        for (int i10 = 0; i10 < a(); i10++) {
            if (this.f16709a.get(i10) != null && (i3 = -this.f16709a.get(i10).level) > 0) {
                return i3;
            }
        }
        return 0;
    }

    public boolean j() {
        return this.f16711d;
    }

    public boolean k() {
        return System.currentTimeMillis() - this.c > 0 && System.currentTimeMillis() - this.c < 5000;
    }

    public boolean l() {
        return System.currentTimeMillis() - this.c > 0 && System.currentTimeMillis() - this.c < 5000;
    }

    public boolean m() {
        return System.currentTimeMillis() - this.c > 0 && System.currentTimeMillis() - this.f16710b < 5000;
    }

    public String a(int i3) {
        return a(i3, false, false);
    }

    public String b(int i3) {
        boolean z10 = true;
        if (a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = this.f16709a.size();
        if (size <= i3) {
            i3 = size;
        }
        for (int i10 = 0; i10 < i3; i10++) {
            if (this.f16709a.get(i10) != null && this.f16709a.get(i10).level != 0 && this.f16709a.get(i10).BSSID != null) {
                if (z10) {
                    z10 = false;
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(this.f16709a.get(i10).BSSID.replace(":", ""));
                int i11 = this.f16709a.get(i10).level;
                if (i11 < 0) {
                    i11 = -i11;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i11)));
            }
        }
        if (z10) {
            return null;
        }
        return stringBuffer.toString();
    }

    public String c(int i3) {
        if (i3 == 0) {
            return null;
        }
        int i10 = 1;
        if (a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = this.f16709a.size();
        int i11 = o.f16876N;
        if (size > i11) {
            size = i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            if (this.f16709a.get(i13) != null) {
                if ((i10 & i3) != 0 && this.f16709a.get(i13).BSSID != null) {
                    stringBuffer.append(i12 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(this.f16709a.get(i13).BSSID.replace(":", ""));
                    stringBuffer.append(";");
                    stringBuffer.append(b(this.f16709a.get(i13).SSID));
                    i12++;
                }
                i10 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    private String b(String str) {
        if (str != null) {
            return (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str;
        }
        return str;
    }

    @SuppressLint({"NewApi"})
    public String a(int i3, boolean z10, boolean z11) {
        String strReplace;
        String strO;
        int rssi;
        long jElapsedRealtimeNanos;
        boolean z12;
        boolean z13;
        String str;
        int i10;
        long j;
        boolean z14;
        if (a() < 1) {
            return null;
        }
        try {
            try {
                Random random = new Random();
                StringBuffer stringBuffer = new StringBuffer(512);
                ArrayList<Long> arrayList = new ArrayList();
                WifiInfo wifiInfoM = m.a().m();
                if (wifiInfoM == null || wifiInfoM.getBSSID() == null) {
                    strReplace = null;
                    strO = null;
                    rssi = -1;
                } else {
                    strReplace = wifiInfoM.getBSSID().replace(":", "");
                    rssi = wifiInfoM.getRssi();
                    strO = m.a().o();
                    if (rssi < 0) {
                        rssi = -rssi;
                    }
                }
                try {
                    jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
                } catch (Error unused) {
                    jElapsedRealtimeNanos = 0;
                }
                boolean z15 = jElapsedRealtimeNanos > 0;
                if (z15) {
                    z15 = z15 && z10;
                }
                try {
                    int size = this.f16709a.size();
                    if (size <= i3) {
                        z12 = false;
                    } else if (i3 < o.ay) {
                        size = i3;
                        z12 = true;
                    } else {
                        size = i3;
                        z12 = false;
                    }
                    StringBuffer stringBuffer2 = null;
                    boolean z16 = true;
                    long j2 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    char c = 0;
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        z13 = z12;
                        if (i12 >= size) {
                            break;
                        }
                        int i15 = i11 + 1;
                        if (this.f16709a.get(i12) == null || this.f16709a.get(i12).level == 0) {
                            str = strO;
                            i10 = size;
                        } else {
                            if (z15) {
                                try {
                                    str = strO;
                                    i10 = size;
                                    try {
                                        j = (jElapsedRealtimeNanos - this.f16709a.get(i12).timestamp) / 1000000;
                                    } catch (Exception unused2) {
                                        j = 0;
                                    }
                                } catch (Exception unused3) {
                                    str = strO;
                                    i10 = size;
                                }
                                arrayList.add(Long.valueOf(j));
                                if (j > j2) {
                                    j2 = j;
                                }
                            } else {
                                str = strO;
                                i10 = size;
                            }
                            try {
                                if (this.f16709a.get(i12).is80211mcResponder()) {
                                    StringBuffer stringBuffer3 = stringBuffer2 == null ? new StringBuffer() : stringBuffer2;
                                    try {
                                        stringBuffer3.append(i12);
                                        stringBuffer3.append("|");
                                        stringBuffer2 = stringBuffer3;
                                    } catch (Throwable th) {
                                        th = th;
                                        stringBuffer2 = stringBuffer3;
                                        th.printStackTrace();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (z16) {
                                stringBuffer.append("&wf=");
                                z16 = false;
                            } else {
                                stringBuffer.append("|");
                            }
                            String str2 = this.f16709a.get(i12).BSSID;
                            if (str2 != null) {
                                String strReplace2 = str2.replace(":", "");
                                stringBuffer.append(strReplace2);
                                int i16 = this.f16709a.get(i12).level;
                                if (i16 < 0) {
                                    i16 = -i16;
                                }
                                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i16)));
                                i13++;
                                if (strReplace == null || !strReplace.equals(strReplace2)) {
                                    z14 = false;
                                } else {
                                    this.f16712e = a(this.f16709a.get(i12).capabilities);
                                    i14 = i13;
                                    z14 = true;
                                }
                                if (z14) {
                                    stringBuffer.append(b(this.f16709a.get(i12).SSID));
                                } else if (c == 0) {
                                    try {
                                        if (random.nextInt(10) == 2 && this.f16709a.get(i12).SSID != null && this.f16709a.get(i12).SSID.length() < 30) {
                                            stringBuffer.append(b(this.f16709a.get(i12).SSID));
                                            c = 1;
                                        }
                                    } catch (Exception unused4) {
                                    }
                                } else if (c == 1 && random.nextInt(20) == 1 && this.f16709a.get(i12).SSID != null && this.f16709a.get(i12).SSID.length() < 30) {
                                    stringBuffer.append(b(this.f16709a.get(i12).SSID));
                                    c = 2;
                                }
                            }
                        }
                        i12++;
                        z12 = z13;
                        size = i10;
                        i11 = i15;
                        strO = str;
                    }
                    String str3 = strO;
                    int i17 = size;
                    if (z13) {
                        boolean z17 = true;
                        for (int i18 = i17; i18 < this.f16709a.size(); i18++) {
                            i11++;
                            if (this.f16709a.get(i18) != null && this.f16709a.get(i18).level != 0) {
                                if (z17) {
                                    stringBuffer.append("&wf2=");
                                    z17 = false;
                                } else {
                                    stringBuffer.append("|");
                                }
                                String str4 = this.f16709a.get(i18).BSSID;
                                if (str4 != null) {
                                    stringBuffer.append(str4.replace(":", ""));
                                    int i19 = this.f16709a.get(i18).level;
                                    if (i19 < 0) {
                                        i19 = -i19;
                                    }
                                    stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i19)));
                                }
                                if (i11 >= o.ay) {
                                    break;
                                }
                            }
                        }
                    }
                    if (z16) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("&wf_n=");
                    int i20 = i14;
                    sb2.append(i20);
                    stringBuffer.append(sb2.toString());
                    if (stringBuffer2 != null) {
                        stringBuffer.append("&wf_mc=");
                        stringBuffer.append(stringBuffer2.toString());
                    }
                    if (strReplace != null && rssi != -1) {
                        stringBuffer.append("&wf_rs=" + rssi);
                    }
                    if (j2 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
                        StringBuffer stringBuffer4 = new StringBuffer(128);
                        stringBuffer4.append("&wf_ut=");
                        Long l3 = (Long) arrayList.get(0);
                        boolean z18 = true;
                        for (Long l10 : arrayList) {
                            if (z18) {
                                stringBuffer4.append(l10.longValue());
                                z18 = false;
                            } else {
                                long jLongValue = l10.longValue() - l3.longValue();
                                if (jLongValue != 0) {
                                    stringBuffer4.append("" + jLongValue);
                                }
                            }
                            stringBuffer4.append("|");
                        }
                        stringBuffer.append(stringBuffer4.toString());
                    }
                    stringBuffer.append("&wf_st=");
                    stringBuffer.append(this.f16710b);
                    stringBuffer.append("&wf_et=");
                    stringBuffer.append(this.c);
                    stringBuffer.append("&wf_vt=");
                    stringBuffer.append(m.f16713a);
                    if (i20 > 0) {
                        this.f16711d = true;
                        stringBuffer.append("&wf_en=");
                        stringBuffer.append(this.f16712e ? 1 : 0);
                    }
                    if (str3 != null) {
                        stringBuffer.append("&wf_gw=");
                        stringBuffer.append(str3);
                    }
                    return stringBuffer.toString();
                } catch (Error | Exception unused5) {
                    return null;
                }
            } catch (Error unused6) {
                return null;
            }
        } catch (Exception unused7) {
            return null;
        }
    }

    public boolean c(l lVar) {
        return m.a(lVar, this);
    }

    public boolean a(long j) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j2;
        long j3;
        long j9 = 1000;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z10 = jElapsedRealtimeNanos > 0;
        if (!z10 || (list = this.f16709a) == null || list.size() == 0) {
            return false;
        }
        int size = this.f16709a.size();
        if (size > 16) {
            size = 16;
        }
        long j10 = 0;
        long j11 = 0;
        int i3 = 0;
        while (true) {
            j2 = j9;
            if (i3 >= size) {
                break;
            }
            if (this.f16709a.get(i3) != null && this.f16709a.get(i3).level != 0 && z10) {
                try {
                    j3 = (jElapsedRealtimeNanos - this.f16709a.get(i3).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j3 = 0;
                }
                j10 += j3;
                if (j3 > j11) {
                    j11 = j3;
                }
            }
            i3++;
            j9 = j2;
        }
        return j11 * j2 > j || (j10 / ((long) size)) * j2 > j;
    }

    public boolean b(l lVar) {
        List<ScanResult> list = this.f16709a;
        if (list == null || lVar == null || lVar.f16709a == null) {
            return false;
        }
        int size = (list.size() < lVar.f16709a.size() ? this.f16709a : lVar.f16709a).size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f16709a.get(i3) != null) {
                String str = this.f16709a.get(i3).BSSID;
                int i10 = this.f16709a.get(i3).level;
                String str2 = lVar.f16709a.get(i3).BSSID;
                int i11 = lVar.f16709a.get(i3).level;
                if ((!TextUtils.isEmpty(str) && !str.equals(str2)) || i10 != i11) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean a(l lVar) {
        List<ScanResult> list = this.f16709a;
        if (list == null || lVar == null || lVar.f16709a == null) {
            return false;
        }
        int size = (list.size() < lVar.f16709a.size() ? this.f16709a : lVar.f16709a).size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f16709a.get(i3) != null) {
                String str = this.f16709a.get(i3).BSSID;
                String str2 = lVar.f16709a.get(i3).BSSID;
                if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
