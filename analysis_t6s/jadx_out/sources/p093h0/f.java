package p093h0;

import H4.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import androidx.collection.D;
import androidx.collection.m;
import com.bumptech.glide.d;
import com.facebook.imagepipeline.nativecode.b;
import com.jieli.jl_bt_ota.impl.e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.apache.commons.codec.language.Soundex;
import p081g0.g;
import p143l0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f30722b;

    static {
        Trace.beginSection(d.c0("TypefaceCompat static init"));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f30721a = new k();
        } else if (i3 >= 28) {
            f30721a = new j();
        } else if (i3 >= 26) {
            f30721a = new i();
        } else {
            Method method = h.f30728d;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f30721a = new h();
            } else {
                f30721a = new g();
            }
        }
        f30722b = new m(16);
        Trace.endSection();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, p081g0.d dVar, Resources resources, int i3, String str, int i10, int i11, p081g0.b bVar, boolean z10) {
        Typeface typefaceP;
        Typeface typefaceCreate;
        List listUnmodifiableList;
        int i12 = 10;
        int i13 = -3;
        if (dVar instanceof g) {
            g gVar = (g) dVar;
            String str2 = gVar.f30439e;
            Typeface typeface = null;
            boolean z11 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new e(i12, bVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            int i14 = 1;
            Object[] objArr3 = !z10 ? bVar != null : gVar.f30438d != 0;
            int i15 = z10 ? gVar.c : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            com.ugreen.unisdk.h6magic.utlis.f fVar = new com.ugreen.unisdk.h6magic.utlis.f(5);
            fVar.f29946b = bVar;
            c cVar = gVar.f30437b;
            if (cVar != null) {
                Object[] objArr4 = {gVar.f30436a, cVar};
                ArrayList arrayList = new ArrayList(2);
                for (int i16 = 0; i16 < 2; i16++) {
                    Object obj = objArr4[i16];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                Object[] objArr5 = {gVar.f30436a};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr5[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            p132k1.b bVar2 = new p132k1.b(handler);
            int i17 = 6;
            z zVar = new z(i17, fVar, bVar2);
            int i18 = 21;
            if (objArr3 != true) {
                String strA = p143l0.g.a(i11, listUnmodifiableList);
                Typeface typeface2 = (Typeface) p143l0.g.f35437a.g(strA);
                if (typeface2 != null) {
                    bVar2.execute(new Ba.m(fVar, i18, typeface2, objArr2 == true ? 1 : 0));
                    typeface = typeface2;
                } else {
                    p143l0.e eVar = new p143l0.e(zVar, objArr == true ? 1 : 0);
                    synchronized (p143l0.g.c) {
                        try {
                            D d10 = p143l0.g.f35439d;
                            ArrayList arrayList3 = (ArrayList) d10.get(strA);
                            if (arrayList3 != null) {
                                arrayList3.add(eVar);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(eVar);
                                d10.put(strA, arrayList4);
                                p143l0.d dVar2 = new p143l0.d(strA, context, listUnmodifiableList, i11, 1);
                                ThreadPoolExecutor threadPoolExecutor = p143l0.g.f35438b;
                                p143l0.e eVar2 = new p143l0.e(strA, i14);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                j jVar = new j();
                                jVar.f2432b = dVar2;
                                jVar.c = eVar2;
                                jVar.f2433d = handler2;
                                threadPoolExecutor.execute(jVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (listUnmodifiableList.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                c cVar2 = (c) listUnmodifiableList.get(0);
                m mVar = p143l0.g.f35437a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{cVar2}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String strA2 = p143l0.g.a(i11, Collections.unmodifiableList(arrayList5));
                Typeface typeface3 = (Typeface) p143l0.g.f35437a.g(strA2);
                if (typeface3 != null) {
                    bVar2.execute(new Ba.m(fVar, i18, typeface3, z11));
                    typeface = typeface3;
                } else if (i15 == -1) {
                    Object[] objArr6 = {cVar2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr6[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    p143l0.f fVarB = p143l0.g.b(strA2, context, Collections.unmodifiableList(arrayList6), i11);
                    zVar.j0(fVarB);
                    typeface = fVarB.f35435a;
                } else {
                    try {
                        try {
                            try {
                                p143l0.f fVar2 = (p143l0.f) p143l0.g.f35438b.submit(new p143l0.d(strA2, context, cVar2, i11, 0)).get(i15, TimeUnit.MILLISECONDS);
                                zVar.j0(fVar2);
                                typeface = fVar2.f35435a;
                            } catch (InterruptedException e10) {
                                throw e10;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((p132k1.b) zVar.c).execute(new M5.e((com.ugreen.unisdk.h6magic.utlis.f) zVar.f34331b, i13, i17));
                    }
                }
            }
            typefaceP = typeface;
        } else {
            typefaceP = f30721a.p(context, (p081g0.e) dVar, resources, i11);
            if (bVar != null) {
                if (typefaceP != null) {
                    new Handler(Looper.getMainLooper()).post(new e(i12, bVar, typefaceP));
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (typefaceP != null) {
            f30722b.k(b(resources, i3, str, i10, i11), typefaceP);
        }
        return typefaceP;
    }

    public static String b(Resources resources, int i3, String str, int i10, int i11) {
        return resources.getResourcePackageName(i3) + Soundex.SILENT_MARKER + str + Soundex.SILENT_MARKER + i10 + Soundex.SILENT_MARKER + i3 + Soundex.SILENT_MARKER + i11;
    }
}
