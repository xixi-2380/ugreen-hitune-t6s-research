package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;

/* JADX INFO: renamed from: androidx.compose.runtime.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0675f implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f10747a;
    public Throwable c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10748b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f10749d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f10750e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInt f10751f = new AtomicInt(0);

    public C0675f(p051dc.a aVar) {
        this.f10747a = aVar;
    }

    @Override // androidx.compose.runtime.U
    public final Object B(Function1 function1, Continuation continuation) {
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        final C0673e c0673e = new C0673e(function1, c2122k);
        synchronized (this.f10748b) {
            Throwable th = this.c;
            if (th != null) {
                c2122k.resumeWith(Result.m708constructorimpl(kotlin.f.a(th)));
            } else {
                boolean zIsEmpty = this.f10749d.isEmpty();
                this.f10749d.add(c0673e);
                if (zIsEmpty) {
                    this.f10751f.set(1);
                }
                c2122k.t(new Function1() { // from class: androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(Throwable th2) {
                        C0675f c0675f = this.this$0;
                        Object obj = c0675f.f10748b;
                        C0673e c0673e2 = c0673e;
                        synchronized (obj) {
                            c0675f.f10749d.remove(c0673e2);
                            if (c0675f.f10749d.isEmpty()) {
                                c0675f.f10751f.set(0);
                            }
                        }
                    }
                });
                if (zIsEmpty) {
                    try {
                        this.f10747a.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.f10748b) {
                            try {
                                if (this.c == null) {
                                    this.c = th2;
                                    ArrayList arrayList = this.f10749d;
                                    int size = arrayList.size();
                                    for (int i3 = 0; i3 < size; i3++) {
                                        ((C0673e) arrayList.get(i3)).f10724b.resumeWith(Result.m708constructorimpl(kotlin.f.a(th2)));
                                    }
                                    this.f10749d.clear();
                                    this.f10751f.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    public final void b(long j) {
        Object objM708constructorimpl;
        synchronized (this.f10748b) {
            try {
                ArrayList arrayList = this.f10749d;
                this.f10749d = this.f10750e;
                this.f10750e = arrayList;
                this.f10751f.set(0);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0673e c0673e = (C0673e) arrayList.get(i3);
                    C2122k c2122k = c0673e.f10724b;
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(c0673e.f10723a.invoke(Long.valueOf(j)));
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    c2122k.resumeWith(objM708constructorimpl);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return G2.a.m(this, obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return G2.a.o(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return G2.a.D(this, gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return G2.a.H(hVar, this);
    }
}
