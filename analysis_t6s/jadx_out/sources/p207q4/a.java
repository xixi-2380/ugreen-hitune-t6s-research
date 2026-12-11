package p207q4;

import C4.w;
import java.util.List;
import p182o4.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f37358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f37359n;

    public a(List list) {
        this.f37358m = 0;
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        this.f37359n = new i(((bArr[0] & 255) << 8) | (bArr[1] & 255), (bArr[3] & 255) | ((bArr[2] & 255) << 8));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // p182o4.c
    public final p182o4.e f(int r50, byte[] r51, boolean r52) {
        /*
            Method dump skipped, instruction units count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p207q4.a.f(int, byte[], boolean):o4.e");
    }

    public a() {
        this.f37358m = 1;
        this.f37359n = new w(0, (byte) 0);
    }
}
