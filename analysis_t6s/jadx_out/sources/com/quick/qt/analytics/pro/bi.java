package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f24139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24140b = -1;

    public bi(int i3) {
        this.f24139a = new short[i3];
    }

    private void d() {
        short[] sArr = this.f24139a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f24139a = sArr2;
    }

    public short a() {
        short[] sArr = this.f24139a;
        int i3 = this.f24140b;
        this.f24140b = i3 - 1;
        return sArr[i3];
    }

    public short b() {
        return this.f24139a[this.f24140b];
    }

    public void c() {
        this.f24140b = -1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<ShortStack vector:[");
        for (int i3 = 0; i3 < this.f24139a.length; i3++) {
            if (i3 != 0) {
                sb2.append(" ");
            }
            if (i3 == this.f24140b) {
                sb2.append(">>");
            }
            sb2.append((int) this.f24139a[i3]);
            if (i3 == this.f24140b) {
                sb2.append("<<");
            }
        }
        sb2.append("]>");
        return sb2.toString();
    }

    public void a(short s10) {
        if (this.f24139a.length == this.f24140b + 1) {
            d();
        }
        short[] sArr = this.f24139a;
        int i3 = this.f24140b + 1;
        this.f24140b = i3;
        sArr[i3] = s10;
    }
}
