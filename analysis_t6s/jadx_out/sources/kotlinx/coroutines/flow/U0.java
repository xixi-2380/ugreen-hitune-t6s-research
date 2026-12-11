package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class U0 extends kotlinx.coroutines.flow.internal.a implements E0, InterfaceC2082i, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35195f = AtomicReferenceFieldUpdater.newUpdater(U0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35196e;

    public U0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // kotlinx.coroutines.flow.D0
    public final boolean a(Object obj) {
        k(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final InterfaceC2082i b(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return (((i3 < 0 || i3 >= 2) && i3 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? AbstractC2086k.o(this, hVar, i3, bufferOverflow) : this;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0118 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:14:0x0041, B:36:0x00ae, B:38:0x00b6, B:41:0x00bd, B:42:0x00c1, B:44:0x00c4, B:54:0x00e5, B:57:0x00f5, B:58:0x0111, B:64:0x0125, B:61:0x0118, B:63:0x011e, B:46:0x00ca, B:50:0x00d1, B:21:0x0062, B:24:0x0075, B:35:0x009f), top: B:71:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:58:0x0111->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00f4 -> B:36:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final java.lang.Object c(kotlinx.coroutines.flow.InterfaceC2084j r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.U0.c(kotlinx.coroutines.flow.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.D0
    public final void d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.D0, kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        k(obj);
        return kotlin.m.f33901a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c f() {
        return new V0();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] g() {
        return new V0[2];
    }

    @Override // kotlinx.coroutines.flow.T0
    public final Object getValue() {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.flow.internal.b.f35227b;
        Object obj = f35195f.get(this);
        if (obj == eVar) {
            return null;
        }
        return obj;
    }

    public final boolean j(Object obj, Object obj2) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = kotlinx.coroutines.flow.internal.b.f35227b;
        if (obj == null) {
            obj = eVar;
        }
        if (obj2 == null) {
            obj2 = eVar;
        }
        return l(obj, obj2);
    }

    public final void k(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.b.f35227b;
        }
        l(null, obj);
    }

    public final boolean l(Object obj, Object obj2) {
        int i3;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35195f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.h.b(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.h.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i10 = this.f35196e;
            if ((i10 & 1) != 0) {
                this.f35196e = i10 + 2;
                return true;
            }
            int i11 = i10 + 1;
            this.f35196e = i11;
            kotlinx.coroutines.flow.internal.c[] cVarArr2 = this.f35223a;
            while (true) {
                V0[] v0Arr = (V0[]) cVarArr2;
                if (v0Arr != null) {
                    for (V0 v1 : v0Arr) {
                        if (v1 != null) {
                            AtomicReference atomicReference = v1.f35197a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (eVar = AbstractC2086k.c)) {
                                    break;
                                }
                                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = AbstractC2086k.f35257b;
                                if (obj4 != eVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, eVar2)) {
                                            ((C2122k) obj4).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, eVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i3 = this.f35196e;
                    if (i3 == i11) {
                        this.f35196e = i11 + 1;
                        return true;
                    }
                    cVarArr = this.f35223a;
                }
                cVarArr2 = cVarArr;
                i11 = i3;
            }
        }
    }
}
