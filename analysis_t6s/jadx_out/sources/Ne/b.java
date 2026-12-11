package Ne;

import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {
    @Override // Ne.c
    public final void a(Exception exc, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.a(exc, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void b(String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.b(str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void c(Throwable th, String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.c(th, str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void e(String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.e(str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void f(Throwable th) {
        for (c cVar : d.c) {
            cVar.f(th);
        }
    }

    @Override // Ne.c
    public final void g(int i3, String str, String message) {
        h.g(message, "message");
        throw new AssertionError();
    }

    @Override // Ne.c
    public final void h(int i3, String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.h(i3, str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void j(String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.j(str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void k(Throwable th, String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.k(th, str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void l(String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.l(str, Arrays.copyOf(args, args.length));
        }
    }

    @Override // Ne.c
    public final void m(Throwable th) {
        for (c cVar : d.c) {
            cVar.m(th);
        }
    }

    @Override // Ne.c
    public final void n(Throwable th, String str, Object... args) {
        h.g(args, "args");
        for (c cVar : d.c) {
            cVar.n(th, str, Arrays.copyOf(args, args.length));
        }
    }

    public final void o(String tag) {
        h.g(tag, "tag");
        c[] cVarArr = d.c;
        int length = cVarArr.length;
        int i3 = 0;
        while (i3 < length) {
            c cVar = cVarArr[i3];
            i3++;
            cVar.f3852a.set(tag);
        }
    }
}
