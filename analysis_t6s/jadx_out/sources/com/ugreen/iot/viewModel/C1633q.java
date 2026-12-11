package com.ugreen.iot.viewModel;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1633q implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29259a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f29259a) {
            case 0:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new r(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0);
            default:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                String string = parcel.readString();
                int i3 = parcel.readInt();
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(C1641z.class.getClassLoader()));
                }
                return new C1641z(i3, string, parcel.readString(), arrayList, parcel.readInt() != 0);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f29259a) {
            case 0:
                return new r[i3];
            default:
                return new C1641z[i3];
        }
    }
}
