package p072f3;

import F0.a;
import Q2.b;
import Q2.c;
import T2.d;
import Z2.g;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import b3.r;
import com.facebook.common.internal.ImmutableList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30311a;

    public e(boolean z10) {
        this.f30311a = z10;
    }

    @Override // p072f3.a
    public final String a() {
        return "SimpleImageTranscoder";
    }

    @Override // p072f3.a
    public final boolean b(g encodedImage, T2.e eVar, d dVar) {
        h.g(encodedImage, "encodedImage");
        if (eVar == null) {
            eVar = T2.e.f4816b;
        }
        return this.f30311a && a.u(eVar, dVar, encodedImage, 2048) > 1;
    }

    @Override // p072f3.a
    public final boolean c(c imageFormat) {
        h.g(imageFormat, "imageFormat");
        return imageFormat == b.k || imageFormat == b.f4175a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p072f3.a
    public final A3.e d(g encodedImage, r rVar, T2.e eVar, d dVar, ColorSpace colorSpace) throws Throwable {
        Matrix matrix;
        Bitmap bitmapCreateBitmap;
        Integer num = 85;
        h.g(encodedImage, "encodedImage");
        T2.e eVar2 = eVar == null ? T2.e.f4816b : eVar;
        int iU = !this.f30311a ? 1 : a.u(eVar2, dVar, encodedImage, 2048);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iU;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Matrix matrix2 = null;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(encodedImage.m(), null, options);
            if (bitmapDecodeStream == null) {
                p252u2.a.f("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new A3.e(2, 9);
            }
            ImmutableList immutableList = c.f30310a;
            encodedImage.C();
            try {
                try {
                    if (immutableList.contains(Integer.valueOf(encodedImage.f6489d))) {
                        int iA = c.a(eVar2, encodedImage);
                        Matrix matrix3 = new Matrix();
                        if (iA == 2) {
                            matrix3.setScale(-1.0f, 1.0f);
                        } else if (iA == 7) {
                            matrix3.setRotate(-90.0f);
                            matrix3.postScale(-1.0f, 1.0f);
                        } else {
                            if (iA != 4) {
                                if (iA == 5) {
                                    matrix3.setRotate(90.0f);
                                    matrix3.postScale(-1.0f, 1.0f);
                                }
                                if (matrix != null) {
                                    try {
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
                                    } catch (OutOfMemoryError e10) {
                                        e = e10;
                                        bitmapCreateBitmap = bitmapDecodeStream;
                                        p252u2.a.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                                        A3.e eVar3 = new A3.e(2, 9);
                                        bitmapCreateBitmap.recycle();
                                        bitmapDecodeStream.recycle();
                                        return eVar3;
                                    } catch (Throwable th) {
                                        th = th;
                                        bitmapCreateBitmap = bitmapDecodeStream;
                                        bitmapCreateBitmap.recycle();
                                        bitmapDecodeStream.recycle();
                                        throw th;
                                    }
                                } else {
                                    bitmapCreateBitmap = bitmapDecodeStream;
                                }
                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), rVar);
                                A3.e eVar4 = new A3.e(iU > 1 ? 0 : 1, 9);
                                bitmapCreateBitmap.recycle();
                                bitmapDecodeStream.recycle();
                                return eVar4;
                            }
                            matrix3.setRotate(180.0f);
                            matrix3.postScale(-1.0f, 1.0f);
                        }
                        matrix = matrix3;
                        if (matrix != null) {
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
                        } else {
                            bitmapCreateBitmap = bitmapDecodeStream;
                        }
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), rVar);
                        A3.e eVar5 = new A3.e(iU > 1 ? 0 : 1, 9);
                        bitmapCreateBitmap.recycle();
                        bitmapDecodeStream.recycle();
                        return eVar5;
                    }
                    int iB = c.b(eVar2, encodedImage);
                    if (iB != 0) {
                        matrix2 = new Matrix();
                        matrix2.setRotate(iB);
                    }
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), rVar);
                    A3.e eVar6 = new A3.e(iU > 1 ? 0 : 1, 9);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return eVar6;
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    p252u2.a.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    A3.e eVar7 = new A3.e(2, 9);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return eVar7;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
            matrix = matrix2;
            if (matrix != null) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
        } catch (OutOfMemoryError e12) {
            p252u2.a.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e12);
            return new A3.e(2, 9);
        }
    }
}
