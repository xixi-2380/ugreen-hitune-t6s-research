package com.baidu.bbalbscesium.a;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f15746a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f15747b = 40;
    private b c;

    public f() {
        b bVar = new b(f15747b);
        this.c = bVar;
        bVar.a(0, f15747b, true);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    public void a(b bVar, int i3, int i10, int i11) {
        b bVarC = this.c.c(i3, i3 + i10);
        if (i11 == 0) {
            bVarC.a(bVar);
        } else if (i11 == 1) {
            bVarC.c(bVar);
        } else if (i11 == 2) {
            bVarC.d(bVar);
        } else if (i11 != 3) {
            bVarC.c(bVar);
        } else {
            bVarC.b(bVar);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            this.c.a(i3 + i12, bVarC.c(i12));
        }
    }

    public byte[] a() {
        return this.c.a();
    }
}
