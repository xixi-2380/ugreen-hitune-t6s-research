package com.tencent.bugly.crashreport.crash;

import B8.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.proguard.ap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CrashDetailBean implements Parcelable, Comparable<CrashDetailBean> {
    public static final Parcelable.Creator<CrashDetailBean> CREATOR = new a(22);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f26281A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f26282B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f26283C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f26284D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f26285E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f26286F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f26287G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f26288H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f26289I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f26290J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f26291K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f26292L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f26293M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public String f26294N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public String f26295O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public String f26296P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f26297Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f26298R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Map<String, String> f26299S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Map<String, String> f26300T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f26301U;
    public int V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Map<String, String> f26302W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Map<String, String> f26303X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public byte[] f26304Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f26305Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26306a;
    public String aa;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26307b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, PlugInBean> f26312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<String, PlugInBean> f26313i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f26315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f26316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f26317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f26318p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f26319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f26320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f26321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f26322t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f26323u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f26324v;
    public String w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte[] f26325y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<String, String> f26326z;

    public CrashDetailBean() {
        this.f26306a = -1L;
        this.f26307b = 0;
        this.c = UUID.randomUUID().toString();
        this.f26308d = false;
        this.f26309e = "";
        this.f26310f = "";
        this.f26311g = "";
        this.f26312h = null;
        this.f26313i = null;
        this.j = false;
        this.k = false;
        this.f26314l = 0;
        this.f26315m = "";
        this.f26316n = "";
        this.f26317o = "";
        this.f26318p = "";
        this.f26319q = "";
        this.f26320r = -1L;
        this.f26321s = null;
        this.f26322t = 0;
        this.f26323u = "";
        this.f26324v = "";
        this.w = null;
        this.x = null;
        this.f26325y = null;
        this.f26326z = null;
        this.f26281A = "";
        this.f26282B = "";
        this.f26283C = -1L;
        this.f26284D = -1L;
        this.f26285E = -1L;
        this.f26286F = -1L;
        this.f26287G = -1L;
        this.f26288H = -1L;
        this.f26289I = -1L;
        this.f26290J = -1L;
        this.f26291K = -1L;
        this.f26292L = "";
        this.f26293M = "";
        this.f26294N = "";
        this.f26295O = "";
        this.f26296P = "";
        this.f26297Q = -1L;
        this.f26298R = false;
        this.f26299S = null;
        this.f26300T = null;
        this.f26301U = -1;
        this.V = -1;
        this.f26302W = null;
        this.f26303X = null;
        this.f26304Y = null;
        this.f26305Z = null;
        this.aa = null;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CrashDetailBean crashDetailBean) {
        CrashDetailBean crashDetailBean2 = crashDetailBean;
        if (crashDetailBean2 == null) {
            return 1;
        }
        long j = this.f26320r - crashDetailBean2.f26320r;
        if (j <= 0) {
            return j < 0 ? -1 : 0;
        }
        return 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f26307b);
        parcel.writeString(this.c);
        parcel.writeByte(this.f26308d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f26309e);
        parcel.writeString(this.f26310f);
        parcel.writeString(this.f26311g);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f26314l);
        parcel.writeString(this.f26315m);
        parcel.writeString(this.f26316n);
        parcel.writeString(this.f26317o);
        parcel.writeString(this.f26318p);
        parcel.writeString(this.f26319q);
        parcel.writeLong(this.f26320r);
        parcel.writeString(this.f26321s);
        parcel.writeInt(this.f26322t);
        parcel.writeString(this.f26323u);
        parcel.writeString(this.f26324v);
        parcel.writeString(this.w);
        ap.b(parcel, this.f26326z);
        parcel.writeString(this.f26281A);
        parcel.writeString(this.f26282B);
        parcel.writeLong(this.f26283C);
        parcel.writeLong(this.f26284D);
        parcel.writeLong(this.f26285E);
        parcel.writeLong(this.f26286F);
        parcel.writeLong(this.f26287G);
        parcel.writeLong(this.f26288H);
        parcel.writeString(this.f26292L);
        parcel.writeString(this.f26293M);
        parcel.writeString(this.f26294N);
        parcel.writeString(this.f26295O);
        parcel.writeString(this.f26296P);
        parcel.writeLong(this.f26297Q);
        parcel.writeByte(this.f26298R ? (byte) 1 : (byte) 0);
        ap.b(parcel, this.f26299S);
        ap.a(parcel, this.f26312h);
        ap.a(parcel, this.f26313i);
        parcel.writeInt(this.f26301U);
        parcel.writeInt(this.V);
        ap.b(parcel, this.f26302W);
        ap.b(parcel, this.f26303X);
        parcel.writeByteArray(this.f26304Y);
        parcel.writeByteArray(this.f26325y);
        parcel.writeString(this.f26305Z);
        parcel.writeString(this.aa);
        parcel.writeString(this.x);
        parcel.writeLong(this.f26289I);
        parcel.writeLong(this.f26290J);
        parcel.writeLong(this.f26291K);
    }

    public CrashDetailBean(Parcel parcel) {
        this.f26306a = -1L;
        this.f26307b = 0;
        this.c = UUID.randomUUID().toString();
        this.f26308d = false;
        this.f26309e = "";
        this.f26310f = "";
        this.f26311g = "";
        this.f26312h = null;
        this.f26313i = null;
        this.j = false;
        this.k = false;
        this.f26314l = 0;
        this.f26315m = "";
        this.f26316n = "";
        this.f26317o = "";
        this.f26318p = "";
        this.f26319q = "";
        this.f26320r = -1L;
        this.f26321s = null;
        this.f26322t = 0;
        this.f26323u = "";
        this.f26324v = "";
        this.w = null;
        this.x = null;
        this.f26325y = null;
        this.f26326z = null;
        this.f26281A = "";
        this.f26282B = "";
        this.f26283C = -1L;
        this.f26284D = -1L;
        this.f26285E = -1L;
        this.f26286F = -1L;
        this.f26287G = -1L;
        this.f26288H = -1L;
        this.f26289I = -1L;
        this.f26290J = -1L;
        this.f26291K = -1L;
        this.f26292L = "";
        this.f26293M = "";
        this.f26294N = "";
        this.f26295O = "";
        this.f26296P = "";
        this.f26297Q = -1L;
        this.f26298R = false;
        this.f26299S = null;
        this.f26300T = null;
        this.f26301U = -1;
        this.V = -1;
        this.f26302W = null;
        this.f26303X = null;
        this.f26304Y = null;
        this.f26305Z = null;
        this.aa = null;
        this.f26307b = parcel.readInt();
        this.c = parcel.readString();
        this.f26308d = parcel.readByte() == 1;
        this.f26309e = parcel.readString();
        this.f26310f = parcel.readString();
        this.f26311g = parcel.readString();
        this.j = parcel.readByte() == 1;
        this.k = parcel.readByte() == 1;
        this.f26314l = parcel.readInt();
        this.f26315m = parcel.readString();
        this.f26316n = parcel.readString();
        this.f26317o = parcel.readString();
        this.f26318p = parcel.readString();
        this.f26319q = parcel.readString();
        this.f26320r = parcel.readLong();
        this.f26321s = parcel.readString();
        this.f26322t = parcel.readInt();
        this.f26323u = parcel.readString();
        this.f26324v = parcel.readString();
        this.w = parcel.readString();
        this.f26326z = ap.b(parcel);
        this.f26281A = parcel.readString();
        this.f26282B = parcel.readString();
        this.f26283C = parcel.readLong();
        this.f26284D = parcel.readLong();
        this.f26285E = parcel.readLong();
        this.f26286F = parcel.readLong();
        this.f26287G = parcel.readLong();
        this.f26288H = parcel.readLong();
        this.f26292L = parcel.readString();
        this.f26293M = parcel.readString();
        this.f26294N = parcel.readString();
        this.f26295O = parcel.readString();
        this.f26296P = parcel.readString();
        this.f26297Q = parcel.readLong();
        this.f26298R = parcel.readByte() == 1;
        this.f26299S = ap.b(parcel);
        this.f26312h = ap.a(parcel);
        this.f26313i = ap.a(parcel);
        this.f26301U = parcel.readInt();
        this.V = parcel.readInt();
        this.f26302W = ap.b(parcel);
        this.f26303X = ap.b(parcel);
        this.f26304Y = parcel.createByteArray();
        this.f26325y = parcel.createByteArray();
        this.f26305Z = parcel.readString();
        this.aa = parcel.readString();
        this.x = parcel.readString();
        this.f26289I = parcel.readLong();
        this.f26290J = parcel.readLong();
        this.f26291K = parcel.readLong();
    }
}
