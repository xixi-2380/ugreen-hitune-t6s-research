package p134k4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends b {
    public static final Parcelable.Creator<j> CREATOR = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33759a;

    public j(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            arrayList.add(new i(parcel));
        }
        this.f33759a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        List list = this.f33759a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = (i) list.get(i10);
            parcel.writeLong(iVar.f33751a);
            parcel.writeByte(iVar.f33752b ? (byte) 1 : (byte) 0);
            parcel.writeByte(iVar.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(iVar.f33753d ? (byte) 1 : (byte) 0);
            List list2 = iVar.f33755f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i11 = 0; i11 < size2; i11++) {
                h hVar = (h) list2.get(i11);
                parcel.writeInt(hVar.f33749a);
                parcel.writeLong(hVar.f33750b);
            }
            parcel.writeLong(iVar.f33754e);
            parcel.writeByte(iVar.f33756g ? (byte) 1 : (byte) 0);
            parcel.writeLong(iVar.f33757h);
            parcel.writeInt(iVar.f33758i);
            parcel.writeInt(iVar.j);
            parcel.writeInt(iVar.k);
        }
    }

    public j(ArrayList arrayList) {
        this.f33759a = Collections.unmodifiableList(arrayList);
    }
}
