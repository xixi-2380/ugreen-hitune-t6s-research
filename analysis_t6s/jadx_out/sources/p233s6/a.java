package p233s6;

import F6.b;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f37605a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingDeque f37606b = new LinkedBlockingDeque();

    public void addQueue(Object obj) {
        synchronized (this.f37606b) {
            this.f37606b.add(obj);
        }
    }

    public void cancel(boolean z10) {
        this.f37605a = z10;
    }

    public void clearQueue() {
        synchronized (this.f37606b) {
            this.f37606b.clear();
        }
    }

    public boolean isCanceled() {
        return this.f37605a;
    }

    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f37606b) {
            zIsEmpty = this.f37606b.isEmpty();
        }
        return zIsEmpty;
    }

    public Object peek() {
        Object objPeek;
        synchronized (this.f37606b) {
            objPeek = this.f37606b.peek();
        }
        return objPeek;
    }

    public Object poll() {
        Object objPoll;
        synchronized (this.f37606b) {
            objPoll = this.f37606b.poll();
        }
        return objPoll;
    }

    public void push(Object obj) {
        synchronized (this.f37606b) {
            this.f37606b.push(obj);
        }
    }

    public Object take() {
        try {
            return this.f37606b.take();
        } catch (InterruptedException e10) {
            b.i(e10.getMessage());
            return null;
        }
    }
}
