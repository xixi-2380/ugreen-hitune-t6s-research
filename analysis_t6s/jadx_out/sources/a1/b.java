package a1;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.appcompat.widget.d1;
import androidx.collection.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f7102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f7103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7107i;
    public int j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new f(0), new f(0), new f(0));
    }

    @Override // a1.a
    public final b a() {
        Parcel parcel = this.f7103e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.j;
        if (i3 == this.f7104f) {
            i3 = this.f7105g;
        }
        return new b(parcel, iDataPosition, i3, d1.p(this.f7106h, "  ", new StringBuilder()), this.f7100a, this.f7101b, this.c);
    }

    @Override // a1.a
    public final boolean e(int i3) {
        while (this.j < this.f7105g) {
            int i10 = this.k;
            if (i10 == i3) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i11 = this.j;
            Parcel parcel = this.f7103e;
            parcel.setDataPosition(i11);
            int i12 = parcel.readInt();
            this.k = parcel.readInt();
            this.j += i12;
        }
        return this.k == i3;
    }

    @Override // a1.a
    public final void i(int i3) {
        int i10 = this.f7107i;
        SparseIntArray sparseIntArray = this.f7102d;
        Parcel parcel = this.f7103e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
        this.f7107i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public b(Parcel parcel, int i3, int i10, String str, f fVar, f fVar2, f fVar3) {
        super(fVar, fVar2, fVar3);
        this.f7102d = new SparseIntArray();
        this.f7107i = -1;
        this.k = -1;
        this.f7103e = parcel;
        this.f7104f = i3;
        this.f7105g = i10;
        this.j = i3;
        this.f7106h = str;
    }
}
