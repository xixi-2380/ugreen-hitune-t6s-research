package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface U extends kotlin.coroutines.f {
    Object B(Function1 function1, Continuation continuation);

    @Override // kotlin.coroutines.f
    default kotlin.coroutines.g getKey() {
        return T.f10668b;
    }
}
