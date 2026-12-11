package com.ugreen.fitcloudsdk;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Ob.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f28225a;

    public l(HashSet hashSet) {
        this.f28225a = hashSet;
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        Throwable t3 = (Throwable) obj;
        kotlin.jvm.internal.h.g(t3, "t");
        Throwable cause = t3 instanceof UndeliverableException ? t3.getCause() : t3;
        if (cause == null) {
            return;
        }
        boolean z10 = cause instanceof CompositeException;
        HashSet hashSet = this.f28225a;
        if (z10) {
            CompositeException compositeException = (CompositeException) cause;
            int i3 = 0;
            for (Throwable th : compositeException.getExceptions()) {
                if (th == null) {
                    i3++;
                } else {
                    Class<?> cls = th.getClass();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        if (((Class) it.next()).isAssignableFrom(cls)) {
                            return;
                        }
                    }
                }
            }
            if (i3 == compositeException.getExceptions().size()) {
                return;
            }
        } else {
            Class<?> cls2 = cause.getClass();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                if (((Class) it2.next()).isAssignableFrom(cls2)) {
                    return;
                }
            }
        }
        throw new RuntimeException(t3);
    }
}
