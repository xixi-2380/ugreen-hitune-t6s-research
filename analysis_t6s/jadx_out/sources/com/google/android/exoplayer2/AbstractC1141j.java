package com.google.android.exoplayer2;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.joygem.ai.JoyGemOperate;
import com.quick.qt.commonsdk.debug.UMLogUtils;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.tencent.mmkv.MMKV;
import com.ugreen.uikit.widget.UStateInputView;
import io.netty.util.internal.ThrowableUtil;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: renamed from: com.google.android.exoplayer2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1141j {
    public static void A(String str, String str2, Throwable th) {
        Log.e(str2, str + th);
    }

    public static void B(String str, boolean z10, boolean z11) {
        F6.b.j(str + z10, z11);
    }

    public static void C(StringBuilder sb2, Integer num, JoyGemOperate joyGemOperate) {
        sb2.append(num);
        joyGemOperate.showLog(sb2.toString());
    }

    public static void D(int i3, HashMap map, String str, int i10, String str2) {
        map.put(Integer.valueOf(i3), str);
        map.put(Integer.valueOf(i10), str2);
    }

    public static int a(int i3, int i10, int i11, int i12) {
        return ((i3 - i10) * i11) + i12;
    }

    public static int b(int i3, String str) {
        return String.valueOf(str).length() + i3;
    }

    public static C0.c c(androidx.fragment.app.H h10, String str) {
        C0.c defaultViewModelCreationExtras = h10.requireActivity().getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.h.f(defaultViewModelCreationExtras, str);
        return defaultViewModelCreationExtras;
    }

    public static CancellationSignal d(androidx.room.A a2, int i3, long j) {
        a2.L(i3, j);
        return new CancellationSignal();
    }

    public static CancellationSignal e(androidx.room.A a2, int i3, String str) {
        a2.H(i3, str);
        return new CancellationSignal();
    }

    public static k0 f(androidx.fragment.app.H h10, String str) {
        k0 defaultViewModelProviderFactory = h10.requireActivity().getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.h.f(defaultViewModelProviderFactory, str);
        return defaultViewModelProviderFactory;
    }

    public static n0 g(androidx.fragment.app.H h10, String str) {
        n0 viewModelStore = h10.requireActivity().getViewModelStore();
        kotlin.jvm.internal.h.f(viewModelStore, str);
        return viewModelStore;
    }

    public static Command.Builder h(int i3) {
        return new Command.Builder().writeType(i3);
    }

    public static MMKV i(String str, String str2, com.ugreen.common.h hVar) {
        return com.ugreen.common.h.b(hVar, str + str2);
    }

    public static ClassCastException j(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static Object k(int i3, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i3);
    }

    public static String l(int i3, int i10, String str) {
        return str.substring(i10, str.length() - i3);
    }

    public static String m(UStateInputView uStateInputView) {
        return kotlin.text.q.l1(String.valueOf(uStateInputView.getText())).toString();
    }

    public static String n(Exception exc, StringBuilder sb2, char c) {
        sb2.append(exc.getMessage());
        sb2.append(c);
        return sb2.toString();
    }

    public static String o(String str, String str2, String str3, Object obj, char c) {
        return str + str2 + str3 + obj + c;
    }

    public static String p(StringBuilder sb2, String str) {
        sb2.append(UMLogUtils.makeUrl(str));
        return sb2.toString();
    }

    public static String q(StringBuilder sb2, boolean z10, String str) {
        sb2.append(z10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String r(Locale locale, String str, Object[] objArr, StringBuilder sb2, String str2) {
        sb2.append(String.format(locale, str, objArr));
        sb2.append(str2);
        return sb2.toString();
    }

    public static String s(kotlin.jvm.internal.l lVar, Class cls, StringBuilder sb2) {
        sb2.append(lVar.b(cls));
        return sb2.toString();
    }

    public static Throwable t(Class cls, String str) {
        return ThrowableUtil.unknownStackTrace(new ClosedChannelException(), cls, str);
    }

    public static Pair u(String str, Integer num, String str2) {
        return new Pair(str2, new Pair(str, num));
    }

    public static void v(int i3, HashMap map, String str, int i10, String str2) {
        map.put(str, com.google.zxing.oned.rss.expanded.decoders.k.b(i3));
        map.put(str2, com.google.zxing.oned.rss.expanded.decoders.k.b(i10));
    }

    public static void w(Integer num, MMKV mmkv, String str) {
        kotlin.jvm.internal.h.d(num);
        mmkv.o(num.intValue(), str);
    }

    public static /* synthetic */ void x(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            } else if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else {
                if (!(obj instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) obj).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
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

    public static void y(String str, String str2, Exception exc) {
        Log.e(str2, str + exc);
    }

    public static void z(String str, String str2, String str3) {
        com.tencent.mars.xlog.Log.e(str3, str + str2);
    }
}
