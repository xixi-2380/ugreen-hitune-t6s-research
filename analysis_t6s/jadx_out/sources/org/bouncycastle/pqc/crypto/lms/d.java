package org.bouncycastle.pqc.crypto.lms;

import com.jieli.bluetooth_connect.constant.GattError;
import java.util.HashMap;
import java.util.Map;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f36586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f36587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f36588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f36589i;
    public static final Map j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36591b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1922q f36593e;

    static {
        C1922q c1922q = p238sd.b.f37700a;
        f36586f = new d(1, 1, 265, 7, c1922q);
        f36587g = new d(2, 2, GattError.GATT_ERROR, 6, c1922q);
        f36588h = new d(3, 4, 67, 4, c1922q);
        f36589i = new d(4, 8, 34, 0, c1922q);
        j = new HashMap<Object, d>() { // from class: org.bouncycastle.pqc.crypto.lms.LMOtsParameters$1
            {
                d dVar = d.f36586f;
                put(Integer.valueOf(dVar.f36590a), dVar);
                d dVar2 = d.f36587g;
                put(Integer.valueOf(dVar2.f36590a), dVar2);
                d dVar3 = d.f36588h;
                put(Integer.valueOf(dVar3.f36590a), dVar3);
                d dVar4 = d.f36589i;
                put(Integer.valueOf(dVar4.f36590a), dVar4);
            }
        };
    }

    public d(int i3, int i10, int i11, int i12, C1922q c1922q) {
        this.f36590a = i3;
        this.f36591b = i10;
        this.c = i11;
        this.f36592d = i12;
        this.f36593e = c1922q;
    }
}
