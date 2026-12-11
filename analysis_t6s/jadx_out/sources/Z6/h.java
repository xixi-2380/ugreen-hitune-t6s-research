package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new B8.a(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6722a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6729i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6734p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public m f6735q;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6724d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6725e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6726f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6727g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6723b = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6736r = false;

    public final void a(int i3) {
        m(this.f6723b + i3);
        this.k += i3;
    }

    public final int b(int i3) {
        int iF = f();
        if (iF >= i3) {
            return i3;
        }
        F6.b.i(String.format("correctBufferCheckSize %d > %d", Integer.valueOf(i3), Integer.valueOf(iF)));
        return iF;
    }

    public final int c() {
        int i3 = this.f6724d;
        int i10 = this.f6727g;
        if (i10 < 0 || i10 >= i3) {
            F6.b.i("invalid FileIndex: " + i10 + ", reset to 0");
            i10 = 0;
        }
        this.f6725e = i10;
        return i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int f() {
        return this.f6722a - this.f6723b;
    }

    public final int g() {
        int i3 = this.f6724d;
        if (i3 == 0) {
            return 0;
        }
        double d10 = 100.0f / i3;
        int i10 = this.f6722a;
        double d11 = ((double) this.f6725e) + (i10 == 0 ? 0.0d : (((double) this.f6723b) * 1.0d) / ((double) i10));
        if (d11 < i3) {
            return (int) (d11 * d10);
        }
        return 100;
    }

    public final void i(P6.a aVar, boolean z10) {
        this.f6728h = aVar.f4093o;
        this.f6729i = aVar.k;
        this.j = aVar.f4090l;
        this.f6722a = aVar.f4091m + 12;
        this.f6736r = z10;
        m(0);
        F6.b.i(toString());
    }

    public final boolean j() {
        return this.f6723b >= this.f6722a;
    }

    public final boolean k() {
        return this.f6727g >= this.f6724d;
    }

    public final void l() {
        this.f6731m = System.currentTimeMillis();
        this.f6723b = this.f6722a;
        int i3 = this.f6725e;
        this.f6726f = i3;
        this.f6727g = i3 + 1;
        F6.b.i("sendOver:" + toString());
    }

    public final void m(int i3) {
        this.f6723b = i3;
        this.c = (int) ((i3 * 100.0f) / this.f6722a);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f6732n = jCurrentTimeMillis;
        if (this.f6736r) {
            long jMax = Math.max(0L, jCurrentTimeMillis - this.f6731m);
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            float f11 = jMax > 0 ? (this.f6723b * 1000.0f) / jMax : 0.0f;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j = this.f6723b;
            long j2 = j - this.f6734p;
            long j3 = jCurrentTimeMillis2 - this.f6733o;
            if (j3 > 0) {
                f10 = (j2 * 1000.0f) / j3;
            }
            this.f6733o = jCurrentTimeMillis2;
            this.f6734p = j;
            m mVar = this.f6735q;
            if (mVar != null) {
                mVar.c = jMax;
                mVar.f6796d = f11;
                mVar.f6797e = f10;
            }
        }
    }

    public final void n(ArrayList arrayList) {
        this.f6724d = arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((P6.a) it.next()).getClass();
        }
    }

    public final void o() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f6731m = jCurrentTimeMillis;
        this.f6732n = jCurrentTimeMillis;
        this.f6733o = jCurrentTimeMillis;
        this.f6734p = 0L;
        if (this.f6736r) {
            long j = this.f6722a;
            long j2 = this.f6723b;
            m mVar = new m();
            mVar.f6794a = j;
            mVar.f6795b = j2;
            mVar.c = 0L;
            mVar.f6796d = CropImageView.DEFAULT_ASPECT_RATIO;
            mVar.f6797e = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f6735q = mVar;
        } else {
            this.f6735q = null;
        }
        F6.b.i(toString());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Locale locale = Locale.US;
        sb2.append("image: " + (this.f6725e + 1) + "/" + this.f6724d);
        sb2.append(String.format(locale, "\t{binId=0x%04X, imageId=0x%04X, version=0x%04X}", Integer.valueOf(this.f6728h), Integer.valueOf(this.f6729i), Long.valueOf(this.j)));
        sb2.append(o.q(androidx.media3.common.d.l(this.c, this.f6723b, "\tprogress: ", "%(", "/"), this.f6722a, ")--", g(), "%"));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6722a);
        parcel.writeInt(this.f6723b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f6724d);
        parcel.writeInt(this.f6725e);
        parcel.writeInt(this.f6726f);
        parcel.writeInt(this.f6727g);
        parcel.writeInt(this.f6729i);
        parcel.writeLong(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f6730l);
        parcel.writeLong(this.f6731m);
        parcel.writeLong(this.f6732n);
        parcel.writeLong(this.f6733o);
        parcel.writeLong(this.f6734p);
        parcel.writeParcelable(this.f6735q, i3);
        parcel.writeByte(this.f6736r ? (byte) 1 : (byte) 0);
    }
}
