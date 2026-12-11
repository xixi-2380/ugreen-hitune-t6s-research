package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.O;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.InterfaceC2127p;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f27345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.iot.utils.o f27346b;
    public final com.ugreen.iot.utils.o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.aiisolate.bridge.a f27347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.aiisolate.bridge.e f27348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.aiisolate.bridge.f f27349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D1.e f27350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.p f27351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f27352i;
    public final AtomicBoolean j;
    public final AtomicReference k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicReference f27353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicLong f27354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f27355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f27356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f27357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicLong f27358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicLong f27359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ConcurrentHashMap f27360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f27361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicReference f27362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ConcurrentHashMap f27363v;

    public w(d dVar, com.ugreen.aiisolate.bridge.e eVar, D1.e eVar2) {
        com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
        com.ugreen.rnmodule.ear.ai.isolate.p pVar = com.ugreen.rnmodule.ear.ai.isolate.p.f29493b;
        kotlinx.coroutines.internal.e eVarC = D.c(G2.a.H(L.f35054a, D.e()));
        this.f27345a = dVar;
        this.f27346b = oVar;
        this.c = oVar;
        this.f27347d = com.ugreen.aiisolate.bridge.a.f27473a;
        this.f27348e = eVar;
        this.f27349f = com.ugreen.aiisolate.bridge.f.f27483a;
        this.f27350g = eVar2;
        this.f27351h = pVar;
        this.f27352i = D.c(eVarC.f35280a.plus(D.e()));
        this.j = new AtomicBoolean(false);
        this.k = new AtomicReference(null);
        this.f27353l = new AtomicReference(null);
        this.f27354m = new AtomicLong(0L);
        this.f27355n = new Object();
        this.f27356o = new Object();
        this.f27357p = new AtomicBoolean(false);
        this.f27358q = new AtomicLong(0L);
        this.f27359r = new AtomicLong(-1L);
        this.f27360s = new ConcurrentHashMap();
        this.f27361t = new kotlinx.coroutines.sync.d();
        this.f27362u = new AtomicReference(null);
        this.f27363v = new ConcurrentHashMap();
    }

    public static /* synthetic */ void e(w wVar, AiDiagnosticLevel aiDiagnosticLevel, String str, String str2, String str3, int i3) {
        if ((i3 & 16) != 0) {
            str3 = null;
        }
        wVar.d(aiDiagnosticLevel, str, str2, null, str3);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:109:0x01ff
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.Object a(com.ugreen.aiaudio.contract.C1440e r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.joygem.w.a(com.ugreen.aiaudio.contract.e, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final G b() {
        G gE;
        synchronized (this.f27356o) {
            try {
                if (this.f27357p.get()) {
                    gE = new E(new com.ugreen.aiaudio.contract.r("JoyGem runtime has been released"));
                } else if (this.j.get()) {
                    gE = new F(kotlin.m.f33901a);
                } else {
                    C1434b c1434b = (C1434b) this.f27353l.get();
                    if (c1434b == null) {
                        gE = new E(new com.ugreen.aiaudio.contract.r("JoyGem runtime is not configured"));
                    } else if (kotlin.jvm.internal.h.b(c1434b.f27044a, O.f27014a)) {
                        gE = this.f27345a.e(new JoyGemSdkRuntime$ensureSdkInitialized$1$result$1(this));
                        if (gE instanceof F) {
                            this.j.set(true);
                        }
                    } else {
                        gE = new E(new C1464q("JoyGem runtime received a different AI type"));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gE;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:48:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0172, code lost:
    
        if (((com.ugreen.aiisolate.bridge.b) r0).a() == r4) goto L50;
     */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.joygem.w.c(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void d(AiDiagnosticLevel level, String str, String detail, String str2, String str3) {
        kotlin.jvm.internal.h.g(level, "level");
        kotlin.jvm.internal.h.g(detail, "detail");
        this.f27351h.a(new C1454l(str, level, O.f27014a, str2, null, null, str3, detail, 48));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:30:0x00b4->B:49:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Continuation continuation) {
        JoyGemSdkRuntime$release$1 joyGemSdkRuntime$release$1;
        Iterator it;
        Iterator it2;
        String str;
        if (continuation instanceof JoyGemSdkRuntime$release$1) {
            joyGemSdkRuntime$release$1 = (JoyGemSdkRuntime$release$1) continuation;
            int i3 = joyGemSdkRuntime$release$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemSdkRuntime$release$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemSdkRuntime$release$1 = new JoyGemSdkRuntime$release$1(this, continuation);
            }
        } else {
            joyGemSdkRuntime$release$1 = new JoyGemSdkRuntime$release$1(this, continuation);
        }
        Object obj = joyGemSdkRuntime$release$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemSdkRuntime$release$1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                it = (Iterator) joyGemSdkRuntime$release$1.L$0;
                kotlin.f.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) joyGemSdkRuntime$release$1.L$0;
                kotlin.f.b(obj);
            }
            while (it2.hasNext()) {
                str = (String) it2.next();
                kotlin.jvm.internal.h.d(str);
                joyGemSdkRuntime$release$1.L$0 = it2;
                joyGemSdkRuntime$release$1.label = 2;
                if (g(str, joyGemSdkRuntime$release$1) == obj2) {
                    return obj2;
                }
            }
            this.f27350g.L();
            this.j.set(false);
            this.k.set(null);
            this.f27353l.set(null);
            synchronized (this.f27356o) {
                G g3 = this.f27345a.g();
            }
            D.i(this.f27352i, null);
            e(this, AiDiagnosticLevel.INFO, "JOYGEM_SESSION_LIFECYCLE", "runtime_released", null, 24);
            return g3;
        }
        kotlin.f.b(obj);
        if (!this.f27357p.compareAndSet(false, true)) {
            return new F(kotlin.m.f33901a);
        }
        InterfaceC2127p interfaceC2127p = (InterfaceC2127p) this.f27362u.getAndSet(null);
        if (interfaceC2127p != null) {
            ((C2128q) interfaceC2127p).Y(Boolean.FALSE);
        }
        this.f27359r.set(-1L);
        Collection collectionValues = this.f27360s.values();
        kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
        it = kotlin.collections.s.e1(collectionValues).iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            joyGemSdkRuntime$release$1.L$0 = it;
            joyGemSdkRuntime$release$1.label = 1;
            if (fVar.a(joyGemSdkRuntime$release$1) == obj2) {
                return obj2;
            }
        }
        this.f27360s.clear();
        Set setKeySet = this.f27363v.keySet();
        kotlin.jvm.internal.h.f(setKeySet, "<get-keys>(...)");
        it2 = kotlin.collections.s.e1(setKeySet).iterator();
        while (it2.hasNext()) {
            str = (String) it2.next();
            kotlin.jvm.internal.h.d(str);
            joyGemSdkRuntime$release$1.L$0 = it2;
            joyGemSdkRuntime$release$1.label = 2;
            if (g(str, joyGemSdkRuntime$release$1) == obj2) {
                return obj2;
            }
        }
        this.f27350g.L();
        this.j.set(false);
        this.k.set(null);
        this.f27353l.set(null);
        synchronized (this.f27356o) {
            G g10 = this.f27345a.g();
            D.i(this.f27352i, null);
            e(this, AiDiagnosticLevel.INFO, "JOYGEM_SESSION_LIFECYCLE", "runtime_released", null, 24);
            return g10;
        }
    }

    public final Object g(String str, ContinuationImpl continuationImpl) {
        k kVar = (k) this.f27363v.remove(str);
        if (kVar != null) {
            Iterator it = kVar.c.iterator();
            while (it.hasNext()) {
                ((InterfaceC2117g0) it.next()).a(null);
            }
            F fA = ((com.ugreen.aiisolate.bridge.b) kVar.f27310b).a();
            if (fA == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return fA;
            }
        }
        return kotlin.m.f33901a;
    }
}
