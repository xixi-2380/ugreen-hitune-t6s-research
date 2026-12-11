package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U0 implements Parcelable {
    public static final Parcelable.Creator<U0> CREATOR = new S(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13419b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f13420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f13422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f13423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13425i;
    public boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f13418a);
        parcel.writeInt(this.f13419b);
        parcel.writeInt(this.c);
        if (this.c > 0) {
            parcel.writeIntArray(this.f13420d);
        }
        parcel.writeInt(this.f13421e);
        if (this.f13421e > 0) {
            parcel.writeIntArray(this.f13422f);
        }
        parcel.writeInt(this.f13424h ? 1 : 0);
        parcel.writeInt(this.f13425i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeList(this.f13423g);
    }
}
