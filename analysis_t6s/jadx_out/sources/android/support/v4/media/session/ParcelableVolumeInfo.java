package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7403b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7405e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f7402a);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f7404d);
        parcel.writeInt(this.f7405e);
        parcel.writeInt(this.f7403b);
    }
}
