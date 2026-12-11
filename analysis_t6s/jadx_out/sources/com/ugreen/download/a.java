package com.ugreen.download;

import android.os.Looper;
import androidx.compose.foundation.text.o;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28198a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f28199b = kotlin.d.b(new E9.a(17));

    /* JADX WARN: Code duplicated, block: B:102:0x02ca A[Catch: all -> 0x02c0, TryCatch #1 {all -> 0x02c0, blocks: (B:107:0x02fa, B:96:0x02bc, B:88:0x0286, B:90:0x028e, B:93:0x02a4, B:102:0x02ca, B:104:0x02d2, B:109:0x02fe), top: B:127:0x0286 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02d2 A[Catch: all -> 0x02c0, TryCatch #1 {all -> 0x02c0, blocks: (B:107:0x02fa, B:96:0x02bc, B:88:0x0286, B:90:0x028e, B:93:0x02a4, B:102:0x02ca, B:104:0x02d2, B:109:0x02fe), top: B:127:0x0286 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fe A[Catch: all -> 0x02c0, TRY_LEAVE, TryCatch #1 {all -> 0x02c0, blocks: (B:107:0x02fa, B:96:0x02bc, B:88:0x0286, B:90:0x028e, B:93:0x02a4, B:102:0x02ca, B:104:0x02d2, B:109:0x02fe), top: B:127:0x0286 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0359  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:81:0x0239  */
    /* JADX WARN: Code duplicated, block: B:87:0x0280  */
    /* JADX WARN: Code duplicated, block: B:90:0x028e A[Catch: all -> 0x02c0, TRY_LEAVE, TryCatch #1 {all -> 0x02c0, blocks: (B:107:0x02fa, B:96:0x02bc, B:88:0x0286, B:90:0x028e, B:93:0x02a4, B:102:0x02ca, B:104:0x02d2, B:109:0x02fe), top: B:127:0x0286 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v2, types: [com.ugreen.download.f] */
    /* JADX WARN: Type inference failed for: r28v1, types: [com.ugreen.download.f] */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.ugreen.download.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ugreen.download.f] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r7v12, types: [com.ugreen.download.d] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(a aVar, String key, String str, String str2, String str3, boolean z10, String str4, String str5, long j, f loadListener, B job, ContinuationImpl continuationImpl) {
        DownLoadManager$doDownLoad$1 downLoadManager$doDownLoad$1;
        Object obj;
        String str6;
        m mVar;
        ?? r3;
        kotlinx.coroutines.android.d dVar;
        DownLoadManager$doDownLoad$7 downLoadManager$doDownLoad$7;
        String str7;
        String str8;
        String str9;
        f fVar;
        String str10;
        String str11;
        File file;
        String str12;
        long j2;
        f fVar2;
        Object objA;
        String str13;
        File file2;
        String str14;
        ?? r5;
        Response response;
        ResponseBody responseBody;
        ?? r8;
        ?? r28;
        String str15;
        DownLoadManager$doDownLoad$1 downLoadManager$doDownLoad$2;
        kotlinx.coroutines.android.d dVar2;
        DownLoadManager$doDownLoad$6 downLoadManager$doDownLoad$6;
        kotlinx.coroutines.android.d dVar3;
        DownLoadManager$doDownLoad$5 downLoadManager$doDownLoad$5;
        ?? r24;
        String str16;
        String str17 = str3;
        aVar.getClass();
        if (continuationImpl instanceof DownLoadManager$doDownLoad$1) {
            downLoadManager$doDownLoad$1 = (DownLoadManager$doDownLoad$1) continuationImpl;
            int i3 = downLoadManager$doDownLoad$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                downLoadManager$doDownLoad$1.label = i3 - Integer.MIN_VALUE;
            } else {
                downLoadManager$doDownLoad$1 = new DownLoadManager$doDownLoad$1(aVar, continuationImpl);
            }
        } else {
            downLoadManager$doDownLoad$1 = new DownLoadManager$doDownLoad$1(aVar, continuationImpl);
        }
        Object obj2 = downLoadManager$doDownLoad$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = downLoadManager$doDownLoad$1.label;
        String str18 = "DownLoadManager";
        m mVar2 = m.f33901a;
        try {
            switch (i10) {
                case 0:
                    kotlin.f.b(obj2);
                    ConcurrentHashMap concurrentHashMap = b.f28200a;
                    kotlin.jvm.internal.h.g(key, "key");
                    ConcurrentHashMap concurrentHashMap2 = b.f28200a;
                    B b10 = (B) concurrentHashMap2.get(key);
                    if (b10 != null && D.x(b10)) {
                        h.c("已经在队列中", "DownLoadManager");
                        return mVar2;
                    }
                    if (b10 != null && !D.x(b10)) {
                        h.c("key " + key + " 已经在队列中 但是已经不再活跃 remove", "DownLoadManager");
                        concurrentHashMap2.remove(key);
                        b.c.remove(key);
                        b.f28201b.remove(key);
                    }
                    if (str17.length() == 0) {
                        Zc.e eVar = L.f35054a;
                        kotlinx.coroutines.android.d dVar4 = kotlinx.coroutines.internal.m.f35302a;
                        DownLoadManager$doDownLoad$2 downLoadManager$doDownLoad$3 = new DownLoadManager$doDownLoad$2(loadListener, key, null);
                        downLoadManager$doDownLoad$1.label = 1;
                        if (D.N(dVar4, downLoadManager$doDownLoad$3, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (kotlin.jvm.internal.h.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                        Zc.e eVar2 = L.f35054a;
                        kotlinx.coroutines.android.d dVar5 = kotlinx.coroutines.internal.m.f35302a;
                        DownLoadManager$doDownLoad$3 downLoadManager$doDownLoad$4 = new DownLoadManager$doDownLoad$3(loadListener, key, null);
                        downLoadManager$doDownLoad$1.label = 2;
                        if (D.N(dVar5, downLoadManager$doDownLoad$4, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        File file3 = new File(o.o(str2, "/", str17));
                        long length = file3.exists() ? file3.length() : 0L;
                        if (file3.exists() && !z10 && j > 0 && length >= j) {
                            String path = file3.getPath();
                            kotlin.jvm.internal.h.f(path, "getPath(...)");
                            loadListener.f(length, key, path);
                            return mVar2;
                        }
                        mVar = mVar2;
                        StringBuilder sbV = o.v(length, "startDownLoad current ", ", expectedSize ");
                        sbV.append(j);
                        h.c(sbV.toString(), "DownLoadManager");
                        try {
                            kotlin.jvm.internal.h.g(job, "job");
                            concurrentHashMap2.put(key, job);
                            String path2 = str2 + "/" + str17;
                            kotlin.jvm.internal.h.g(path2, "path");
                            b.f28201b.put(key, path2);
                            kotlin.jvm.internal.h.g(loadListener, "loadListener");
                            b.c.put(key, loadListener);
                            Zc.e eVar3 = L.f35054a;
                            kotlinx.coroutines.android.d dVar6 = kotlinx.coroutines.internal.m.f35302a;
                            DownLoadManager$doDownLoad$4 downLoadManager$doDownLoad$8 = new DownLoadManager$doDownLoad$4(loadListener, key, null);
                            downLoadManager$doDownLoad$1.L$0 = key;
                            str8 = str;
                            downLoadManager$doDownLoad$1.L$1 = str8;
                            downLoadManager$doDownLoad$1.L$2 = str2;
                            downLoadManager$doDownLoad$1.L$3 = str17;
                            downLoadManager$doDownLoad$1.L$4 = str4;
                            downLoadManager$doDownLoad$1.L$5 = str5;
                            downLoadManager$doDownLoad$1.L$6 = loadListener;
                            downLoadManager$doDownLoad$1.L$7 = file3;
                            downLoadManager$doDownLoad$1.J$0 = length;
                            downLoadManager$doDownLoad$1.label = 3;
                            if (D.N(dVar6, downLoadManager$doDownLoad$8, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str9 = key;
                            fVar = loadListener;
                            str10 = str4;
                            str11 = str5;
                            file = file3;
                            str12 = str2;
                            j2 = length;
                            try {
                                if (str10.length() == 0) {
                                    str10 = "";
                                }
                                downLoadManager$doDownLoad$1.L$0 = str9;
                                downLoadManager$doDownLoad$1.L$1 = str12;
                                downLoadManager$doDownLoad$1.L$2 = str17;
                                downLoadManager$doDownLoad$1.L$3 = str11;
                                downLoadManager$doDownLoad$1.L$4 = fVar;
                                downLoadManager$doDownLoad$1.L$5 = file;
                                downLoadManager$doDownLoad$1.L$6 = null;
                                downLoadManager$doDownLoad$1.L$7 = null;
                                downLoadManager$doDownLoad$1.J$0 = j2;
                                downLoadManager$doDownLoad$1.label = 4;
                                objA = ((c) ((Retrofit) f28199b.getValue()).create(c.class)).a("bytes=" + j2 + "-", str10, str8, downLoadManager$doDownLoad$1);
                                if (objA == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                str13 = str17;
                                file2 = file;
                                obj2 = objA;
                                str14 = str12;
                                str6 = str9;
                                r5 = fVar;
                                try {
                                    response = (Response) obj2;
                                    if (response.isSuccessful()) {
                                        responseBody = (ResponseBody) response.body();
                                        if (responseBody == null) {
                                            h.c("responseBody is null", str18);
                                            Zc.e eVar4 = L.f35054a;
                                            dVar2 = kotlinx.coroutines.internal.m.f35302a;
                                            downLoadManager$doDownLoad$6 = new DownLoadManager$doDownLoad$6(r5, str6, null);
                                            downLoadManager$doDownLoad$1.L$0 = str6;
                                            downLoadManager$doDownLoad$1.L$1 = r5;
                                            downLoadManager$doDownLoad$1.L$2 = null;
                                            downLoadManager$doDownLoad$1.L$3 = null;
                                            downLoadManager$doDownLoad$1.L$4 = null;
                                            downLoadManager$doDownLoad$1.L$5 = null;
                                            downLoadManager$doDownLoad$1.label = 6;
                                            if (D.N(dVar2, downLoadManager$doDownLoad$6, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            b.a(str6);
                                            return mVar;
                                        }
                                        r8 = d.f28202a;
                                        downLoadManager$doDownLoad$1.L$0 = str6;
                                        downLoadManager$doDownLoad$1.L$1 = r5;
                                        downLoadManager$doDownLoad$1.L$2 = null;
                                        downLoadManager$doDownLoad$1.L$3 = null;
                                        downLoadManager$doDownLoad$1.L$4 = null;
                                        downLoadManager$doDownLoad$1.L$5 = null;
                                        downLoadManager$doDownLoad$1.label = 7;
                                        r28 = r5;
                                        str15 = str6;
                                        downLoadManager$doDownLoad$2 = downLoadManager$doDownLoad$1;
                                        try {
                                            if (r8.b(str15, str14, str13, j2, responseBody, str11, r28, downLoadManager$doDownLoad$2) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            str6 = str15;
                                            r3 = r28;
                                            downLoadManager$doDownLoad$1 = downLoadManager$doDownLoad$2;
                                            Zc.e eVar5 = L.f35054a;
                                            dVar = kotlinx.coroutines.internal.m.f35302a;
                                            downLoadManager$doDownLoad$7 = new DownLoadManager$doDownLoad$7(r3, str6, th, null);
                                            downLoadManager$doDownLoad$1.L$0 = str6;
                                            downLoadManager$doDownLoad$1.L$1 = null;
                                            downLoadManager$doDownLoad$1.L$2 = null;
                                            downLoadManager$doDownLoad$1.L$3 = null;
                                            downLoadManager$doDownLoad$1.L$4 = null;
                                            downLoadManager$doDownLoad$1.L$5 = null;
                                            downLoadManager$doDownLoad$1.L$6 = null;
                                            downLoadManager$doDownLoad$1.L$7 = null;
                                            downLoadManager$doDownLoad$1.label = 8;
                                            if (D.N(dVar, downLoadManager$doDownLoad$7, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            str7 = str6;
                                            b.a(str7);
                                        }
                                        return mVar;
                                    }
                                    Zc.e eVar6 = L.f35054a;
                                    dVar3 = kotlinx.coroutines.internal.m.f35302a;
                                    r24 = r5;
                                    str16 = str6;
                                    try {
                                        downLoadManager$doDownLoad$5 = new DownLoadManager$doDownLoad$5(response, file2, r24, str16, null);
                                        downLoadManager$doDownLoad$1.L$0 = str6;
                                        downLoadManager$doDownLoad$1.L$1 = r5;
                                        downLoadManager$doDownLoad$1.L$2 = null;
                                        downLoadManager$doDownLoad$1.L$3 = null;
                                        downLoadManager$doDownLoad$1.L$4 = null;
                                        downLoadManager$doDownLoad$1.L$5 = null;
                                        downLoadManager$doDownLoad$1.label = 5;
                                        if (D.N(dVar3, downLoadManager$doDownLoad$5, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        b.a(str6);
                                        return mVar;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r3 = r24;
                                        str6 = str16;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r3 = r5;
                                }
                                Zc.e eVar7 = L.f35054a;
                                dVar = kotlinx.coroutines.internal.m.f35302a;
                                downLoadManager$doDownLoad$7 = new DownLoadManager$doDownLoad$7(r3, str6, th, null);
                                downLoadManager$doDownLoad$1.L$0 = str6;
                                downLoadManager$doDownLoad$1.L$1 = null;
                                downLoadManager$doDownLoad$1.L$2 = null;
                                downLoadManager$doDownLoad$1.L$3 = null;
                                downLoadManager$doDownLoad$1.L$4 = null;
                                downLoadManager$doDownLoad$1.L$5 = null;
                                downLoadManager$doDownLoad$1.L$6 = null;
                                downLoadManager$doDownLoad$1.L$7 = null;
                                downLoadManager$doDownLoad$1.label = 8;
                                if (D.N(dVar, downLoadManager$doDownLoad$7, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                str7 = str6;
                                b.a(str7);
                                return mVar;
                            } catch (Throwable th4) {
                                th = th4;
                                fVar2 = fVar;
                                str6 = str9;
                                r3 = fVar2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str6 = key;
                            r3 = loadListener;
                        }
                    }
                    return mVar2;
                case 1:
                    kotlin.f.b(obj2);
                    return mVar2;
                case 2:
                    kotlin.f.b(obj2);
                    return mVar2;
                case 3:
                    j2 = downLoadManager$doDownLoad$1.J$0;
                    File file4 = (File) downLoadManager$doDownLoad$1.L$7;
                    f fVar3 = (f) downLoadManager$doDownLoad$1.L$6;
                    str11 = (String) downLoadManager$doDownLoad$1.L$5;
                    str10 = (String) downLoadManager$doDownLoad$1.L$4;
                    String str19 = (String) downLoadManager$doDownLoad$1.L$3;
                    str12 = (String) downLoadManager$doDownLoad$1.L$2;
                    String str20 = (String) downLoadManager$doDownLoad$1.L$1;
                    str9 = (String) downLoadManager$doDownLoad$1.L$0;
                    try {
                        kotlin.f.b(obj2);
                        file = file4;
                        str17 = str19;
                        str18 = "DownLoadManager";
                        mVar = mVar2;
                        str8 = str20;
                        fVar = fVar3;
                        if (str10.length() == 0) {
                            str10 = "";
                        }
                        downLoadManager$doDownLoad$1.L$0 = str9;
                        downLoadManager$doDownLoad$1.L$1 = str12;
                        downLoadManager$doDownLoad$1.L$2 = str17;
                        downLoadManager$doDownLoad$1.L$3 = str11;
                        downLoadManager$doDownLoad$1.L$4 = fVar;
                        downLoadManager$doDownLoad$1.L$5 = file;
                        downLoadManager$doDownLoad$1.L$6 = null;
                        downLoadManager$doDownLoad$1.L$7 = null;
                        downLoadManager$doDownLoad$1.J$0 = j2;
                        downLoadManager$doDownLoad$1.label = 4;
                        objA = ((c) ((Retrofit) f28199b.getValue()).create(c.class)).a("bytes=" + j2 + "-", str10, str8, downLoadManager$doDownLoad$1);
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str13 = str17;
                        file2 = file;
                        obj2 = objA;
                        str14 = str12;
                        str6 = str9;
                        r5 = fVar;
                        response = (Response) obj2;
                        if (response.isSuccessful()) {
                            Zc.e eVar8 = L.f35054a;
                            dVar3 = kotlinx.coroutines.internal.m.f35302a;
                            r24 = r5;
                            str16 = str6;
                            downLoadManager$doDownLoad$5 = new DownLoadManager$doDownLoad$5(response, file2, r24, str16, null);
                            downLoadManager$doDownLoad$1.L$0 = str6;
                            downLoadManager$doDownLoad$1.L$1 = r5;
                            downLoadManager$doDownLoad$1.L$2 = null;
                            downLoadManager$doDownLoad$1.L$3 = null;
                            downLoadManager$doDownLoad$1.L$4 = null;
                            downLoadManager$doDownLoad$1.L$5 = null;
                            downLoadManager$doDownLoad$1.label = 5;
                            if (D.N(dVar3, downLoadManager$doDownLoad$5, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            b.a(str6);
                            return mVar;
                        }
                        responseBody = (ResponseBody) response.body();
                        if (responseBody == null) {
                            r8 = d.f28202a;
                            downLoadManager$doDownLoad$1.L$0 = str6;
                            downLoadManager$doDownLoad$1.L$1 = r5;
                            downLoadManager$doDownLoad$1.L$2 = null;
                            downLoadManager$doDownLoad$1.L$3 = null;
                            downLoadManager$doDownLoad$1.L$4 = null;
                            downLoadManager$doDownLoad$1.L$5 = null;
                            downLoadManager$doDownLoad$1.label = 7;
                            r28 = r5;
                            str15 = str6;
                            downLoadManager$doDownLoad$2 = downLoadManager$doDownLoad$1;
                            if (r8.b(str15, str14, str13, j2, responseBody, str11, r28, downLoadManager$doDownLoad$2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return mVar;
                        }
                        h.c("responseBody is null", str18);
                        Zc.e eVar9 = L.f35054a;
                        dVar2 = kotlinx.coroutines.internal.m.f35302a;
                        downLoadManager$doDownLoad$6 = new DownLoadManager$doDownLoad$6(r5, str6, null);
                        downLoadManager$doDownLoad$1.L$0 = str6;
                        downLoadManager$doDownLoad$1.L$1 = r5;
                        downLoadManager$doDownLoad$1.L$2 = null;
                        downLoadManager$doDownLoad$1.L$3 = null;
                        downLoadManager$doDownLoad$1.L$4 = null;
                        downLoadManager$doDownLoad$1.L$5 = null;
                        downLoadManager$doDownLoad$1.label = 6;
                        if (D.N(dVar2, downLoadManager$doDownLoad$6, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        b.a(str6);
                        return mVar;
                        Zc.e eVar10 = L.f35054a;
                        dVar = kotlinx.coroutines.internal.m.f35302a;
                        downLoadManager$doDownLoad$7 = new DownLoadManager$doDownLoad$7(r3, str6, th, null);
                        downLoadManager$doDownLoad$1.L$0 = str6;
                        downLoadManager$doDownLoad$1.L$1 = null;
                        downLoadManager$doDownLoad$1.L$2 = null;
                        downLoadManager$doDownLoad$1.L$3 = null;
                        downLoadManager$doDownLoad$1.L$4 = null;
                        downLoadManager$doDownLoad$1.L$5 = null;
                        downLoadManager$doDownLoad$1.L$6 = null;
                        downLoadManager$doDownLoad$1.L$7 = null;
                        downLoadManager$doDownLoad$1.label = 8;
                        if (D.N(dVar, downLoadManager$doDownLoad$7, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str7 = str6;
                        b.a(str7);
                        return mVar;
                    } catch (Throwable th6) {
                        th = th6;
                        mVar = mVar2;
                        fVar2 = fVar3;
                        str6 = str9;
                        r3 = fVar2;
                        Zc.e eVar11 = L.f35054a;
                        dVar = kotlinx.coroutines.internal.m.f35302a;
                        downLoadManager$doDownLoad$7 = new DownLoadManager$doDownLoad$7(r3, str6, th, null);
                        downLoadManager$doDownLoad$1.L$0 = str6;
                        downLoadManager$doDownLoad$1.L$1 = null;
                        downLoadManager$doDownLoad$1.L$2 = null;
                        downLoadManager$doDownLoad$1.L$3 = null;
                        downLoadManager$doDownLoad$1.L$4 = null;
                        downLoadManager$doDownLoad$1.L$5 = null;
                        downLoadManager$doDownLoad$1.L$6 = null;
                        downLoadManager$doDownLoad$1.L$7 = null;
                        downLoadManager$doDownLoad$1.label = 8;
                        if (D.N(dVar, downLoadManager$doDownLoad$7, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str7 = str6;
                        b.a(str7);
                        return mVar;
                    }
                case 4:
                    j2 = downLoadManager$doDownLoad$1.J$0;
                    file2 = (File) downLoadManager$doDownLoad$1.L$5;
                    obj = (f) downLoadManager$doDownLoad$1.L$4;
                    str11 = (String) downLoadManager$doDownLoad$1.L$3;
                    str13 = (String) downLoadManager$doDownLoad$1.L$2;
                    str14 = (String) downLoadManager$doDownLoad$1.L$1;
                    str6 = (String) downLoadManager$doDownLoad$1.L$0;
                    try {
                        kotlin.f.b(obj2);
                        str18 = "DownLoadManager";
                        mVar = mVar2;
                        r5 = obj;
                        response = (Response) obj2;
                        if (response.isSuccessful()) {
                            Zc.e eVar12 = L.f35054a;
                            dVar3 = kotlinx.coroutines.internal.m.f35302a;
                            r24 = r5;
                            str16 = str6;
                            downLoadManager$doDownLoad$5 = new DownLoadManager$doDownLoad$5(response, file2, r24, str16, null);
                            downLoadManager$doDownLoad$1.L$0 = str6;
                            downLoadManager$doDownLoad$1.L$1 = r5;
                            downLoadManager$doDownLoad$1.L$2 = null;
                            downLoadManager$doDownLoad$1.L$3 = null;
                            downLoadManager$doDownLoad$1.L$4 = null;
                            downLoadManager$doDownLoad$1.L$5 = null;
                            downLoadManager$doDownLoad$1.label = 5;
                            if (D.N(dVar3, downLoadManager$doDownLoad$5, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            b.a(str6);
                            return mVar;
                        }
                        responseBody = (ResponseBody) response.body();
                        if (responseBody == null) {
                            r8 = d.f28202a;
                            downLoadManager$doDownLoad$1.L$0 = str6;
                            downLoadManager$doDownLoad$1.L$1 = r5;
                            downLoadManager$doDownLoad$1.L$2 = null;
                            downLoadManager$doDownLoad$1.L$3 = null;
                            downLoadManager$doDownLoad$1.L$4 = null;
                            downLoadManager$doDownLoad$1.L$5 = null;
                            downLoadManager$doDownLoad$1.label = 7;
                            r28 = r5;
                            str15 = str6;
                            downLoadManager$doDownLoad$2 = downLoadManager$doDownLoad$1;
                            if (r8.b(str15, str14, str13, j2, responseBody, str11, r28, downLoadManager$doDownLoad$2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return mVar;
                        }
                        h.c("responseBody is null", str18);
                        Zc.e eVar13 = L.f35054a;
                        dVar2 = kotlinx.coroutines.internal.m.f35302a;
                        downLoadManager$doDownLoad$6 = new DownLoadManager$doDownLoad$6(r5, str6, null);
                        downLoadManager$doDownLoad$1.L$0 = str6;
                        downLoadManager$doDownLoad$1.L$1 = r5;
                        downLoadManager$doDownLoad$1.L$2 = null;
                        downLoadManager$doDownLoad$1.L$3 = null;
                        downLoadManager$doDownLoad$1.L$4 = null;
                        downLoadManager$doDownLoad$1.L$5 = null;
                        downLoadManager$doDownLoad$1.label = 6;
                        if (D.N(dVar2, downLoadManager$doDownLoad$6, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        b.a(str6);
                        return mVar;
                    } catch (Throwable th7) {
                        th = th7;
                        mVar = mVar2;
                        r3 = obj;
                    }
                    Zc.e eVar14 = L.f35054a;
                    dVar = kotlinx.coroutines.internal.m.f35302a;
                    downLoadManager$doDownLoad$7 = new DownLoadManager$doDownLoad$7(r3, str6, th, null);
                    downLoadManager$doDownLoad$1.L$0 = str6;
                    downLoadManager$doDownLoad$1.L$1 = null;
                    downLoadManager$doDownLoad$1.L$2 = null;
                    downLoadManager$doDownLoad$1.L$3 = null;
                    downLoadManager$doDownLoad$1.L$4 = null;
                    downLoadManager$doDownLoad$1.L$5 = null;
                    downLoadManager$doDownLoad$1.L$6 = null;
                    downLoadManager$doDownLoad$1.L$7 = null;
                    downLoadManager$doDownLoad$1.label = 8;
                    if (D.N(dVar, downLoadManager$doDownLoad$7, downLoadManager$doDownLoad$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str7 = str6;
                    b.a(str7);
                    return mVar;
                case 5:
                    String str21 = (String) downLoadManager$doDownLoad$1.L$0;
                    kotlin.f.b(obj2);
                    str6 = str21;
                    mVar = mVar2;
                    b.a(str6);
                    return mVar;
                case 6:
                    String str22 = (String) downLoadManager$doDownLoad$1.L$0;
                    kotlin.f.b(obj2);
                    str6 = str22;
                    mVar = mVar2;
                    b.a(str6);
                    return mVar;
                case 7:
                    kotlin.f.b(obj2);
                    mVar = mVar2;
                    return mVar;
                case 8:
                    str7 = (String) downLoadManager$doDownLoad$1.L$0;
                    kotlin.f.b(obj2);
                    mVar = mVar2;
                    b.a(str7);
                    return mVar;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th8) {
            th = th8;
            obj = key;
            str6 = str17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0206 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:91:0x0253, B:82:0x0222, B:77:0x01fe, B:79:0x0206, B:86:0x0229, B:88:0x0232), top: B:114:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Code duplicated, block: B:81:0x0220  */
    /* JADX WARN: Code duplicated, block: B:86:0x0229 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:91:0x0253, B:82:0x0222, B:77:0x01fe, B:79:0x0206, B:86:0x0229, B:88:0x0232), top: B:114:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0232 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:91:0x0253, B:82:0x0222, B:77:0x01fe, B:79:0x0206, B:86:0x0229, B:88:0x0232), top: B:114:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0251  */
    /* JADX WARN: Code duplicated, block: B:93:0x0257  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0129, code lost:
    
        if (kotlinx.coroutines.D.N(r0, r2, r6) == r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0150, code lost:
    
        if (kotlinx.coroutines.D.N(r0, r2, r6) == r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0153, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0273, code lost:
    
        if (r7.b(r8, r9, r0, 0, r13, "", r15, r16) == r2) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.ugreen.download.a r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, com.ugreen.download.f r24, kotlinx.coroutines.B r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.download.a.b(com.ugreen.download.a, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, com.ugreen.download.f, kotlinx.coroutines.B, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static void c(String key, boolean z10) {
        String str;
        kotlin.jvm.internal.h.g(key, "key");
        if (z10 && (str = (String) b.f28201b.get(key)) != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        b.a(key);
    }

    public static Object d(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, long j, f fVar, Continuation continuation) throws Throwable {
        Object objN = D.N(L.f35055b, new DownLoadManager$downLoad$2(str, str2, str3, str4, z10, str5, str6, j, fVar, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    public static Object e(String str, String str2, String str3, String str4, boolean z10, f fVar, Continuation continuation) throws Throwable {
        Object objN = D.N(L.f35055b, new DownLoadManager$downLoadWithoutResume$2(str, str2, str3, str4, z10, fVar, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }
}
