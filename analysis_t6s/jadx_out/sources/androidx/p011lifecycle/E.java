package androidx.p011lifecycle;

import J5.b;
import android.os.Looper;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import p189p.a;
import p189p.c;
import p189p.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC0960s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13146b = true;
    public a c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lifecycle$State f13147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f13148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f13152i;
    public final U0 j;

    public E(C c) {
        Lifecycle$State lifecycle$State = Lifecycle$State.INITIALIZED;
        this.f13147d = lifecycle$State;
        this.f13152i = new ArrayList();
        this.f13148e = new WeakReference(c);
        this.j = AbstractC2086k.c(lifecycle$State);
    }

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final void a(B observer) {
        InterfaceC0966y bVar;
        C c;
        h.g(observer, "observer");
        e("addObserver");
        Lifecycle$State lifecycle$State = this.f13147d;
        Lifecycle$State initialState = Lifecycle$State.DESTROYED;
        if (lifecycle$State != initialState) {
            initialState = Lifecycle$State.INITIALIZED;
        }
        h.g(initialState, "initialState");
        D d10 = new D();
        HashMap map = F.f13153a;
        boolean z10 = observer instanceof InterfaceC0966y;
        boolean z11 = observer instanceof InterfaceC0949g;
        if (z10 && z11) {
            bVar = new b((InterfaceC0949g) observer, (InterfaceC0966y) observer);
        } else if (z11) {
            bVar = new b((InterfaceC0949g) observer, (InterfaceC0966y) null);
        } else if (z10) {
            bVar = (InterfaceC0966y) observer;
        } else {
            Class<?> cls = observer.getClass();
            int i3 = 2;
            if (F.b(cls) == 2) {
                Object obj = F.f13154b.get(cls);
                h.d(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    F.a((Constructor) list.get(0), observer);
                    throw null;
                }
                int size = list.size();
                InterfaceC0955m[] interfaceC0955mArr = new InterfaceC0955m[size];
                if (size > 0) {
                    F.a((Constructor) list.get(0), observer);
                    throw null;
                }
                bVar = new androidx.p012savedstate.b(interfaceC0955mArr, i3);
            } else {
                bVar = new b(observer);
            }
        }
        d10.f13145b = bVar;
        d10.f13144a = initialState;
        if (((D) this.c.b(observer, d10)) == null && (c = (C) this.f13148e.get()) != null) {
            boolean z12 = this.f13149f != 0 || this.f13150g;
            Lifecycle$State lifecycle$StateD = d(observer);
            this.f13149f++;
            while (d10.f13144a.compareTo(lifecycle$StateD) < 0 && this.c.f36938e.containsKey(observer)) {
                Lifecycle$State lifecycle$State2 = d10.f13144a;
                ArrayList arrayList = this.f13152i;
                arrayList.add(lifecycle$State2);
                C0959q c0959q = Lifecycle$Event.Companion;
                Lifecycle$State lifecycle$State3 = d10.f13144a;
                c0959q.getClass();
                Lifecycle$Event lifecycle$EventB = C0959q.b(lifecycle$State3);
                if (lifecycle$EventB == null) {
                    throw new IllegalStateException("no event up from " + d10.f13144a);
                }
                d10.a(c, lifecycle$EventB);
                arrayList.remove(arrayList.size() - 1);
                lifecycle$StateD = d(observer);
            }
            if (!z12) {
                i();
            }
            this.f13149f--;
        }
    }

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final Lifecycle$State b() {
        return this.f13147d;
    }

    @Override // androidx.p011lifecycle.AbstractC0960s
    public final void c(B observer) {
        h.g(observer, "observer");
        e("removeObserver");
        this.c.d(observer);
    }

    public final Lifecycle$State d(B b10) {
        D d10;
        HashMap map = this.c.f36938e;
        c cVar = map.containsKey(b10) ? ((c) map.get(b10)).f36943d : null;
        Lifecycle$State lifecycle$State = (cVar == null || (d10 = (D) cVar.f36942b) == null) ? null : d10.f13144a;
        ArrayList arrayList = this.f13152i;
        Lifecycle$State lifecycle$State2 = arrayList.isEmpty() ? null : (Lifecycle$State) AbstractC1141j.k(1, arrayList);
        Lifecycle$State state1 = this.f13147d;
        h.g(state1, "state1");
        if (lifecycle$State == null || lifecycle$State.compareTo(state1) >= 0) {
            lifecycle$State = state1;
        }
        return (lifecycle$State2 == null || lifecycle$State2.compareTo(lifecycle$State) >= 0) ? lifecycle$State : lifecycle$State2;
    }

    public final void e(String str) {
        if (this.f13146b) {
            p179o.a.h0().f36201d.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(o.C("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void f(Lifecycle$Event event) {
        h.g(event, "event");
        e("handleLifecycleEvent");
        g(event.getTargetState());
    }

    public final void g(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.f13147d;
        if (lifecycle$State2 == lifecycle$State) {
            return;
        }
        if (lifecycle$State2 == Lifecycle$State.INITIALIZED && lifecycle$State == Lifecycle$State.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + lifecycle$State + ", but was " + this.f13147d + " in component " + this.f13148e.get()).toString());
        }
        this.f13147d = lifecycle$State;
        if (this.f13150g || this.f13149f != 0) {
            this.f13151h = true;
            return;
        }
        this.f13150g = true;
        i();
        this.f13150g = false;
        if (this.f13147d == Lifecycle$State.DESTROYED) {
            this.c = new a();
        }
    }

    public final void h(Lifecycle$State state) {
        h.g(state, "state");
        e("setCurrentState");
        g(state);
    }

    public final void i() {
        C c = (C) this.f13148e.get();
        if (c == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            a aVar = this.c;
            if (aVar.f36948d != 0) {
                c cVar = aVar.f36946a;
                h.d(cVar);
                Lifecycle$State lifecycle$State = ((D) cVar.f36942b).f13144a;
                c cVar2 = this.c.f36947b;
                h.d(cVar2);
                Lifecycle$State lifecycle$State2 = ((D) cVar2.f36942b).f13144a;
                if (lifecycle$State == lifecycle$State2 && this.f13147d == lifecycle$State2) {
                    break;
                }
                this.f13151h = false;
                Lifecycle$State lifecycle$State3 = this.f13147d;
                c cVar3 = this.c.f36946a;
                h.d(cVar3);
                int iCompareTo = lifecycle$State3.compareTo(((D) cVar3.f36942b).f13144a);
                ArrayList arrayList = this.f13152i;
                if (iCompareTo < 0) {
                    a aVar2 = this.c;
                    p189p.b bVar = new p189p.b(aVar2.f36947b, aVar2.f36946a, 1);
                    aVar2.c.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f13151h) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        h.f(entry, "next()");
                        B b10 = (B) entry.getKey();
                        D d10 = (D) entry.getValue();
                        while (d10.f13144a.compareTo(this.f13147d) > 0 && !this.f13151h && this.c.f36938e.containsKey(b10)) {
                            C0959q c0959q = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State4 = d10.f13144a;
                            c0959q.getClass();
                            Lifecycle$Event lifecycle$EventA = C0959q.a(lifecycle$State4);
                            if (lifecycle$EventA == null) {
                                throw new IllegalStateException("no event down from " + d10.f13144a);
                            }
                            arrayList.add(lifecycle$EventA.getTargetState());
                            d10.a(c, lifecycle$EventA);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                c cVar4 = this.c.f36947b;
                if (!this.f13151h && cVar4 != null && this.f13147d.compareTo(((D) cVar4.f36942b).f13144a) > 0) {
                    a aVar3 = this.c;
                    aVar3.getClass();
                    d dVar = new d(aVar3);
                    aVar3.c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f13151h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        B b11 = (B) entry2.getKey();
                        D d11 = (D) entry2.getValue();
                        while (d11.f13144a.compareTo(this.f13147d) < 0 && !this.f13151h && this.c.f36938e.containsKey(b11)) {
                            arrayList.add(d11.f13144a);
                            C0959q c0959q2 = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State5 = d11.f13144a;
                            c0959q2.getClass();
                            Lifecycle$Event lifecycle$EventB = C0959q.b(lifecycle$State5);
                            if (lifecycle$EventB == null) {
                                throw new IllegalStateException("no event up from " + d11.f13144a);
                            }
                            d11.a(c, lifecycle$EventB);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f13151h = false;
        this.j.k(this.f13147d);
    }
}
