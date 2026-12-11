package p054e;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f30146a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        synchronized (this) {
            try {
                if (this.f30146a == null) {
                    this.f30146a = new c(this);
                }
                parcel.writeStrongBinder(this.f30146a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i3, Bundle bundle) {
    }
}
