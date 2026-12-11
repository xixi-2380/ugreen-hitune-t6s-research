package I4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new B8.a(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Integer f2629A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Integer f2630B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Integer f2631C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Boolean f2632D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f2634b;
    public Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f2635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f2636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f2637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f2638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f2639h;
    public String j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Locale f2643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f2644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f2645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2647r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f2648s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f2650u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f2651v;
    public Integer w;
    public Integer x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f2652y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Integer f2653z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2640i = 255;
    public int k = -2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2641l = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2642m = -2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f2649t = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f2633a);
        parcel.writeSerializable(this.f2634b);
        parcel.writeSerializable(this.c);
        parcel.writeSerializable(this.f2635d);
        parcel.writeSerializable(this.f2636e);
        parcel.writeSerializable(this.f2637f);
        parcel.writeSerializable(this.f2638g);
        parcel.writeSerializable(this.f2639h);
        parcel.writeInt(this.f2640i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f2641l);
        parcel.writeInt(this.f2642m);
        CharSequence charSequence = this.f2644o;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f2645p;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f2646q);
        parcel.writeSerializable(this.f2648s);
        parcel.writeSerializable(this.f2650u);
        parcel.writeSerializable(this.f2651v);
        parcel.writeSerializable(this.w);
        parcel.writeSerializable(this.x);
        parcel.writeSerializable(this.f2652y);
        parcel.writeSerializable(this.f2653z);
        parcel.writeSerializable(this.f2631C);
        parcel.writeSerializable(this.f2629A);
        parcel.writeSerializable(this.f2630B);
        parcel.writeSerializable(this.f2649t);
        parcel.writeSerializable(this.f2643n);
        parcel.writeSerializable(this.f2632D);
    }
}
