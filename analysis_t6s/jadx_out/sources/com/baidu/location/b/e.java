package com.baidu.location.b;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static char[] f16190q = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f16191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f16192b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f16193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TelephonyManager f16194e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WifiManager f16196g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16198i;
    private String j;
    private LocationClientOption k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f16199l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f16201n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16203p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f f16206t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f16208v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.baidu.location.d.a f16195f = new com.baidu.location.d.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C0085e f16197h = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f16200m = null;
    c c = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16204r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f16205s = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16207u = true;
    private long w = 0;
    private boolean x = false;

    @TargetApi(29)
    public class a extends TelephonyManager$CellInfoCallback {
        private a() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            e eVar = e.this;
            eVar.f16207u = !eVar.f16207u;
            if (e.this.f16207u || e.this.k.priority == 4) {
                synchronized (e.this.f16205s) {
                    e.this.f16205s.notifyAll();
                }
            }
        }

        public /* synthetic */ a(e eVar, com.baidu.location.b.f fVar) {
            this();
        }
    }

    public interface b {
        void onReceiveLocation(BDLocation bDLocation);
    }

    public class c extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LocationManager f16211b;
        a c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f16210a = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16212d = false;

        public class a implements LocationListener {
            private a() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                c.this.c();
                c.this.f16212d = true;
            }

            public /* synthetic */ a(c cVar, com.baidu.location.b.f fVar) {
                this();
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i3, Bundle bundle) {
            }
        }

        public c() {
            this.k = new HashMap();
        }

        private void a() {
            try {
                this.f16211b = (LocationManager) e.this.f16193d.getSystemService("location");
                a aVar = new a(this, null);
                this.c = aVar;
                LocationManager locationManager = this.f16211b;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, CropImageView.DEFAULT_ASPECT_RATIO, aVar, Looper.getMainLooper());
                    } catch (SecurityException e10) {
                        e10.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            LocationManager locationManager;
            a aVar = this.c;
            if (aVar == null || (locationManager = this.f16211b) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(aVar);
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            if (e.this.f16201n != null && e.this.f16202o != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f16210a);
                Locale locale = Locale.CHINA;
                sb2.append("&ki=" + e.this.f16201n + "&sn=" + e.this.f16202o);
                this.f16210a = sb2.toString();
            }
            String strP = d1.p(this.f16210a, "&enc=2", new StringBuilder());
            this.f16210a = strP;
            String strEncodeTp4 = Jni.encodeTp4(strP);
            this.f16210a = null;
            this.k.put("bloc", strEncodeTp4);
            this.k.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        public void a(String str) {
            this.f16210a = str;
            e(com.baidu.location.e.d.c);
            if (e.this.f16204r) {
                a();
                Timer timer = new Timer();
                timer.schedule(new g(this, timer), OkHttpUtils.DEFAULT_MILLISECONDS);
                SharedPreferences.Editor editorEdit = e.this.f16193d.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004e A[Catch: Exception -> 0x0031, TryCatch #2 {Exception -> 0x0031, blocks: (B:6:0x000c, B:20:0x0046, B:22:0x004e, B:23:0x0099, B:19:0x003e, B:13:0x002d, B:17:0x0033, B:8:0x0014, B:10:0x001f), top: B:35:0x000c, inners: #0, #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0099 A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #2 {Exception -> 0x0031, blocks: (B:6:0x000c, B:20:0x0046, B:22:0x004e, B:23:0x0099, B:19:0x003e, B:13:0x002d, B:17:0x0033, B:8:0x0014, B:10:0x001f), top: B:35:0x000c, inners: #0, #1 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0033 A[EXC_TOP_SPLITTER, PHI: r6
  0x0033: PHI (r6v7 java.lang.String) = (r6v3 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String), (r6v6 java.lang.String) binds: [B:7:0x0012, B:13:0x002d, B:9:0x001d, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        
            r6 = r5.j;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x004e, please report this as an issue */
        @Override // com.baidu.location.e.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r6) {
            /*
                r5 = this;
                java.lang.String r0 = ";"
                java.lang.String r1 = "enc"
                r2 = 63
                if (r6 == 0) goto Lac
                java.lang.String r6 = r5.j
                if (r6 == 0) goto Lac
                java.lang.String r3 = "\"enc\""
                boolean r3 = r6.contains(r3)     // Catch: java.lang.Exception -> L31
                if (r3 == 0) goto L33
                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2c
                r3.<init>(r6)     // Catch: java.lang.Exception -> L2c
                boolean r4 = r3.has(r1)     // Catch: java.lang.Exception -> L2c
                if (r4 == 0) goto L33
                java.lang.String r1 = r3.getString(r1)     // Catch: java.lang.Exception -> L2c
                com.baidu.location.b.n r3 = com.baidu.location.b.n.a()     // Catch: java.lang.Exception -> L2c
                java.lang.String r6 = r3.b(r1)     // Catch: java.lang.Exception -> L2c
                goto L33
            L2c:
                r1 = move-exception
                r1.printStackTrace()     // Catch: java.lang.Exception -> L31
                goto L33
            L31:
                r6 = move-exception
                goto La3
            L33:
                com.baidu.location.BDLocation r1 = new com.baidu.location.BDLocation     // Catch: java.lang.Exception -> L3e
                r1.<init>(r6)     // Catch: java.lang.Exception -> L3e
                com.baidu.location.b.e r3 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L3e
                com.baidu.location.b.e.a(r3, r6)     // Catch: java.lang.Exception -> L3e
                goto L46
            L3e:
                com.baidu.location.BDLocation r1 = new com.baidu.location.BDLocation     // Catch: java.lang.Exception -> L31
                r1.<init>()     // Catch: java.lang.Exception -> L31
                r1.setLocType(r2)     // Catch: java.lang.Exception -> L31
            L46:
                int r6 = r1.getLocType()     // Catch: java.lang.Exception -> L31
                r3 = 161(0xa1, float:2.26E-43)
                if (r6 != r3) goto L99
                com.baidu.location.b.e r6 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                com.baidu.location.LocationClientOption r6 = com.baidu.location.b.e.c(r6)     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r6.coorType     // Catch: java.lang.Exception -> L31
                r1.setCoorType(r6)     // Catch: java.lang.Exception -> L31
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L31
                r6.<init>()     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e r3 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                java.lang.String r3 = r3.f16191a     // Catch: java.lang.Exception -> L31
                r6.append(r3)     // Catch: java.lang.Exception -> L31
                r6.append(r0)     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e r3 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                java.lang.String r3 = r3.f16192b     // Catch: java.lang.Exception -> L31
                r6.append(r3)     // Catch: java.lang.Exception -> L31
                r6.append(r0)     // Catch: java.lang.Exception -> L31
                java.lang.String r0 = r1.getTime()     // Catch: java.lang.Exception -> L31
                r6.append(r0)     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = com.baidu.location.Jni.en1(r6)     // Catch: java.lang.Exception -> L31
                r1.setLocationID(r6)     // Catch: java.lang.Exception -> L31
                r6 = 0
                r0 = 0
                r1.setRoadLocString(r0, r0, r6, r6)     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e r6 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                r0 = 1
                com.baidu.location.b.e.a(r6, r0)     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e r6 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e$b r6 = com.baidu.location.b.e.d(r6)     // Catch: java.lang.Exception -> L31
                r6.onReceiveLocation(r1)     // Catch: java.lang.Exception -> L31
                goto Lb1
            L99:
                com.baidu.location.b.e r6 = com.baidu.location.b.e.this     // Catch: java.lang.Exception -> L31
                int r0 = r1.getLocType()     // Catch: java.lang.Exception -> L31
                com.baidu.location.b.e.a(r6, r0)     // Catch: java.lang.Exception -> L31
                goto Lb1
            La3:
                com.baidu.location.b.e r0 = com.baidu.location.b.e.this
                com.baidu.location.b.e.a(r0, r2)
                r6.printStackTrace()
                goto Lb1
            Lac:
                com.baidu.location.b.e r6 = com.baidu.location.b.e.this
                com.baidu.location.b.e.a(r6, r2)
            Lb1:
                java.util.Map<java.lang.String, java.lang.Object> r6 = r5.k
                if (r6 == 0) goto Lb8
                r6.clear()
            Lb8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.e.c.a(boolean):void");
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16216b;

        public d(String str, int i3) {
            this.f16215a = str;
            this.f16216b = i3;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.e$e, reason: collision with other inner class name */
    public static class C0085e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<ScanResult> f16217a;
        private long c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16218b = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16219d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16220e = 16;

        public C0085e(List<ScanResult> list) {
            this.c = 0L;
            this.f16217a = list;
            this.c = System.currentTimeMillis();
            try {
                b();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
            jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private void b() {
            /*
                r7 = this;
                int r0 = r7.a()
                r1 = 1
                if (r0 >= r1) goto L8
                goto L5e
            L8:
                java.util.List<android.net.wifi.ScanResult> r0 = r7.f16217a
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
                java.util.List<android.net.wifi.ScanResult> r4 = r7.f16217a
                java.lang.Object r4 = r4.get(r2)
                if (r4 == 0) goto L57
                java.util.List<android.net.wifi.ScanResult> r4 = r7.f16217a
                int r5 = r2 + 1
                java.lang.Object r4 = r4.get(r5)
                if (r4 == 0) goto L57
                java.util.List<android.net.wifi.ScanResult> r4 = r7.f16217a
                java.lang.Object r4 = r4.get(r2)
                android.net.wifi.ScanResult r4 = (android.net.wifi.ScanResult) r4
                int r4 = r4.level
                java.util.List<android.net.wifi.ScanResult> r6 = r7.f16217a
                java.lang.Object r6 = r6.get(r5)
                android.net.wifi.ScanResult r6 = (android.net.wifi.ScanResult) r6
                int r6 = r6.level
                if (r4 >= r6) goto L57
                java.util.List<android.net.wifi.ScanResult> r3 = r7.f16217a
                java.lang.Object r3 = r3.get(r5)
                android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
                java.util.List<android.net.wifi.ScanResult> r4 = r7.f16217a
                java.lang.Object r6 = r4.get(r2)
                r4.set(r5, r6)
                java.util.List<android.net.wifi.ScanResult> r4 = r7.f16217a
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
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.e.C0085e.b():void");
        }

        public int a() {
            List<ScanResult> list = this.f16217a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String a(int i3, String str, boolean z10, int i10) {
            long jElapsedRealtimeNanos;
            boolean z11;
            StringBuffer stringBuffer;
            int size;
            boolean z12;
            long j;
            int i11;
            int i12;
            int i13;
            int i14;
            boolean z13;
            long j2;
            int i15;
            long j3;
            long j9;
            boolean z14 = true;
            if (a() < 1) {
                return null;
            }
            this.f16220e = i10;
            ArrayList arrayList = new ArrayList();
            long j10 = 0;
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
                while (true) {
                    z13 = z14;
                    j2 = j10;
                    if (i11 >= size) {
                        i15 = i13;
                        break;
                    }
                    if (this.f16217a.get(i11) == null || this.f16217a.get(i11).level == 0) {
                        j3 = jElapsedRealtimeNanos;
                    } else {
                        i12++;
                        if (z12) {
                            stringBuffer.append("&wf=");
                            z12 = false;
                        } else {
                            stringBuffer.append("|");
                        }
                        String strReplace = this.f16217a.get(i11).BSSID.replace(":", "");
                        stringBuffer.append(strReplace);
                        if (str != 0 && strReplace.equals(str)) {
                            i14 = i12;
                        }
                        int i16 = this.f16217a.get(i11).level;
                        if (i16 < 0) {
                            i16 = -i16;
                        }
                        stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i16)));
                        i15 = i13 + 1;
                        if (z11) {
                            try {
                                j3 = jElapsedRealtimeNanos;
                                try {
                                    j9 = (j3 - this.f16217a.get(i11).timestamp) / 1000000;
                                } catch (Throwable unused) {
                                    j9 = j2;
                                }
                            } catch (Throwable unused2) {
                                j3 = jElapsedRealtimeNanos;
                            }
                            arrayList.add(Long.valueOf(j9));
                            if (j9 > j) {
                                j = j9;
                            }
                        } else {
                            j3 = jElapsedRealtimeNanos;
                        }
                        if (i15 > i3) {
                            break;
                        }
                        i13 = i15;
                    }
                    i11++;
                    z14 = z13;
                    j10 = j2;
                    jElapsedRealtimeNanos = j3;
                }
            } catch (Error unused3) {
                jElapsedRealtimeNanos = 0;
            }
            z11 = jElapsedRealtimeNanos > 0;
            stringBuffer = new StringBuffer(512);
            size = this.f16217a.size();
            z12 = true;
            j = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            int i17 = i14;
            if (z10) {
                return stringBuffer.toString();
            }
            if (i17 > 0) {
                stringBuffer.append("&wf_n=");
                stringBuffer.append(i17);
            }
            if (i15 > i3 && this.f16220e > i3 + 1) {
                for (int i18 = i15; i18 < size; i18++) {
                    if (i18 == i15) {
                        stringBuffer.append("&wf2=");
                    } else {
                        stringBuffer.append("|");
                    }
                    stringBuffer.append(this.f16217a.get(i18).BSSID.replace(":", ""));
                    int i19 = this.f16217a.get(i18).level;
                    if (i19 < 0) {
                        i19 = -i19;
                    }
                    stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i19)));
                    if (i18 >= this.f16220e) {
                        break;
                    }
                }
            }
            if (z12) {
                return null;
            }
            if (j > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > j2) {
                StringBuffer stringBuffer2 = new StringBuffer(128);
                stringBuffer2.append("&wf_ut=");
                Long l3 = (Long) arrayList.get(0);
                Iterator it = arrayList.iterator();
                boolean z15 = z13;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    if (z15) {
                        stringBuffer2.append(jLongValue);
                        z15 = false;
                    } else {
                        long jLongValue2 = jLongValue - l3.longValue();
                        if (jLongValue2 != j2) {
                            stringBuffer2.append("" + jLongValue2);
                        }
                    }
                    stringBuffer2.append("|");
                }
                stringBuffer.append(stringBuffer2.toString());
            }
            return stringBuffer.toString();
        }
    }

    public class f extends BroadcastReceiver {
        private f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            String action = intent.getAction();
            e eVar = e.this;
            eVar.f16207u = !eVar.f16207u;
            if (!(action.equals("android.net.wifi.SCAN_RESULTS") && e.this.f16207u) && Build.VERSION.SDK_INT >= 29 && e.this.f16208v) {
                return;
            }
            synchronized (e.this.f16205s) {
                e.this.f16205s.notifyAll();
            }
        }

        public /* synthetic */ f(e eVar, com.baidu.location.b.f fVar) {
            this();
        }
    }

    public e(Context context, LocationClientOption locationClientOption, b bVar, String str) {
        StringBuilder sb2;
        String str2;
        com.baidu.location.b.f fVar = null;
        this.f16193d = null;
        this.f16194e = null;
        this.f16196g = null;
        this.f16198i = null;
        this.j = null;
        this.f16201n = null;
        this.f16202o = null;
        this.f16191a = null;
        this.f16192b = null;
        this.f16203p = false;
        this.f16206t = null;
        this.f16208v = false;
        Context applicationContext = context.getApplicationContext();
        this.f16193d = applicationContext;
        try {
            com.baidu.location.e.o.aw = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.f16203p = true;
        this.k = new LocationClientOption(locationClientOption);
        this.f16199l = bVar;
        this.f16191a = this.f16193d.getPackageName();
        this.f16192b = null;
        try {
            this.f16194e = (TelephonyManager) this.f16193d.getSystemService("phone");
            this.f16196g = (WifiManager) this.f16193d.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
        } catch (Exception unused2) {
        }
        LocationClientOption locationClientOption2 = this.k;
        if (locationClientOption2.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            if (locationClientOption2.priority != 4) {
                f fVar2 = new f(this, fVar);
                this.f16206t = fVar2;
                try {
                    this.f16193d.registerReceiver(fVar2, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
                } catch (Exception unused3) {
                }
            }
            if (Build.VERSION.SDK_INT >= 30) {
                this.f16208v = com.baidu.location.e.o.b("android.telephony.TelephonyManager$CellInfoCallback");
            }
        }
        this.j = d1.p(this.f16191a, "&null", new StringBuilder("&"));
        try {
            this.f16192b = LBSAuthManager.getInstance(this.f16193d).getCUID();
        } catch (Throwable unused4) {
            this.f16192b = null;
            this.f16194e = null;
            this.f16196g = null;
        }
        if (this.f16192b != null) {
            com.baidu.location.e.o.f16901n = "" + this.f16192b;
            sb2 = new StringBuilder("&prod=");
            sb2.append(this.k.prodName);
            sb2.append(":");
            sb2.append(this.f16191a);
            sb2.append("|&cu=");
            sb2.append(this.f16192b);
            str2 = "&coor=";
        } else {
            sb2 = new StringBuilder("&prod=");
            sb2.append(this.k.prodName);
            sb2.append(":");
            sb2.append(this.f16191a);
            str2 = "|&im=null&coor=";
        }
        sb2.append(str2);
        sb2.append(locationClientOption.getCoorType());
        this.f16198i = sb2.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=9.401&sdk=9.401&lt=1&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=12");
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.f16198i = d1.p(this.f16198i, "&addr=allj2", new StringBuilder());
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.f16198i = d1.p(this.f16198i, "&sema=", new StringBuilder());
            if (locationClientOption.isNeedAptag) {
                this.f16198i = d1.p(this.f16198i, "aptag|", new StringBuilder());
            }
            if (locationClientOption.isNeedAptagd) {
                this.f16198i = d1.p(this.f16198i, "aptagd2|", new StringBuilder());
            }
            this.f16201n = com.baidu.location.a.a.b(this.f16193d);
            this.f16202o = com.baidu.location.a.a.c(this.f16193d);
        }
        stringBuffer.append("&first=1&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.f16198i += stringBuffer.toString();
    }

    public static com.baidu.location.d.a a(CellLocation cellLocation, TelephonyManager telephonyManager, com.baidu.location.d.a aVar) {
        if (cellLocation == null || telephonyManager == null) {
            return null;
        }
        com.baidu.location.d.a aVar2 = new com.baidu.location.d.a();
        aVar2.f16582l = 1;
        String networkOperator = telephonyManager.getNetworkOperator();
        if (networkOperator != null && networkOperator.length() > 0) {
            try {
                if (networkOperator.length() >= 3) {
                    int iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    if (iIntValue < 0) {
                        iIntValue = aVar.c;
                    }
                    aVar2.c = iIntValue;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i3 = 0;
                    while (i3 < charArray.length && Character.isDigit(charArray[i3])) {
                        i3++;
                    }
                    int iIntValue2 = Integer.valueOf(strSubstring.substring(0, i3)).intValue();
                    if (iIntValue2 < 0) {
                        iIntValue2 = aVar.f16576d;
                    }
                    aVar2.f16576d = iIntValue2;
                }
            } catch (Exception unused) {
            }
        }
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            aVar2.f16574a = gsmCellLocation.getLac();
            aVar2.f16575b = gsmCellLocation.getCid();
            aVar2.f16581i = 'g';
        } else if (cellLocation instanceof CdmaCellLocation) {
            aVar2.f16581i = 'c';
            try {
                if (Class.forName("android.telephony.cdma.CdmaCellLocation").isInstance(cellLocation)) {
                    try {
                        int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                        if (systemId < 0) {
                            systemId = -1;
                        }
                        aVar2.f16576d = systemId;
                        aVar2.f16575b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                        aVar2.f16574a = ((CdmaCellLocation) cellLocation).getNetworkId();
                        int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                        if (baseStationLatitude < Integer.MAX_VALUE) {
                            aVar2.f16577e = baseStationLatitude;
                        }
                        int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                        if (baseStationLongitude < Integer.MAX_VALUE) {
                            aVar2.f16578f = baseStationLongitude;
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception unused3) {
                return null;
            }
        }
        if (aVar2.b()) {
            return aVar2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0061  */
    private void g() {
        String strA;
        if (!f()) {
            this.f16204r = false;
            return;
        }
        this.f16204r = true;
        if (this.f16197h.a() >= 10) {
            String strA2 = this.f16197h.a(9, b(this.f16196g), this.f16204r, com.baidu.location.b.a.a().f16134b);
            if (TextUtils.isEmpty(strA2)) {
                strA = null;
            } else {
                strA = com.baidu.location.e.o.a(strA2.getBytes(), false);
            }
        } else {
            C0085e c0085e = this.f16197h;
            String strA3 = c0085e.a(c0085e.a(), b(this.f16196g), this.f16204r, com.baidu.location.b.a.a().f16134b);
            if (TextUtils.isEmpty(strA3)) {
                strA = null;
            } else {
                strA = com.baidu.location.e.o.a(strA3.getBytes(), false);
            }
        }
        String strA4 = a(h());
        String strA5 = TextUtils.isEmpty(strA4) ? null : com.baidu.location.e.o.a(strA4.getBytes(), false);
        if (TextUtils.isEmpty(strA)) {
            this.f16204r = false;
        } else {
            this.f16200m = androidx.compose.foundation.text.o.u(new StringBuilder(), this.f16200m, "&swf5=", strA);
            this.f16204r = true;
        }
        if (TextUtils.isEmpty(strA5)) {
            return;
        }
        this.f16200m = androidx.compose.foundation.text.o.u(new StringBuilder(), this.f16200m, "&hwf5=", strA5);
        this.f16204r = true;
    }

    private List<WifiConfiguration> h() {
        try {
            WifiManager wifiManager = this.f16196g;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public String b() {
        try {
            return a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    public void e() {
        try {
            f fVar = this.f16206t;
            if (fVar != null) {
                this.f16193d.unregisterReceiver(fVar);
            }
        } catch (Exception unused) {
        }
    }

    private Object a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    public static String b(WifiManager wifiManager) {
        if (wifiManager != null) {
            try {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                if (connectionInfo != null) {
                    String bssid = connectionInfo.getBSSID();
                    String strReplace = bssid != null ? bssid.replace(":", "") : null;
                    if (strReplace == null || strReplace.length() == 12) {
                        return new String(strReplace);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private boolean f() {
        if (com.baidu.location.b.a.a().f16135d == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.f16193d.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (!com.baidu.location.e.o.b(this.f16193d, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
            editorEdit.putInt("isInstalled", 1);
            editorEdit.apply();
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        return sharedPreferences.getInt("cuidoc", 1) != 0 && (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 >= sharedPreferences.getLong("cuidfreq", 60L) && com.baidu.location.e.o.c(this.f16193d) >= 2 && a(this.f16196g) && this.f16197h.a() > 3;
    }

    public void c() {
        BDLocation bDLocationA;
        int i3;
        if (this.f16200m == null) {
            int iH = com.baidu.location.e.o.h(this.f16193d);
            if (iH == -1) {
                i3 = 69;
            } else if (iH == -2) {
                i3 = 70;
            } else {
                i3 = iH == 0 ? 71 : 62;
            }
            b(i3);
            return;
        }
        if (this.f16203p) {
            if (this.f16193d != null) {
                com.baidu.location.b.c.a().a(this.f16193d);
                this.f16200m += com.baidu.location.b.c.a().b();
            }
            BDLocation bDLocation = null;
            if (this.f16196g != null) {
                LocationClientOption locationClientOption = this.k;
                if (locationClientOption.scanSpan >= 1000 && !locationClientOption.getAddrType().equals("all")) {
                    LocationClientOption locationClientOption2 = this.k;
                    if (!locationClientOption2.isNeedAptag && !locationClientOption2.isNeedAptagd && !locationClientOption2.isOnceLocation()) {
                        try {
                            com.baidu.location.d.a aVar = this.f16195f;
                            String strG = aVar != null ? aVar.g() : null;
                            WifiManager wifiManager = this.f16196g;
                            if (wifiManager != null) {
                                bDLocationA = com.baidu.location.c.a.a().a(strG, this.k.priority != 4 ? wifiManager.getScanResults() : null, false);
                                if (bDLocationA != null && bDLocationA.getLocType() == 66 && Math.abs(bDLocationA.getLatitude()) < 0.10000000149011612d && Math.abs(bDLocationA.getLongitude()) < 0.10000000149011612d) {
                                    bDLocationA.setLocType(67);
                                }
                            } else {
                                bDLocationA = null;
                            }
                            if (bDLocationA != null) {
                                bDLocationA.getLocType();
                            }
                            if (bDLocationA != null) {
                                bDLocationA.getLocType();
                            }
                            if (!this.k.coorType.equals("gcj02") && bDLocationA != null && bDLocationA.getLocType() == 66) {
                                double longitude = bDLocationA.getLongitude();
                                double latitude = bDLocationA.getLatitude();
                                if (Math.abs(longitude) > 0.10000000149011612d && Math.abs(latitude) > 0.10000000149011612d) {
                                    double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.k.coorType);
                                    bDLocationA.setLongitude(dArrCoorEncrypt[0]);
                                    bDLocationA.setLatitude(dArrCoorEncrypt[1]);
                                    bDLocationA.setCoorType(this.k.coorType);
                                }
                            }
                            if (bDLocationA != null && bDLocationA.getLocType() == 66 && Math.abs(bDLocationA.getLatitude()) > 0.10000000149011612d && Math.abs(bDLocationA.getLongitude()) > 0.10000000149011612d) {
                                if (!this.x) {
                                    this.f16199l.onReceiveLocation(bDLocationA);
                                }
                                bDLocation = bDLocationA;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (bDLocation == null) {
                this.c.a(this.f16200m);
            }
        }
    }

    public void d() {
        if ((this.f16196g.isWifiEnabled() || this.f16196g.isScanAlwaysAvailable()) && this.k.priority != 4) {
            this.f16196g.startScan();
        }
        if (com.baidu.location.e.o.a(this.f16193d, "android.permission.ACCESS_FINE_LOCATION") == 1 && Build.VERSION.SDK_INT >= 29 && this.f16208v) {
            this.f16194e.requestCellInfoUpdate(this.f16193d.getMainExecutor(), new a(this, null));
        }
        synchronized (this.f16205s) {
            try {
                this.f16205s.wait(3000L);
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00bb, please report this as an issue */
    private String a(int i3) {
        String strConcat;
        String strA;
        com.baidu.location.d.a aVar;
        try {
            try {
                com.baidu.location.d.a aVarA = com.baidu.location.d.b.a(this.f16195f, this.f16194e, true);
                try {
                    if (aVarA == null || !aVarA.b()) {
                        if (Build.VERSION.SDK_INT <= 28) {
                            aVarA = a(this.f16194e.getCellLocation(), this.f16194e, this.f16195f);
                            this.f16195f = aVarA;
                        }
                        this.f16197h = null;
                        if (a(this.f16196g) || this.k.priority == 4) {
                            strA = null;
                        } else {
                            C0085e c0085e = new C0085e(this.f16196g.getScanResults());
                            this.f16197h = c0085e;
                            strA = c0085e.a(i3, b(this.f16196g), this.f16204r, com.baidu.location.b.a.a().f16134b);
                            try {
                                LocationClientOption locationClientOption = this.k;
                                if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                                    this.f16196g.startScan();
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (strConcat != null && strA == null) {
                            this.f16200m = null;
                            return null;
                        }
                        if (strA != null) {
                            if (strConcat == null) {
                                strConcat = strA;
                            } else {
                                strConcat = strConcat.concat(strA);
                            }
                        }
                        if (strConcat == null) {
                            return null;
                        }
                        this.f16200m = strConcat;
                        if (this.f16198i != null) {
                            this.f16200m += this.f16198i;
                        }
                        g();
                        StringBuilder sbW = androidx.compose.foundation.text.o.w(strConcat);
                        sbW.append(this.f16198i);
                        return sbW.toString();
                    }
                    this.f16195f = aVarA;
                    if (!TextUtils.isEmpty(strConcat) && (aVar = this.f16195f) != null && aVar.f16583m != null) {
                        strConcat = strConcat + this.f16195f.f16583m;
                    }
                } catch (Throwable unused2) {
                }
                com.baidu.location.d.a aVar2 = this.f16195f;
                strConcat = (aVar2 == null || !aVar2.b()) ? null : this.f16195f.i();
            } catch (Throwable unused3) {
                strConcat = null;
            }
            this.f16197h = null;
            if (a(this.f16196g)) {
                strA = null;
            } else {
                strA = null;
            }
        } catch (Exception unused4) {
        }
        if (strConcat != null) {
        }
        if (strA != null) {
            if (strConcat == null) {
                strConcat = strA;
            } else {
                strConcat = strConcat.concat(strA);
            }
        }
        if (strConcat == null) {
            return null;
        }
        this.f16200m = strConcat;
        if (this.f16198i != null) {
            this.f16200m += this.f16198i;
        }
        g();
        StringBuilder sbW2 = androidx.compose.foundation.text.o.w(strConcat);
        sbW2.append(this.f16198i);
        return sbW2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i3) {
        if (this.k.isOnceLocation()) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(i3);
            bDLocation.setLocationID(Jni.en1(this.f16191a + ";" + this.f16192b + ";" + new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.c, Locale.US).format(new Date(System.currentTimeMillis()))));
            b bVar = this.f16199l;
            if (bVar != null) {
                bVar.onReceiveLocation(bDLocation);
            }
        }
    }

    private String a(List<WifiConfiguration> list) {
        ArrayList<d> arrayList;
        int iIntValue;
        int i3 = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) a(wifiConfiguration, "numAssociation")).intValue();
                } catch (Throwable unused) {
                    iIntValue = 0;
                }
                if (iIntValue > 0 && !TextUtils.isEmpty(str)) {
                    arrayList.add(new d(str, iIntValue));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new com.baidu.location.b.f(this));
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (d dVar : arrayList) {
            stringBuffer.append(dVar.f16215a);
            stringBuffer.append(",");
            stringBuffer.append(dVar.f16216b);
            stringBuffer.append("|");
            i3++;
            if (i3 == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((d) arrayList.get(4)).f16215a);
            stringBuffer.append(",");
            stringBuffer.append(((d) arrayList.get(4)).f16216b);
        }
        return stringBuffer.toString();
    }

    public void a() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains("|") || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i3 = Integer.parseInt(strArrSplit[0]);
            long j = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.f16193d.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i3);
            editorEdit.putLong("cuidfreq", j);
            editorEdit.apply();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean a(WifiManager wifiManager) {
        try {
            return wifiManager.isWifiEnabled() || wifiManager.isScanAlwaysAvailable();
        } catch (Throwable unused) {
            return false;
        }
    }
}
