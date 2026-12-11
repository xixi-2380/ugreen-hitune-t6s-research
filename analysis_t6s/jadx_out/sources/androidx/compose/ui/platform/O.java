package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.foundation.text2.input.internal.C0527a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC0844z0, kotlinx.coroutines.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f11857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.text.input.x f11858b;
    public final kotlinx.coroutines.B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f11859d = new AtomicReference(null);

    public O(View view, androidx.compose.ui.text.input.x xVar, kotlinx.coroutines.B b10) {
        this.f11857a = view;
        this.f11858b = xVar;
        this.c = b10;
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.c.J();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final CoroutineSingletons a(final C0527a c0527a, ContinuationImpl continuationImpl) {
        AndroidPlatformTextInputSession$startInputMethod$1 androidPlatformTextInputSession$startInputMethod$1;
        if (continuationImpl instanceof AndroidPlatformTextInputSession$startInputMethod$1) {
            androidPlatformTextInputSession$startInputMethod$1 = (AndroidPlatformTextInputSession$startInputMethod$1) continuationImpl;
            int i3 = androidPlatformTextInputSession$startInputMethod$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidPlatformTextInputSession$startInputMethod$1.label = i3 - Integer.MIN_VALUE;
            } else {
                androidPlatformTextInputSession$startInputMethod$1 = new AndroidPlatformTextInputSession$startInputMethod$1(this, continuationImpl);
            }
        } else {
            androidPlatformTextInputSession$startInputMethod$1 = new AndroidPlatformTextInputSession$startInputMethod$1(this, continuationImpl);
        }
        Object obj = androidPlatformTextInputSession$startInputMethod$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = androidPlatformTextInputSession$startInputMethod$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final C0819m0 invoke(final kotlinx.coroutines.B b10) {
                    return new C0819m0(c0527a, new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$2.1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m334invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m334invoke() {
                            kotlinx.coroutines.D.i(b10, null);
                        }
                    });
                }
            };
            AndroidPlatformTextInputSession$startInputMethod$3 androidPlatformTextInputSession$startInputMethod$3 = new AndroidPlatformTextInputSession$startInputMethod$3(this, null);
            androidPlatformTextInputSession$startInputMethod$1.label = 1;
            if (androidx.compose.ui.a.d(this.f11859d, function1, androidPlatformTextInputSession$startInputMethod$3, androidPlatformTextInputSession$startInputMethod$1) == coroutineSingletons) {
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
