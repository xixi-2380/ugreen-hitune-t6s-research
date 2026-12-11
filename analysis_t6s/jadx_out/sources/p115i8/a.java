package p115i8;

import Ne.b;
import Ne.d;
import Ob.g;
import Q8.l;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f31126a = new a();

    @Override // Ob.g
    public final void accept(Object obj) {
        byte[] it = (byte[]) obj;
        h.g(it, "it");
        b bVar = d.f3853a;
        bVar.o("Fc#FcConnection");
        bVar.e("Receive Data:%s", l.c(it));
    }
}
