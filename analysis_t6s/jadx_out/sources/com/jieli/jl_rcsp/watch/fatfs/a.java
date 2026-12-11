package com.jieli.jl_rcsp.watch.fatfs;

import Nb.p;
import Nb.q;
import Ne.d;
import Ob.f;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.p0;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.ugreen.common.dialog.BaseDialogFragment;
import com.ugreen.common.dialog.g;
import com.ugreen.common.dialog.i;
import com.ugreen.common.dialog.j;
import j8.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p000a.b;
import p137k8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements OnFatFsOpResultListener, p0, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23549b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f23548a = i3;
        this.f23549b = obj;
        this.c = obj2;
    }

    @Override // androidx.fragment.app.p0
    public void a(String str, Bundle bundle) {
        com.ugreen.common.dialog.a aVar = (com.ugreen.common.dialog.a) this.f23549b;
        BaseDialogFragment.a aVar2 = (BaseDialogFragment.a) this.c;
        h.g(str, "<unused var>");
        Object gVar = (j) b.G(bundle, "KEY_ACTION", j.class);
        if (gVar == null) {
            gVar = new g();
        }
        aVar.invoke(gVar);
        if ((gVar instanceof com.ugreen.common.dialog.h) || (gVar instanceof i) || !aVar2.isAdded()) {
            return;
        }
        AbstractC0924k0 parentFragmentManager = aVar2.getParentFragmentManager();
        parentFragmentManager.getClass();
        C0903a c0903a = new C0903a(parentFragmentManager);
        c0903a.o(aVar2);
        c0903a.j(true, true);
    }

    @Override // Nb.q
    public void o(p pVar) {
        switch (this.f23548a) {
            case 2:
                j8.a this$0 = (j8.a) this.f23549b;
                z zVar = (z) this.c;
                h.g(this$0, "this$0");
                try {
                    this$0.b(pVar, zVar);
                } catch (Throwable th) {
                    pVar.tryOnError(th);
                    d.f3853a.c(th, "QueueOperation terminated with an unexpected exception", new Object[0]);
                    return;
                }
                break;
            default:
                final j8.a operation = (j8.a) this.f23549b;
                final c cVar = (c) this.c;
                h.g(operation, "$operation");
                final p137k8.a aVar = new p137k8.a(operation, pVar);
                pVar.setCancellable(new f() { // from class: k8.b
                    @Override // Ob.f
                    public final void cancel() {
                        boolean zRemove;
                        a operation2 = operation;
                        h.g(operation2, "$operation");
                        com.ugreen.unisdk.h6magic.utlis.f fVar = cVar.c;
                        fVar.getClass();
                        PriorityBlockingQueue priorityBlockingQueue = (PriorityBlockingQueue) fVar.f29946b;
                        Iterator it = priorityBlockingQueue.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zRemove = false;
                                break;
                            }
                            a aVar2 = (a) it.next();
                            if (aVar2 == aVar) {
                                zRemove = priorityBlockingQueue.remove(aVar2);
                                break;
                            }
                        }
                        if (zRemove) {
                            Ne.b bVar = d.f3853a;
                            bVar.o("Fc#Operation");
                            bVar.b("REMOVED  %s(%d)", operation2.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation2)));
                        }
                    }
                });
                Ne.b bVar = d.f3853a;
                bVar.o("Fc#Operation");
                bVar.b("QUEUED  %s(%d)", operation.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation)));
                com.ugreen.unisdk.h6magic.utlis.f fVar = cVar.c;
                fVar.getClass();
                ((PriorityBlockingQueue) fVar.f29946b).add(aVar);
                break;
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
    public void onResult(Object obj) {
        ((FatFsWatch) this.f23549b).a((OnWatchOpCallback) this.c, (ArrayList) obj);
    }
}
