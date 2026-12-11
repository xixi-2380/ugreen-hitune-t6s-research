package org.bouncycastle.pqc.crypto.lms;

import java.util.HashMap;
import java.util.Map;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f36612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f36613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f36614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f36615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f36616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f36617i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36619b;
    public final C1922q c;

    static {
        C1922q c1922q = p238sd.b.f37700a;
        f36612d = new k(5, 5, c1922q);
        f36613e = new k(6, 10, c1922q);
        f36614f = new k(7, 15, c1922q);
        f36615g = new k(8, 20, c1922q);
        f36616h = new k(9, 25, c1922q);
        f36617i = new HashMap<Object, k>() { // from class: org.bouncycastle.pqc.crypto.lms.LMSigParameters$1
            {
                k kVar = k.f36612d;
                put(Integer.valueOf(kVar.f36618a), kVar);
                k kVar2 = k.f36613e;
                put(Integer.valueOf(kVar2.f36618a), kVar2);
                k kVar3 = k.f36614f;
                put(Integer.valueOf(kVar3.f36618a), kVar3);
                k kVar4 = k.f36615g;
                put(Integer.valueOf(kVar4.f36618a), kVar4);
                k kVar5 = k.f36616h;
                put(Integer.valueOf(kVar5.f36618a), kVar5);
            }
        };
    }

    public k(int i3, int i10, C1922q c1922q) {
        this.f36618a = i3;
        this.f36619b = i10;
        this.c = c1922q;
    }
}
