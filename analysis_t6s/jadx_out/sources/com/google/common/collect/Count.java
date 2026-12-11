package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Count implements Serializable {
    private int value;

    public Count(int i3) {
        this.value = i3;
    }

    public void add(int i3) {
        this.value += i3;
    }

    public int addAndGet(int i3) {
        int i10 = this.value + i3;
        this.value = i10;
        return i10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Count) && ((Count) obj).value == this.value;
    }

    public int get() {
        return this.value;
    }

    public int getAndSet(int i3) {
        int i10 = this.value;
        this.value = i3;
        return i10;
    }

    public int hashCode() {
        return this.value;
    }

    public void set(int i3) {
        this.value = i3;
    }

    public String toString() {
        return Integer.toString(this.value);
    }
}
