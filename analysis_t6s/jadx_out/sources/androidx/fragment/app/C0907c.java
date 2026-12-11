package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0907c implements Parcelable {
    public static final Parcelable.Creator<C0907c> CREATOR = new androidx.activity.result.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12978b;

    public C0907c(Parcel parcel) {
        this.f12977a = parcel.createStringArrayList();
        this.f12978b = parcel.createTypedArrayList(C0905b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f12977a);
        parcel.writeTypedList(this.f12978b);
    }
}
