package io.reactivex.rxjava3.internal.util;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum ListAddBiConsumer implements Ob.c {
    INSTANCE;

    public static <T> Ob.c instance() {
        return INSTANCE;
    }

    @Override // Ob.c
    public List apply(List list, Object obj) {
        list.add(obj);
        return list;
    }
}
