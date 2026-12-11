package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.dfu.DfuException;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double[] f16378a = {1999.0d, 8.0d, 22.0d, 0.0d, 0.0d, 0.0d};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, c> f16379b = new HashMap<>();
    private HashMap<String, String> c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static t f16380a = new t();
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16381a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f16382b = 0.0d;

        public b() {
        }
    }

    public class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16384b;
        private boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f16385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16387f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<String> f16388g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ArrayList<Integer> f16389h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16390i;
        private double j;
        private double k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private double f16391l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f16392m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f16393n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private b f16394o;

        public c(int i3, int i10) {
            a(i3, i10);
            this.f16390i = 0;
            this.j = 0.0d;
            this.k = 0.0d;
            this.f16391l = 0.0d;
            this.f16392m = 0;
            this.f16393n = 0;
            this.f16394o = t.this.new b();
        }

        private b a(int i3, double d10) {
            b bVarA = a(t.f16378a);
            if (d10 < -1.0E9d || 1.0E9d < d10) {
                d10 = 0.0d;
            }
            int i10 = (int) d10;
            bVarA.f16381a = (i3 * 604800) + i10 + bVarA.f16381a;
            bVarA.f16382b = d10 - ((double) i10);
            return bVarA;
        }

        @TargetApi(24)
        private String b(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            byte[] data = gnssNavigationMessage.getData();
            int length = data.length;
            for (int i3 = 0; i3 < length; i3++) {
                String strReplace = String.format("%8s", Integer.toBinaryString(data[i3] & 255)).replace(' ', '0');
                if (i3 % 4 == 0) {
                    strReplace = strReplace.substring(2, 8);
                }
                sb2.append(strReplace);
            }
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            StringBuilder sb2 = new StringBuilder();
            if (!this.c) {
                return sb2.toString();
            }
            if (this.f16387f == 1537) {
                d();
            }
            sb2.append(this.f16394o.f16381a);
            sb2.append('|');
            boolean z10 = true;
            for (int i3 = 0; i3 < this.f16388g.size(); i3++) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(StringUtil.COMMA);
                }
                sb2.append(this.f16388g.get(i3));
            }
            this.f16384b = true;
            return sb2.toString();
        }

        private void d() {
            int i3;
            b bVarA = a(this.f16390i, this.j);
            b bVarA2 = a(this.f16390i, this.k);
            double d10 = (((double) (bVarA2.f16381a - bVarA.f16381a)) + bVarA2.f16382b) - bVarA.f16382b;
            if (d10 <= 302400.0d) {
                if (d10 < -302400.0d) {
                    i3 = this.f16390i + 1;
                }
                this.f16394o = a(this.f16390i, this.f16391l);
                this.f16393n = this.f16390i + 1024;
            }
            i3 = this.f16390i - 1;
            this.f16390i = i3;
            this.f16394o = a(this.f16390i, this.f16391l);
            this.f16393n = this.f16390i + 1024;
        }

        private void e(String str) {
            this.f16392m = Integer.parseInt(str.substring(42, 46), 2);
        }

        private b a(double[] dArr) {
            int[] iArr = {1, 32, 60, 91, 121, 152, Opcodes.INVOKEVIRTUAL, Command.CMD_GET_LOW_LATENCY_SETTINGS, 244, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, 305, 335};
            b bVar = t.this.new b();
            int i3 = 0;
            int i10 = (int) dArr[0];
            int i11 = (int) dArr[1];
            int i12 = (int) dArr[2];
            if (i10 >= 1970 && 2099 >= i10 && i11 >= 1 && 12 >= i11) {
                int i13 = (((((i10 - 1969) / 4) + ((i10 - 1970) * 365)) + iArr[i11 - 1]) + i12) - 2;
                if (i10 % 4 == 0 && i11 >= 3) {
                    i3 = 1;
                }
                int i14 = i13 + i3;
                int iFloor = (int) Math.floor(dArr[5]);
                bVar.f16381a = (((int) dArr[4]) * 60) + (((int) dArr[3]) * 3600) + (i14 * 86400) + iFloor;
                bVar.f16382b = dArr[5] - ((double) iFloor);
            }
            return bVar;
        }

        private void b(String str) {
            this.f16390i = Integer.parseInt(str.substring(96, GifError.ERR_D_DATA_TOO_BIG), 2);
            this.j = Long.parseLong(str.substring(GifError.ERR_D_DATA_TOO_BIG, 128), 2);
        }

        private void c(String str) {
            this.k = Long.parseLong(str.substring(16, 30), 2) * 60.0d;
        }

        private void d(String str) {
            this.f16391l = Long.parseLong(str.substring(54, 68), 2) * 60;
        }

        @TargetApi(24)
        private String a(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : gnssNavigationMessage.getData()) {
                sb2.append(String.format("%8s", Integer.toBinaryString(b10 & 255)).replace(' ', '0'));
            }
            return sb2.toString();
        }

        private boolean b() {
            if (this.f16389h == null) {
                return false;
            }
            for (int i3 = 0; i3 < this.f16389h.size(); i3++) {
                if (this.f16389h.get(i3).intValue() != i3) {
                    return false;
                }
            }
            return true;
        }

        private void a() {
            if (this.f16388g.size() != 0) {
                for (int i3 = 0; i3 < this.f16388g.size(); i3++) {
                    if (!this.f16388g.get(i3).contains("None")) {
                    }
                }
                this.c = true;
                return;
            }
            this.c = false;
        }

        private void a(int i3, int i10) {
            int i11 = this.f16387f;
            int i12 = 5;
            if (i11 != 257 && i11 != 769) {
                if (i11 == 1537) {
                    i12 = 6;
                } else if (i11 != 1281) {
                    i12 = i11 != 1282 ? 0 : 10;
                } else {
                    i12 = 3;
                }
            }
            ArrayList<String> arrayList = this.f16388g;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f16388g = new ArrayList<>();
            }
            ArrayList<Integer> arrayList2 = this.f16389h;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f16389h = new ArrayList<>();
            }
            for (int i13 = 0; i13 < i12; i13++) {
                this.f16388g.add("None");
            }
            this.f16386e = i3;
            this.f16387f = i10;
            this.f16384b = false;
            this.c = false;
            this.f16385d = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(24)
        public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
            int type = gnssNavigationMessage.getType();
            int svid = gnssNavigationMessage.getSvid();
            int submessageId = gnssNavigationMessage.getSubmessageId();
            byte[] data = gnssNavigationMessage.getData();
            if (j - this.f16385d > 1200 || this.f16384b || this.f16388g.size() == 0 || type != this.f16387f || svid != this.f16386e) {
                a(svid, type);
            }
            if ((type == 1282 || type == 1281) && !b()) {
                a(svid, type);
            }
            if (this.f16388g.size() == 0) {
                return;
            }
            int i3 = this.f16387f;
            boolean z10 = true;
            int i10 = i3 == 1537 ? 0 : 1;
            if (i3 == 1282) {
                if (submessageId != 1) {
                    return;
                }
                e(b(gnssNavigationMessage));
                submessageId = this.f16392m;
            }
            int i11 = submessageId - i10;
            if (i11 >= this.f16388g.size()) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : data) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(StringUtil.COMMA);
                }
                sb2.append((int) b10);
            }
            this.f16388g.set(i11, sb2.toString());
            if (type == 1281 || type == 1282) {
                this.f16389h.add(Integer.valueOf(i11));
            }
            if (this.f16387f == 1537) {
                a(a(gnssNavigationMessage));
            }
            a();
            this.f16385d = j;
        }

        private void a(String str) {
            StringBuilder sb2;
            int i3;
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(120);
            if (cCharAt == '1' && cCharAt2 == '0') {
                sb2 = new StringBuilder();
                sb2.append(str.substring(2, 18));
                i3 = 234;
            } else {
                if (cCharAt != '0' || cCharAt2 != '1') {
                    return;
                }
                sb2 = new StringBuilder();
                sb2.append(str.substring(2, UMErrorCode.E_UM_BE_FILE_OVERSIZE));
                i3 = 138;
            }
            sb2.append(str.substring(LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, i3));
            String string = sb2.toString();
            int i10 = Integer.parseInt(string.substring(0, 6), 2);
            if (i10 == 0) {
                b(string);
            } else if (i10 == 1) {
                c(string);
            } else if (i10 == 4) {
                d(string);
            }
        }
    }

    public static t a() {
        return a.f16380a;
    }

    public ArrayList<String> b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, c> entry : this.f16379b.entrySet()) {
            String key = entry.getKey();
            String strC = entry.getValue().c();
            if (strC != null && strC.length() != 0) {
                if (this.c.containsKey(key)) {
                    if (strC.substring(0, 100).equals(this.c.get(key).substring(0, 100))) {
                    }
                } else {
                    this.c.put(key, strC);
                }
                arrayList.add(key + '|' + strC);
            }
        }
        return arrayList;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        String str;
        HashMap<String, c> map;
        int svid = gnssNavigationMessage.getSvid();
        int type = gnssNavigationMessage.getType();
        if (type == 257) {
            str = "G";
        } else if (type == 769) {
            str = "R";
        } else if (type == 1537) {
            str = "E";
        } else if (type != 1281) {
            str = type != 1282 ? "none" : "CT";
        } else {
            str = "CO";
        }
        String str2 = str + svid;
        if (str2.contains("none") || (map = this.f16379b) == null) {
            return;
        }
        if (!map.containsKey(str2)) {
            this.f16379b.put(str2, new c(svid, type));
        }
        this.f16379b.get(str2).a(gnssNavigationMessage, j);
    }
}
