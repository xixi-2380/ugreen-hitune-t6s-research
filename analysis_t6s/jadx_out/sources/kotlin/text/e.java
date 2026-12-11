package kotlin.text;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements kotlin.sequences.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f35011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35012b;
    public final Function2 c;

    public e(CharSequence input, int i3, Function2 function2) {
        kotlin.jvm.internal.h.g(input, "input");
        this.f35011a = input;
        this.f35012b = i3;
        this.c = function2;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new d(this);
    }
}
