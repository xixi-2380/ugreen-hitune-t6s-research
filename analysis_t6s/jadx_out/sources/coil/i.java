package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.p011lifecycle.AbstractC0960s;
import coil.fetch.j;
import coil.request.NullRequestDataException;
import coil.request.k;
import coil.request.l;
import coil.request.o;
import coil.request.r;
import coil.util.n;
import coil.util.p;
import com.google.common.reflect.x;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.y0;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.b f14312b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f14313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f14314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f14315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f14316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f14317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f14318i;
    public final x j;
    public final b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f14319l;

    public i(Context context, coil.request.b bVar, Lazy lazy, Lazy lazy2, Lazy lazy3, d dVar, b bVar2, n nVar) {
        this.f14311a = context;
        this.f14312b = bVar;
        this.c = lazy;
        this.f14313d = lazy2;
        this.f14314e = lazy3;
        this.f14315f = dVar;
        this.f14316g = bVar2;
        this.f14317h = nVar;
        y0 y0VarE = D.e();
        Zc.e eVar = L.f35054a;
        this.f14318i = D.c(G2.a.H(m.f35302a.f35075f, y0VarE).plus(new h(this)));
        p pVar = new p(this);
        x xVar = new x(this, pVar);
        this.j = xVar;
        U2.a aVar = new U2.a(bVar2);
        aVar.b(new p180o1.a(2), HttpUrl.class);
        int i3 = 5;
        aVar.b(new p180o1.a(i3), String.class);
        aVar.b(new p180o1.a(1), Uri.class);
        int i10 = 4;
        aVar.b(new p180o1.a(i10), Uri.class);
        int i11 = 3;
        aVar.b(new p180o1.a(i11), Integer.class);
        int i12 = 0;
        aVar.b(new p180o1.a(i12), byte[].class);
        p168n1.c cVar = new p168n1.c();
        ArrayList arrayList = (ArrayList) aVar.f5076d;
        arrayList.add(new Pair(cVar, Uri.class));
        arrayList.add(new Pair(new p168n1.a(nVar.f14470a), File.class));
        aVar.a(new j(lazy3, lazy2, nVar.c), Uri.class);
        aVar.a(new coil.fetch.a(i3), File.class);
        aVar.a(new coil.fetch.a(i12), Uri.class);
        aVar.a(new coil.fetch.a(i11), Uri.class);
        aVar.a(new coil.fetch.a(6), Uri.class);
        aVar.a(new coil.fetch.a(i10), Drawable.class);
        aVar.a(new coil.fetch.a(1), Bitmap.class);
        aVar.a(new coil.fetch.a(2), ByteBuffer.class);
        coil.decode.c cVar2 = new coil.decode.c(nVar.f14472d, nVar.f14473e);
        ArrayList arrayList2 = (ArrayList) aVar.f5078f;
        arrayList2.add(cVar2);
        List listD = coil.util.f.d((ArrayList) aVar.f5075b);
        this.k = new b(listD, coil.util.f.d((ArrayList) aVar.c), coil.util.f.d(arrayList), coil.util.f.d((ArrayList) aVar.f5077e), coil.util.f.d(arrayList2));
        this.f14319l = s.R0(listD, new coil.intercept.b(this, pVar, xVar));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fd A[Catch: all -> 0x00fa, PHI: r1 r2 r3 r4
  0x00fd: PHI (r1v21 coil.i) = (r1v4 coil.i), (r1v22 coil.i), (r1v23 coil.i) binds: [B:28:0x0095, B:37:0x00e4, B:39:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r2v14 coil.request.o) = (r2v5 coil.request.o), (r2v26 coil.request.o), (r2v27 coil.request.o) binds: [B:28:0x0095, B:37:0x00e4, B:39:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r3v15 coil.request.j) = (r3v25 coil.request.j), (r3v26 coil.request.j), (r3v27 coil.request.j) binds: [B:28:0x0095, B:37:0x00e4, B:39:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r4v16 coil.e) = (r4v4 coil.e), (r4v19 coil.e), (r4v20 coil.e) binds: [B:28:0x0095, B:37:0x00e4, B:39:0x00f6] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0107 A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0115 A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:52:0x011f A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125 A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0131 A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0142 A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:62:0x014c A[Catch: all -> 0x00fa, TryCatch #3 {all -> 0x00fa, blocks: (B:43:0x00fd, B:45:0x0107, B:47:0x010b, B:49:0x0115, B:52:0x011f, B:55:0x0125, B:57:0x013e, B:59:0x0142, B:60:0x0145, B:62:0x014c, B:63:0x014f, B:56:0x0131, B:34:0x00db, B:36:0x00e1, B:38:0x00e6, B:88:0x01c8, B:89:0x01cd), top: B:105:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199 A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:73:0x0193, B:75:0x0199, B:79:0x01ab, B:81:0x01af), top: B:104:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:73:0x0193, B:75:0x0199, B:79:0x01ab, B:81:0x01af), top: B:104:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01af A[Catch: all -> 0x01a9, TRY_LEAVE, TryCatch #2 {all -> 0x01a9, blocks: (B:73:0x0193, B:75:0x0199, B:79:0x01ab, B:81:0x01af), top: B:104:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [coil.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [coil.request.o] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [coil.request.j] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11, types: [coil.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(i iVar, coil.request.j jVar, int i3, ContinuationImpl continuationImpl) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        ?? r3;
        ?? r5;
        ?? r8;
        o oVar;
        e eVar;
        i iVar2;
        ?? r10;
        Bitmap bitmap;
        e eVar2;
        coil.request.j jVar2;
        o oVar2;
        i iVar3;
        i iVar4;
        o oVar3;
        coil.request.j jVar3;
        e eVar3;
        k kVar;
        e eVar4;
        coil.request.j jVar4;
        p191p1.d dVar;
        Bitmap bitmap2;
        Drawable drawableB;
        p205q1.a aVar;
        coil.request.i iVar5;
        Object objB;
        p191p1.b bVar;
        p191p1.c cVarD;
        p191p1.e eVar5;
        o rVar;
        coil.request.j jVarA;
        c cVar;
        i iVar6 = iVar;
        iVar6.getClass();
        if (continuationImpl instanceof RealImageLoader$executeMain$1) {
            realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuationImpl;
            int i10 = realImageLoader$executeMain$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                realImageLoader$executeMain$1.label = i10 - Integer.MIN_VALUE;
            } else {
                realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(iVar6, continuationImpl);
            }
        } else {
            realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(iVar6, continuationImpl);
        }
        RealImageLoader$executeMain$1 realImageLoader$executeMain$2 = realImageLoader$executeMain$1;
        Object objN = realImageLoader$executeMain$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = realImageLoader$executeMain$2.label;
        if (i11 != 0) {
            try {
                if (i11 == 1) {
                    e eVar6 = (e) realImageLoader$executeMain$2.L$3;
                    coil.request.j jVar5 = (coil.request.j) realImageLoader$executeMain$2.L$2;
                    o oVar4 = (o) realImageLoader$executeMain$2.L$1;
                    i iVar7 = (i) realImageLoader$executeMain$2.L$0;
                    kotlin.f.b(objN);
                    oVar = oVar4;
                    eVar = eVar6;
                    iVar2 = iVar7;
                    jVar4 = jVar5;
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    dVar = (p191p1.d) iVar2.c.getValue();
                    if (dVar == null) {
                        bitmap2 = null;
                    } else {
                        bVar = jVar4.f14384C;
                        if (bVar != null) {
                            eVar5 = (p191p1.e) dVar;
                            cVarD = eVar5.f36960a.d(bVar);
                            if (cVarD == null) {
                                cVarD = eVar5.f36961b.d(bVar);
                            }
                        } else {
                            cVarD = null;
                        }
                        if (cVarD != null) {
                            bitmap2 = cVarD.f36958a;
                        } else {
                            bitmap2 = null;
                        }
                    }
                    if (bitmap2 != null) {
                        drawableB = new BitmapDrawable(jVar4.f14391a.getResources(), bitmap2);
                    } else {
                        Drawable drawable = jVar4.f14386E;
                        Integer num = jVar4.f14385D;
                        jVar4.f14390I.getClass();
                        drawableB = coil.util.h.b(jVar4, drawable, num);
                    }
                    aVar = jVar4.c;
                    if (aVar != null) {
                        aVar.e(drawableB);
                    }
                    eVar.getClass();
                    iVar5 = jVar4.f14393d;
                    if (iVar5 != null) {
                        iVar5.a(jVar4);
                    }
                    coil.p039size.g gVar = jVar4.f14411z;
                    realImageLoader$executeMain$2.L$0 = iVar2;
                    realImageLoader$executeMain$2.L$1 = oVar;
                    realImageLoader$executeMain$2.L$2 = jVar4;
                    realImageLoader$executeMain$2.L$3 = eVar;
                    realImageLoader$executeMain$2.L$4 = bitmap2;
                    realImageLoader$executeMain$2.label = 2;
                    objB = gVar.b(realImageLoader$executeMain$2);
                    if (objB != coroutineSingletons) {
                        iVar3 = iVar2;
                        jVar2 = jVar4;
                        eVar2 = eVar;
                        bitmap = bitmap2;
                        oVar2 = oVar;
                        objN = objB;
                        eVar2.getClass();
                        AbstractC2133w abstractC2133w = jVar2.f14408u;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$1 = new RealImageLoader$executeMain$result$1(jVar2, iVar3, (coil.p039size.f) objN, eVar2, bitmap, null);
                        eVar4 = eVar2;
                        realImageLoader$executeMain$2.L$0 = iVar3;
                        realImageLoader$executeMain$2.L$1 = oVar2;
                        realImageLoader$executeMain$2.L$2 = jVar2;
                        realImageLoader$executeMain$2.L$3 = eVar4;
                        realImageLoader$executeMain$2.L$4 = null;
                        realImageLoader$executeMain$2.label = 3;
                        objN = D.N(abstractC2133w, realImageLoader$executeMain$result$1, realImageLoader$executeMain$2);
                        if (objN != coroutineSingletons) {
                            eVar3 = eVar4;
                            jVar3 = jVar2;
                            oVar3 = oVar2;
                            iVar4 = iVar3;
                            kVar = (k) objN;
                            if (kVar instanceof coil.request.p) {
                                p205q1.a aVar2 = jVar3.c;
                                iVar4.getClass();
                                d((coil.request.p) kVar, aVar2, eVar3);
                            } else if (kVar instanceof coil.request.e) {
                                p205q1.a aVar3 = jVar3.c;
                                iVar4.getClass();
                                c((coil.request.e) kVar, aVar3, eVar3);
                            }
                            oVar3.complete();
                            return kVar;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i11 == 2) {
                    Bitmap bitmap3 = (Bitmap) realImageLoader$executeMain$2.L$4;
                    e eVar7 = (e) realImageLoader$executeMain$2.L$3;
                    coil.request.j jVar6 = (coil.request.j) realImageLoader$executeMain$2.L$2;
                    o oVar5 = (o) realImageLoader$executeMain$2.L$1;
                    i iVar8 = (i) realImageLoader$executeMain$2.L$0;
                    try {
                        kotlin.f.b(objN);
                        bitmap = bitmap3;
                        eVar2 = eVar7;
                        jVar2 = jVar6;
                        oVar2 = oVar5;
                        iVar3 = iVar8;
                        try {
                            eVar2.getClass();
                            AbstractC2133w abstractC2133w2 = jVar2.f14408u;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$2 = new RealImageLoader$executeMain$result$1(jVar2, iVar3, (coil.p039size.f) objN, eVar2, bitmap, null);
                            eVar4 = eVar2;
                            try {
                                realImageLoader$executeMain$2.L$0 = iVar3;
                                realImageLoader$executeMain$2.L$1 = oVar2;
                                realImageLoader$executeMain$2.L$2 = jVar2;
                                realImageLoader$executeMain$2.L$3 = eVar4;
                                realImageLoader$executeMain$2.L$4 = null;
                                realImageLoader$executeMain$2.label = 3;
                                objN = D.N(abstractC2133w2, realImageLoader$executeMain$result$2, realImageLoader$executeMain$2);
                                if (objN != coroutineSingletons) {
                                    eVar3 = eVar4;
                                    jVar3 = jVar2;
                                    oVar3 = oVar2;
                                    iVar4 = iVar3;
                                    kVar = (k) objN;
                                    if (kVar instanceof coil.request.p) {
                                        p205q1.a aVar4 = jVar3.c;
                                        iVar4.getClass();
                                        d((coil.request.p) kVar, aVar4, eVar3);
                                    } else if (kVar instanceof coil.request.e) {
                                        p205q1.a aVar5 = jVar3.c;
                                        iVar4.getClass();
                                        c((coil.request.e) kVar, aVar5, eVar3);
                                    }
                                    oVar3.complete();
                                    return kVar;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th) {
                                th = th;
                                r3 = oVar2;
                                r8 = iVar3;
                                r5 = eVar4;
                                r10 = jVar2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            eVar4 = eVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r5 = eVar7;
                        r10 = jVar6;
                        r3 = oVar5;
                        r8 = iVar8;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e eVar8 = (e) realImageLoader$executeMain$2.L$3;
                    coil.request.j jVar7 = (coil.request.j) realImageLoader$executeMain$2.L$2;
                    o oVar6 = (o) realImageLoader$executeMain$2.L$1;
                    i iVar9 = (i) realImageLoader$executeMain$2.L$0;
                    kotlin.f.b(objN);
                    iVar4 = iVar9;
                    eVar3 = eVar8;
                    jVar3 = jVar7;
                    oVar3 = oVar6;
                    try {
                        kVar = (k) objN;
                        if (kVar instanceof coil.request.p) {
                            p205q1.a aVar6 = jVar3.c;
                            iVar4.getClass();
                            d((coil.request.p) kVar, aVar6, eVar3);
                        } else if (kVar instanceof coil.request.e) {
                            p205q1.a aVar7 = jVar3.c;
                            iVar4.getClass();
                            c((coil.request.e) kVar, aVar7, eVar3);
                        }
                        oVar3.complete();
                        return kVar;
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = oVar3;
                        r5 = eVar3;
                        r8 = iVar4;
                        r10 = jVar3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                r3 = jVar;
                r5 = iVar6;
                r8 = -2147483648;
                r10 = i11;
            }
        } else {
            kotlin.f.b(objN);
            x xVar = iVar6.j;
            InterfaceC2117g0 interfaceC2117g0S = D.s(realImageLoader$executeMain$2.getContext());
            xVar.getClass();
            AbstractC0960s abstractC0960s = jVar.f14410y;
            p205q1.a aVar8 = jVar.c;
            rVar = aVar8 instanceof p205q1.a ? new r((i) xVar.f22065b, jVar, aVar8, abstractC0960s, interfaceC2117g0S) : new coil.request.a(abstractC0960s, interfaceC2117g0S);
            rVar.l();
            coil.request.h hVar = new coil.request.h(jVar, jVar.f14391a);
            hVar.f14363b = iVar6.f14312b;
            hVar.f14381y = null;
            jVarA = hVar.a();
            cVar = e.f14282o1;
            try {
                if (jVarA.f14392b == l.f14412b) {
                    throw new NullRequestDataException();
                }
                rVar.start();
                if (i3 == 0) {
                    AbstractC0960s abstractC0960s2 = jVarA.f14410y;
                    realImageLoader$executeMain$2.L$0 = iVar6;
                    realImageLoader$executeMain$2.L$1 = rVar;
                    realImageLoader$executeMain$2.L$2 = jVarA;
                    realImageLoader$executeMain$2.L$3 = cVar;
                    realImageLoader$executeMain$2.label = 1;
                    if (coil.util.f.a(abstractC0960s2, realImageLoader$executeMain$2) == coroutineSingletons) {
                        iVar2 = iVar6;
                        oVar = rVar;
                        jVar4 = jVarA;
                        eVar = cVar;
                        iVar2 = iVar6;
                        oVar = rVar;
                        jVar4 = jVarA;
                        eVar = cVar;
                    } else {
                        iVar2 = iVar6;
                        oVar = rVar;
                        jVar4 = jVarA;
                        eVar = cVar;
                        iVar2 = iVar6;
                        oVar = rVar;
                        jVar4 = jVarA;
                        eVar = cVar;
                        iVar2 = iVar6;
                        oVar = rVar;
                        jVar4 = jVarA;
                        eVar = cVar;
                        dVar = (p191p1.d) iVar2.c.getValue();
                        if (dVar == null) {
                            bitmap2 = null;
                        } else {
                            bVar = jVar4.f14384C;
                            if (bVar != null) {
                                eVar5 = (p191p1.e) dVar;
                                cVarD = eVar5.f36960a.d(bVar);
                                if (cVarD == null) {
                                    cVarD = eVar5.f36961b.d(bVar);
                                }
                            } else {
                                cVarD = null;
                            }
                            if (cVarD != null) {
                                bitmap2 = cVarD.f36958a;
                            } else {
                                bitmap2 = null;
                            }
                        }
                        if (bitmap2 != null) {
                            drawableB = new BitmapDrawable(jVar4.f14391a.getResources(), bitmap2);
                        } else {
                            Drawable drawable2 = jVar4.f14386E;
                            Integer num2 = jVar4.f14385D;
                            jVar4.f14390I.getClass();
                            drawableB = coil.util.h.b(jVar4, drawable2, num2);
                        }
                        aVar = jVar4.c;
                        if (aVar != null) {
                            aVar.e(drawableB);
                        }
                        eVar.getClass();
                        iVar5 = jVar4.f14393d;
                        if (iVar5 != null) {
                            iVar5.a(jVar4);
                        }
                        coil.p039size.g gVar2 = jVar4.f14411z;
                        realImageLoader$executeMain$2.L$0 = iVar2;
                        realImageLoader$executeMain$2.L$1 = oVar;
                        realImageLoader$executeMain$2.L$2 = jVar4;
                        realImageLoader$executeMain$2.L$3 = eVar;
                        realImageLoader$executeMain$2.L$4 = bitmap2;
                        realImageLoader$executeMain$2.label = 2;
                        objB = gVar2.b(realImageLoader$executeMain$2);
                        if (objB != coroutineSingletons) {
                            iVar3 = iVar2;
                            jVar2 = jVar4;
                            eVar2 = eVar;
                            bitmap = bitmap2;
                            oVar2 = oVar;
                            objN = objB;
                            eVar2.getClass();
                            AbstractC2133w abstractC2133w3 = jVar2.f14408u;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$3 = new RealImageLoader$executeMain$result$1(jVar2, iVar3, (coil.p039size.f) objN, eVar2, bitmap, null);
                            eVar4 = eVar2;
                            realImageLoader$executeMain$2.L$0 = iVar3;
                            realImageLoader$executeMain$2.L$1 = oVar2;
                            realImageLoader$executeMain$2.L$2 = jVar2;
                            realImageLoader$executeMain$2.L$3 = eVar4;
                            realImageLoader$executeMain$2.L$4 = null;
                            realImageLoader$executeMain$2.label = 3;
                            objN = D.N(abstractC2133w3, realImageLoader$executeMain$result$3, realImageLoader$executeMain$2);
                            if (objN != coroutineSingletons) {
                                eVar3 = eVar4;
                                jVar3 = jVar2;
                                oVar3 = oVar2;
                                iVar4 = iVar3;
                                kVar = (k) objN;
                                if (kVar instanceof coil.request.p) {
                                    p205q1.a aVar9 = jVar3.c;
                                    iVar4.getClass();
                                    d((coil.request.p) kVar, aVar9, eVar3);
                                } else if (kVar instanceof coil.request.e) {
                                    p205q1.a aVar10 = jVar3.c;
                                    iVar4.getClass();
                                    c((coil.request.e) kVar, aVar10, eVar3);
                                }
                                oVar3.complete();
                                return kVar;
                            }
                        }
                    }
                } else {
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    iVar2 = iVar6;
                    oVar = rVar;
                    jVar4 = jVarA;
                    eVar = cVar;
                    dVar = (p191p1.d) iVar2.c.getValue();
                    if (dVar == null) {
                        bitmap2 = null;
                    } else {
                        bVar = jVar4.f14384C;
                        if (bVar != null) {
                            eVar5 = (p191p1.e) dVar;
                            cVarD = eVar5.f36960a.d(bVar);
                            if (cVarD == null) {
                                cVarD = eVar5.f36961b.d(bVar);
                            }
                        } else {
                            cVarD = null;
                        }
                        if (cVarD != null) {
                            bitmap2 = cVarD.f36958a;
                        } else {
                            bitmap2 = null;
                        }
                    }
                    if (bitmap2 != null) {
                        drawableB = new BitmapDrawable(jVar4.f14391a.getResources(), bitmap2);
                    } else {
                        Drawable drawable3 = jVar4.f14386E;
                        Integer num3 = jVar4.f14385D;
                        jVar4.f14390I.getClass();
                        drawableB = coil.util.h.b(jVar4, drawable3, num3);
                    }
                    aVar = jVar4.c;
                    if (aVar != null) {
                        aVar.e(drawableB);
                    }
                    eVar.getClass();
                    iVar5 = jVar4.f14393d;
                    if (iVar5 != null) {
                        iVar5.a(jVar4);
                    }
                    coil.p039size.g gVar3 = jVar4.f14411z;
                    realImageLoader$executeMain$2.L$0 = iVar2;
                    realImageLoader$executeMain$2.L$1 = oVar;
                    realImageLoader$executeMain$2.L$2 = jVar4;
                    realImageLoader$executeMain$2.L$3 = eVar;
                    realImageLoader$executeMain$2.L$4 = bitmap2;
                    realImageLoader$executeMain$2.label = 2;
                    objB = gVar3.b(realImageLoader$executeMain$2);
                    if (objB != coroutineSingletons) {
                        iVar3 = iVar2;
                        jVar2 = jVar4;
                        eVar2 = eVar;
                        bitmap = bitmap2;
                        oVar2 = oVar;
                        objN = objB;
                        eVar2.getClass();
                        AbstractC2133w abstractC2133w4 = jVar2.f14408u;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$4 = new RealImageLoader$executeMain$result$1(jVar2, iVar3, (coil.p039size.f) objN, eVar2, bitmap, null);
                        eVar4 = eVar2;
                        realImageLoader$executeMain$2.L$0 = iVar3;
                        realImageLoader$executeMain$2.L$1 = oVar2;
                        realImageLoader$executeMain$2.L$2 = jVar2;
                        realImageLoader$executeMain$2.L$3 = eVar4;
                        realImageLoader$executeMain$2.L$4 = null;
                        realImageLoader$executeMain$2.label = 3;
                        objN = D.N(abstractC2133w4, realImageLoader$executeMain$result$4, realImageLoader$executeMain$2);
                        if (objN != coroutineSingletons) {
                            eVar3 = eVar4;
                            jVar3 = jVar2;
                            oVar3 = oVar2;
                            iVar4 = iVar3;
                            kVar = (k) objN;
                            if (kVar instanceof coil.request.p) {
                                p205q1.a aVar11 = jVar3.c;
                                iVar4.getClass();
                                d((coil.request.p) kVar, aVar11, eVar3);
                            } else if (kVar instanceof coil.request.e) {
                                p205q1.a aVar12 = jVar3.c;
                                iVar4.getClass();
                                c((coil.request.e) kVar, aVar12, eVar3);
                            }
                            oVar3.complete();
                            return kVar;
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th6) {
                th = th6;
                r8 = iVar6;
                r3 = rVar;
                r10 = jVarA;
                r5 = cVar;
            }
        }
        try {
            if (th instanceof CancellationException) {
                r8.getClass();
                r5.getClass();
                coil.request.i iVar10 = r10.f14393d;
                throw th;
            }
            r8.j.getClass();
            coil.request.e eVarQ = x.q(r10, th);
            c(eVarQ, r10.c, r5);
            r3.complete();
            return eVarQ;
        } catch (Throwable th7) {
            r3.complete();
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static void c(coil.request.e eVar, p205q1.a aVar, e eVar2) {
        coil.request.j jVar = eVar.f14360b;
        Drawable drawable = eVar.f14359a;
        if (aVar instanceof p205q1.a) {
            p228s1.e eVarA = jVar.k.a(aVar, eVar);
            if (eVarA instanceof p228s1.c) {
                aVar.e(drawable);
            } else {
                eVar2.getClass();
                eVarA.a();
            }
        } else if (aVar != null) {
            aVar.e(drawable);
        }
        eVar2.getClass();
        coil.request.i iVar = jVar.f14393d;
        if (iVar != null) {
            iVar.b(jVar, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static void d(coil.request.p pVar, p205q1.a aVar, e eVar) {
        coil.request.j jVar = pVar.f14429b;
        Drawable drawable = pVar.f14428a;
        if (aVar instanceof p205q1.a) {
            p228s1.e eVarA = jVar.k.a(aVar, pVar);
            if (eVarA instanceof p228s1.c) {
                aVar.e(drawable);
            } else {
                eVar.getClass();
                eVarA.a();
            }
        } else if (aVar != null) {
            aVar.e(drawable);
        }
        eVar.getClass();
        coil.request.i iVar = jVar.f14393d;
        if (iVar != null) {
            iVar.c(jVar, pVar);
        }
    }

    public final coil.request.d b(coil.request.j jVar) {
        D.f(this.f14318i, null, new RealImageLoader$enqueue$job$1(this, jVar, null), 3);
        p205q1.a aVar = jVar.c;
        return aVar instanceof p205q1.a ? coil.util.k.c(aVar.f37355b).b() : new l(1);
    }
}
