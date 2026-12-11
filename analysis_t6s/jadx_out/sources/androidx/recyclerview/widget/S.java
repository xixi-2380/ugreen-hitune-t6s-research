package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13392a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f13392a) {
            case 0:
                T t3 = new T();
                t3.f13413a = parcel.readInt();
                t3.f13414b = parcel.readInt();
                t3.c = parcel.readInt() == 1;
                return t3;
            case 1:
                T0 t8 = new T0();
                t8.f13415a = parcel.readInt();
                t8.f13416b = parcel.readInt();
                t8.f13417d = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    t8.c = iArr;
                    parcel.readIntArray(iArr);
                }
                return t8;
            default:
                U0 u3 = new U0();
                u3.f13418a = parcel.readInt();
                u3.f13419b = parcel.readInt();
                int i10 = parcel.readInt();
                u3.c = i10;
                if (i10 > 0) {
                    int[] iArr2 = new int[i10];
                    u3.f13420d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i11 = parcel.readInt();
                u3.f13421e = i11;
                if (i11 > 0) {
                    int[] iArr3 = new int[i11];
                    u3.f13422f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                u3.f13424h = parcel.readInt() == 1;
                u3.f13425i = parcel.readInt() == 1;
                u3.j = parcel.readInt() == 1;
                u3.f13423g = parcel.readArrayList(T0.class.getClassLoader());
                return u3;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f13392a) {
            case 0:
                return new T[i3];
            case 1:
                return new T0[i3];
            default:
                return new U0[i3];
        }
    }
}
