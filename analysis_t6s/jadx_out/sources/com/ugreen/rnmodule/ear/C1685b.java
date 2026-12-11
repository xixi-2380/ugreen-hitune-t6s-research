package com.ugreen.rnmodule.ear;

import com.ugreen.aiaudio.contract.C1477x;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1685b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1685b f29510a = new C1685b();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i3, String str, long j, Function1 function1, ContinuationImpl continuationImpl) {
        AiModelCodeValidityRnValidator$validate$1 aiModelCodeValidityRnValidator$validate$1;
        if (continuationImpl instanceof AiModelCodeValidityRnValidator$validate$1) {
            aiModelCodeValidityRnValidator$validate$1 = (AiModelCodeValidityRnValidator$validate$1) continuationImpl;
            int i10 = aiModelCodeValidityRnValidator$validate$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aiModelCodeValidityRnValidator$validate$1.label = i10 - Integer.MIN_VALUE;
            } else {
                aiModelCodeValidityRnValidator$validate$1 = new AiModelCodeValidityRnValidator$validate$1(this, continuationImpl);
            }
        } else {
            aiModelCodeValidityRnValidator$validate$1 = new AiModelCodeValidityRnValidator$validate$1(this, continuationImpl);
        }
        Object objO = aiModelCodeValidityRnValidator$validate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aiModelCodeValidityRnValidator$validate$1.label;
        int i12 = 0;
        try {
            if (i11 == 0) {
                kotlin.f.b(objO);
                if (i3 != 3) {
                    return new Integer(0);
                }
                AiModelCodeValidityRnValidator$validate$result$1 aiModelCodeValidityRnValidator$validate$result$1 = new AiModelCodeValidityRnValidator$validate$result$1(function1, null);
                aiModelCodeValidityRnValidator$validate$1.L$0 = str;
                aiModelCodeValidityRnValidator$validate$1.label = 1;
                objO = kotlinx.coroutines.D.O(j, aiModelCodeValidityRnValidator$validate$result$1, aiModelCodeValidityRnValidator$validate$1);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) aiModelCodeValidityRnValidator$validate$1.L$0;
                kotlin.f.b(objO);
            }
            com.ugreen.aiaudio.contract.G g3 = (com.ugreen.aiaudio.contract.G) objO;
            if (g3 instanceof com.ugreen.aiaudio.contract.E) {
                i12 = 3;
            } else {
                if (!(g3 instanceof com.ugreen.aiaudio.contract.F)) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterable iterable = (Iterable) ((com.ugreen.aiaudio.contract.F) g3).f26982a;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    i12 = 522;
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.h.b(((C1477x) it.next()).f27105a, str)) {
                        }
                    }
                    i12 = 522;
                }
            }
            return new Integer(i12);
        } catch (TimeoutCancellationException unused) {
            return new Integer(510);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused2) {
            return new Integer(3);
        }
    }
}
