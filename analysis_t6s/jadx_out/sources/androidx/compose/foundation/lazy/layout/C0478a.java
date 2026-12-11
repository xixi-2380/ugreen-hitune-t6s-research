package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.Y;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0478a implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.coroutines.i f8937b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        AwaitFirstLayoutModifier$waitForFirstLayout$1 awaitFirstLayoutModifier$waitForFirstLayout$1;
        Continuation continuation;
        if (continuationImpl instanceof AwaitFirstLayoutModifier$waitForFirstLayout$1) {
            awaitFirstLayoutModifier$waitForFirstLayout$1 = (AwaitFirstLayoutModifier$waitForFirstLayout$1) continuationImpl;
            int i3 = awaitFirstLayoutModifier$waitForFirstLayout$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                awaitFirstLayoutModifier$waitForFirstLayout$1.label = i3 - Integer.MIN_VALUE;
            } else {
                awaitFirstLayoutModifier$waitForFirstLayout$1 = new AwaitFirstLayoutModifier$waitForFirstLayout$1(this, continuationImpl);
            }
        } else {
            awaitFirstLayoutModifier$waitForFirstLayout$1 = new AwaitFirstLayoutModifier$waitForFirstLayout$1(this, continuationImpl);
        }
        Object obj = awaitFirstLayoutModifier$waitForFirstLayout$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = awaitFirstLayoutModifier$waitForFirstLayout$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!this.f8936a) {
                kotlin.coroutines.i iVar = this.f8937b;
                awaitFirstLayoutModifier$waitForFirstLayout$1.L$0 = this;
                awaitFirstLayoutModifier$waitForFirstLayout$1.L$1 = iVar;
                awaitFirstLayoutModifier$waitForFirstLayout$1.label = 1;
                kotlin.coroutines.i iVar2 = new kotlin.coroutines.i(J.c.J(awaitFirstLayoutModifier$waitForFirstLayout$1));
                this.f8937b = iVar2;
                if (iVar2.a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                continuation = iVar;
            }
            return mVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        continuation = (Continuation) awaitFirstLayoutModifier$waitForFirstLayout$1.L$1;
        kotlin.f.b(obj);
        if (continuation != null) {
            continuation.resumeWith(Result.m708constructorimpl(mVar));
        }
        return mVar;
    }

    @Override // androidx.compose.ui.layout.O
    public final void u(Y y6) {
        if (this.f8936a) {
            return;
        }
        this.f8936a = true;
        kotlin.coroutines.i iVar = this.f8937b;
        if (iVar != null) {
            iVar.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
        this.f8937b = null;
    }
}
