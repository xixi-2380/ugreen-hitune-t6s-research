package p270w6;

import F6.b;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new p134k4.f(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38177b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f38181g;
    public long j;
    public boolean k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f38188p;
    public int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38178d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38179e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38180f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38182h = -1000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38183i = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f38184l = 6000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f38185m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f38186n = 255;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f38187o = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f38189q = 7936;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f38190r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f38191s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f38192t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f38193u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f38194v = OkHttpUtils.DEFAULT_MILLISECONDS;

    public f(int i3) {
        this.f38176a = 0;
        this.f38177b = 0;
        this.j = OkHttpUtils.DEFAULT_MILLISECONDS;
        this.f38176a = i3;
        if (i3 == 17 || i3 == 18) {
            this.j = 60000L;
        } else {
            this.j = 30000L;
        }
        this.k = false;
        this.f38177b = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ScannerParams {");
        Locale locale = Locale.US;
        int i3 = this.f38176a;
        int i10 = this.f38177b;
        long j = this.j;
        int i11 = this.c;
        StringBuilder sbL = d.l(i3, i10, "\n\tscanMode:", ",scanMechanism:", ",scanPeriod=");
        sbL.append(j);
        sbL.append("(ms), leScanMode=");
        sbL.append(i11);
        sb2.append(sbL.toString());
        sb2.append(String.format(locale, "\n\tmajorDeviceClass=0x%04X,filterProfile=%d, connectable=%b", Integer.valueOf(this.f38189q), Integer.valueOf(this.f38188p), Boolean.valueOf(this.f38187o)));
        String str = this.f38178d;
        boolean z10 = this.f38179e;
        boolean z11 = this.f38180f;
        StringBuilder sbP = d.p("\n\tnameFilter:", str, ",fuzzyMatchEnable=", z10, ",nullable=");
        sbP.append(z11);
        sb2.append(sbP.toString());
        sb2.append("\n\tscanPeriodCheckLevel=" + this.f38183i + ", autoDiscovery:" + this.k + ",autoScanDelay=" + this.f38184l);
        sb2.append("\n\texpirationCheckEnabled:" + this.f38193u + ",expirationTimeout=" + this.f38194v);
        int i12 = this.f38182h;
        StringBuilder sb3 = new StringBuilder("\n\trssiFilter=");
        sb3.append(i12);
        sb2.append(sb3.toString());
        ArrayList arrayList = this.f38191s;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b.i(((c) it.next()).toString());
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f38176a);
        parcel.writeInt(this.f38177b);
        parcel.writeString(this.f38178d);
        parcel.writeByte(this.f38179e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f38180f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f38181g);
        parcel.writeInt(this.f38182h);
        parcel.writeInt(this.f38183i);
        parcel.writeLong(this.j);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f38184l);
        parcel.writeByte(this.f38185m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f38186n);
        parcel.writeByte(this.f38187o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f38188p);
        parcel.writeInt(this.f38189q);
        parcel.writeTypedList(this.f38190r);
        parcel.writeTypedList(this.f38191s);
        parcel.writeByte(this.f38192t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f38193u ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f38194v);
        parcel.writeInt(this.c);
    }
}
