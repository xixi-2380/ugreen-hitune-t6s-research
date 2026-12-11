package com.squareup.moshi;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26033a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f26034b = new ArrayDeque();
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f26035d;

    public y(z zVar) {
        this.f26035d = zVar;
    }

    public final IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        if (!this.c) {
            this.c = true;
            ArrayDeque arrayDeque = this.f26034b;
            if (arrayDeque.size() != 1 || ((x) arrayDeque.getFirst()).f26031b != null) {
                StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                Iterator itDescendingIterator = arrayDeque.descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    x xVar = (x) itDescendingIterator.next();
                    sb2.append("\nfor ");
                    Type type = xVar.f26030a;
                    String str = xVar.f26031b;
                    sb2.append(type);
                    if (str != null) {
                        sb2.append(' ');
                        sb2.append(str);
                    }
                }
                return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
            }
        }
        return illegalArgumentException;
    }

    public final void b(boolean z10) {
        this.f26034b.removeLast();
        if (this.f26034b.isEmpty()) {
            this.f26035d.f26038b.remove();
            if (z10) {
                synchronized (this.f26035d.c) {
                    try {
                        int size = this.f26033a.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            x xVar = (x) this.f26033a.get(i3);
                            k kVar = (k) this.f26035d.c.put(xVar.c, xVar.f26032d);
                            if (kVar != null) {
                                xVar.f26032d = kVar;
                                this.f26035d.c.put(xVar.c, kVar);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
