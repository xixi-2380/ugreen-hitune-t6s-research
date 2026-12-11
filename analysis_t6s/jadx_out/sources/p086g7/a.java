package p086g7;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelUuid f30620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30621b;
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SppConfig {\n");
        Locale locale = Locale.US;
        sb2.append("\tuuid=" + this.f30620a + ",transport=" + this.f30621b + ",dataWriteType=" + this.c + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f30620a, i3);
        parcel.writeInt(this.f30621b);
        parcel.writeInt(this.c);
    }
}
