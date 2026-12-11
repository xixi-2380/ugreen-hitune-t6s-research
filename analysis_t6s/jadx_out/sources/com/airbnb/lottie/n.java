package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.appcompat.widget.d1;
import com.luck.picture.lib.config.PictureMimeType;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f14625a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f14626b = new HashSet();
    public static final byte[] c = {Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 75, 3, 4};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f14627d = {31, -117, 8};

    public static C a(final String str, Callable callable, Runnable runnable) {
        j jVarA = str == null ? null : C1.g.f548b.a(str);
        C c10 = jVarA != null ? new C(jVarA) : null;
        HashMap map = f14625a;
        if (str != null && map.containsKey(str)) {
            c10 = (C) map.get(str);
        }
        if (c10 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c10;
        }
        C c11 = new C(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i3 = 0;
            c11.b(new y() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.y
                public final void onResult(Object obj) {
                    switch (i3) {
                        case 0:
                            HashMap map2 = n.f14625a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                n.j();
                            }
                            break;
                        default:
                            HashMap map3 = n.f14625a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                n.j();
                            }
                            break;
                    }
                }
            });
            final int i10 = 1;
            c11.a(new y() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.y
                public final void onResult(Object obj) {
                    switch (i10) {
                        case 0:
                            HashMap map2 = n.f14625a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                n.j();
                            }
                            break;
                        default:
                            HashMap map3 = n.f14625a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                n.j();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, c11);
                if (map.size() == 1) {
                    j();
                }
            }
        }
        return c11;
    }

    public static A b(Context context, String str, String str2) {
        j jVarA = str2 == null ? null : C1.g.f548b.a(str2);
        if (jVarA != null) {
            return new A(jVarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e10) {
            return new A(e10);
        }
    }

    public static A c(Context context, InputStream inputStream, String str) {
        j jVarA = str == null ? null : C1.g.f548b.a(str);
        if (jVarA != null) {
            return new A(jVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            if (i(bufferedSourceBuffer, c).booleanValue()) {
                return g(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (i(bufferedSourceBuffer, f14627d).booleanValue()) {
                return d(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            String[] strArr = com.airbnb.lottie.parser.moshi.b.f14634e;
            return e(new com.airbnb.lottie.parser.moshi.c(bufferedSourceBuffer), str, true);
        } catch (IOException e10) {
            return new A(e10);
        }
    }

    public static A d(InputStream inputStream, String str) {
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
        String[] strArr = com.airbnb.lottie.parser.moshi.b.f14634e;
        return e(new com.airbnb.lottie.parser.moshi.c(bufferedSourceBuffer), str, true);
    }

    public static A e(com.airbnb.lottie.parser.moshi.c cVar, String str, boolean z10) {
        try {
            j jVarA = str == null ? null : C1.g.f548b.a(str);
            if (jVarA != null) {
                return new A(jVarA);
            }
            j jVarA2 = H1.t.a(cVar);
            if (str != null) {
                C1.g.f548b.f549a.k(str, jVarA2);
            }
            return new A(jVarA2);
        } catch (Exception e10) {
            return new A(e10);
        } finally {
            if (z10) {
                I1.l.b(cVar);
            }
        }
    }

    public static A f(Context context, int i3, String str) {
        j jVarA = str == null ? null : C1.g.f548b.a(str);
        if (jVarA != null) {
            return new A(jVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i3)));
            if (i(bufferedSourceBuffer, c).booleanValue()) {
                return g(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (!i(bufferedSourceBuffer, f14627d).booleanValue()) {
                String[] strArr = com.airbnb.lottie.parser.moshi.b.f14634e;
                return e(new com.airbnb.lottie.parser.moshi.c(bufferedSourceBuffer), str, true);
            }
            try {
                return d(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str);
            } catch (IOException e10) {
                return new A(e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new A(e11);
        }
    }

    public static A g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return h(context, zipInputStream, str);
        } finally {
            I1.l.b(zipInputStream);
        }
    }

    public static A h(Context context, ZipInputStream zipInputStream, String str) {
        j jVarA;
        x xVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            jVarA = null;
        } else {
            try {
                jVarA = C1.g.f548b.a(str);
            } catch (IOException e10) {
                return new A(e10);
            }
        }
        if (jVarA != null) {
            return new A(jVarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        j jVar = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(zipInputStream));
                String[] strArr = com.airbnb.lottie.parser.moshi.b.f14634e;
                jVar = e(new com.airbnb.lottie.parser.moshi.c(bufferedSourceBuffer), null, false).f14563a;
            } else if (name.contains(PictureMimeType.PNG) || name.contains(PictureMimeType.WEBP) || name.contains(PictureMimeType.JPG) || name.contains(PictureMimeType.JPEG)) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new A(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i3 = zipInputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i3);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    I1.d.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    I1.d.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (jVar == null) {
            return new A(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) jVar.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    xVar = null;
                    break;
                }
                xVar = (x) it.next();
            } while (!xVar.f14715d.equals(str4));
            if (xVar != null) {
                xVar.f14717f = I1.l.d((Bitmap) entry.getValue(), xVar.f14713a, xVar.f14714b);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (C1.c cVar : jVar.f14608f.values()) {
                if (cVar.f539a.equals(entry2.getKey())) {
                    cVar.f541d = (Typeface) entry2.getValue();
                    z10 = true;
                }
            }
            if (!z10) {
                I1.d.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) jVar.c()).entrySet().iterator();
            while (it2.hasNext()) {
                x xVar2 = (x) ((Map.Entry) it2.next()).getValue();
                if (xVar2 == null) {
                    return null;
                }
                String str5 = xVar2.f14715d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            xVar2.f14717f = I1.l.d(bitmapDecodeByteArray, xVar2.f14713a, xVar2.f14714b);
                        }
                    } catch (IllegalArgumentException e11) {
                        I1.d.c("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C1.g.f548b.f549a.k(str, jVar);
        }
        return new A(jVar);
    }

    public static Boolean i(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b10 : bArr) {
                if (bufferedSourcePeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            I1.d.f2567a.getClass();
            AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void j() {
        ArrayList arrayList = new ArrayList(f14626b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String k(int i3, Context context) {
        return d1.r(new StringBuilder("rawRes"), i3, (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
    }
}
