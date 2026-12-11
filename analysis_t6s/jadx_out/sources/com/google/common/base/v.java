package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends AbstractC1157a {
    public final Iterator c;

    public v(com.bumptech.glide.load.engine.q qVar) {
        Iterator it = qVar.f19466b.iterator();
        it.getClass();
        this.c = it;
    }

    @Override // com.google.common.base.AbstractC1157a
    public final Object a() {
        Optional optional;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f21510a = AbstractIterator$State.DONE;
                return null;
            }
            optional = (Optional) it.next();
        } while (!optional.isPresent());
        return optional.get();
    }
}
