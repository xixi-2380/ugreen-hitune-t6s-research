package io.mimi.sdk.processing.internal.suspension;

import io.mimi.sdk.processing.ProcessingParameterRefusedException;
import io.mimi.sdk.processing.e;
import io.mimi.sdk.processing.g;
import io.mimi.sdk.processing.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.sync.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f31677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f31678b;
    public Boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31679d;

    public c(boolean z10, Function2 applicator, long j, Function1 function1, String str) {
        io.mimi.sdk.processing.internal.b bVar = new io.mimi.sdk.processing.internal.b(Boolean.valueOf(z10), applicator, j, function1, null, str);
        h.g(applicator, "applicator");
        this.f31677a = bVar;
        this.f31678b = new d();
    }

    @Override // io.mimi.sdk.processing.e
    public final Object a(Continuation continuation) {
        return this.f31677a.a(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0088, B:39:0x008e, B:40:0x0098, B:42:0x009c, B:46:0x00ae, B:47:0x00b3), top: B:52:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0098 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0088, B:39:0x008e, B:40:0x0098, B:42:0x009c, B:46:0x00ae, B:47:0x00b3), top: B:52:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0088, B:39:0x008e, B:40:0x0098, B:42:0x009c, B:46:0x00ae, B:47:0x00b3), top: B:52:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0088, B:39:0x008e, B:40:0x0098, B:42:0x009c, B:46:0x00ae, B:47:0x00b3), top: B:52:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        SuspendableIsEnabledProcessingParameter$resume$1 suspendableIsEnabledProcessingParameter$resume$1;
        c cVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        c cVar2;
        i iVar;
        Object aVar4;
        if (continuationImpl instanceof SuspendableIsEnabledProcessingParameter$resume$1) {
            suspendableIsEnabledProcessingParameter$resume$1 = (SuspendableIsEnabledProcessingParameter$resume$1) continuationImpl;
            int i3 = suspendableIsEnabledProcessingParameter$resume$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendableIsEnabledProcessingParameter$resume$1.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendableIsEnabledProcessingParameter$resume$1 = new SuspendableIsEnabledProcessingParameter$resume$1(this, continuationImpl);
            }
        } else {
            suspendableIsEnabledProcessingParameter$resume$1 = new SuspendableIsEnabledProcessingParameter$resume$1(this, continuationImpl);
        }
        Object obj = suspendableIsEnabledProcessingParameter$resume$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendableIsEnabledProcessingParameter$resume$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                suspendableIsEnabledProcessingParameter$resume$1.L$0 = this;
                d dVar = this.f31678b;
                suspendableIsEnabledProcessingParameter$resume$1.L$1 = dVar;
                suspendableIsEnabledProcessingParameter$resume$1.label = 1;
                if (dVar.c(suspendableIsEnabledProcessingParameter$resume$1) != coroutineSingletons) {
                    cVar = this;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$resume$1.L$1;
                cVar2 = (c) suspendableIsEnabledProcessingParameter$resume$1.L$0;
                try {
                    f.b(obj);
                    aVar3 = aVar2;
                    iVar = (i) obj;
                    if (iVar instanceof io.mimi.sdk.processing.h) {
                        cVar2.f31679d = false;
                        cVar2.c = null;
                        aVar4 = new p164mb.b(false);
                    } else {
                        if (iVar instanceof g) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar4 = new p164mb.a(((g) iVar).f31667a, cVar2.f31679d);
                    }
                    ((d) aVar3).e(null);
                    return aVar4;
                } catch (Throwable th2) {
                    th = th2;
                    ((d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$resume$1.L$1;
            cVar = (c) suspendableIsEnabledProcessingParameter$resume$1.L$0;
            f.b(obj);
            aVar = aVar5;
            if (!cVar.f31679d) {
                p164mb.b bVar = new p164mb.b(false);
                ((d) aVar).e(null);
                return bVar;
            }
            Boolean bool = cVar.c;
            if (bool == null) {
                throw new IllegalStateException("Error: No value to restore for isEnabled");
            }
            e eVar = cVar.f31677a;
            suspendableIsEnabledProcessingParameter$resume$1.L$0 = cVar;
            suspendableIsEnabledProcessingParameter$resume$1.L$1 = aVar;
            suspendableIsEnabledProcessingParameter$resume$1.label = 2;
            Object objE = eVar.e(bool, suspendableIsEnabledProcessingParameter$resume$1);
            if (objE != coroutineSingletons) {
                aVar3 = aVar;
                obj = objE;
                cVar2 = cVar;
                iVar = (i) obj;
                if (iVar instanceof io.mimi.sdk.processing.h) {
                    cVar2.f31679d = false;
                    cVar2.c = null;
                    aVar4 = new p164mb.b(false);
                } else {
                    if (iVar instanceof g) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar4 = new p164mb.a(((g) iVar).f31667a, cVar2.f31679d);
                }
                ((d) aVar3).e(null);
                return aVar4;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0091, B:40:0x0097, B:41:0x00a3, B:43:0x00a7, B:44:0x00b4, B:45:0x00b9), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0091, B:40:0x0097, B:41:0x00a3, B:43:0x00a7, B:44:0x00b4, B:45:0x00b9), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0091, B:40:0x0097, B:41:0x00a3, B:43:0x00a7, B:44:0x00b4, B:45:0x00b9), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0091, B:40:0x0097, B:41:0x00a3, B:43:0x00a7, B:44:0x00b4, B:45:0x00b9), top: B:52:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final Object c(ContinuationImpl continuationImpl) throws Throwable {
        SuspendableIsEnabledProcessingParameter$suspend$1 suspendableIsEnabledProcessingParameter$suspend$1;
        c cVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        Object bVar;
        kotlinx.coroutines.sync.a aVar4;
        c cVar2;
        i iVar;
        if (continuationImpl instanceof SuspendableIsEnabledProcessingParameter$suspend$1) {
            suspendableIsEnabledProcessingParameter$suspend$1 = (SuspendableIsEnabledProcessingParameter$suspend$1) continuationImpl;
            int i3 = suspendableIsEnabledProcessingParameter$suspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendableIsEnabledProcessingParameter$suspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendableIsEnabledProcessingParameter$suspend$1 = new SuspendableIsEnabledProcessingParameter$suspend$1(this, continuationImpl);
            }
        } else {
            suspendableIsEnabledProcessingParameter$suspend$1 = new SuspendableIsEnabledProcessingParameter$suspend$1(this, continuationImpl);
        }
        Object obj = suspendableIsEnabledProcessingParameter$suspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendableIsEnabledProcessingParameter$suspend$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                suspendableIsEnabledProcessingParameter$suspend$1.L$0 = this;
                d dVar = this.f31678b;
                suspendableIsEnabledProcessingParameter$suspend$1.L$1 = dVar;
                suspendableIsEnabledProcessingParameter$suspend$1.label = 1;
                if (dVar.c(suspendableIsEnabledProcessingParameter$suspend$1) != coroutineSingletons) {
                    cVar = this;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$suspend$1.L$1;
                cVar2 = (c) suspendableIsEnabledProcessingParameter$suspend$1.L$0;
                try {
                    f.b(obj);
                    aVar4 = aVar2;
                    iVar = (i) obj;
                    if (iVar instanceof io.mimi.sdk.processing.h) {
                        cVar2.c = Boolean.TRUE;
                        cVar2.f31679d = true;
                        bVar = new p164mb.b(true);
                        aVar3 = aVar4;
                    } else {
                        if (iVar instanceof g) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bVar = new p164mb.a(((g) iVar).f31667a, cVar2.f31679d);
                        aVar3 = aVar4;
                    }
                    ((d) aVar3).e(null);
                    return bVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$suspend$1.L$1;
            cVar = (c) suspendableIsEnabledProcessingParameter$suspend$1.L$0;
            f.b(obj);
            aVar = aVar5;
            boolean z10 = cVar.f31679d;
            e eVar = cVar.f31677a;
            if (z10) {
                p164mb.b bVar2 = new p164mb.b(true);
                ((d) aVar).e(null);
                return bVar2;
            }
            if (((Boolean) eVar.getValue()).booleanValue()) {
                Boolean bool = Boolean.FALSE;
                suspendableIsEnabledProcessingParameter$suspend$1.L$0 = cVar;
                suspendableIsEnabledProcessingParameter$suspend$1.L$1 = aVar;
                suspendableIsEnabledProcessingParameter$suspend$1.label = 2;
                Object objE = eVar.e(bool, suspendableIsEnabledProcessingParameter$suspend$1);
                if (objE != coroutineSingletons) {
                    aVar4 = aVar;
                    obj = objE;
                    cVar2 = cVar;
                    iVar = (i) obj;
                    if (iVar instanceof io.mimi.sdk.processing.h) {
                        cVar2.c = Boolean.TRUE;
                        cVar2.f31679d = true;
                        bVar = new p164mb.b(true);
                        aVar3 = aVar4;
                    } else {
                        if (iVar instanceof g) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bVar = new p164mb.a(((g) iVar).f31667a, cVar2.f31679d);
                        aVar3 = aVar4;
                    }
                }
                return coroutineSingletons;
            }
            cVar.c = Boolean.FALSE;
            cVar.f31679d = true;
            aVar3 = aVar;
            bVar = new p164mb.b(true);
            ((d) aVar3).e(null);
            return bVar;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((d) aVar2).e(null);
            throw th;
        }
    }

    @Override // io.mimi.sdk.processing.internal.suspension.b
    public final boolean d() {
        return this.f31679d;
    }

    @Override // io.mimi.sdk.processing.e
    public final /* bridge */ /* synthetic */ Object e(Object obj, ContinuationImpl continuationImpl) {
        return g(((Boolean) obj).booleanValue(), continuationImpl);
    }

    @Override // io.mimi.sdk.processing.e
    public final Object f(Function1 function1, Continuation continuation) {
        return this.f31677a.f(function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(boolean z10, ContinuationImpl continuationImpl) throws Throwable {
        SuspendableIsEnabledProcessingParameter$apply$1 suspendableIsEnabledProcessingParameter$apply$1;
        c cVar;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        c cVar2;
        i gVar;
        kotlinx.coroutines.sync.a aVar3;
        if (continuationImpl instanceof SuspendableIsEnabledProcessingParameter$apply$1) {
            suspendableIsEnabledProcessingParameter$apply$1 = (SuspendableIsEnabledProcessingParameter$apply$1) continuationImpl;
            int i3 = suspendableIsEnabledProcessingParameter$apply$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendableIsEnabledProcessingParameter$apply$1.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendableIsEnabledProcessingParameter$apply$1 = new SuspendableIsEnabledProcessingParameter$apply$1(this, continuationImpl);
            }
        } else {
            suspendableIsEnabledProcessingParameter$apply$1 = new SuspendableIsEnabledProcessingParameter$apply$1(this, continuationImpl);
        }
        Object obj = suspendableIsEnabledProcessingParameter$apply$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendableIsEnabledProcessingParameter$apply$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                suspendableIsEnabledProcessingParameter$apply$1.L$0 = this;
                d dVar = this.f31678b;
                suspendableIsEnabledProcessingParameter$apply$1.L$1 = dVar;
                suspendableIsEnabledProcessingParameter$apply$1.Z$0 = z10;
                suspendableIsEnabledProcessingParameter$apply$1.label = 1;
                if (dVar.c(suspendableIsEnabledProcessingParameter$apply$1) != coroutineSingletons) {
                    cVar = this;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$apply$1.L$1;
                cVar2 = (c) suspendableIsEnabledProcessingParameter$apply$1.L$0;
                try {
                    f.b(obj);
                    aVar2 = aVar2;
                    i iVar = (i) obj;
                    if (cVar2.f31679d && h.b(iVar, io.mimi.sdk.processing.h.f31668a)) {
                        cVar2.c = Boolean.FALSE;
                    }
                    aVar3 = aVar2;
                    gVar = iVar;
                    ((d) aVar3).e(null);
                    return gVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((d) aVar2).e(null);
                    throw th;
                }
            }
            z10 = suspendableIsEnabledProcessingParameter$apply$1.Z$0;
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) suspendableIsEnabledProcessingParameter$apply$1.L$1;
            cVar = (c) suspendableIsEnabledProcessingParameter$apply$1.L$0;
            f.b(obj);
            aVar = aVar4;
            if (!cVar.f31679d || !z10) {
                e eVar = cVar.f31677a;
                Boolean boolValueOf = Boolean.valueOf(z10);
                suspendableIsEnabledProcessingParameter$apply$1.L$0 = cVar;
                suspendableIsEnabledProcessingParameter$apply$1.L$1 = aVar;
                suspendableIsEnabledProcessingParameter$apply$1.label = 2;
                Object objE = eVar.e(boolValueOf, suspendableIsEnabledProcessingParameter$apply$1);
                if (objE != coroutineSingletons) {
                    kotlinx.coroutines.sync.a aVar5 = aVar;
                    obj = objE;
                    aVar2 = aVar5;
                    cVar2 = cVar;
                    i iVar2 = (i) obj;
                    if (cVar2.f31679d) {
                        cVar2.c = Boolean.FALSE;
                    }
                    aVar3 = aVar2;
                    gVar = iVar2;
                }
                return coroutineSingletons;
            }
            gVar = new g(new ProcessingParameterRefusedException("Cannot enable Processing while it is suspended"));
            aVar3 = aVar;
            ((d) aVar3).e(null);
            return gVar;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar6 = aVar;
            th = th3;
            aVar2 = aVar6;
            ((d) aVar2).e(null);
            throw th;
        }
    }

    @Override // io.mimi.sdk.processing.e
    public final Object getValue() {
        return (Boolean) this.f31677a.getValue();
    }
}
