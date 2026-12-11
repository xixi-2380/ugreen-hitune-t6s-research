package p134k4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends b {
    public static final Parcelable.Creator<e> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33739b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f33742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f33743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f33744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f33745i;
    public final long j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f33746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f33747m;

    public e(long j, boolean z10, boolean z11, boolean z12, boolean z13, long j2, long j3, List list, boolean z14, long j9, int i3, int i10, int i11) {
        this.f33738a = j;
        this.f33739b = z10;
        this.c = z11;
        this.f33740d = z12;
        this.f33741e = z13;
        this.f33742f = j2;
        this.f33743g = j3;
        this.f33744h = Collections.unmodifiableList(list);
        this.f33745i = z14;
        this.j = j9;
        this.k = i3;
        this.f33746l = i10;
        this.f33747m = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f33738a);
        parcel.writeByte(this.f33739b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f33740d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f33741e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f33742f);
        parcel.writeLong(this.f33743g);
        List list = this.f33744h;
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) list.get(i10);
            parcel.writeInt(dVar.f33736a);
            parcel.writeLong(dVar.f33737b);
            parcel.writeLong(dVar.c);
        }
        parcel.writeByte(this.f33745i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f33746l);
        parcel.writeInt(this.f33747m);
    }

    public e(Parcel parcel) {
        this.f33738a = parcel.readLong();
        this.f33739b = parcel.readByte() == 1;
        this.c = parcel.readByte() == 1;
        this.f33740d = parcel.readByte() == 1;
        this.f33741e = parcel.readByte() == 1;
        this.f33742f = parcel.readLong();
        this.f33743g = parcel.readLong();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            arrayList.add(new d(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f33744h = Collections.unmodifiableList(arrayList);
        this.f33745i = parcel.readByte() == 1;
        this.j = parcel.readLong();
        this.k = parcel.readInt();
        this.f33746l = parcel.readInt();
        this.f33747m = parcel.readInt();
    }
}
