package p093h0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.facebook.imagepipeline.nativecode.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p081g0.e;
import p081g0.f;
import p143l0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class f30723b = null;
    public static Constructor c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f30724d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f30725e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30726f = false;

    public static boolean s0(int i3, String str, Object obj, boolean z10) throws NoSuchMethodException {
        t0();
        try {
            return ((Boolean) f30724d.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void t0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f30726f) {
            return;
        }
        f30726f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        c = constructor;
        f30723b = cls;
        f30724d = method2;
        f30725e = method;
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public Typeface p(Context context, e eVar, Resources resources, int i3) throws NoSuchMethodException {
        t0();
        try {
            Object objNewInstance = c.newInstance(null);
            for (f fVar : eVar.f30430a) {
                File fileA = com.th3rdwave.safeareacontext.g.A(context);
                if (fileA == null) {
                    return null;
                }
                try {
                    if (!com.th3rdwave.safeareacontext.g.p(fileA, resources, fVar.f30435f)) {
                        return null;
                    }
                    if (!s0(fVar.f30432b, fileA.getPath(), objNewInstance, fVar.c)) {
                        return null;
                    }
                    fileA.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileA.delete();
                }
            }
            t0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f30723b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f30725e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public Typeface q(Context context, h[] hVarArr, int i3) {
        File file;
        if (hVarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(z(hVarArr, i3).f35440a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        Typeface typefaceS = s(context, fileInputStream);
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceS;
                    } catch (Throwable th3) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
