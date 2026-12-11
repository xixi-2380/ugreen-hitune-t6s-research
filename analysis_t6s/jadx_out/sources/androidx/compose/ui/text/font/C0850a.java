package androidx.compose.ui.text.font;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: androidx.compose.ui.text.font.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0850a implements u {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        AndroidFontLoader$awaitLoad$1 androidFontLoader$awaitLoad$1;
        if (continuationImpl instanceof AndroidFontLoader$awaitLoad$1) {
            androidFontLoader$awaitLoad$1 = (AndroidFontLoader$awaitLoad$1) continuationImpl;
            int i3 = androidFontLoader$awaitLoad$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidFontLoader$awaitLoad$1.label = i3 - Integer.MIN_VALUE;
            } else {
                androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, continuationImpl);
            }
        } else {
            androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, continuationImpl);
        }
        Object obj = androidFontLoader$awaitLoad$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = androidFontLoader$awaitLoad$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            throw new IllegalArgumentException("Unknown font type: null");
        }
        if (i10 == 1) {
            kotlin.f.b(obj);
            return obj;
        }
        if (i10 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (androidFontLoader$awaitLoad$1.L$1 != null) {
            throw new ClassCastException();
        }
        kotlin.f.b(obj);
        throw null;
    }
}
