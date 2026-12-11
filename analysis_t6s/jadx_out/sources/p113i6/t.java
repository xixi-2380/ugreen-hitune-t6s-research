package p113i6;

import He.d;
import android.os.ParcelUuid;
import android.util.SparseArray;
import e6.b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import p019b6.g;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f31113a = UUID.fromString("00000000-0000-1000-8000-00805F9B34FB");

    public static byte[] a(int i3, int i10, byte[] bArr) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    public static d b(byte[] bArr) {
        byte[] bArr2;
        ArrayList arrayList;
        if (bArr == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        HashMap map = new HashMap();
        int i3 = 0;
        String str = null;
        try {
            while (i3 < bArr.length) {
                try {
                    int i10 = i3 + 1;
                    int i11 = bArr[i3] & 255;
                    if (i11 == 0) {
                        if (arrayList2.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = arrayList2;
                        }
                        bArr2 = bArr;
                        return new d(arrayList, arrayList3, sparseArray, map, str, bArr2);
                    }
                    int i12 = i11 - 1;
                    int i13 = i3 + 2;
                    int i14 = bArr[i10] & 255;
                    if (i14 != 255) {
                        int i15 = 16;
                        switch (i14) {
                            case 1:
                                byte b10 = bArr[i13];
                                break;
                            case 2:
                            case 3:
                                d(bArr, i13, i12, 2, arrayList2);
                                break;
                            case 4:
                            case 5:
                                d(bArr, i13, i12, 4, arrayList2);
                                break;
                            case 6:
                            case 7:
                                d(bArr, i13, i12, 16, arrayList2);
                                break;
                            case 8:
                            case 9:
                                str = new String(a(i13, i12, bArr));
                                break;
                            case 10:
                                byte b11 = bArr[i13];
                                break;
                            default:
                                switch (i14) {
                                    case 20:
                                        c(bArr, i13, i12, 2, arrayList3);
                                        continue;
                                    case 21:
                                        c(bArr, i13, i12, 16, arrayList3);
                                        continue;
                                    case 22:
                                        break;
                                    default:
                                        switch (i14) {
                                            case 31:
                                                c(bArr, i13, i12, 4, arrayList3);
                                                break;
                                            case 32:
                                            case 33:
                                                break;
                                            default:
                                                continue;
                                        }
                                        break;
                                }
                                if (i14 == 32) {
                                    i15 = 4;
                                } else if (i14 != 33) {
                                    i15 = 2;
                                }
                                map.put(e(a(i13, i15, bArr)), a(i13 + i15, i12 - i15, bArr));
                                break;
                        }
                    } else {
                        sparseArray.put(((bArr[i3 + 3] & 255) << 8) + (255 & bArr[i13]), a(i3 + 4, i11 - 3, bArr));
                    }
                    i3 = i13 + i12;
                } catch (Exception e10) {
                    e = e10;
                    bArr2 = bArr;
                }
            }
            return new d(arrayList, arrayList3, sparseArray, map, str, bArr2);
        } catch (Exception e11) {
            e = e11;
            g.b(e, "Unable to parse scan record: %s", b.a(bArr2));
            return new d(null, null, null, null, null, bArr2);
        }
        if (arrayList2.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        bArr2 = bArr;
    }

    public static void c(byte[] bArr, int i3, int i10, int i11, ArrayList arrayList) {
        while (i10 > 0) {
            arrayList.add(e(a(i3, i11, bArr)));
            i10 -= i11;
            i3 += i11;
        }
    }

    public static void d(byte[] bArr, int i3, int i10, int i11, ArrayList arrayList) {
        while (i10 > 0) {
            arrayList.add(e(a(i3, i11, bArr)));
            i10 -= i11;
            i3 += i11;
        }
    }

    public static ParcelUuid e(byte[] bArr) {
        long j;
        int length = bArr.length;
        if (length != 2 && length != 4 && length != 16) {
            throw new IllegalArgumentException(B.b(length, "uuidBytes length invalid - "));
        }
        if (length == 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        if (length == 2) {
            j = ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8));
        } else {
            j = ((long) ((bArr[3] & 255) << 24)) + ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8)) + ((long) ((bArr[2] & 255) << 16));
        }
        UUID uuid = f31113a;
        return new ParcelUuid(new UUID(uuid.getMostSignificantBits() + (j << 32), uuid.getLeastSignificantBits()));
    }
}
