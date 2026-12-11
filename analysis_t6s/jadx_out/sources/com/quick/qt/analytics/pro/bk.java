package com.quick.qt.analytics.pro;

import com.quick.qt.analytics.pro.bk;
import com.quick.qt.analytics.pro.br;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface bk<T extends bk<?, ?>, F extends br> extends Serializable {
    void clear();

    bk<T, F> deepCopy();

    F fieldForId(int i3);

    void read(cj cjVar) throws bq;

    void write(cj cjVar) throws bq;
}
