package com.tencent.bugly.crashreport.biz;

import B8.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.proguard.ap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UserInfoBean implements Parcelable {
    public static final Parcelable.Creator<UserInfoBean> CREATOR = new a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26245b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f26247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f26248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f26249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f26250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f26251i;
    public String j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f26253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f26254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<String, String> f26258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, String> f26259s;

    public UserInfoBean() {
        this.k = 0L;
        this.f26252l = false;
        this.f26253m = "unknown";
        this.f26256p = -1;
        this.f26257q = -1;
        this.f26258r = null;
        this.f26259s = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f26245b);
        parcel.writeString(this.c);
        parcel.writeString(this.f26246d);
        parcel.writeLong(this.f26247e);
        parcel.writeLong(this.f26248f);
        parcel.writeLong(this.f26249g);
        parcel.writeLong(this.f26250h);
        parcel.writeLong(this.f26251i);
        parcel.writeString(this.j);
        parcel.writeLong(this.k);
        parcel.writeByte(this.f26252l ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f26253m);
        parcel.writeInt(this.f26256p);
        parcel.writeInt(this.f26257q);
        ap.b(parcel, this.f26258r);
        ap.b(parcel, this.f26259s);
        parcel.writeString(this.f26254n);
        parcel.writeInt(this.f26255o);
    }

    public UserInfoBean(Parcel parcel) {
        this.k = 0L;
        this.f26252l = false;
        this.f26253m = "unknown";
        this.f26256p = -1;
        this.f26257q = -1;
        this.f26258r = null;
        this.f26259s = null;
        this.f26245b = parcel.readInt();
        this.c = parcel.readString();
        this.f26246d = parcel.readString();
        this.f26247e = parcel.readLong();
        this.f26248f = parcel.readLong();
        this.f26249g = parcel.readLong();
        this.f26250h = parcel.readLong();
        this.f26251i = parcel.readLong();
        this.j = parcel.readString();
        this.k = parcel.readLong();
        this.f26252l = parcel.readByte() == 1;
        this.f26253m = parcel.readString();
        this.f26256p = parcel.readInt();
        this.f26257q = parcel.readInt();
        this.f26258r = ap.b(parcel);
        this.f26259s = ap.b(parcel);
        this.f26254n = parcel.readString();
        this.f26255o = parcel.readInt();
    }
}
