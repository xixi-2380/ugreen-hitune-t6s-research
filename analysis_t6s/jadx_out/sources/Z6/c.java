package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f6666h = new byte[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f6667i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6669b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f6673g;

    static {
        for (int i3 = 0; i3 < 16; i3++) {
            f6666h[i3] = -1;
        }
        f6667i = new int[128];
        for (int i10 = 0; i10 < 128; i10++) {
            f6667i[i10] = (byte) (i10 & 255);
        }
        CREATOR = new B8.a(13);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinParameters {");
        Locale locale = Locale.US;
        int i3 = this.f6668a;
        String str = this.f6669b;
        String str2 = this.c;
        StringBuilder sbN = androidx.media3.common.d.n("\n\tstorageType=", i3, ",path=", str, ",suffix=");
        sbN.append(str2);
        sbN.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(sbN.toString());
        sb2.append("\n\tfilterEnabled=" + this.f6670d + ",filterIndicator=" + com.th3rdwave.safeareacontext.g.d(this.f6671e));
        sb2.append("\n\tsortEnabled=" + this.f6672f + ",sortReference=" + Arrays.toString(this.f6673g));
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6668a);
        parcel.writeString(this.f6669b);
        parcel.writeString(this.c);
        parcel.writeByte(this.f6670d ? (byte) 1 : (byte) 0);
        parcel.writeByteArray(this.f6671e);
        parcel.writeByte(this.f6672f ? (byte) 1 : (byte) 0);
        parcel.writeIntArray(this.f6673g);
    }
}
