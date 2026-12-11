package coil.intercept;

import android.graphics.Bitmap;
import coil.e;
import coil.i;
import coil.p039size.Scale;
import coil.request.j;
import coil.request.m;
import coil.util.k;
import coil.util.p;
import com.google.common.reflect.x;
import com.ugreen.unisdk.h6magic.utlis.f;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f14323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f14324b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f14325d;

    public b(i iVar, p pVar, x xVar) {
        this.f14323a = iVar;
        this.f14324b = pVar;
        this.c = xVar;
        this.f14325d = new f(iVar, xVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x009d A[LOOP:0: B:16:0x0085->B:20:0x009d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d2 -> B:27:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(coil.intercept.b r17, coil.fetch.l r18, coil.b r19, coil.request.j r20, java.lang.Object r21, coil.request.m r22, coil.e r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.b.a(coil.intercept.b, coil.fetch.l, coil.b, coil.request.j, java.lang.Object, coil.request.m, coil.e, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01de  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0223  */
    /* JADX WARN: Code duplicated, block: B:88:0x0228  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01fd, code lost:
    
        if (r1 == r7) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [coil.intercept.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v0, types: [T, coil.b] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v2, types: [coil.intercept.b] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r1v14, types: [T] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, coil.b] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, coil.request.m] */
    /* JADX WARN: Type inference failed for: r26v0, types: [coil.intercept.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0, types: [T, coil.request.m] */
    /* JADX WARN: Type inference failed for: r2v0, types: [coil.request.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(coil.intercept.b r26, coil.request.j r27, java.lang.Object r28, coil.request.m r29, coil.e r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.b.b(coil.intercept.b, coil.request.j, java.lang.Object, coil.request.m, coil.e, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e0 -> B:29:0x00e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(coil.b r18, coil.request.j r19, java.lang.Object r20, coil.request.m r21, coil.e r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.b.c(coil.b, coil.request.j, java.lang.Object, coil.request.m, coil.e, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(d dVar, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        b bVar;
        c cVar;
        b bVar2 = this;
        d dVar2 = dVar;
        f fVar = bVar2.f14325d;
        if (continuationImpl instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuationImpl;
            int i3 = engineInterceptor$intercept$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.label = i3 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(bVar2, continuationImpl);
            }
        } else {
            engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(bVar2, continuationImpl);
        }
        EngineInterceptor$intercept$1 engineInterceptor$intercept$2 = engineInterceptor$intercept$1;
        Object obj = engineInterceptor$intercept$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = engineInterceptor$intercept$2.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            try {
                j jVar = dVar2.f14328d;
                Object obj2 = jVar.f14392b;
                coil.p039size.f fVar2 = dVar2.f14329e;
                Bitmap.Config[] configArr = k.f14464a;
                e eVar = dVar2 != null ? dVar2.f14330f : e.f14282o1;
                m mVarY = bVar2.c.y(jVar, fVar2);
                Scale scale = mVarY.f14417e;
                eVar.getClass();
                List list = bVar2.f14323a.k.f14203b;
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    try {
                        Pair pair = (Pair) list.get(i11);
                        p180o1.a aVar = (p180o1.a) pair.component1();
                        if (((Class) pair.component2()).isAssignableFrom(obj2.getClass())) {
                            h.e(aVar, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                            Object objA = aVar.a(obj2, mVarY);
                            if (objA != null) {
                                obj2 = objA;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        bVar2 = this;
                        bVar = bVar2;
                        cVar = dVar2;
                        if (th instanceof CancellationException) {
                            throw th;
                        }
                        x xVar = bVar.c;
                        return x.q(((d) cVar).f14328d, th);
                    }
                }
                try {
                    p191p1.b bVarL = fVar.l(jVar, obj2, mVarY, eVar);
                    p191p1.c cVarI = bVarL != null ? fVar.i(jVar, bVarL, fVar2, scale) : null;
                    if (cVarI != null) {
                        return f.n(dVar2, jVar, bVarL, cVarI);
                    }
                    AbstractC2133w abstractC2133w = jVar.f14409v;
                    bVar2 = this;
                    EngineInterceptor$intercept$2 engineInterceptor$intercept$3 = new EngineInterceptor$intercept$2(bVar2, jVar, obj2, mVarY, eVar, bVarL, dVar2, null);
                    engineInterceptor$intercept$2.L$0 = bVar2;
                    engineInterceptor$intercept$2.L$1 = dVar2;
                    engineInterceptor$intercept$2.label = 1;
                    Object objN = D.N(abstractC2133w, engineInterceptor$intercept$3, engineInterceptor$intercept$2);
                    return objN == coroutineSingletons ? coroutineSingletons : objN;
                } catch (Throwable th2) {
                    th = th2;
                    bVar2 = this;
                    bVar = bVar2;
                    cVar = dVar2;
                    if (th instanceof CancellationException) {
                        throw th;
                    }
                    x xVar2 = bVar.c;
                    return x.q(((d) cVar).f14328d, th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
            bVar = bVar2;
            cVar = dVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c cVar2 = (c) engineInterceptor$intercept$2.L$1;
            bVar = (b) engineInterceptor$intercept$2.L$0;
            try {
                kotlin.f.b(obj);
                return obj;
            } catch (Throwable th4) {
                th = th4;
                cVar = cVar2;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        x xVar3 = bVar.c;
        return x.q(((d) cVar).f14328d, th);
    }
}
