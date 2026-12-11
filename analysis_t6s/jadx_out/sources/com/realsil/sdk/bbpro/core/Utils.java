package com.realsil.sdk.bbpro.core;

import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import p254u6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Utils {
    public static ParcelUuid byteArrayToUuid(byte[] bArr) {
        if (bArr == null || bArr.length < 16) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return new ParcelUuid(new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)));
    }

    public static ParcelUuid[] byteArrayToUuids(byte[] bArr) {
        int length = bArr.length / 16;
        ParcelUuid[] parcelUuidArr = new ParcelUuid[length];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            parcelUuidArr[i10] = new ParcelUuid(new UUID(byteBufferWrap.getLong(i3), byteBufferWrap.getLong(i3 + 8)));
            i3 += 16;
        }
        return parcelUuidArr;
    }

    public static boolean checkUuid(ParcelUuid[] parcelUuidArr, UUID uuid, boolean z10) {
        return getUuid(parcelUuidArr, uuid, z10) != null;
    }

    public static ParcelUuid getUuid(ParcelUuid[] parcelUuidArr, UUID uuid, boolean z10) {
        if (uuid != null && parcelUuidArr != null && parcelUuidArr.length > 0) {
            for (ParcelUuid parcelUuid : parcelUuidArr) {
                if (parcelUuid != null) {
                    if (uuid.equals(parcelUuid.getUuid())) {
                        return parcelUuid;
                    }
                    if (b.c(parcelUuid)) {
                        continue;
                    } else {
                        UUID uuid2 = parcelUuid.getUuid();
                        if ((uuid2.getLeastSignificantBits() != b.f37809b.getUuid().getLeastSignificantBits() || b.c(parcelUuid) || (uuid2.getMostSignificantBits() & 4294967295L) != 4096) && z10) {
                            byte[] bArrUuidToByteArray = uuidToByteArray(parcelUuid);
                            byte[] bArr = new byte[bArrUuidToByteArray.length];
                            int i3 = 0;
                            for (int length = bArrUuidToByteArray.length - 1; length >= 0; length--) {
                                bArr[i3] = bArrUuidToByteArray[length];
                                i3++;
                            }
                            ParcelUuid parcelUuidByteArrayToUuid = byteArrayToUuid(bArr);
                            if (parcelUuidByteArrayToUuid != null && uuid.equals(parcelUuidByteArrayToUuid.getUuid())) {
                                F6.b.i("match reverse uuid:" + parcelUuidByteArrayToUuid.toString());
                                return parcelUuidByteArrayToUuid;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] uuidToByteArray(ParcelUuid parcelUuid) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        UUID uuid = parcelUuid.getUuid();
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byteBufferAllocate.putLong(mostSignificantBits);
        byteBufferAllocate.putLong(8, leastSignificantBits);
        return byteBufferAllocate.array();
    }
}
