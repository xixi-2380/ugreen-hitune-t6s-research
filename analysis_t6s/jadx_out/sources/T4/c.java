package T4;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.Trace;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import android.webkit.WebSettings;
import androidx.compose.foundation.text.o;
import androidx.core.graphics.BlendModeCompat;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilMediaCollection$MediaType;
import com.ReactNativeBlobUtil.g;
import com.ReactNativeBlobUtil.n;
import com.ReactNativeBlobUtil.v;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.WeakHashMap;
import org.apache.commons.lang3.j;
import p055e0.l;
import p081g0.h;
import p081g0.i;
import p081g0.k;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static int a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new l(context).f30172a.areNotificationsEnabled() ? 0 : -1;
    }

    public static ColorFilter b(int i3, Object obj) {
        return new BlendModeColorFilter(i3, (BlendMode) obj);
    }

    public static Uri c(J j, ReactNativeBlobUtilMediaCollection$MediaType reactNativeBlobUtilMediaCollection$MediaType) {
        String string;
        String extensionFromMimeType;
        Uri contentUri;
        String str = (String) j.f30881d;
        ContentResolver contentResolver = n.f14523b.getApplicationContext().getContentResolver();
        ContentValues contentValues = new ContentValues();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Audio) {
                string = Environment.DIRECTORY_MUSIC;
            } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Video) {
                string = Environment.DIRECTORY_MOVIES;
            } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Image) {
                string = Environment.DIRECTORY_PICTURES;
            } else {
                string = reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Download ? Environment.DIRECTORY_DOWNLOADS : Environment.DIRECTORY_DOWNLOADS;
            }
        } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Audio) {
            string = g.c().get("LegacyMusicDir").toString();
        } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Video) {
            string = g.c().get("LegacyMovieDir").toString();
        } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Image) {
            string = g.c().get("LegacyPictureDir").toString();
        } else {
            string = reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Download ? g.c().get("LegacyDownloadDir").toString() : g.c().get("LegacyDownloadDir").toString();
        }
        String str2 = (String) j.c;
        String strO = (String) j.f30880b;
        if (i3 >= 29) {
            contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
            contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
            contentValues.put("mime_type", str);
            contentValues.put("_display_name", strO);
            contentValues.put("relative_path", string + '/' + str2);
            if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Audio) {
                contentUri = i3 >= 29 ? MediaStore.Audio.Media.getContentUri("external_primary") : MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Video) {
                contentUri = i3 >= 29 ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if (reactNativeBlobUtilMediaCollection$MediaType == ReactNativeBlobUtilMediaCollection$MediaType.Image) {
                contentUri = i3 >= 29 ? MediaStore.Images.Media.getContentUri("external_primary") : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else {
                contentUri = (reactNativeBlobUtilMediaCollection$MediaType != ReactNativeBlobUtilMediaCollection$MediaType.Download || i3 < 29) ? null : MediaStore.Downloads.getContentUri("external_primary");
            }
            try {
                return contentResolver.insert(contentUri, contentValues);
            } catch (Exception unused) {
                return null;
            }
        }
        StringBuilder sbW = o.w(string);
        StringBuilder sbR = D0.c.r(str2, "/");
        if (str != null) {
            extensionFromMimeType = str.equals("application/octet-stream") ? "bin" : MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        } else {
            extensionFromMimeType = "";
        }
        if (extensionFromMimeType != null && !extensionFromMimeType.isEmpty() && !strO.endsWith(".".concat(extensionFromMimeType))) {
            strO = o.o(strO, ".", extensionFromMimeType);
            if (strO.endsWith(".")) {
                int i10 = j.f36437a;
                int length = strO.length();
                if (length != 0) {
                    while (length != 0 && ".".indexOf(strO.charAt(length - 1)) != -1) {
                        length--;
                    }
                    strO = strO.substring(0, length);
                }
            }
        }
        sbR.append(strO);
        sbW.append(sbR.toString());
        File file = new File(sbW.toString());
        if (file.exists()) {
            return Uri.fromFile(file);
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            try {
                file.createNewFile();
                return Uri.fromFile(file);
            } catch (IOException unused2) {
            }
        }
        return null;
    }

    public static ColorStateList d(int i3, Context context) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        h hVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        i iVar = new i(resources, theme);
        synchronized (k.c) {
            try {
                SparseArray sparseArray = (SparseArray) k.f30445b.get(iVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (hVar = (h) sparseArray.get(i3)) == null) {
                    colorStateList = null;
                } else {
                    if (hVar.f30441b.equals(resources.getConfiguration())) {
                        if (theme != null || hVar.c != 0) {
                            if (theme == null || hVar.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = hVar.f30440a;
                    }
                    sparseArray.remove(i3);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = k.f30444a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i3, typedValue, true);
        int i10 = typedValue.type;
        if (i10 < 28 || i10 > 31) {
            try {
                colorStateListA = p081g0.c.a(resources, resources.getXml(i3), theme);
            } catch (Exception e10) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i3, theme);
        }
        synchronized (k.c) {
            try {
                WeakHashMap weakHashMap = k.f30445b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(iVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(iVar, sparseArray2);
                }
                sparseArray2.append(i3, new h(colorStateListA, iVar.f30442a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static ColorStateList e(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !(drawable instanceof ColorStateListDrawable)) {
            return null;
        }
        return ((ColorStateListDrawable) drawable).getColorStateList();
    }

    public static boolean f() {
        return Trace.isEnabled();
    }

    public static String g(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (p289y3.a.p(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (p289y3.a.p(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException(o.C("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static Object h(BlendModeCompat blendModeCompat) {
        switch (p093h0.a.f30712a[blendModeCompat.ordinal()]) {
            case 1:
                return BlendMode.CLEAR;
            case 2:
                return BlendMode.SRC;
            case 3:
                return BlendMode.DST;
            case 4:
                return BlendMode.SRC_OVER;
            case 5:
                return BlendMode.DST_OVER;
            case 6:
                return BlendMode.SRC_IN;
            case 7:
                return BlendMode.DST_IN;
            case 8:
                return BlendMode.SRC_OUT;
            case 9:
                return BlendMode.DST_OUT;
            case 10:
                return BlendMode.SRC_ATOP;
            case 11:
                return BlendMode.DST_ATOP;
            case 12:
                return BlendMode.XOR;
            case 13:
                return BlendMode.PLUS;
            case 14:
                return BlendMode.MODULATE;
            case 15:
                return BlendMode.SCREEN;
            case 16:
                return BlendMode.OVERLAY;
            case 17:
                return BlendMode.DARKEN;
            case 18:
                return BlendMode.LIGHTEN;
            case 19:
                return BlendMode.COLOR_DODGE;
            case 20:
                return BlendMode.COLOR_BURN;
            case 21:
                return BlendMode.HARD_LIGHT;
            case 22:
                return BlendMode.SOFT_LIGHT;
            case 23:
                return BlendMode.DIFFERENCE;
            case 24:
                return BlendMode.EXCLUSION;
            case 25:
                return BlendMode.MULTIPLY;
            case 26:
                return BlendMode.HUE;
            case 27:
                return BlendMode.SATURATION;
            case 28:
                return BlendMode.COLOR;
            case 29:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static Insets i(int i3, int i10, int i11, int i12) {
        return Insets.of(i3, i10, i11, i12);
    }

    public static Intent j(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i3) {
        if ((i3 & 1) != 0) {
            i3 |= 2;
        }
        if ((i3 & 2) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return A6.a.j(context, broadcastReceiver, intentFilter, i3);
        }
        return i10 >= 26 ? A6.a.h(context, broadcastReceiver, intentFilter, i3) : context.registerReceiver(broadcastReceiver, intentFilter, null, null);
    }

    public static void k(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static void l(WebSettings webSettings, int i3) {
        webSettings.setForceDark(i3);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00be A[Catch: IOException -> 0x00c2, TryCatch #7 {IOException -> 0x00c2, blocks: (B:4:0x000f, B:24:0x0081, B:30:0x008b, B:43:0x00be, B:44:0x00c1, B:40:0x00b8), top: B:96:0x000f }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(Uri uri, String str, boolean z10, Promise promise, ReactApplicationContext reactApplicationContext) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        ContentResolver contentResolver;
        FileOutputStream fileOutputStream;
        int i3 = Build.VERSION.SDK_INT;
        OutputStream outputStream = null;
        FileInputStream fileInputStream = null;
        if (i3 < 29) {
            try {
                File file = new File(v.b(v.b(uri.toString())));
                File parentFile = file.getParentFile();
                if (file.exists() || ((parentFile == null || parentFile.exists() || parentFile.mkdirs() || parentFile.exists()) && file.createNewFile())) {
                    File file2 = new File(v.b(str));
                    if (file2.exists()) {
                        byte[] bArr = new byte[10240];
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file2);
                            try {
                                fileOutputStream = new FileOutputStream(file, false);
                                while (true) {
                                    try {
                                        int i10 = fileInputStream2.read(bArr);
                                        if (i10 <= 0) {
                                            fileInputStream2.close();
                                            fileOutputStream.close();
                                            return true;
                                        }
                                        fileOutputStream.write(bArr, 0, i10);
                                    } catch (Throwable th) {
                                        th = th;
                                        fileInputStream = fileInputStream2;
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                        }
                    }
                }
            } catch (FileNotFoundException | Exception unused) {
            }
            return false;
        }
        try {
            try {
                try {
                    Context applicationContext = reactApplicationContext.getApplicationContext();
                    ContentResolver contentResolver2 = applicationContext.getContentResolver();
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "w");
                        String strB = v.b(str);
                        File file3 = new File(strB);
                        if (!file3.exists()) {
                            promise.reject("ENOENT", "No such file ('" + strB + "')");
                            return false;
                        }
                        FileInputStream fileInputStream3 = new FileInputStream(file3);
                        FileOutputStream fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        if (z10) {
                            fileInputStream3.read(new byte[(int) file3.length()]);
                            throw new IllegalStateException("Write to media file with transform was specified but the shared file transformer is not set");
                        }
                        byte[] bArr2 = new byte[10240];
                        while (true) {
                            int i11 = fileInputStream3.read(bArr2);
                            if (i11 <= 0) {
                                break;
                            }
                            fileOutputStream2.write(bArr2, 0, i11);
                        }
                        fileInputStream3.close();
                        fileOutputStream2.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        outputStreamOpenOutputStream = contentResolver2.openOutputStream(uri);
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                            return true;
                        }
                        try {
                            try {
                                promise.reject(new IOException("Failed to get output stream."));
                                if (outputStreamOpenOutputStream != null) {
                                    outputStreamOpenOutputStream.close();
                                }
                                return false;
                            } catch (IOException e10) {
                                e = e10;
                                contentResolver = contentResolver2;
                                contentResolver.delete(null, null, null);
                                promise.reject(e);
                                if (outputStreamOpenOutputStream != null) {
                                    outputStreamOpenOutputStream.close();
                                }
                                return false;
                            }
                        } catch (Throwable th4) {
                            outputStream = outputStreamOpenOutputStream;
                            th = th4;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        promise.reject(new IOException("Failed to get output stream."));
                        return false;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                promise.reject("ReactNativeBlobUtil.createMediaFile", "Cannot write to file, file might not exist");
                return false;
            }
        } catch (IOException e12) {
            e = e12;
            outputStreamOpenOutputStream = null;
            contentResolver = i3;
        }
    }
}
