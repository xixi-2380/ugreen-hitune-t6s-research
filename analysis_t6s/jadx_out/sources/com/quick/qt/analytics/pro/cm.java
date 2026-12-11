package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f24234a = Integer.MAX_VALUE;

    public static void a(int i3) {
        f24234a = i3;
    }

    public static void a(cj cjVar, byte b10) throws bq {
        a(cjVar, b10, f24234a);
    }

    public static void a(cj cjVar, byte b10, int i3) throws bq {
        if (i3 > 0) {
            int i10 = 0;
            switch (b10) {
                case 2:
                    cjVar.t();
                    return;
                case 3:
                    cjVar.u();
                    return;
                case 4:
                    cjVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    cjVar.v();
                    return;
                case 8:
                    cjVar.w();
                    return;
                case 10:
                    cjVar.x();
                    return;
                case 11:
                    cjVar.A();
                    return;
                case 12:
                    cjVar.j();
                    while (true) {
                        byte b11 = cjVar.l().f24216b;
                        if (b11 == 0) {
                            cjVar.k();
                            return;
                        } else {
                            a(cjVar, b11, i3 - 1);
                            cjVar.m();
                        }
                    }
                    break;
                case 13:
                    cg cgVarN = cjVar.n();
                    while (i10 < cgVarN.c) {
                        int i11 = i3 - 1;
                        a(cjVar, cgVarN.f24219a, i11);
                        a(cjVar, cgVarN.f24220b, i11);
                        i10++;
                    }
                    cjVar.o();
                    return;
                case 14:
                    cn cnVarR = cjVar.r();
                    while (i10 < cnVarR.f24236b) {
                        a(cjVar, cnVarR.f24235a, i3 - 1);
                        i10++;
                    }
                    cjVar.s();
                    return;
                case 15:
                    cf cfVarP = cjVar.p();
                    while (i10 < cfVarP.f24218b) {
                        a(cjVar, cfVarP.f24217a, i3 - 1);
                        i10++;
                    }
                    cjVar.q();
                    return;
            }
        } else {
            throw new bq("Maximum skip depth exceeded");
        }
    }

    public static cl a(byte[] bArr, cl clVar) {
        if (bArr[0] > 16) {
            return new cd.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? clVar : new cd.a();
    }
}
