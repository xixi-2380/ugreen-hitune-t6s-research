package com.google.common.cache;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends AbstractQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1176o f21608b;

    public r(int i3) {
        this.f21607a = i3;
        switch (i3) {
            case 1:
                C1177p c1177p = new C1177p(1);
                c1177p.f21605b = c1177p;
                c1177p.c = c1177p;
                this.f21608b = c1177p;
                break;
            default:
                C1177p c1177p2 = new C1177p(0);
                c1177p2.f21605b = c1177p2;
                c1177p2.c = c1177p2;
                this.f21608b = c1177p2;
                break;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i3 = this.f21607a;
        AbstractC1176o abstractC1176o = this.f21608b;
        switch (i3) {
            case 0:
                C1177p c1177p = (C1177p) abstractC1176o;
                S s10 = c1177p.f21605b;
                while (s10 != c1177p) {
                    S nextInAccessQueue = s10.getNextInAccessQueue();
                    Logger logger = M.f21555v;
                    LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                    s10.setNextInAccessQueue(localCache$NullEntry);
                    s10.setPreviousInAccessQueue(localCache$NullEntry);
                    s10 = nextInAccessQueue;
                }
                c1177p.f21605b = c1177p;
                c1177p.c = c1177p;
                break;
            default:
                C1177p c1177p2 = (C1177p) abstractC1176o;
                S s11 = c1177p2.f21605b;
                while (s11 != c1177p2) {
                    S nextInWriteQueue = s11.getNextInWriteQueue();
                    Logger logger2 = M.f21555v;
                    LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                    s11.setNextInWriteQueue(localCache$NullEntry2);
                    s11.setPreviousInWriteQueue(localCache$NullEntry2);
                    s11 = nextInWriteQueue;
                }
                c1177p2.f21605b = c1177p2;
                c1177p2.c = c1177p2;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f21607a) {
            case 0:
                return ((S) obj).getNextInAccessQueue() != LocalCache$NullEntry.INSTANCE;
            default:
                return ((S) obj).getNextInWriteQueue() != LocalCache$NullEntry.INSTANCE;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f21607a) {
            case 0:
                C1177p c1177p = (C1177p) this.f21608b;
                return c1177p.f21605b == c1177p;
            default:
                C1177p c1177p2 = (C1177p) this.f21608b;
                return c1177p2.f21605b == c1177p2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f21607a) {
            case 0:
                C1177p c1177p = (C1177p) this.f21608b;
                S s10 = c1177p.f21605b;
                if (s10 == c1177p) {
                    s10 = null;
                }
                return new C1178q(this, s10, 0);
            default:
                C1177p c1177p2 = (C1177p) this.f21608b;
                S s11 = c1177p2.f21605b;
                if (s11 == c1177p2) {
                    s11 = null;
                }
                return new C1178q(this, s11, 1);
        }
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        int i3 = this.f21607a;
        AbstractC1176o abstractC1176o = this.f21608b;
        switch (i3) {
            case 0:
                S s10 = (S) obj;
                S previousInAccessQueue = s10.getPreviousInAccessQueue();
                S nextInAccessQueue = s10.getNextInAccessQueue();
                Logger logger = M.f21555v;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                C1177p c1177p = (C1177p) abstractC1176o;
                S s11 = c1177p.c;
                s11.setNextInAccessQueue(s10);
                s10.setPreviousInAccessQueue(s11);
                s10.setNextInAccessQueue(c1177p);
                c1177p.c = s10;
                break;
            default:
                S s12 = (S) obj;
                S previousInWriteQueue = s12.getPreviousInWriteQueue();
                S nextInWriteQueue = s12.getNextInWriteQueue();
                Logger logger2 = M.f21555v;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                C1177p c1177p2 = (C1177p) abstractC1176o;
                S s13 = c1177p2.c;
                s13.setNextInWriteQueue(s12);
                s12.setPreviousInWriteQueue(s13);
                s12.setNextInWriteQueue(c1177p2);
                c1177p2.c = s12;
                break;
        }
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        switch (this.f21607a) {
            case 0:
                C1177p c1177p = (C1177p) this.f21608b;
                S s10 = c1177p.f21605b;
                if (s10 == c1177p) {
                    return null;
                }
                return s10;
            default:
                C1177p c1177p2 = (C1177p) this.f21608b;
                S s11 = c1177p2.f21605b;
                if (s11 == c1177p2) {
                    return null;
                }
                return s11;
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        switch (this.f21607a) {
            case 0:
                C1177p c1177p = (C1177p) this.f21608b;
                S s10 = c1177p.f21605b;
                if (s10 == c1177p) {
                    return null;
                }
                remove(s10);
                return s10;
            default:
                C1177p c1177p2 = (C1177p) this.f21608b;
                S s11 = c1177p2.f21605b;
                if (s11 == c1177p2) {
                    return null;
                }
                remove(s11);
                return s11;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f21607a) {
            case 0:
                S s10 = (S) obj;
                S previousInAccessQueue = s10.getPreviousInAccessQueue();
                S nextInAccessQueue = s10.getNextInAccessQueue();
                Logger logger = M.f21555v;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                s10.setNextInAccessQueue(localCache$NullEntry);
                s10.setPreviousInAccessQueue(localCache$NullEntry);
                return nextInAccessQueue != localCache$NullEntry;
            default:
                S s11 = (S) obj;
                S previousInWriteQueue = s11.getPreviousInWriteQueue();
                S nextInWriteQueue = s11.getNextInWriteQueue();
                Logger logger2 = M.f21555v;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                s11.setNextInWriteQueue(localCache$NullEntry2);
                s11.setPreviousInWriteQueue(localCache$NullEntry2);
                return nextInWriteQueue != localCache$NullEntry2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f21607a) {
            case 0:
                C1177p c1177p = (C1177p) this.f21608b;
                int i3 = 0;
                for (S nextInAccessQueue = c1177p.f21605b; nextInAccessQueue != c1177p; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                    i3++;
                }
                return i3;
            default:
                C1177p c1177p2 = (C1177p) this.f21608b;
                int i10 = 0;
                for (S nextInWriteQueue = c1177p2.f21605b; nextInWriteQueue != c1177p2; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                    i10++;
                }
                return i10;
        }
    }
}
