package p130jd;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class u0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f33702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33703b;

    public u0(InputStream inputStream, int i3) {
        this.f33702a = inputStream;
        this.f33703b = i3;
    }

    public final void a() {
        InputStream inputStream = this.f33702a;
        if (inputStream instanceof r0) {
            r0 r0Var = (r0) inputStream;
            r0Var.f33697f = true;
            r0Var.c();
        }
    }
}
