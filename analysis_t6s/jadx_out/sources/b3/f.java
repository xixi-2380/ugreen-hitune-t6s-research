package b3;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13815b;
    public final LinkedList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13816d;

    public f(int i3, int i10, int i11) {
        p242t2.g.e(i3 > 0);
        p242t2.g.e(i10 >= 0);
        p242t2.g.e(i11 >= 0);
        this.f13814a = i3;
        this.f13815b = i10;
        this.c = new LinkedList();
        this.f13816d = i11;
    }

    public Object a() {
        return this.c.poll();
    }
}
