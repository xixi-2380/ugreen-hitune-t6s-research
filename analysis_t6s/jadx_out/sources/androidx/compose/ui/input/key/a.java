package androidx.compose.ui.input.key;

import androidx.compose.ui.p;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final p a(p pVar, Function1 function1) {
        return pVar.f0(new KeyInputElement(function1, null));
    }

    public static final p b(p pVar, Function1 function1) {
        return pVar.f0(new KeyInputElement(null, function1));
    }
}
