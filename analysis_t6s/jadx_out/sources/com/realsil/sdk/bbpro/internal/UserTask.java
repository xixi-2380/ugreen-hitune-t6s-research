package com.realsil.sdk.bbpro.internal;

import F6.b;
import java.util.Locale;
import java.util.UUID;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UserTask implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25551b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public UUID f25553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f25557i;
    public byte j;

    public UserTask(int i3) {
        this(i3, UUID.randomUUID());
    }

    public void cancel() {
        this.f25554f = true;
    }

    public String getName() {
        return this.f25553e.toString();
    }

    public int getOpcode() {
        return this.f25552d;
    }

    public byte getTaskStatus() {
        return this.j;
    }

    public UUID getUuid() {
        return this.f25553e;
    }

    public boolean isLastAction() {
        return this.f25556h;
    }

    public boolean isProcessing() {
        return this.f25555g;
    }

    public void notifyTaskUpdate(byte b10) {
        synchronized (this.f25557i) {
            this.f25555g = false;
            this.j = b10;
            this.f25557i.notifyAll();
            b.j("task " + getName() + " update", this.c);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        b.j("task:" + getName() + " is running", this.f25551b);
        this.f25554f = false;
    }

    public void startSubTask(boolean z10) {
        this.f25555g = true;
        this.f25556h = z10;
        b.j("task " + getName() + " start", this.f25551b);
    }

    public void stopSubTask() {
        this.f25555g = false;
        b.j("task " + getName() + " stop", this.f25551b);
    }

    public void waitTaskComplete() {
        waitTaskComplete(3000L);
    }

    public UserTask(int i3, UUID uuid) {
        this.f25550a = a.c;
        this.f25551b = a.f37125d;
        this.c = false;
        this.f25554f = true;
        this.f25555g = false;
        this.f25556h = false;
        this.f25557i = new Object();
        this.j = (byte) 0;
        this.f25552d = i3;
        this.f25553e = uuid;
    }

    public void waitTaskComplete(long j) {
        synchronized (this.f25557i) {
            if (this.f25555g) {
                boolean z10 = this.c;
                Locale locale = Locale.US;
                b.j("task " + getName() + " wait " + j + " ms", z10);
                try {
                    this.f25557i.wait(j);
                } catch (InterruptedException unused) {
                }
                b.j("task " + getName() + " resume(" + this.f25555g + ")", this.c);
            } else {
                b.j("task not processing", this.f25551b);
            }
        }
    }
}
