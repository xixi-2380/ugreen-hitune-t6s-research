package U6;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new B8.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5223b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5228h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5229i = "";
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5236r;

    public static int f(int i3, int i10) {
        if (i3 <= 3) {
            return 7;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            return i10 != 2 ? 3 : 2;
        }
        switch (i10) {
            case 0:
            case 1:
            case 2:
                return 2;
            case 3:
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
            case 7:
                return 515;
            case 8:
                return 514;
            case 9:
                return 2;
            default:
                return 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int g(int i3, int i10, int i11, int i12, boolean z10) {
        if (i3 <= 3) {
            return 7;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            return 2;
        }
        if (i12 != 10140 && i12 != 10141 && i12 != 10145 && i12 != 10147) {
            if (i12 != 10148) {
                switch (i12) {
                    case ErrorCode.MSP_ERROR_INVALID_MEDIA_TYPE /* 10127 */:
                    case ErrorCode.MSP_ERROR_CREATE_HANDLE /* 10129 */:
                    case ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD /* 10130 */:
                        break;
                    case ErrorCode.MSP_ERROR_CONFIG_INITIALIZE /* 10128 */:
                        if (i10 != 20 && i10 != 21 && i10 != 22) {
                            if (i10 == 16) {
                                return (i11 < 3 || !z10) ? 2 : 1;
                            }
                            return (i10 == 17 && i11 >= 6 && z10) ? 1 : 2;
                        }
                        if (z10) {
                            return 1;
                        }
                        break;
                    case ErrorCode.MSP_ERROR_USER_CANCELLED /* 10131 */:
                        return 5;
                    case ErrorCode.MSP_ERROR_INVALID_OPERATION /* 10132 */:
                    case ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE /* 10133 */:
                        return 515;
                    case 10134:
                        break;
                    case 10135:
                        return (i3 == 11 || i3 == 17 || i3 == 19 || i3 == 13 || i3 == 10 || i3 == 14 || i3 == 15) ? 516 : 514;
                    default:
                        return 1;
                }
            }
            return 2;
        }
        return 3;
    }

    public final void a(int i3) {
        if (i3 == 517) {
            long j = this.f5223b;
            int i10 = (int) ((j >> 24) & 255);
            this.c = i10;
            this.f5224d = (int) ((j >> 16) & 255);
            this.f5225e = (int) ((j >> 8) & 255);
            this.f5226f = (int) (255 & j);
            Locale locale = Locale.US;
            int i11 = this.f5224d;
            int i12 = this.f5225e;
            int i13 = this.f5226f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(".");
            sb2.append(i11);
            sb2.append(".");
            sb2.append(i12);
            this.f5227g = d1.r(sb2, i13, ".");
            return;
        }
        if (i3 != 518) {
            long j2 = this.f5223b;
            this.c = (int) j2;
            this.f5224d = 0;
            this.f5225e = 0;
            this.f5226f = 0;
            this.f5227g = String.valueOf(j2);
            return;
        }
        long j3 = this.f5223b;
        int i14 = (int) ((j3 >> 56) & 255);
        this.c = i14;
        this.f5224d = (int) (255 & (j3 >> 48));
        this.f5225e = (int) ((j3 >> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        this.f5226f = (int) (4294967295L & j3);
        Locale locale2 = Locale.US;
        int i15 = this.f5224d;
        int i16 = this.f5225e;
        int i17 = this.f5226f;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i14);
        sb3.append(".");
        sb3.append(i15);
        sb3.append(".");
        sb3.append(i16);
        this.f5227g = d1.r(sb3, i17, ".");
    }

    public final void b(boolean z10) {
        if (!z10) {
            long j = this.f5223b;
            this.c = (int) j;
            this.f5224d = 0;
            this.f5225e = 0;
            this.f5226f = 0;
            this.f5227g = String.valueOf(j);
            return;
        }
        long j2 = this.f5223b;
        int i3 = (int) (15 & j2);
        this.c = i3;
        this.f5224d = (int) ((j2 >> 4) & 255);
        this.f5225e = (int) ((j2 >> 12) & 32767);
        this.f5226f = (int) ((j2 >> 27) & 31);
        Locale locale = Locale.US;
        int i10 = this.f5224d;
        int i11 = this.f5225e;
        int i12 = this.f5226f;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i3);
        sb2.append(".");
        sb2.append(i10);
        sb2.append(".");
        sb2.append(i11);
        this.f5227g = d1.r(sb2, i12, ".");
    }

    public final void c(boolean z10) {
        if (!z10) {
            long j = this.f5223b;
            this.c = (int) j;
            this.f5224d = 0;
            this.f5225e = 0;
            this.f5226f = 0;
            this.f5227g = String.valueOf(j);
            return;
        }
        long j2 = this.f5223b;
        int i3 = (int) (j2 & 255);
        this.c = i3;
        this.f5224d = (int) ((j2 >> 8) & 255);
        this.f5225e = (int) ((j2 >> 16) & 255);
        this.f5226f = (int) ((j2 >> 24) & 255);
        Locale locale = Locale.US;
        int i10 = this.f5224d;
        int i11 = this.f5225e;
        int i12 = this.f5226f;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i3);
        sb2.append(".");
        sb2.append(i10);
        sb2.append(".");
        sb2.append(i11);
        this.f5227g = d1.r(sb2, i12, ".");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format(Locale.US, "0x%04X(%s-%s), I%02XPT%04XSV%02X, imageVersion=[%08X], format=[%d]\nformattedVersion=(%d.%d.%d.%d)->[%s]", Integer.valueOf(this.f5231m), this.f5228h, this.f5229i, Integer.valueOf(this.f5222a), Integer.valueOf(this.j), Integer.valueOf(this.k), Long.valueOf(this.f5223b), Integer.valueOf(this.f5236r), Integer.valueOf(this.c), Integer.valueOf(this.f5224d), Integer.valueOf(this.f5225e), Integer.valueOf(this.f5226f), this.f5227g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f5222a);
        parcel.writeLong(this.f5223b);
        parcel.writeInt(this.f5230l);
        parcel.writeInt(this.f5231m);
        parcel.writeInt(this.f5232n);
        parcel.writeInt(this.f5233o);
        parcel.writeInt(this.f5234p);
        parcel.writeInt(this.f5235q);
        parcel.writeInt(this.f5236r);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f5224d);
        parcel.writeInt(this.f5225e);
        parcel.writeInt(this.f5226f);
        parcel.writeString(this.f5227g);
        parcel.writeString(this.f5228h);
        parcel.writeString(this.f5229i);
    }
}
