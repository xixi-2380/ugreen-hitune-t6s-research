package com.google.common.base;

import com.google.common.collect.C1223h3;
import com.google.common.collect.N3;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21522b;
    public Object c;

    public k(l lVar) {
        this.f21521a = 0;
        this.c = lVar;
        this.f21522b = lVar.f21523a.iterator();
    }

    public kotlin.reflect.jvm.internal.impl.protobuf.w a() {
        kotlin.reflect.jvm.internal.impl.protobuf.w wVar;
        Stack stack = (Stack) this.f21522b;
        kotlin.reflect.jvm.internal.impl.protobuf.w wVar2 = (kotlin.reflect.jvm.internal.impl.protobuf.w) this.c;
        if (wVar2 == null) {
            throw new NoSuchElementException();
        }
        while (!stack.isEmpty()) {
            AbstractC1998d abstractC1998d = ((kotlin.reflect.jvm.internal.impl.protobuf.D) stack.pop()).f34487d;
            while (abstractC1998d instanceof kotlin.reflect.jvm.internal.impl.protobuf.D) {
                kotlin.reflect.jvm.internal.impl.protobuf.D d10 = (kotlin.reflect.jvm.internal.impl.protobuf.D) abstractC1998d;
                stack.push(d10);
                abstractC1998d = d10.c;
            }
            kotlin.reflect.jvm.internal.impl.protobuf.w wVar3 = (kotlin.reflect.jvm.internal.impl.protobuf.w) abstractC1998d;
            if (wVar3.f34549b.length != 0) {
                wVar = wVar3;
                this.c = wVar;
                return wVar2;
            }
        }
        wVar = null;
        this.c = wVar;
        return wVar2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f21521a) {
            case 0:
                return ((Iterator) this.f21522b).hasNext();
            case 1:
                return ((Iterator) this.f21522b).hasNext();
            default:
                return ((kotlin.reflect.jvm.internal.impl.protobuf.w) this.c) != null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f21521a) {
            case 0:
                return ((l) this.c).f21524b.convert(((Iterator) this.f21522b).next());
            case 1:
                return new C1223h3((Map.Entry) ((Iterator) this.f21522b).next(), 1);
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f21521a) {
            case 0:
                ((Iterator) this.f21522b).remove();
                return;
            case 1:
                ((Iterator) this.f21522b).remove();
                ((N3) this.c).c();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public k(N3 n6, Iterator it) {
        this.f21521a = 1;
        this.f21522b = it;
        this.c = n6;
    }

    public k(AbstractC1998d abstractC1998d) {
        this.f21521a = 2;
        this.f21522b = new Stack();
        while (abstractC1998d instanceof kotlin.reflect.jvm.internal.impl.protobuf.D) {
            kotlin.reflect.jvm.internal.impl.protobuf.D d10 = (kotlin.reflect.jvm.internal.impl.protobuf.D) abstractC1998d;
            ((Stack) this.f21522b).push(d10);
            abstractC1998d = d10.c;
        }
        this.c = (kotlin.reflect.jvm.internal.impl.protobuf.w) abstractC1998d;
    }
}
