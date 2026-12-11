package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Synchronized$SynchronizedObject implements Serializable {
    private static final long serialVersionUID = 0;
    final Object delegate;
    final Object mutex;

    public Synchronized$SynchronizedObject(Object obj, Object obj2) {
        obj.getClass();
        this.delegate = obj;
        this.mutex = obj2 == null ? this : obj2;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        synchronized (this.mutex) {
            objectOutputStream.defaultWriteObject();
        }
    }

    public Object delegate() {
        return this.delegate;
    }

    public String toString() {
        String string;
        synchronized (this.mutex) {
            string = this.delegate.toString();
        }
        return string;
    }
}
