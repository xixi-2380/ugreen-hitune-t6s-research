package com.jieli.jl_rcsp.task;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface ITask {
    void cancel(byte b10);

    boolean isRun();

    void setListener(TaskListener taskListener);

    void start();
}
