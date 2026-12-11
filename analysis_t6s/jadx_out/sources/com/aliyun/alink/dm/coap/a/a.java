package com.aliyun.alink.dm.coap.a;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ArrayList<T> f14823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14824b = new Object();

    public a() {
        this.f14823a = null;
        this.f14823a = new ArrayList<>();
    }

    public void a(T t3) {
        com.aliyun.alink.dm.k.a.a("BaseList", "addChain chain=" + t3);
        synchronized (this.f14824b) {
            try {
                if (!this.f14823a.contains(t3)) {
                    this.f14823a.add(t3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(T t3) {
        com.aliyun.alink.dm.k.a.a("BaseList", "removeChain chain=" + t3);
        synchronized (this.f14824b) {
            this.f14823a.remove(t3);
        }
    }

    public void b() {
        synchronized (this.f14824b) {
            this.f14823a.clear();
        }
    }

    public int a() {
        int size;
        synchronized (this.f14824b) {
            size = this.f14823a.size();
        }
        return size;
    }

    public T a(int i3) {
        T t3;
        if (i3 <= -1 || i3 >= a()) {
            return null;
        }
        synchronized (this.f14824b) {
            t3 = this.f14823a.get(i3);
        }
        return t3;
    }
}
