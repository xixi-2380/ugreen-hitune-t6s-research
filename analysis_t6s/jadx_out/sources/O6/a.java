package O6;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import androidx.media3.common.d;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new B8.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3892b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ParcelUuid f3893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ParcelUuid f3894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ParcelUuid f3895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ParcelUuid f3896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3898i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GattConfig {\n");
        Locale locale = Locale.US;
        boolean z10 = this.f3891a;
        boolean z11 = this.f3892b;
        boolean z12 = this.f3897h;
        StringBuilder sbQ = d.q("\trefreshCache=", ",characteristicCacheValue=", ",ignoreWriteResult=", z10, z11);
        sbQ.append(z12);
        sbQ.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(sbQ.toString());
        sb2.append("\tOtaService=" + this.f3893d + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("\tDfuService=" + this.f3894e + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("\tDfuData==" + this.f3895f + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("\tDfuControlPoint=" + this.f3896g + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f3891a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3892b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.c);
        parcel.writeParcelable(this.f3893d, i3);
        parcel.writeParcelable(this.f3894e, i3);
        parcel.writeParcelable(this.f3895f, i3);
        parcel.writeParcelable(this.f3896g, i3);
        parcel.writeByte(this.f3897h ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f3898i);
    }
}
