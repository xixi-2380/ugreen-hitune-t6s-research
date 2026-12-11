package p134k4;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.h;
import p146l4.K;
import p146l4.L;
import p191p1.b;
import p204q0.g;
import p270w6.c;
import p280x6.a;
import p301z4.e;
import p301z4.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33748a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f33748a) {
            case 0:
                return new g();
            case 1:
                return new j(parcel);
            case 2:
                return new k(parcel.readLong(), parcel.readLong());
            case 3:
                return new K(parcel);
            case 4:
                return new L(parcel);
            case 5:
                String string = parcel.readString();
                h.d(string);
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
                for (int i10 = 0; i10 < i3; i10++) {
                    String string2 = parcel.readString();
                    h.d(string2);
                    String string3 = parcel.readString();
                    h.d(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new b(string, linkedHashMap);
            case 6:
                g gVar = new g(parcel);
                gVar.f37348a = parcel.readInt();
                return gVar;
            case 7:
                p270w6.b bVar = new p270w6.b(0);
                bVar.f38144d = 0;
                bVar.f38151m = -1;
                if (parcel.readInt() == 1) {
                    bVar.f38143b = parcel.readString();
                }
                String string4 = parcel.readInt() == 1 ? parcel.readString() : null;
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    bVar.f38146f = parcelUuid;
                    bVar.f38147g = null;
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (bVar.f38147g != null && bVar.f38146f == null) {
                            throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
                        }
                        bVar.f38146f = parcelUuid;
                        bVar.f38147g = parcelUuid2;
                    }
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid3 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    bVar.f38148h = parcelUuid3;
                    if (parcelUuid3 == null) {
                        bVar.f38149i = null;
                    }
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid4 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (parcelUuid4 != null && parcelUuid3 == null) {
                            throw new IllegalArgumentException("SolicitationUuid is null while SolicitationUuidMask is not null!");
                        }
                        bVar.f38148h = parcelUuid3;
                        bVar.f38149i = parcelUuid4;
                    }
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid5 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        byte[] bArr = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr);
                        if (parcel.readInt() != 0) {
                            byte[] bArr2 = new byte[parcel.readInt()];
                            parcel.readByteArray(bArr2);
                            if (parcelUuid5 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            byte[] bArr3 = bVar.f38150l;
                            if (bArr3 != null) {
                                byte[] bArr4 = bVar.k;
                                if (bArr4 == null) {
                                    throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                                }
                                if (bArr4.length != bArr3.length) {
                                    throw new IllegalArgumentException("size mismatch for service data and service data mask");
                                }
                            }
                            bVar.j = parcelUuid5;
                            bVar.k = bArr;
                            bVar.f38150l = bArr2;
                        } else {
                            if (parcelUuid5 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            bVar.j = parcelUuid5;
                            bVar.k = bArr;
                            bVar.f38150l = null;
                        }
                    }
                }
                int i11 = parcel.readInt();
                if (parcel.readInt() == 1) {
                    byte[] bArr5 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr5);
                    if (parcel.readInt() != 0) {
                        byte[] bArr6 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr6);
                        if (i11 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                        byte[] bArr7 = bVar.f38153o;
                        if (bArr7 != null) {
                            byte[] bArr8 = bVar.f38152n;
                            if (bArr8 == null) {
                                throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                            }
                            if (bArr8.length != bArr7.length) {
                                throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                            }
                        }
                        bVar.f38151m = i11;
                        bVar.f38152n = bArr5;
                        bVar.f38153o = bArr6;
                    } else {
                        if (i11 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                        bVar.f38151m = i11;
                        bVar.f38152n = bArr5;
                        bVar.f38153o = null;
                    }
                }
                if (string4 != null) {
                    int i12 = parcel.readInt();
                    if (parcel.readInt() == 1) {
                        byte[] bArr9 = new byte[16];
                        parcel.readByteArray(bArr9);
                        bVar.a(i12, string4, bArr9);
                    } else {
                        bVar.a(i12, string4, null);
                    }
                }
                return new c(bVar.f38143b, bVar.c, bVar.f38146f, bVar.f38147g, bVar.f38148h, bVar.f38149i, bVar.j, bVar.k, bVar.f38150l, bVar.f38151m, bVar.f38152n, bVar.f38153o, bVar.f38144d, bVar.f38145e, (ParcelUuid[]) parcel.createTypedArray(ParcelUuid.CREATOR));
            case 8:
                p270w6.f fVar = new p270w6.f();
                fVar.f38176a = 0;
                fVar.f38177b = 0;
                fVar.c = 2;
                fVar.f38178d = "";
                fVar.f38179e = false;
                fVar.f38180f = true;
                fVar.f38182h = -1000;
                fVar.f38183i = 0;
                fVar.j = OkHttpUtils.DEFAULT_MILLISECONDS;
                fVar.f38184l = 6000L;
                fVar.f38185m = true;
                fVar.f38186n = 255;
                fVar.f38187o = true;
                fVar.f38189q = 7936;
                fVar.f38190r = new ArrayList();
                fVar.f38191s = new ArrayList();
                fVar.f38192t = false;
                fVar.f38193u = false;
                fVar.f38194v = OkHttpUtils.DEFAULT_MILLISECONDS;
                fVar.f38176a = parcel.readInt();
                fVar.f38177b = parcel.readInt();
                fVar.f38178d = parcel.readString();
                fVar.f38179e = parcel.readByte() != 0;
                fVar.f38180f = parcel.readByte() != 0;
                fVar.f38181g = parcel.readString();
                fVar.f38182h = parcel.readInt();
                fVar.f38183i = parcel.readInt();
                fVar.j = parcel.readLong();
                fVar.k = parcel.readByte() != 0;
                fVar.f38184l = parcel.readLong();
                fVar.f38185m = parcel.readByte() != 0;
                fVar.f38186n = parcel.readInt();
                fVar.f38187o = parcel.readByte() != 0;
                fVar.f38188p = parcel.readInt();
                fVar.f38189q = parcel.readInt();
                fVar.f38190r = parcel.createTypedArrayList(a.CREATOR);
                fVar.f38191s = parcel.createTypedArrayList(c.CREATOR);
                fVar.f38192t = parcel.readByte() != 0;
                fVar.f38193u = parcel.readByte() != 0;
                fVar.f38194v = parcel.readLong();
                fVar.c = parcel.readInt();
                return fVar;
            case 9:
                p270w6.b bVar2 = new p270w6.b(1);
                if (parcel.readInt() == 1) {
                    bVar2.f38143b = parcel.readString();
                }
                String string5 = parcel.readInt() == 1 ? parcel.readString() : null;
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid6 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    bVar2.f38146f = parcelUuid6;
                    bVar2.f38147g = null;
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid7 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (bVar2.f38147g != null && bVar2.f38146f == null) {
                            throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
                        }
                        bVar2.f38146f = parcelUuid6;
                        bVar2.f38147g = parcelUuid7;
                    }
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid8 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    bVar2.f38148h = parcelUuid8;
                    if (parcelUuid8 == null) {
                        bVar2.f38149i = null;
                    }
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid9 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (parcelUuid9 != null && parcelUuid8 == null) {
                            throw new IllegalArgumentException("SolicitationUuid is null while SolicitationUuidMask is not null!");
                        }
                        bVar2.f38148h = parcelUuid8;
                        bVar2.f38149i = parcelUuid9;
                    }
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid10 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        byte[] bArr10 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr10);
                        if (parcel.readInt() != 0) {
                            byte[] bArr11 = new byte[parcel.readInt()];
                            parcel.readByteArray(bArr11);
                            if (parcelUuid10 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            byte[] bArr12 = bVar2.f38150l;
                            if (bArr12 != null) {
                                byte[] bArr13 = bVar2.k;
                                if (bArr13 == null) {
                                    throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                                }
                                if (bArr13.length != bArr12.length) {
                                    throw new IllegalArgumentException("size mismatch for service data and service data mask");
                                }
                            }
                            bVar2.j = parcelUuid10;
                            bVar2.k = bArr10;
                            bVar2.f38150l = bArr11;
                        } else {
                            if (parcelUuid10 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null");
                            }
                            bVar2.j = parcelUuid10;
                            bVar2.k = bArr10;
                            bVar2.f38150l = null;
                        }
                    }
                }
                int i13 = parcel.readInt();
                if (parcel.readInt() == 1) {
                    byte[] bArr14 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr14);
                    if (parcel.readInt() != 0) {
                        byte[] bArr15 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr15);
                        if (i13 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                        byte[] bArr16 = bVar2.f38153o;
                        if (bArr16 != null) {
                            byte[] bArr17 = bVar2.f38152n;
                            if (bArr17 == null) {
                                throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                            }
                            if (bArr17.length != bArr16.length) {
                                throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                            }
                        }
                        bVar2.f38151m = i13;
                        bVar2.f38152n = bArr14;
                        bVar2.f38153o = bArr15;
                    } else {
                        if (i13 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                        bVar2.f38151m = i13;
                        bVar2.f38152n = bArr14;
                        bVar2.f38153o = null;
                    }
                }
                if (string5 != null) {
                    int i14 = parcel.readInt();
                    if (parcel.readInt() == 1) {
                        byte[] bArr18 = new byte[16];
                        parcel.readByteArray(bArr18);
                        bVar2.a(i14, string5, bArr18);
                    } else {
                        bVar2.a(i14, string5, null);
                    }
                }
                return bVar2.b();
            case 10:
                return new e(parcel);
            case 11:
                return new p301z4.g(parcel);
            default:
                return new n(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f33748a) {
            case 0:
                return new g[i3];
            case 1:
                return new j[i3];
            case 2:
                return new k[i3];
            case 3:
                return new K[i3];
            case 4:
                return new L[i3];
            case 5:
                return new b[i3];
            case 6:
                return new g[i3];
            case 7:
                return new c[i3];
            case 8:
                return new p270w6.f[i3];
            case 9:
                return new a[i3];
            case 10:
                return new e[i3];
            case 11:
                return new p301z4.g[i3];
            default:
                return new n[i3];
        }
    }
}
