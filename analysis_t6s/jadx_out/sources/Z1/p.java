package Z1;

import Nb.A;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.w;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.RunnableC1132a;
import com.google.android.exoplayer2.b0;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.K;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements kotlin.reflect.jvm.internal.impl.types.checker.c, Ob.i, p071f2.g, A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile p f6470e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6472b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6473d;

    public /* synthetic */ p(int i3, Object obj, Object obj2) {
        this.f6471a = i3;
        this.c = obj;
        this.f6473d = obj2;
    }

    public static final void b(p pVar) {
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) pVar.f6473d;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                ((p051dc.a) objArr[i10]).invoke();
                i10++;
            } while (i10 < i3);
        }
        dVar.f();
        ((LinkedHashMap) pVar.c).clear();
        pVar.f6472b = false;
    }

    public static final void c(p pVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) pVar.c;
        for (w wVar : linkedHashMap.keySet()) {
            wVar.getClass();
            FocusStateImpl focusStateImpl = (FocusStateImpl) ((LinkedHashMap) AbstractC0716a.F(wVar).c).get(wVar);
            if (focusStateImpl == null) {
                throw new IllegalStateException("committing a node that was not updated in the current transaction");
            }
            wVar.f11098p = focusStateImpl;
        }
        linkedHashMap.clear();
        pVar.f6472b = false;
    }

    public static p e(Context context) {
        if (f6470e == null) {
            synchronized (p.class) {
                try {
                    if (f6470e == null) {
                        f6470e = new p(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6470e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.c
    public boolean a(K c10, K c11) {
        boolean z10 = this.f6472b;
        InterfaceC1961b interfaceC1961b = (InterfaceC1961b) this.c;
        InterfaceC1961b interfaceC1961b2 = (InterfaceC1961b) this.f6473d;
        kotlin.jvm.internal.h.g(c10, "c1");
        kotlin.jvm.internal.h.g(c11, "c2");
        if (c10.equals(c11)) {
            return true;
        }
        InterfaceC1966g interfaceC1966gA = c10.a();
        InterfaceC1966g interfaceC1966gA2 = c11.a();
        if (!(interfaceC1966gA instanceof Q) || !(interfaceC1966gA2 instanceof Q)) {
            return false;
        }
        Gc.b bVar = new Gc.b(interfaceC1961b, interfaceC1961b2);
        return Gc.c.f2327a.d((Q) interfaceC1966gA, (Q) interfaceC1966gA2, z10, bVar);
    }

    public boolean d(com.bumptech.glide.request.c cVar) {
        boolean z10 = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = ((Set) this.c).remove(cVar);
        if (!((HashSet) this.f6473d).remove(cVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            cVar.clear();
        }
        return z10;
    }

    public boolean f(long j) {
        Object obj;
        List list = (List) ((X1.b) this.f6473d).f5600b;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (androidx.compose.ui.input.pointer.n.a(((androidx.compose.ui.input.pointer.q) obj).f11423a, j)) {
                break;
            }
            i3++;
        }
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
        if (qVar != null) {
            return qVar.f11429h;
        }
        return false;
    }

    public void g() {
        if (this.f6472b || ((HashSet) this.f6473d).isEmpty()) {
            return;
        }
        E4.c cVar = (E4.c) this.c;
        com.bumptech.glide.load.engine.m mVar = (com.bumptech.glide.load.engine.m) cVar.c;
        boolean z10 = false;
        cVar.f1245a = ((ConnectivityManager) mVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) mVar.get()).registerDefaultNetworkCallback((o) cVar.f1247d);
            z10 = true;
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e10);
            }
        }
        this.f6472b = z10;
    }

    @Override // p071f2.g
    public Object get() {
        if (this.f6472b) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection(com.bumptech.glide.d.c0("Glide registry"));
        this.f6472b = true;
        try {
            return p000a.b.z((com.bumptech.glide.b) this.c, (ArrayList) this.f6473d);
        } finally {
            this.f6472b = false;
            Trace.endSection();
        }
    }

    public void h() {
        RunnableC1132a runnableC1132a = (RunnableC1132a) this.f6473d;
        Context context = (Context) this.c;
        if (this.f6472b) {
            context.unregisterReceiver(runnableC1132a);
            this.f6472b = false;
        }
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        if (this.f6472b) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            ((A) this.c).onError(th);
        }
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        A a2 = (A) this.c;
        try {
            ((com.ugreen.unisdk.h6magic.custom.ota.e) this.f6473d).accept(bVar);
            a2.onSubscribe(bVar);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            this.f6472b = true;
            bVar.dispose();
            EmptyDisposable.error(th, a2);
        }
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        if (this.f6472b) {
            return;
        }
        ((A) this.c).onSuccess(obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    @Override // Ob.i
    public boolean test(Object obj) {
        int iKeyAt;
        p126j6.c result = (p126j6.c) obj;
        kotlin.jvm.internal.h.g(result, "result");
        p019b6.d dVar = result.f33455a;
        SparseArray sparseArrayB = result.f33458e.b();
        if (sparseArrayB == null) {
            iKeyAt = 0;
        } else {
            if (sparseArrayB.size() <= 0) {
                sparseArrayB = null;
            }
            if (sparseArrayB != null) {
                iKeyAt = sparseArrayB.keyAt(0);
            } else {
                iKeyAt = 0;
            }
        }
        String strA = this.f6472b ? dVar.a(false) : null;
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(((M8.j) this.c).f3443i);
        bVar.e("Found device address:%s name:%s companyId：%#x rssi:%d", dVar.f13884a.getAddress(), strA, Integer.valueOf(iKeyAt), Integer.valueOf(result.f33456b));
        return kotlin.jvm.internal.h.b(dVar.f13884a.getAddress(), ((p019b6.d) this.f6473d).f13884a.getAddress());
    }

    public String toString() {
        switch (this.f6471a) {
            case 4:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(super.toString());
                sb2.append("{numRequests=");
                sb2.append(((Set) this.c).size());
                sb2.append(", isPaused=");
                return AbstractC1141j.q(sb2, this.f6472b, "}");
            case 9:
                StringBuilder sb3 = new StringBuilder("[uuid='");
                sb3.append(e6.b.d((UUID) this.c));
                return androidx.compose.foundation.text.o.t(sb3, this.f6472b ? "', hexValue=".concat(e6.b.a((byte[]) this.f6473d)) : "'", ']');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p(Object obj, int i3, Object obj2, boolean z10) {
        this.f6471a = i3;
        this.f6472b = z10;
        this.c = obj;
        this.f6473d = obj2;
    }

    public p(int i3) {
        this.f6471a = i3;
        switch (i3) {
            case 4:
                this.c = Collections.newSetFromMap(new WeakHashMap());
                this.f6473d = new HashSet();
                break;
            case 5:
                this.c = new LinkedHashMap();
                this.f6473d = new androidx.compose.runtime.collection.d(new p051dc.a[16]);
                break;
        }
    }

    public p(Context context, Handler handler, b0 b0Var) {
        this.f6471a = 8;
        this.c = context.getApplicationContext();
        this.f6473d = new RunnableC1132a(this, handler, b0Var);
    }

    public p(Context context) {
        this.f6471a = 0;
        this.f6473d = new HashSet();
        this.c = new E4.c(new com.bumptech.glide.load.engine.m(new S1.b(context, false)), new n(this));
    }

    public p(com.bumptech.glide.b bVar, ArrayList arrayList, kotlin.reflect.full.a aVar) {
        this.f6471a = 7;
        this.c = bVar;
        this.f6473d = arrayList;
    }

    public p(UUID uuid, byte[] bArr, boolean z10) {
        this.f6471a = 9;
        this.c = uuid;
        this.f6473d = bArr;
        this.f6472b = z10;
    }
}
