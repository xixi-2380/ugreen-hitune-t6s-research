package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0928m0 implements Parcelable {
    public static final Parcelable.Creator<C0928m0> CREATOR = new androidx.activity.result.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f13044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f13045b;
    public C0905b[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f13048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f13049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f13050h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f13044a);
        parcel.writeStringList(this.f13045b);
        parcel.writeTypedArray(this.c, i3);
        parcel.writeInt(this.f13046d);
        parcel.writeString(this.f13047e);
        parcel.writeStringList(this.f13048f);
        parcel.writeTypedList(this.f13049g);
        parcel.writeTypedList(this.f13050h);
    }
}
