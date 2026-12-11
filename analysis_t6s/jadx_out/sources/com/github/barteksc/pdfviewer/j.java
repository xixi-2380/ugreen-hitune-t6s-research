package com.github.barteksc.pdfviewer;

import android.util.Log;
import androidx.appcompat.widget.y1;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f20566b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(l lVar, Object obj, int i3) {
        this.f20565a = i3;
        this.f20566b = lVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20565a) {
            case 0:
                f fVar = this.f20566b.f20573a;
                H3.b bVar = (H3.b) this.c;
                if (fVar.f20523m == PDFView$State.LOADED) {
                    fVar.f20523m = PDFView$State.SHOWN;
                    y1 y1Var = fVar.f20528r;
                    int i3 = fVar.f20519g.c;
                    y1Var.getClass();
                }
                if (!bVar.f2414d) {
                    D1.e eVar = fVar.f20516d;
                    synchronized (eVar.f803e) {
                        eVar.F();
                        ((PriorityQueue) eVar.c).offer(bVar);
                        break;
                    }
                } else {
                    D1.e eVar2 = fVar.f20516d;
                    synchronized (((ArrayList) eVar2.f802d)) {
                        while (((ArrayList) eVar2.f802d).size() >= 8) {
                            try {
                                ((H3.b) ((ArrayList) eVar2.f802d).remove(0)).f2413b.recycle();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        ArrayList arrayList = (ArrayList) eVar2.f802d;
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                arrayList.add(bVar);
                            } else if (((H3.b) it.next()).equals(bVar)) {
                                bVar.f2413b.recycle();
                            }
                        }
                        break;
                    }
                }
                fVar.invalidate();
                return;
            default:
                f fVar2 = this.f20566b.f20573a;
                PageRenderingException pageRenderingException = (PageRenderingException) this.c;
                y1 y1Var2 = fVar2.f20528r;
                pageRenderingException.getPage();
                pageRenderingException.getCause();
                y1Var2.getClass();
                Log.e("f", "Cannot open page " + pageRenderingException.getPage(), pageRenderingException.getCause());
                return;
        }
    }
}
