package p143l0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import androidx.collection.D;
import androidx.collection.m;
import androidx.compose.foundation.lazy.grid.y;
import com.baidu.location.LocationClientOption;
import com.bumptech.glide.d;
import com.bumptech.glide.load.engine.ThreadFactoryC1033a;
import com.facebook.imagepipeline.nativecode.b;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p093h0.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f35437a = new m(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f35438b;
    public static final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f35439d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1033a(2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f35438b = threadPoolExecutor;
        c = new Object();
        f35439d = new D(0);
    }

    public static String a(int i3, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((c) list.get(i10)).f35428e);
            sb2.append("-");
            sb2.append(i3);
            if (i10 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    public static f b(String str, Context context, List list, int i3) {
        int i10;
        Typeface typefaceQ;
        m mVar = f35437a;
        Trace.beginSection(d.c0("getFontSync"));
        try {
            Typeface typeface = (Typeface) mVar.g(str);
            if (typeface != null) {
                f fVar = new f(typeface);
                Trace.endSection();
                return fVar;
            }
            try {
                y yVarA = b.a(context, list);
                List list2 = yVarA.f8887b;
                int i11 = yVarA.f8886a;
                if (i11 == 0) {
                    h[] hVarArr = (h[]) list2.get(0);
                    if (hVarArr == null || hVarArr.length == 0) {
                        i10 = 1;
                    } else {
                        int length = hVarArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length) {
                                i10 = 0;
                                break;
                            }
                            int i13 = hVarArr[i12].f35443e;
                            if (i13 != 0) {
                                if (i13 >= 0) {
                                    i10 = i13;
                                    break;
                                }
                                i10 = -3;
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        i10 = -3;
                        break;
                    }
                    i10 = -2;
                }
                if (i10 != 0) {
                    f fVar2 = new f(i10);
                    Trace.endSection();
                    return fVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    h[] hVarArr2 = (h[]) list2.get(0);
                    b bVar = f.f30721a;
                    Trace.beginSection(d.c0("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceQ = f.f30721a.q(context, hVarArr2, i3);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    b bVar2 = f.f30721a;
                    Trace.beginSection(d.c0("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceQ = f.f30721a.r(list2, context, i3);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceQ == null) {
                    f fVar3 = new f(-3);
                    Trace.endSection();
                    return fVar3;
                }
                mVar.k(str, typefaceQ);
                f fVar4 = new f(typefaceQ);
                Trace.endSection();
                return fVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                f fVar5 = new f(-1);
                Trace.endSection();
                return fVar5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
