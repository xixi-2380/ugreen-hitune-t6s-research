package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class aj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f26447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f26448b;
    protected long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f26451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f26453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final aa f26454i;
    private final ac j;
    private final af k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ai f26455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f26456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ah f26457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ah f26458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f26459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map<String, String> f26461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26462s;

    public aj(Context context, int i3, int i10, byte[] bArr, String str, String str2, ah ahVar, boolean z10) {
        this(context, i3, i10, bArr, str, str2, ahVar, 2, 30000, z10);
    }

    private static void a(String str) {
        al.e("[Upload] Failed to upload(%d): %s", 1, str);
    }

    public final void b(long j) {
        this.c += j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ac acVar;
        Pair pair;
        boolean zBooleanValue;
        try {
            this.f26447a = 0;
            this.f26448b = 0L;
            this.c = 0L;
            if (ab.c(this.f26451f) == null) {
                str = "network is not available";
            } else {
                byte[] bArr = this.f26453h;
                if (bArr == null || bArr.length == 0) {
                    str = "request package is empty!";
                } else if (this.f26451f == null || this.f26454i == null || (acVar = this.j) == null || this.k == null) {
                    str = "illegal access error";
                } else {
                    str = acVar.c() == null ? "illegal local strategy" : null;
                }
            }
            if (str != null) {
                a(false, 0, str);
                return;
            }
            byte[] bArrA = ap.a(this.f26453h);
            if (bArrA == null) {
                a(false, 0, "failed to zip request body");
                return;
            }
            HashMap map = new HashMap(10);
            map.put("tls", "1");
            map.put("prodId", this.f26454i.e());
            map.put("bundleId", this.f26454i.c);
            map.put("appVer", this.f26454i.f26404o);
            Map<String, String> map2 = this.f26461r;
            if (map2 != null) {
                map.putAll(map2);
            }
            map.put("cmd", Integer.toString(this.f26452g));
            map.put("platformId", Byte.toString((byte) 1));
            map.put("sdkVer", this.f26454i.f26399h);
            map.put("strategylastUpdateTime", Long.toString(this.j.c().f26273o));
            this.f26455l.a(this.f26456m, System.currentTimeMillis());
            String strB = this.f26459p;
            this.j.c();
            int i3 = 0;
            int i10 = 0;
            while (true) {
                int i11 = i3 + 1;
                if (i3 >= this.f26449d) {
                    a(false, i10, "failed after many attempts");
                    return;
                }
                if (i11 > 1) {
                    al.d("[Upload] Failed to upload last time, wait and try(%d) again.", Integer.valueOf(i11));
                    ap.b(this.f26450e);
                    if (i11 == this.f26449d) {
                        al.d("[Upload] Use the back-up url at the last time: %s", this.f26460q);
                        strB = this.f26460q;
                    }
                }
                al.c("[Upload] Send %d bytes", Integer.valueOf(bArrA.length));
                strB = b(strB);
                al.c("[Upload] Upload to %s with cmd %d (pid=%d | tid=%d).", strB, Integer.valueOf(this.f26452g), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                byte[] bArrA2 = this.k.a(strB, bArrA, this, map);
                Map<String, String> map3 = this.k.c;
                Pair<Boolean, Boolean> pairA = a(bArrA2, map3);
                if (((Boolean) pairA.first).booleanValue()) {
                    Pair<Boolean, Boolean> pairA2 = a(map3);
                    if (((Boolean) pairA2.first).booleanValue()) {
                        byte[] bArrB = ap.b(bArrA2);
                        if (bArrB != null) {
                            bArrA2 = bArrB;
                        }
                        br brVarA = ae.a(bArrA2);
                        if (brVarA == null) {
                            a(false, 1, "failed to decode response package");
                            Boolean bool = Boolean.FALSE;
                            pair = new Pair(bool, bool);
                        } else {
                            Integer numValueOf = Integer.valueOf(brVarA.f26659b);
                            byte[] bArr2 = brVarA.c;
                            al.c("[Upload] Response cmd is: %d, length of sBuffer is: %d", numValueOf, Integer.valueOf(bArr2 == null ? 0 : bArr2.length));
                            if (a(brVarA, this.f26454i, this.j)) {
                                a(true, 2, "successfully uploaded");
                                Boolean bool2 = Boolean.TRUE;
                                pair = new Pair(bool2, bool2);
                            } else {
                                a(false, 2, "failed to process response package");
                                Boolean bool3 = Boolean.FALSE;
                                pair = new Pair(bool3, bool3);
                            }
                        }
                        zBooleanValue = !((Boolean) pair.first).booleanValue() ? ((Boolean) pair.second).booleanValue() : false;
                    } else {
                        zBooleanValue = ((Boolean) pairA2.second).booleanValue();
                    }
                } else {
                    zBooleanValue = ((Boolean) pairA.second).booleanValue();
                }
                if (!zBooleanValue) {
                    return;
                }
                i10 = 1;
                i3 = i11;
            }
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public aj(Context context, int i3, int i10, byte[] bArr, String str, String str2, ah ahVar, int i11, int i12, boolean z10) {
        this.f26449d = 2;
        this.f26450e = 30000;
        this.f26459p = null;
        this.f26447a = 0;
        this.f26448b = 0L;
        this.c = 0L;
        this.f26462s = false;
        this.f26451f = context;
        this.f26454i = aa.a(context);
        this.f26453h = bArr;
        this.j = ac.a();
        if (af.f26425a == null) {
            af.f26425a = new af(context);
        }
        this.k = af.f26425a;
        ai aiVarA = ai.a();
        this.f26455l = aiVarA;
        this.f26456m = i3;
        this.f26459p = str;
        this.f26460q = str2;
        this.f26457n = ahVar;
        this.f26458o = aiVarA.f26439a;
        this.f26452g = i10;
        if (i11 > 0) {
            this.f26449d = i11;
        }
        if (i12 > 0) {
            this.f26450e = i12;
        }
        this.f26462s = z10;
        this.f26461r = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    private void a(boolean z10, int i3, String str) {
        String strValueOf;
        int i10 = this.f26452g;
        if (i10 == 630) {
            strValueOf = "crash";
        } else if (i10 == 640) {
            strValueOf = "userinfo";
        } else if (i10 == 830) {
            strValueOf = "crash";
        } else if (i10 != 840) {
            strValueOf = String.valueOf(i10);
        } else {
            strValueOf = "userinfo";
        }
        if (z10) {
            al.a("[Upload] Success: %s", strValueOf);
        } else {
            al.e("[Upload] Failed to upload(%d) %s: %s", Integer.valueOf(i3), strValueOf, str);
        }
        if (this.f26448b + this.c > 0) {
            this.f26455l.a(this.f26455l.a(this.f26462s) + this.f26448b + this.c, this.f26462s);
        }
        ah ahVar = this.f26457n;
        if (ahVar != null) {
            ahVar.a(z10, str);
        }
        ah ahVar2 = this.f26458o;
        if (ahVar2 != null) {
            ahVar2.a(z10, str);
        }
    }

    private static String b(String str) {
        if (ap.b(str)) {
            return str;
        }
        try {
            return str + "?aid=" + UUID.randomUUID().toString();
        } catch (Throwable th) {
            al.a(th);
            return str;
        }
    }

    private static boolean a(br brVar, aa aaVar, ac acVar) {
        if (brVar == null) {
            al.d("resp == null!", new Object[0]);
            return false;
        }
        byte b10 = brVar.f26658a;
        if (b10 != 0) {
            al.e("resp result error %d", Byte.valueOf(b10));
            return false;
        }
        try {
            if (!ap.b(brVar.f26663g) && !aa.b().i().equals(brVar.f26663g)) {
                C1428w.a().a(ac.f26416a, "device", brVar.f26663g.getBytes("UTF-8"), true);
                aaVar.d(brVar.f26663g);
            }
        } catch (Throwable th) {
            al.a(th);
        }
        aaVar.f26402m = brVar.f26661e;
        int i3 = brVar.f26659b;
        if (i3 == 510) {
            byte[] bArr = brVar.c;
            if (bArr == null) {
                al.e("[Upload] Strategy data is null. Response cmd: %d", Integer.valueOf(i3));
                return false;
            }
            bt btVar = (bt) ae.a(bArr, bt.class);
            if (btVar == null) {
                al.e("[Upload] Failed to decode strategy from server. Response cmd: %d", Integer.valueOf(brVar.f26659b));
                return false;
            }
            acVar.a(btVar);
        }
        return true;
    }

    private Pair<Boolean, Boolean> a(byte[] bArr, Map<String, String> map) {
        if (bArr == null) {
            a("Failed to upload for no response!");
            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
        }
        al.c("[Upload] Received %d bytes", Integer.valueOf(bArr.length));
        if (bArr.length == 0) {
            a(false, 1, "response data from server is empty");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    al.c("[Upload] HTTP headers from server: key = %s, value = %s", entry.getKey(), entry.getValue());
                }
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    public final void a(long j) {
        this.f26447a++;
        this.f26448b += j;
    }

    private Pair<Boolean, Boolean> a(Map<String, String> map) {
        int i3;
        if (map != null && map.size() != 0) {
            if (!map.containsKey("status")) {
                al.d("[Upload] Headers does not contain %s", "status");
            } else if (!map.containsKey("Bugly-Version")) {
                al.d("[Upload] Headers does not contain %s", "Bugly-Version");
            } else {
                String str = map.get("Bugly-Version");
                if (!str.contains("bugly")) {
                    al.d("[Upload] Bugly version is not valid: %s", str);
                } else {
                    al.c("[Upload] Bugly version from headers is: %s", str);
                    try {
                        i3 = Integer.parseInt(map.get("status"));
                        try {
                            al.c("[Upload] Status from server is %d (pid=%d | tid=%d).", Integer.valueOf(i3), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                            if (i3 != 0) {
                                a(false, 1, "status of server is ".concat(String.valueOf(i3)));
                                Boolean bool = Boolean.FALSE;
                                return new Pair<>(bool, bool);
                            }
                            Boolean bool2 = Boolean.TRUE;
                            return new Pair<>(bool2, bool2);
                        } catch (Throwable unused) {
                            a("[Upload] Failed to upload for format of status header is invalid: " + Integer.toString(i3));
                            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                        }
                    } catch (Throwable unused2) {
                        i3 = -1;
                    }
                }
            }
        } else {
            al.d("[Upload] Headers is empty.", new Object[0]);
        }
        al.c("[Upload] Headers from server is not valid, just try again (pid=%d | tid=%d).", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        a("[Upload] Failed to upload for no status header.");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                al.c(String.format("[key]: %s, [value]: %s", entry.getKey(), entry.getValue()), new Object[0]);
            }
        }
        al.c("[Upload] Failed to upload for no status header.", new Object[0]);
        return new Pair<>(Boolean.FALSE, Boolean.TRUE);
    }
}
