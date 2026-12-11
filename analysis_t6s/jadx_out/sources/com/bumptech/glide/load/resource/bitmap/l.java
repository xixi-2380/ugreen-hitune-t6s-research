package com.bumptech.glide.load.resource.bitmap;

import B4.C0165e;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements N1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f19531a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f19532b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(k kVar, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        try {
            int uInt16 = kVar.getUInt16();
            if ((uInt16 & 65496) == 65496 || uInt16 == 19789 || uInt16 == 18761) {
                int iG = g(kVar);
                if (iG != -1) {
                    byte[] bArr = (byte[]) fVar.c(iG, byte[].class);
                    try {
                        return h(kVar, bArr, iG);
                    } finally {
                        fVar.i(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + uInt16);
                return -1;
            }
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType f(k kVar) {
        try {
            int uInt16 = kVar.getUInt16();
            if (uInt16 == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int uInt8 = (uInt16 << 8) | kVar.getUInt8();
            if (uInt8 == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int uInt9 = (uInt8 << 8) | kVar.getUInt8();
            if (uInt9 == -1991225785) {
                kVar.skip(21L);
                try {
                    return kVar.getUInt8() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (uInt9 == 1380533830) {
                kVar.skip(4L);
                if (((kVar.getUInt16() << 16) | kVar.getUInt16()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int uInt17 = (kVar.getUInt16() << 16) | kVar.getUInt16();
                if ((uInt17 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i3 = uInt17 & 255;
                if (i3 != 88) {
                    if (i3 != 76) {
                        return ImageHeaderParser$ImageType.WEBP;
                    }
                    kVar.skip(4L);
                    return (kVar.getUInt8() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                kVar.skip(4L);
                short uInt10 = kVar.getUInt8();
                if ((uInt10 & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                return (uInt10 & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((kVar.getUInt16() << 16) | kVar.getUInt16()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int uInt18 = (kVar.getUInt16() << 16) | kVar.getUInt16();
            if (uInt18 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i10 = 0;
            boolean z10 = uInt18 == 1635150182;
            kVar.skip(4L);
            int i11 = uInt9 - 16;
            if (i11 % 4 == 0) {
                while (i10 < 5 && i11 > 0) {
                    int uInt19 = (kVar.getUInt16() << 16) | kVar.getUInt16();
                    if (uInt19 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (uInt19 == 1635150182) {
                        z10 = true;
                    }
                    i10++;
                    i11 -= 4;
                }
            }
            return z10 ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(k kVar) {
        short uInt8;
        int uInt16;
        long j;
        long jSkip;
        do {
            short uInt9 = kVar.getUInt8();
            if (uInt9 == 255) {
                uInt8 = kVar.getUInt8();
                if (uInt8 != 218) {
                    if (uInt8 != 217) {
                        uInt16 = kVar.getUInt16() - 2;
                        if (uInt8 == 225) {
                            return uInt16;
                        }
                        j = uInt16;
                        jSkip = kVar.skip(j);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                p167n.B.i(uInt9, "Unknown segmentId=", "DfltImageHeaderParser");
                return -1;
            }
            return -1;
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbL = androidx.media3.common.d.l(uInt8, uInt16, "Unable to skip enough data, type: ", ", wanted to skip: ", ", but actually skipped: ");
            sbL.append(jSkip);
            Log.d("DfltImageHeaderParser", sbL.toString());
        }
        return -1;
    }

    public static int h(k kVar, byte[] bArr, int i3) {
        ByteOrder byteOrder;
        int i10 = kVar.read(bArr, i3);
        short s10 = -1;
        if (i10 == i3) {
            int i11 = 0;
            byte[] bArr2 = f19531a;
            boolean z10 = bArr != null && i3 > bArr2.length;
            if (z10) {
                for (int i12 = 0; i12 < bArr2.length; i12++) {
                    if (bArr[i12] != bArr2[i12]) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (!z10) {
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
                return -1;
            }
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i3);
            short s11 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s11 != 18761) {
                if (s11 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    p167n.B.i(s11, "Unknown endianness = ", "DfltImageHeaderParser");
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i13 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i14 = i13 + 6;
            short s12 = byteBuffer.remaining() - i14 >= 2 ? byteBuffer.getShort(i14) : (short) -1;
            while (i11 < s12) {
                int i15 = (i11 * 12) + i13 + 8;
                short s13 = byteBuffer.remaining() - i15 >= 2 ? byteBuffer.getShort(i15) : s10;
                if (s13 != 274) {
                    s10 = s10;
                } else {
                    int i16 = i15 + 2;
                    short s14 = byteBuffer.remaining() - i16 >= 2 ? byteBuffer.getShort(i16) : s10;
                    if (s14 < 1 || s14 > 12) {
                        s10 = s10;
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            p167n.B.i(s14, "Got invalid format code = ", "DfltImageHeaderParser");
                        }
                    } else {
                        int i17 = i15 + 4;
                        int i18 = byteBuffer.remaining() - i17 >= 4 ? byteBuffer.getInt(i17) : s10;
                        if (i18 < 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Negative tiff component count");
                            }
                            s10 = s10;
                        } else {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder sbL = androidx.media3.common.d.l(i11, s13, "Got tagIndex=", " tagType=", " formatCode=");
                                sbL.append((int) s14);
                                sbL.append(" componentCount=");
                                sbL.append(i18);
                                Log.d("DfltImageHeaderParser", sbL.toString());
                            }
                            int i19 = i18 + f19532b[s14];
                            if (i19 <= 4) {
                                int i20 = i15 + 8;
                                if (i20 >= 0 && i20 <= byteBuffer.remaining()) {
                                    if (i19 >= 0 && i19 + i20 <= byteBuffer.remaining()) {
                                        return byteBuffer.remaining() - i20 >= 2 ? byteBuffer.getShort(i20) : s10;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        p167n.B.i(s13, "Illegal number of bytes for TI tag data tagType=", "DfltImageHeaderParser");
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i20 + " tagType=" + ((int) s13));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                p167n.B.i(s14, "Got byte count > 4, not orientation, continuing, formatCode=", "DfltImageHeaderParser");
                            }
                        }
                    }
                }
                i11++;
                s10 = s10;
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i3 + ", actually read: " + i10);
            return -1;
        }
        return s10;
    }

    @Override // N1.c
    public final int a(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        G1.b bVar = new G1.b(inputStream, 23);
        p071f2.f.c(fVar, "Argument must not be null");
        return e(bVar, fVar);
    }

    @Override // N1.c
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        p071f2.f.c(byteBuffer, "Argument must not be null");
        return f(new C0165e(byteBuffer));
    }

    @Override // N1.c
    public final int c(ByteBuffer byteBuffer, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        C0165e c0165e = new C0165e(byteBuffer);
        p071f2.f.c(fVar, "Argument must not be null");
        return e(c0165e, fVar);
    }

    @Override // N1.c
    public final ImageHeaderParser$ImageType d(InputStream inputStream) {
        return f(new G1.b(inputStream, 23));
    }
}
