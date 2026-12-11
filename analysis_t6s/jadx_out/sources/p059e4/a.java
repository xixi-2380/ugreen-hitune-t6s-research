package p059e4;

import android.bluetooth.BluetoothAdapter;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.jvm.internal.h;
import p063e9.b;
import p063e9.c;
import p111i4.d;
import p111i4.e;
import p111i4.f;
import p111i4.j;
import p111i4.k;
import p111i4.l;
import p111i4.m;
import p111i4.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30199a;

    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String str;
        ParcelUuid parcelUuid;
        ParcelUuid parcelUuid2;
        ParcelUuid parcelUuid3;
        ParcelUuid parcelUuid4;
        ParcelUuid parcelUuid5;
        byte[] bArr;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        byte[] bArr4;
        switch (this.f30199a) {
            case 0:
                String string = parcel.readString();
                string.getClass();
                return new b(parcel.readInt(), string);
            case 1:
                h.g(parcel, "parcel");
                return new p063e9.a(parcel.readString(), parcel.readString(), parcel.readString());
            case 2:
                h.g(parcel, "parcel");
                return new b(parcel.readInt(), parcel.readString());
            case 3:
                h.g(parcel, "parcel");
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                int i12 = parcel.readInt();
                String string5 = parcel.readString();
                int i13 = parcel.readInt();
                int i14 = parcel.readInt();
                int i15 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList.add(p063e9.a.CREATOR.createFromParcel(parcel));
                }
                int i17 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList2.add(b.CREATOR.createFromParcel(parcel));
                }
                return new c(string2, string3, string4, i10, i11, i12, string5, i13, i14, arrayList, arrayList2, parcel.readString(), parcel.readLong(), parcel.readLong());
            case 4:
                return new p073f4.a(parcel);
            case 5:
                return new p084g4.a(parcel);
            case 6:
                return new p084g4.b(parcel);
            case 7:
                p086g7.a aVar = new p086g7.a();
                aVar.c = 2;
                aVar.f30620a = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                aVar.f30621b = parcel.readInt();
                aVar.c = parcel.readInt();
                return aVar;
            case 8:
                return new p096h4.b(parcel);
            case 9:
                return new p096h4.c(parcel);
            case 10:
                return new p111i4.a(parcel);
            case 11:
                return new p111i4.b(parcel);
            case 12:
                return new p111i4.c(parcel);
            case 13:
                return new d(parcel);
            case 14:
                return new e(parcel);
            case 15:
                return new f(parcel);
            case 16:
                return new j(parcel);
            case 17:
                return new k(parcel);
            case 18:
                return new l(parcel);
            case 19:
                return new m(parcel);
            case 20:
                return new n(parcel);
            case 21:
                return new p124j4.a(parcel);
            case 22:
                return new p124j4.b(parcel);
            case 23:
                ArrayList arrayList3 = new ArrayList();
                parcel.readList(arrayList3, p124j4.c.class.getClassLoader());
                return new p124j4.d(arrayList3);
            case 24:
                return new p124j4.c(parcel.readLong(), parcel.readLong(), parcel.readInt());
            case 25:
                return new p124j4.e(parcel);
            case 26:
                byte[] bArr5 = null;
                String string6 = parcel.readInt() == 1 ? parcel.readString() : null;
                if (parcel.readInt() == 1) {
                    String string7 = parcel.readString();
                    if (string7 != null && !BluetoothAdapter.checkBluetoothAddress(string7)) {
                        throw new IllegalArgumentException("invalid device address ".concat(string7));
                    }
                    str = string7;
                } else {
                    str = null;
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid6 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        parcelUuid = parcelUuid6;
                    } else {
                        parcelUuid = parcelUuid6;
                        parcelUuid2 = null;
                    }
                } else {
                    parcelUuid = null;
                    parcelUuid2 = null;
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid7 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid8 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (parcelUuid8 != null && parcelUuid7 == null) {
                            throw new IllegalArgumentException("SolicitationUuid is null while SolicitationUuidMask is not null!");
                        }
                        parcelUuid4 = parcelUuid8;
                        parcelUuid3 = parcelUuid7;
                    } else {
                        parcelUuid3 = parcelUuid7;
                        parcelUuid4 = null;
                    }
                } else {
                    parcelUuid3 = null;
                    parcelUuid4 = null;
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid9 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        byte[] bArr6 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr6);
                        if (parcel.readInt() != 0) {
                            byte[] bArr7 = new byte[parcel.readInt()];
                            parcel.readByteArray(bArr7);
                            if (parcelUuid9 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            bArr = bArr6;
                            bArr2 = bArr7;
                            parcelUuid5 = parcelUuid9;
                        } else {
                            if (parcelUuid9 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            parcelUuid5 = parcelUuid9;
                            bArr2 = null;
                            bArr = bArr6;
                        }
                    } else {
                        parcelUuid5 = null;
                        bArr = null;
                        bArr2 = null;
                    }
                } else {
                    parcelUuid5 = null;
                    bArr = null;
                    bArr2 = null;
                }
                int i19 = parcel.readInt();
                if (parcel.readInt() == 1) {
                    byte[] bArr8 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr8);
                    if (parcel.readInt() != 0) {
                        bArr5 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr5);
                        if (i19 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                    } else if (i19 < 0) {
                        throw new IllegalArgumentException("invalid manufacture id");
                    }
                    i3 = i19;
                    bArr4 = bArr5;
                    bArr3 = bArr8;
                } else {
                    i3 = -1;
                    bArr3 = null;
                    bArr4 = null;
                }
                return new p126j6.a(string6, str, parcelUuid, parcelUuid2, parcelUuid3, parcelUuid4, parcelUuid5, bArr, bArr2, i3, bArr3, bArr4);
            case 27:
                p126j6.d dVar = new p126j6.d();
                dVar.f33460a = parcel.readInt();
                dVar.f33461b = parcel.readInt();
                dVar.c = parcel.readLong();
                dVar.f33462d = parcel.readInt();
                dVar.f33463e = parcel.readInt();
                dVar.f33464f = parcel.readInt() != 0;
                dVar.f33465g = parcel.readInt() != 0;
                return dVar;
            case 28:
                return new p134k4.a(parcel);
            default:
                return new p134k4.e(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f30199a) {
            case 0:
                return new b[i3];
            case 1:
                return new p063e9.a[i3];
            case 2:
                return new b[i3];
            case 3:
                return new c[i3];
            case 4:
                return new p073f4.a[i3];
            case 5:
                return new p084g4.a[i3];
            case 6:
                return new p084g4.b[i3];
            case 7:
                return new p086g7.a[i3];
            case 8:
                return new p096h4.b[i3];
            case 9:
                return new p096h4.c[i3];
            case 10:
                return new p111i4.a[i3];
            case 11:
                return new p111i4.b[i3];
            case 12:
                return new p111i4.c[i3];
            case 13:
                return new d[i3];
            case 14:
                return new e[i3];
            case 15:
                return new f[i3];
            case 16:
                return new j[i3];
            case 17:
                return new k[i3];
            case 18:
                return new l[i3];
            case 19:
                return new m[i3];
            case 20:
                return new n[i3];
            case 21:
                return new p124j4.a[i3];
            case 22:
                return new p124j4.b[i3];
            case 23:
                return new p124j4.d[i3];
            case 24:
                return new p124j4.c[i3];
            case 25:
                return new p124j4.e[i3];
            case 26:
                return new p126j6.a[i3];
            case 27:
                return new p126j6.d[i3];
            case 28:
                return new p134k4.a[i3];
            default:
                return new p134k4.e[i3];
        }
    }
}
