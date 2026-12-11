package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13387b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f13390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f13391g;

    public R0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f13391g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f13386a = -1;
        this.f13387b = Integer.MIN_VALUE;
        this.c = false;
        this.f13388d = false;
        this.f13389e = false;
        int[] iArr = this.f13390f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
