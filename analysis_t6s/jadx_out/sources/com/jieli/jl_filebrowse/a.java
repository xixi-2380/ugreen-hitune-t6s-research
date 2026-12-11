package com.jieli.jl_filebrowse;

import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22985b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22986d;

    public /* synthetic */ a(Object obj, int i3, Object obj2, boolean z10) {
        this.f22984a = i3;
        this.c = obj;
        this.f22986d = obj2;
        this.f22985b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22984a) {
            case 0:
                ((FileBrowseManager) this.c).a((List) this.f22986d, this.f22985b);
                break;
            default:
                ((RcspWatch) this.c).a((String) this.f22986d, this.f22985b);
                break;
        }
    }
}
