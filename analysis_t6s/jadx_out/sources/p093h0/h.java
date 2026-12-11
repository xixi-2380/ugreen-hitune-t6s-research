package p093h0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import androidx.collection.D;
import com.facebook.imagepipeline.nativecode.b;
import com.th3rdwave.safeareacontext.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import p081g0.e;
import p081g0.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f30727b;
    public static final Constructor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f30728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f30729e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi24Impl", e10.getClass().getName(), e10);
            cls = null;
            method = null;
            method2 = null;
        }
        c = constructor;
        f30727b = cls;
        f30728d = method2;
        f30729e = method;
    }

    public static boolean s0(Object obj, ByteBuffer byteBuffer, int i3, int i10, boolean z10) {
        try {
            return ((Boolean) f30728d.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface t0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f30727b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f30729e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface p(Context context, e eVar, Resources resources, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (f fVar : eVar.f30430a) {
                int i10 = fVar.f30435f;
                File fileA = g.A(context);
                if (fileA != null) {
                    try {
                        if (g.p(fileA, resources, i10)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileA);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileA.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileA.delete();
                        }
                        if (map != null && s0(objNewInstance, map, fVar.f30434e, fVar.f30432b, fVar.c)) {
                        }
                    } catch (Throwable th3) {
                        fileA.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return t0(objNewInstance);
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface q(Context context, p143l0.h[] hVarArr, int i3) {
        Object objNewInstance;
        try {
            objNewInstance = c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            D d10 = new D(0);
            for (p143l0.h hVar : hVarArr) {
                Uri uri = hVar.f35440a;
                ByteBuffer byteBufferF = (ByteBuffer) d10.get(uri);
                if (byteBufferF == null) {
                    byteBufferF = g.F(context, uri);
                    d10.put(uri, byteBufferF);
                }
                if (byteBufferF != null && s0(objNewInstance, byteBufferF, hVar.f35441b, hVar.c, hVar.f35442d)) {
                }
            }
            Typeface typefaceT0 = t0(objNewInstance);
            if (typefaceT0 != null) {
                return Typeface.create(typefaceT0, i3);
            }
        }
        return null;
    }
}
