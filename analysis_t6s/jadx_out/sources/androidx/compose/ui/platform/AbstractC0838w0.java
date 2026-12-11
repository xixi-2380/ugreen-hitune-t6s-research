package androidx.compose.ui.platform;

import androidx.compose.runtime.C0663c;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.platform.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0838w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f12078a = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.ui.platform.PlatformTextInputModifierNodeKt$LocalPlatformTextInputMethodOverride$1
        @Override // p051dc.a
        public final InterfaceC0842y0 invoke() {
            return null;
        }
    });

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons a(androidx.compose.foundation.text2.input.internal.r rVar, Function2 function2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$establishTextInputSession$1 platformTextInputModifierNodeKt$establishTextInputSession$1;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$establishTextInputSession$1) {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = (PlatformTextInputModifierNodeKt$establishTextInputSession$1) continuationImpl;
            int i3 = platformTextInputModifierNodeKt$establishTextInputSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$establishTextInputSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
            }
        } else {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
        }
        Object obj = platformTextInputModifierNodeKt$establishTextInputSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = platformTextInputModifierNodeKt$establishTextInputSession$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!rVar.f11757a.f11766m) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) androidx.compose.ui.node.E.z(rVar).f11575v;
            fVar.getClass();
            Object objA = (InterfaceC0842y0) C0663c.L(fVar, f12078a);
            if (objA == null) {
                objA = androidx.compose.ui.node.E.A(rVar);
            }
            platformTextInputModifierNodeKt$establishTextInputSession$1.label = 1;
            if (((r) objA).E(function2, platformTextInputModifierNodeKt$establishTextInputSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
