package androidx.compose.ui.semantics;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f12128a = new AtomicInteger(0);

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, Function1 function1) {
        return pVar.f0(new ClearAndSetSemanticsElement(function1));
    }

    public static final androidx.compose.ui.p b(androidx.compose.ui.p pVar, boolean z10, Function1 function1) {
        return pVar.f0(new AppendedSemanticsElement(z10, function1));
    }
}
