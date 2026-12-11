package D0;

import Qd.x;
import Z6.l;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0713x;
import com.facebook.react.internal.SystraceSection;
import com.tencent.mars.xlog.Log;
import io.mimi.sdk.testflow.activity.TestType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ void A(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z10 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z10) {
                    executorService.shutdownNow();
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public static void B(String str, String str2, String str3) {
        Log.i(str3, str + str2);
    }

    public static void C(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void D(HashMap map, String str, Integer num, int i3, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i3));
    }

    public static int a(int i3, int i10, int i11, int i12) {
        return i3 + i10 + i11 + i12;
    }

    public static int b(int i3, int i10, int i11, int i12, int i13) {
        int i14 = i3 + i10 + i11;
        return ((i14 >>> (32 - i12)) | (i14 << i12)) + i13;
    }

    public static long c(long j, long j2, long j3, long j9) {
        return (j * j2) + j3 + j9;
    }

    public static x d(x xVar, x xVar2, x xVar3) {
        return xVar.r().a(xVar2).a(xVar3);
    }

    public static R6.a e(ArrayList arrayList, R6.a aVar) {
        arrayList.add(aVar);
        return new R6.a();
    }

    public static C0713x f(kotlinx.coroutines.internal.e eVar, C0691n c0691n) {
        C0713x c0713x = new C0713x(eVar);
        c0691n.d0(c0713x);
        return c0713x;
    }

    public static io.mimi.sdk.core.internal.analytics.b g(io.mimi.sdk.core.d dVar, TestType testType, String str, String str2) {
        io.mimi.sdk.core.internal.analytics.b bVarA = dVar.a();
        h.g(testType, str);
        h.g(bVarA, str2);
        return bVarA;
    }

    public static String h(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String i(int i3, int i10, String str) {
        StringBuilder sb2 = new StringBuilder(i3);
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    public static String j(int i3, String str, String str2) {
        return str + str2 + i3;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String m(StringBuilder sb2, int i3, char c) {
        sb2.append(i3);
        sb2.append(c);
        return sb2.toString();
    }

    public static String n(StringBuilder sb2, String str, long j) {
        sb2.append(j);
        sb2.append(str);
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, List list, char c) {
        sb2.append(list);
        sb2.append(c);
        return sb2.toString();
    }

    public static StringBuilder p(int i3, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i3);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder q(String str, int i3, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i3);
        sb2.append(str4);
        return sb2;
    }

    public static StringBuilder r(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder s(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static void t(int i3, int i10, int i11, int i12, int i13) {
        p095h3.d.j(i3);
        p095h3.d.j(i10);
        p095h3.d.j(i11);
        p095h3.d.j(i12);
        p095h3.d.j(i13);
    }

    public static void u(int i3, int i10, int i11, HashMap map, String str) {
        map.put(str, Integer.valueOf(Color.rgb(i3, i10, i11)));
    }

    public static void v(int i3, String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i3);
        sb2.append(str3);
    }

    public static void w(int i3, ArrayList arrayList) {
        arrayList.add(new l(i3));
    }

    public static void x(int i3, HashMap map, String str, int i10, String str2) {
        map.put(str, Integer.valueOf(i3));
        map.put(str2, Integer.valueOf(i10));
    }

    public static void y(Parcel parcel, int i3, Integer num) {
        parcel.writeInt(i3);
        parcel.writeInt(num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z(SystraceSection systraceSection) throws Exception {
        boolean zIsTerminated;
        if (systraceSection instanceof AutoCloseable) {
            systraceSection.close();
            return;
        }
        if (!(systraceSection instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) systraceSection;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z10 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z10) {
                    executorService.shutdownNow();
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }
}
