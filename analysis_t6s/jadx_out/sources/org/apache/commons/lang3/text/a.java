package org.apache.commons.lang3.text;

import java.io.Reader;
import org.apache.commons.text.TextStringBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36441b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36442d;

    public /* synthetic */ a(Object obj, int i3) {
        this.f36440a = i3;
        this.f36442d = obj;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i3 = this.f36440a;
    }

    @Override // java.io.Reader
    public final void mark(int i3) {
        switch (this.f36440a) {
            case 0:
                this.c = this.f36441b;
                break;
            case 1:
                this.c = this.f36441b;
                break;
            default:
                this.f36441b = this.c;
                break;
        }
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        switch (this.f36440a) {
        }
        return true;
    }

    @Override // java.io.Reader
    public final int read() {
        switch (this.f36440a) {
            case 0:
                if (!ready()) {
                    return -1;
                }
                StrBuilder strBuilder = (StrBuilder) this.f36442d;
                int i3 = this.f36441b;
                this.f36441b = i3 + 1;
                return strBuilder.charAt(i3);
            case 1:
                if (!ready()) {
                    return -1;
                }
                org.apache.commons.text.StrBuilder strBuilder2 = (org.apache.commons.text.StrBuilder) this.f36442d;
                int i10 = this.f36441b;
                this.f36441b = i10 + 1;
                return strBuilder2.charAt(i10);
            default:
                if (!ready()) {
                    return -1;
                }
                TextStringBuilder textStringBuilder = (TextStringBuilder) this.f36442d;
                int i11 = this.c;
                this.c = i11 + 1;
                return textStringBuilder.charAt(i11);
        }
    }

    @Override // java.io.Reader
    public final boolean ready() {
        switch (this.f36440a) {
            case 0:
                return this.f36441b < ((StrBuilder) this.f36442d).size();
            case 1:
                return this.f36441b < ((org.apache.commons.text.StrBuilder) this.f36442d).size();
            default:
                return this.c < ((TextStringBuilder) this.f36442d).size();
        }
    }

    @Override // java.io.Reader
    public final void reset() {
        switch (this.f36440a) {
            case 0:
                this.f36441b = this.c;
                break;
            case 1:
                this.f36441b = this.c;
                break;
            default:
                this.c = this.f36441b;
                break;
        }
    }

    @Override // java.io.Reader
    public final long skip(long j) {
        switch (this.f36440a) {
            case 0:
                long j2 = ((long) this.f36441b) + j;
                StrBuilder strBuilder = (StrBuilder) this.f36442d;
                if (j2 > strBuilder.size()) {
                    j = strBuilder.size() - this.f36441b;
                }
                if (j < 0) {
                    return 0L;
                }
                this.f36441b = (int) (((long) this.f36441b) + j);
                return j;
            case 1:
                long j3 = ((long) this.f36441b) + j;
                org.apache.commons.text.StrBuilder strBuilder2 = (org.apache.commons.text.StrBuilder) this.f36442d;
                if (j3 > strBuilder2.size()) {
                    j = strBuilder2.size() - this.f36441b;
                }
                if (j < 0) {
                    return 0L;
                }
                this.f36441b = (int) (((long) this.f36441b) + j);
                return j;
            default:
                long j9 = ((long) this.c) + j;
                TextStringBuilder textStringBuilder = (TextStringBuilder) this.f36442d;
                if (j9 > textStringBuilder.size()) {
                    j = textStringBuilder.size() - this.c;
                }
                if (j < 0) {
                    return 0L;
                }
                this.c = (int) (((long) this.c) + j);
                return j;
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i3, int i10) {
        int i11;
        int i12;
        int i13;
        switch (this.f36440a) {
            case 0:
                StrBuilder strBuilder = (StrBuilder) this.f36442d;
                if (i3 < 0 || i10 < 0 || i3 > cArr.length || (i11 = i3 + i10) > cArr.length || i11 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                if (i10 == 0) {
                    return 0;
                }
                if (this.f36441b >= strBuilder.size()) {
                    return -1;
                }
                if (this.f36441b + i10 > strBuilder.size()) {
                    i10 = strBuilder.size() - this.f36441b;
                }
                int i14 = this.f36441b;
                strBuilder.getChars(i14, i14 + i10, cArr, i3);
                this.f36441b += i10;
                return i10;
            case 1:
                org.apache.commons.text.StrBuilder strBuilder2 = (org.apache.commons.text.StrBuilder) this.f36442d;
                if (i3 < 0 || i10 < 0 || i3 > cArr.length || (i12 = i3 + i10) > cArr.length || i12 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                if (i10 == 0) {
                    return 0;
                }
                if (this.f36441b >= strBuilder2.size()) {
                    return -1;
                }
                if (this.f36441b + i10 > strBuilder2.size()) {
                    i10 = strBuilder2.size() - this.f36441b;
                }
                int i15 = this.f36441b;
                strBuilder2.getChars(i15, i15 + i10, cArr, i3);
                this.f36441b += i10;
                return i10;
            default:
                TextStringBuilder textStringBuilder = (TextStringBuilder) this.f36442d;
                if (i3 < 0 || i10 < 0 || i3 > cArr.length || (i13 = i3 + i10) > cArr.length || i13 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                if (i10 == 0) {
                    return 0;
                }
                if (this.c >= textStringBuilder.size()) {
                    return -1;
                }
                if (this.c + i10 > textStringBuilder.size()) {
                    i10 = textStringBuilder.size() - this.c;
                }
                int i16 = this.c;
                textStringBuilder.getChars(i16, i16 + i10, cArr, i3);
                this.c += i10;
                return i10;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
