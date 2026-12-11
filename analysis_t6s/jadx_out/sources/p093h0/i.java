package p093h0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.th3rdwave.safeareacontext.g;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p081g0.e;
import p081g0.f;
import p143l0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f30730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Constructor f30731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f30732i;
    public final Method j;
    public final Method k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f30733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f30734m;

    public i() throws NoSuchMethodException {
        Method methodY0;
        Constructor<?> constructor;
        Method methodX0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodX0 = x0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodY0 = y0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            methodY0 = null;
            constructor = null;
            methodX0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f30730g = cls;
        this.f30731h = constructor;
        this.f30732i = methodX0;
        this.j = method;
        this.k = method2;
        this.f30733l = method3;
        this.f30734m = methodY0;
    }

    public static Method x0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // p093h0.g, com.facebook.imagepipeline.nativecode.b
    public final Typeface p(Context context, e eVar, Resources resources, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f30732i;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.p(context, eVar, resources, i3);
        }
        try {
            objNewInstance = this.f30731h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            f[] fVarArr = eVar.f30430a;
            int length = fVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                f fVar = fVarArr[i10];
                Context context2 = context;
                if (u0(context2, objNewInstance, fVar.f30431a, fVar.f30434e, fVar.f30432b, fVar.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.f30433d))) {
                    i10++;
                    context = context2;
                } else {
                    try {
                        this.f30733l.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            if (w0(objNewInstance)) {
                return v0(objNewInstance);
            }
        }
        return null;
    }

    @Override // p093h0.g, com.facebook.imagepipeline.nativecode.b
    public final Typeface q(Context context, h[] hVarArr, int i3) throws IOException {
        Object objNewInstance;
        Typeface typefaceV0;
        boolean zBooleanValue;
        if (hVarArr.length >= 1) {
            Method method = this.f30732i;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (h hVar : hVarArr) {
                        if (hVar.f35443e == 0) {
                            Uri uri = hVar.f35440a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, g.F(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f30731h.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = hVarArr.length;
                        int i10 = 0;
                        boolean z10 = false;
                        while (true) {
                            Method method2 = this.f30733l;
                            if (i10 >= length) {
                                if (!z10) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!w0(objNewInstance) || (typefaceV0 = v0(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceV0, i3);
                            }
                            h hVar2 = hVarArr[i10];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(hVar2.f35440a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.j.invoke(objNewInstance, byteBuffer, Integer.valueOf(hVar2.f35441b), null, Integer.valueOf(hVar2.c), Integer.valueOf(hVar2.f35442d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z10 = true;
                            }
                            i10++;
                            z10 = z10;
                        }
                    }
                } else {
                    h hVarZ = z(hVarArr, i3);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(hVarZ.f35440a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(hVarZ.c).setItalic(hVarZ.f35442d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final Typeface t(Context context, Resources resources, int i3, String str, int i10) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f30732i;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.t(context, resources, i3, str, i10);
        }
        try {
            objNewInstance = this.f30731h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!u0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f30733l.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (w0(objNewInstance)) {
                return v0(objNewInstance);
            }
        }
        return null;
    }

    public final boolean u0(Context context, Object obj, String str, int i3, int i10, int i11, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f30732i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface v0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f30730g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f30734m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean w0(Object obj) {
        try {
            return ((Boolean) this.k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method y0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
