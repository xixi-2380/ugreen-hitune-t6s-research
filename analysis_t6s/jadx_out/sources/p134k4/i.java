package p134k4;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33752b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f33755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f33757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33758i;
    public final int j;
    public final int k;

    public i(long j, boolean z10, boolean z11, boolean z12, ArrayList arrayList, long j2, boolean z13, long j3, int i3, int i10, int i11) {
        this.f33751a = j;
        this.f33752b = z10;
        this.c = z11;
        this.f33753d = z12;
        this.f33755f = Collections.unmodifiableList(arrayList);
        this.f33754e = j2;
        this.f33756g = z13;
        this.f33757h = j3;
        this.f33758i = i3;
        this.j = i10;
        this.k = i11;
    }

    public i(Parcel parcel) {
        this.f33751a = parcel.readLong();
        this.f33752b = parcel.readByte() == 1;
        this.c = parcel.readByte() == 1;
        this.f33753d = parcel.readByte() == 1;
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            arrayList.add(new h(parcel.readInt(), parcel.readLong()));
        }
        this.f33755f = Collections.unmodifiableList(arrayList);
        this.f33754e = parcel.readLong();
        this.f33756g = parcel.readByte() == 1;
        this.f33757h = parcel.readLong();
        this.f33758i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
    }
}
