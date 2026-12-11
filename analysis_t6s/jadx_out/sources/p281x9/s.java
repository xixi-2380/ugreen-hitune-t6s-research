package p281x9;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f38452b = new s(5);
    public static final Parcelable.Creator<s> CREATOR = new f(4);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof s);
    }

    public final int hashCode() {
        return 1577307438;
    }

    public final String toString() {
        return "ChargeBaoMeetingRecording";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeInt(1);
    }
}
