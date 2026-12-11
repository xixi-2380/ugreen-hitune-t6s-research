package com.tencent.bugly.crashreport.common.strategy;

import B8.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.tencent.bugly.proguard.ap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class StrategyBean implements Parcelable {
    public static final Parcelable.Creator<StrategyBean> CREATOR = new a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f26262a = "https://android.bugly.qq.com/rqd/async";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f26263b = "https://android.bugly.qq.com/rqd/async";
    public static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f26265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26269i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f26273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f26274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f26275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f26276r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f26277s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Map<String, String> f26278t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f26279u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f26280v;
    public long w;

    public StrategyBean() {
        this.f26264d = -1L;
        this.f26265e = -1L;
        this.f26266f = true;
        this.f26267g = true;
        this.f26268h = true;
        this.f26269i = true;
        this.j = false;
        this.k = true;
        this.f26270l = true;
        this.f26271m = true;
        this.f26272n = true;
        this.f26274p = 30000L;
        this.f26275q = f26262a;
        this.f26276r = f26263b;
        this.f26279u = 10;
        this.f26280v = 300000L;
        this.w = -1L;
        this.f26265e = System.currentTimeMillis();
        StringBuilder sbW = o.w("S(@L@L@)");
        c = sbW.toString();
        sbW.setLength(0);
        sbW.append("*^@K#K@!");
        this.f26277s = sbW.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f26265e);
        parcel.writeByte(this.f26266f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f26267g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f26268h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f26275q);
        parcel.writeString(this.f26276r);
        parcel.writeString(this.f26277s);
        ap.b(parcel, this.f26278t);
        parcel.writeByte(this.f26269i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f26271m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f26272n ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f26274p);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f26270l ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f26273o);
        parcel.writeInt(this.f26279u);
        parcel.writeLong(this.f26280v);
        parcel.writeLong(this.w);
    }

    public StrategyBean(Parcel parcel) {
        this.f26264d = -1L;
        this.f26265e = -1L;
        boolean z10 = true;
        this.f26266f = true;
        this.f26267g = true;
        this.f26268h = true;
        this.f26269i = true;
        this.j = false;
        this.k = true;
        this.f26270l = true;
        this.f26271m = true;
        this.f26272n = true;
        this.f26274p = 30000L;
        this.f26275q = f26262a;
        this.f26276r = f26263b;
        this.f26279u = 10;
        this.f26280v = 300000L;
        this.w = -1L;
        try {
            c = "S(@L@L@)";
            this.f26265e = parcel.readLong();
            this.f26266f = parcel.readByte() == 1;
            this.f26267g = parcel.readByte() == 1;
            this.f26268h = parcel.readByte() == 1;
            this.f26275q = parcel.readString();
            this.f26276r = parcel.readString();
            this.f26277s = parcel.readString();
            this.f26278t = ap.b(parcel);
            this.f26269i = parcel.readByte() == 1;
            this.j = parcel.readByte() == 1;
            this.f26271m = parcel.readByte() == 1;
            this.f26272n = parcel.readByte() == 1;
            this.f26274p = parcel.readLong();
            this.k = parcel.readByte() == 1;
            if (parcel.readByte() != 1) {
                z10 = false;
            }
            this.f26270l = z10;
            this.f26273o = parcel.readLong();
            this.f26279u = parcel.readInt();
            this.f26280v = parcel.readLong();
            this.w = parcel.readLong();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
