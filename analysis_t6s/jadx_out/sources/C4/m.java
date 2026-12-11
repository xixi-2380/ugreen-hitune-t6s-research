package C4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f611b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f615g;

    public m(Looper looper, A a2, k kVar) {
        this(new CopyOnWriteArraySet(), looper, a2, kVar);
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f614f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        C c = this.f611b;
        if (!c.f565a.hasMessages(0)) {
            c.getClass();
            B b10 = C.b();
            Message messageObtainMessage = c.f565a.obtainMessage(0);
            b10.f563a = messageObtainMessage;
            Handler handler = c.f565a;
            messageObtainMessage.getClass();
            handler.sendMessageAtFrontOfQueue(messageObtainMessage);
            b10.a();
        }
        ArrayDeque arrayDeque2 = this.f613e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void b(int i3, j jVar) {
        this.f614f.add(new h(new CopyOnWriteArraySet(this.f612d), i3, jVar, 0));
    }

    public final void c() {
        CopyOnWriteArraySet<l> copyOnWriteArraySet = this.f612d;
        for (l lVar : copyOnWriteArraySet) {
            lVar.f609d = true;
            if (lVar.c) {
                this.c.a(lVar.f607a, lVar.f608b.f());
            }
        }
        copyOnWriteArraySet.clear();
        this.f615g = true;
    }

    public m(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, A a2, k kVar) {
        this.f610a = a2;
        this.f612d = copyOnWriteArraySet;
        this.c = kVar;
        this.f613e = new ArrayDeque();
        this.f614f = new ArrayDeque();
        this.f611b = a2.a(looper, new i(this, 0));
    }
}
