package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Z {
    default boolean a() {
        return true;
    }

    boolean b();

    default boolean c() {
        return true;
    }

    Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation);

    float e(float f10);
}
