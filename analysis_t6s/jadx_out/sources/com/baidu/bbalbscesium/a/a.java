package com.baidu.bbalbscesium.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g[] f15741a = {new h(8, 0), new j(0, 1), new j(1, 1), new h(7, 1)};

    public byte[] a(byte[] bArr) {
        f fVar = new f();
        byte[] bArrA = c.a(bArr, ((this.f15741a.length + 1) * f.f15746a) + bArr.length);
        c.a(bArrA, fVar.a(), bArr.length);
        int i3 = 0;
        while (true) {
            g[] gVarArr = this.f15741a;
            if (i3 >= gVarArr.length) {
                return Arrays.copyOf(fVar.a(), f.f15746a);
            }
            g gVar = gVarArr[i3];
            i3++;
            int length = (f.f15746a * i3) + bArr.length;
            fVar.a(gVar.a(bArrA, 0, length), gVar.a(), gVar.b(), gVar.c());
            c.a(bArrA, fVar.a(), length);
        }
    }
}
