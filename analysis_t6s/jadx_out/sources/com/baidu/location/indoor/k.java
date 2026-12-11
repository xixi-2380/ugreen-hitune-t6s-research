package com.baidu.location.indoor;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k<T> extends ArrayList<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17003a;

    public k(int i3) {
        this.f17003a = i3;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t3) {
        synchronized (this) {
            try {
                if (size() == this.f17003a) {
                    remove(0);
                }
                add(size(), t3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        synchronized (this) {
            try {
                if (size() > 3) {
                    int size = size() / 2;
                    while (true) {
                        int i3 = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        remove(0);
                        size = i3;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
