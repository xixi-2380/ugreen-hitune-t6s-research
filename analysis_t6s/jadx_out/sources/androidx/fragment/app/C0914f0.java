package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.fragment.app.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0914f0 implements Parcelable {
    public static final Parcelable.Creator<C0914f0> CREATOR = new androidx.activity.result.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12987b;

    public C0914f0(String str, int i3) {
        this.f12986a = str;
        this.f12987b = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f12986a);
        parcel.writeInt(this.f12987b);
    }
}
