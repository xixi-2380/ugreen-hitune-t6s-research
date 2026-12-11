package org.apache.commons.lang3.text;

import java.io.Writer;
import org.apache.commons.text.TextStringBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36445b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f36444a = i3;
        this.f36445b = obj;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i3 = this.f36444a;
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        int i3 = this.f36444a;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) {
        switch (this.f36444a) {
            case 0:
                ((StrBuilder) this.f36445b).append(cArr);
                break;
            case 1:
                ((org.apache.commons.text.StrBuilder) this.f36445b).append(cArr);
                break;
            default:
                ((TextStringBuilder) this.f36445b).append(cArr);
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i3, int i10) {
        switch (this.f36444a) {
            case 0:
                ((StrBuilder) this.f36445b).append(cArr, i3, i10);
                break;
            case 1:
                ((org.apache.commons.text.StrBuilder) this.f36445b).append(cArr, i3, i10);
                break;
            default:
                ((TextStringBuilder) this.f36445b).append(cArr, i3, i10);
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(int i3) {
        switch (this.f36444a) {
            case 0:
                ((StrBuilder) this.f36445b).append((char) i3);
                break;
            case 1:
                ((org.apache.commons.text.StrBuilder) this.f36445b).append((char) i3);
                break;
            default:
                ((TextStringBuilder) this.f36445b).append((char) i3);
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(String str) {
        switch (this.f36444a) {
            case 0:
                ((StrBuilder) this.f36445b).append(str);
                break;
            case 1:
                ((org.apache.commons.text.StrBuilder) this.f36445b).append(str);
                break;
            default:
                ((TextStringBuilder) this.f36445b).append(str);
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(String str, int i3, int i10) {
        switch (this.f36444a) {
            case 0:
                ((StrBuilder) this.f36445b).append(str, i3, i10);
                break;
            case 1:
                ((org.apache.commons.text.StrBuilder) this.f36445b).append(str, i3, i10);
                break;
            default:
                ((TextStringBuilder) this.f36445b).append(str, i3, i10);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }
}
