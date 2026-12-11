package com.luck.picture.lib.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import com.alibaba.fastjson.asm.Opcodes;
import com.luck.picture.lib.basic.PictureContentResolver;
import com.luck.picture.lib.config.PictureMimeType;
import com.realsil.sdk.dfu.DfuException;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import p286y0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BitmapUtils {
    private static final int ARGB_8888_MEMORY_BYTE = 4;
    private static final int MAX_BITMAP_SIZE = 104857600;

    public static int computeSize(int i3, int i10) {
        if (i3 % 2 == 1) {
            i3++;
        }
        if (i10 % 2 == 1) {
            i10++;
        }
        int iMax = Math.max(i3, i10);
        float fMin = Math.min(i3, i10) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d10 = fMin;
            if (d10 > 0.5625d || d10 <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d10));
            }
            int i11 = iMax / 1280;
            if (i11 == 0) {
                return 1;
            }
            return i11;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    public static int[] getMaxImageSize(int i3, int i10) {
        int i11 = -1;
        if (i3 == 0 && i10 == 0) {
            return new int[]{-1, -1};
        }
        int iComputeSize = computeSize(i3, i10);
        long totalMemory = getTotalMemory();
        boolean z10 = false;
        int i12 = iComputeSize;
        int i13 = -1;
        while (!z10) {
            i11 = i3 / i12;
            i13 = i10 / i12;
            if (i11 * i13 * 4 > totalMemory) {
                i12 *= 2;
            } else {
                z10 = true;
            }
        }
        return new int[]{i11, i13};
    }

    public static long getTotalMemory() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }

    public static int readPictureDegree(Context context, String str) {
        h hVar;
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    hVar = new h(inputStreamOpenInputStream);
                } else {
                    hVar = new h(str);
                }
                int iC = hVar.c();
                if (iC == 3) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return Opcodes.GETFIELD;
                }
                if (iC == 6) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return 90;
                }
                if (iC != 8) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return 0;
                }
                PictureFileUtils.close(inputStreamOpenInputStream);
                return DfuException.ERROR_READ_DEVICE_INFO_ERROR;
            } catch (Exception e10) {
                e10.printStackTrace();
                PictureFileUtils.close(inputStreamOpenInputStream);
                return 0;
            }
        } catch (Throwable th) {
            PictureFileUtils.close(inputStreamOpenInputStream);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    public static void rotateImage(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmapRotatingImage;
        FileOutputStream fileOutputStream2;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeFile;
        InputStream inputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream3 = null;
        InputStream inputStream2 = null;
        inputStream = null;
        try {
            int pictureDegree = readPictureDegree(context, str);
            if (pictureDegree > 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream = null;
                        bitmapRotatingImage = null;
                        inputStream = inputStreamOpenInputStream;
                        try {
                            e.printStackTrace();
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null || bitmapRotatingImage.isRecycled()) {
                                return;
                            }
                            bitmapRotatingImage.recycle();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null && !bitmapRotatingImage.isRecycled()) {
                                bitmapRotatingImage.recycle();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                        bitmapRotatingImage = null;
                        inputStream = inputStreamOpenInputStream;
                        PictureFileUtils.close(inputStream);
                        PictureFileUtils.close(fileOutputStream);
                        if (bitmapRotatingImage != null) {
                            bitmapRotatingImage.recycle();
                        }
                        throw th;
                    }
                } else {
                    BitmapFactory.decodeFile(str, options);
                    inputStreamOpenInputStream = null;
                }
                options.inSampleSize = computeSize(options.outWidth, options.outHeight);
                options.inJustDecodeBounds = false;
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    bitmapDecodeFile = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                } else {
                    bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                }
                if (bitmapDecodeFile != null) {
                    try {
                        bitmapRotatingImage = rotatingImage(bitmapDecodeFile, pictureDegree);
                        try {
                            fileOutputStream3 = PictureMimeType.isContent(str) ? (FileOutputStream) PictureContentResolver.openOutputStream(context, Uri.parse(str)) : new FileOutputStream(str);
                            saveBitmapFile(bitmapRotatingImage, fileOutputStream3);
                            fileOutputStream2 = fileOutputStream3;
                        } catch (Exception e11) {
                            e = e11;
                            fileOutputStream = fileOutputStream3;
                            inputStream = inputStreamOpenInputStream;
                            e.printStackTrace();
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null) {
                                return;
                            } else {
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream3;
                            inputStream = inputStreamOpenInputStream;
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null) {
                                bitmapRotatingImage.recycle();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        fileOutputStream = null;
                        bitmapRotatingImage = bitmapDecodeFile;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                        bitmapRotatingImage = bitmapDecodeFile;
                    }
                } else {
                    fileOutputStream2 = null;
                    bitmapRotatingImage = bitmapDecodeFile;
                }
                inputStream2 = inputStreamOpenInputStream;
            } else {
                fileOutputStream2 = null;
                bitmapRotatingImage = null;
            }
            PictureFileUtils.close(inputStream2);
            PictureFileUtils.close(fileOutputStream2);
            if (bitmapRotatingImage == null || bitmapRotatingImage.isRecycled()) {
                return;
            }
            bitmapRotatingImage.recycle();
        } catch (Exception e13) {
            e = e13;
            fileOutputStream = null;
            bitmapRotatingImage = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            bitmapRotatingImage = null;
        }
    }

    public static Bitmap rotatingImage(Bitmap bitmap, int i3) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i3);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static void saveBitmapFile(Bitmap bitmap, FileOutputStream fileOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    fileOutputStream.write(byteArrayOutputStream2.toByteArray());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    PictureFileUtils.close(fileOutputStream);
                    PictureFileUtils.close(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    e.printStackTrace();
                    PictureFileUtils.close(fileOutputStream);
                    PictureFileUtils.close(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    PictureFileUtils.close(fileOutputStream);
                    PictureFileUtils.close(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
