package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.util.Base64;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.BDLocation;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f16179a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16180b = false;
    private Deque<String> c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Deque<String> f16181d = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Deque<String> f16182e = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16183f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16184g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16185h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16186i = 1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f16187a = new c();
    }

    public static c a() {
        return a.f16187a;
    }

    public String b() {
        return a(this.f16186i, this.f16185h);
    }

    public synchronized String c() {
        return a(this.f16186i, this.f16185h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    private String a(int i3, int i10) {
        String strO;
        if (i3 == 1) {
            String strC = c(this.f16182e);
            if ("".equals(strC)) {
                strO = "";
            } else {
                strO = D0.c.k("&ll_pre=", strC);
            }
        } else {
            strO = "";
        }
        if (i10 != 1) {
            return strO;
        }
        String strB = b(this.c);
        if (!"".equals(strB)) {
            strO = androidx.compose.foundation.text.o.o(strO, "&cl_pre=", strB);
        }
        String strB2 = b(this.f16181d);
        return !"".equals(strB2) ? androidx.compose.foundation.text.o.o(strO, "&wf_pre=", strB2) : strO;
    }

    private String b(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                int i3 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 3) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i3 == 0) {
                        sb2.append(strPeekFirst);
                    } else {
                        if (strArrSplit2.length == 3) {
                            try {
                                sb2.append((int) ((Double.parseDouble(strArrSplit[0]) - Double.parseDouble(strArrSplit2[0])) * Math.pow(10.0d, 6.0d)));
                                sb2.append(",");
                                sb2.append((int) ((Double.parseDouble(strArrSplit[1]) - Double.parseDouble(strArrSplit2[1])) * Math.pow(10.0d, 6.0d)));
                                sb2.append(",");
                                sb2.append(Long.parseLong(strArrSplit[2]) - Long.parseLong(strArrSplit2[2]));
                            } catch (Exception unused) {
                            }
                        }
                        i3++;
                    }
                    if (i3 != deque.size() - 1) {
                        sb2.append("|");
                    }
                    i3++;
                }
            } catch (Exception unused2) {
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x010e A[Catch: Exception -> 0x0118, TRY_LEAVE, TryCatch #1 {Exception -> 0x0118, blocks: (B:9:0x0019, B:10:0x0023, B:12:0x0029, B:15:0x0035, B:17:0x003c, B:29:0x0105, B:31:0x010e, B:19:0x0044), top: B:42:0x0019 }] */
    private String c(Deque<String> deque) {
        int i3;
        int i10;
        int i11;
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                char c = 0;
                int i12 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 7) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i12 == 0) {
                        sb2.append(strPeekFirst);
                    } else if (strArrSplit2.length != 7) {
                        i12++;
                    } else {
                        try {
                            sb2.append(Integer.parseInt(strArrSplit[c]) - Integer.parseInt(strArrSplit2[c]));
                            sb2.append(",");
                            sb2.append(Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit2[1]));
                            sb2.append(",");
                            sb2.append(new BigDecimal(strArrSplit[2]).subtract(new BigDecimal(strArrSplit2[2])));
                            sb2.append(",");
                            sb2.append(Long.parseLong(strArrSplit[3]) - Long.parseLong(strArrSplit2[3]));
                            sb2.append(",");
                            sb2.append(new BigDecimal(strArrSplit[4]).subtract(new BigDecimal(strArrSplit2[4])));
                            sb2.append(",");
                            double dDoubleValue = new BigDecimal(strArrSplit[5]).subtract(new BigDecimal(strArrSplit2[5])).doubleValue();
                            double dDoubleValue2 = new BigDecimal(strArrSplit[6]).subtract(new BigDecimal(strArrSplit2[6])).doubleValue();
                            i10 = 1;
                            try {
                                i3 = i12;
                                try {
                                    sb2.append((int) (dDoubleValue * Math.pow(10.0d, 6.0d)));
                                    sb2.append(",");
                                    sb2.append((int) (dDoubleValue2 * Math.pow(10.0d, 6.0d)));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                i3 = i12;
                            }
                        } catch (Exception unused3) {
                            i3 = i12;
                            i10 = 1;
                        }
                        i11 = i3;
                        if (i11 != deque.size() - i10) {
                            sb2.append("|");
                        }
                        i12 = i11 + 1;
                        c = 0;
                    }
                    i3 = i12;
                    i10 = 1;
                    i11 = i3;
                    if (i11 != deque.size() - i10) {
                        sb2.append("|");
                    }
                    i12 = i11 + 1;
                    c = 0;
                }
            } catch (Exception unused4) {
            }
        }
        return sb2.toString();
    }

    private void b(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    public void a(Context context) {
        if (this.f16179a == null) {
            this.f16179a = s.a().a(context);
        }
        SharedPreferences sharedPreferences = this.f16179a;
        if (sharedPreferences == null || this.f16180b) {
            return;
        }
        try {
            String string = sharedPreferences.getString("cl_pre", "");
            String string2 = this.f16179a.getString("wf_pre", "");
            String string3 = this.f16179a.getString("ll_pre", "");
            a(string, this.c);
            a(string2, this.f16181d);
            b(string3, this.f16182e);
        } catch (Exception unused) {
        }
        this.f16180b = true;
    }

    public synchronized void a(BDLocation bDLocation, String str, Location location) {
        Deque<String> deque;
        String str2;
        if (bDLocation != null) {
            if ("gcj02".equals(str)) {
                String networkLocationType = bDLocation.getNetworkLocationType();
                int locType = bDLocation.getLocType();
                if (locType == 61 || locType == 161) {
                    if (networkLocationType == null) {
                        networkLocationType = TmpConstant.GROUP_ROLE_UNKNOWN;
                    }
                    try {
                        if (!networkLocationType.contains("wf") || this.f16185h != 1) {
                            if (networkLocationType.contains("cl") && this.f16185h == 1) {
                                this.c.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + com.baidu.location.e.o.d(bDLocation.getTime()));
                                deque = this.c;
                                str2 = "cl";
                            } else if (locType == 61 && this.f16186i == 1 && location != null) {
                                int radius = (int) bDLocation.getRadius();
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                                DecimalFormat decimalFormat3 = new DecimalFormat("0.000000");
                                this.f16182e.offerFirst(bDLocation.getSatelliteNumber() + "," + radius + "," + decimalFormat.format(bDLocation.getAltitude()) + "," + com.baidu.location.e.o.d(bDLocation.getTime()) + "," + decimalFormat2.format(bDLocation.getSpeed()) + "," + decimalFormat3.format(location.getLongitude()) + "," + decimalFormat3.format(location.getLatitude()));
                                a(this.f16182e);
                            }
                        }
                        this.f16181d.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + com.baidu.location.e.o.d(bDLocation.getTime()));
                        deque = this.f16181d;
                        str2 = "wf";
                        a(deque, str2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void a(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    private void a(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f16184g) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i3 != deque.size() - 1) {
                sb2.append("|");
            }
            i3++;
        }
        try {
            String str = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f16179a.edit();
            editorEdit.putString("ll_pre", str);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    private void a(Deque<String> deque, String str) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f16183f) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i3 != deque.size() - 1) {
                sb2.append("|");
            }
            i3++;
        }
        try {
            String str2 = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f16179a.edit();
            editorEdit.putString(str + "_pre", str2);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
