package com.github.barteksc.pdfviewer.exception;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PageRenderingException extends Exception {
    private final int page;

    public PageRenderingException(int i3, Throwable th) {
        super(th);
        this.page = i3;
    }

    public int getPage() {
        return this.page;
    }
}
