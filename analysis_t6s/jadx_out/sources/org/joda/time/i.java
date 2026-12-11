package org.joda.time;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface i extends Comparable {
    int get(DateTimeFieldType dateTimeFieldType);

    a getChronology();

    b getField(int i3);

    DateTimeFieldType getFieldType(int i3);

    int getValue(int i3);

    boolean isSupported(DateTimeFieldType dateTimeFieldType);

    int size();
}
