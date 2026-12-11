package R6;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4496b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4502i;

    public a(int i3, String str, int i10) {
        this.c = -1;
        this.f4502i = true;
        this.f4495a = i3;
        this.f4496b = str;
        this.f4497d = i10;
        this.f4499f = 3;
        this.f4500g = false;
        this.f4501h = false;
        this.f4498e = false;
    }

    public static a a(int i3, int i10, int i11) {
        int i12 = 0;
        if (i3 == 14) {
            ArrayList arrayList = i.c;
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                a aVar = (a) obj;
                if (aVar.f4497d == i10) {
                    return aVar;
                }
            }
            return null;
        }
        if (i3 == 15) {
            ArrayList arrayList2 = j.c;
            int size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                a aVar2 = (a) obj2;
                if (aVar2.f4497d == i10) {
                    return aVar2;
                }
            }
            return null;
        }
        if (i3 == 16) {
            ArrayList arrayList3 = I6.c.c;
            int size3 = arrayList3.size();
            while (i12 < size3) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                a aVar3 = (a) obj3;
                if (aVar3.f4497d == i10) {
                    return aVar3;
                }
            }
            return null;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            ArrayList arrayList4 = I6.b.c;
            int size4 = arrayList4.size();
            while (i12 < size4) {
                Object obj4 = arrayList4.get(i12);
                i12++;
                a aVar4 = (a) obj4;
                if (aVar4.f4497d == i10) {
                    return aVar4;
                }
            }
            return null;
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 13 || i3 == 10) {
            return h.Z(i10);
        }
        if (i3 == 11) {
            ArrayList arrayList5 = e.f4549s;
            int size5 = arrayList5.size();
            while (i12 < size5) {
                Object obj5 = arrayList5.get(i12);
                i12++;
                a aVar5 = (a) obj5;
                if (aVar5.f4497d == i10) {
                    return aVar5;
                }
            }
            return null;
        }
        if (i3 != 17 && i3 != 19) {
            return i3 == 3 ? I6.a.X(i11) : h.Z(i10);
        }
        ArrayList arrayList6 = f.f4550s;
        int size6 = arrayList6.size();
        while (i12 < size6) {
            Object obj6 = arrayList6.get(i12);
            i12++;
            a aVar6 = (a) obj6;
            if (aVar6.f4497d == i10) {
                return aVar6;
            }
        }
        return null;
    }

    public static a b(int i3, int i10) {
        if (i3 <= 3) {
            return I6.a.X(i10);
        }
        int i11 = 0;
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            ArrayList arrayList = I6.b.c;
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                a aVar = (a) obj;
                if (aVar.f4495a == i10) {
                    return aVar;
                }
            }
            return null;
        }
        if (i3 == 16) {
            ArrayList arrayList2 = I6.c.c;
            int size2 = arrayList2.size();
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                a aVar2 = (a) obj2;
                if (aVar2.f4495a == i10) {
                    return aVar2;
                }
            }
            return null;
        }
        if (i3 == 10) {
            ArrayList arrayList3 = i.c;
            int size3 = arrayList3.size();
            while (i11 < size3) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                a aVar3 = (a) obj3;
                if (aVar3.f4495a == i10) {
                    return aVar3;
                }
            }
            return null;
        }
        if (i3 == 15) {
            ArrayList arrayList4 = j.c;
            int size4 = arrayList4.size();
            while (i11 < size4) {
                Object obj4 = arrayList4.get(i11);
                i11++;
                a aVar4 = (a) obj4;
                if (aVar4.f4495a == i10) {
                    return aVar4;
                }
            }
            return null;
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 13 || i3 == 8 || i3 == 11 || i3 == 14) {
            ArrayList arrayList5 = h.f4552s;
            int size5 = arrayList5.size();
            while (i11 < size5) {
                Object obj5 = arrayList5.get(i11);
                i11++;
                a aVar5 = (a) obj5;
                if (aVar5.f4495a == i10) {
                    return aVar5;
                }
            }
            return null;
        }
        if (i3 != 17 && i3 != 19) {
            return null;
        }
        ArrayList arrayList6 = f.f4550s;
        int size6 = arrayList6.size();
        while (i11 < size6) {
            Object obj6 = arrayList6.get(i11);
            i11++;
            a aVar6 = (a) obj6;
            if (aVar6.f4495a == i10) {
                return aVar6;
            }
        }
        return null;
    }

    public static a c(int i3, int i10, int i11) {
        int i12 = 0;
        if (i3 == 14) {
            ArrayList arrayList = i.c;
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                a aVar = (a) obj;
                if (aVar.c == i10) {
                    return aVar;
                }
            }
            return null;
        }
        if (i3 == 15) {
            ArrayList arrayList2 = j.c;
            int size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                a aVar2 = (a) obj2;
                if (aVar2.c == i10) {
                    return aVar2;
                }
            }
            return null;
        }
        if (i3 == 16) {
            ArrayList arrayList3 = I6.c.c;
            int size3 = arrayList3.size();
            while (i12 < size3) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                a aVar3 = (a) obj3;
                if (aVar3.c == i10) {
                    return aVar3;
                }
            }
            return null;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            ArrayList arrayList4 = I6.b.c;
            int size4 = arrayList4.size();
            while (i12 < size4) {
                Object obj4 = arrayList4.get(i12);
                i12++;
                a aVar4 = (a) obj4;
                if (aVar4.c == i10) {
                    return aVar4;
                }
            }
            return null;
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 13 || i3 == 10) {
            return h.a0(i10);
        }
        if (i3 == 11) {
            ArrayList arrayList5 = e.f4549s;
            int size5 = arrayList5.size();
            while (i12 < size5) {
                Object obj5 = arrayList5.get(i12);
                i12++;
                a aVar5 = (a) obj5;
                if (aVar5.c == i10) {
                    return aVar5;
                }
            }
            return null;
        }
        if (i3 != 17 && i3 != 19) {
            return i3 == 3 ? I6.a.X(i11) : h.a0(i10);
        }
        ArrayList arrayList6 = f.f4550s;
        int size6 = arrayList6.size();
        while (i12 < size6) {
            Object obj6 = arrayList6.get(i12);
            i12++;
            a aVar6 = (a) obj6;
            if (aVar6.c == i10) {
                return aVar6;
            }
        }
        return null;
    }

    public static a d(int i3, int i10) {
        int i11 = 0;
        if (i3 == 14) {
            ArrayList arrayList = i.c;
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                a aVar = (a) obj;
                if (aVar.f4497d == i10) {
                    return aVar;
                }
            }
            return null;
        }
        if (i3 == 15) {
            ArrayList arrayList2 = j.c;
            int size2 = arrayList2.size();
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                a aVar2 = (a) obj2;
                if (aVar2.f4497d == i10) {
                    return aVar2;
                }
            }
            return null;
        }
        if (i3 == 16) {
            ArrayList arrayList3 = I6.c.c;
            int size3 = arrayList3.size();
            while (i11 < size3) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                a aVar3 = (a) obj3;
                if (aVar3.f4497d == i10) {
                    return aVar3;
                }
            }
            return null;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            ArrayList arrayList4 = I6.b.c;
            int size4 = arrayList4.size();
            while (i11 < size4) {
                Object obj4 = arrayList4.get(i11);
                i11++;
                a aVar4 = (a) obj4;
                if (aVar4.f4497d == i10) {
                    return aVar4;
                }
            }
            return null;
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 13 || i3 == 10) {
            return h.Z(i10);
        }
        if (i3 == 11) {
            ArrayList arrayList5 = e.f4549s;
            int size5 = arrayList5.size();
            while (i11 < size5) {
                Object obj5 = arrayList5.get(i11);
                i11++;
                a aVar5 = (a) obj5;
                if (aVar5.f4497d == i10) {
                    return aVar5;
                }
            }
            return null;
        }
        if (i3 != 17 && i3 != 19) {
            return null;
        }
        ArrayList arrayList6 = f.f4550s;
        int size6 = arrayList6.size();
        while (i11 < size6) {
            Object obj6 = arrayList6.get(i11);
            i11++;
            a aVar6 = (a) obj6;
            if (aVar6.f4497d == i10) {
                return aVar6;
            }
        }
        return null;
    }

    public static a e(int i3, int i10) {
        int i11 = 0;
        if (i3 == 14) {
            ArrayList arrayList = i.c;
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                a aVar = (a) obj;
                if (aVar.c == i10) {
                    return aVar;
                }
            }
            return null;
        }
        if (i3 == 15) {
            ArrayList arrayList2 = j.c;
            int size2 = arrayList2.size();
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                a aVar2 = (a) obj2;
                if (aVar2.c == i10) {
                    return aVar2;
                }
            }
            return null;
        }
        if (i3 == 16) {
            ArrayList arrayList3 = I6.c.c;
            int size3 = arrayList3.size();
            while (i11 < size3) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                a aVar3 = (a) obj3;
                if (aVar3.c == i10) {
                    return aVar3;
                }
            }
            return null;
        }
        if (i3 == 5 || i3 == 9 || i3 == 12) {
            ArrayList arrayList4 = I6.b.c;
            int size4 = arrayList4.size();
            while (i11 < size4) {
                Object obj4 = arrayList4.get(i11);
                i11++;
                a aVar4 = (a) obj4;
                if (aVar4.c == i10) {
                    return aVar4;
                }
            }
            return null;
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 13 || i3 == 10) {
            return h.a0(i10);
        }
        if (i3 == 11) {
            ArrayList arrayList5 = e.f4549s;
            int size5 = arrayList5.size();
            while (i11 < size5) {
                Object obj5 = arrayList5.get(i11);
                i11++;
                a aVar5 = (a) obj5;
                if (aVar5.c == i10) {
                    return aVar5;
                }
            }
            return null;
        }
        if (i3 == 17 || i3 == 19) {
            ArrayList arrayList6 = f.f4550s;
            int size6 = arrayList6.size();
            while (i11 < size6) {
                Object obj6 = arrayList6.get(i11);
                i11++;
                a aVar6 = (a) obj6;
                if (aVar6.c == i10) {
                    return aVar6;
                }
            }
            return null;
        }
        if (i3 == 3) {
            ArrayList arrayList7 = I6.a.c;
            int size7 = arrayList7.size();
            while (i11 < size7) {
                Object obj7 = arrayList7.get(i11);
                i11++;
                a aVar7 = (a) obj7;
                if (aVar7.c == i10) {
                    return aVar7;
                }
            }
        }
        return null;
    }

    public final String toString() {
        int i3 = this.c;
        StringBuilder sb2 = new StringBuilder();
        Locale locale = Locale.US;
        int i10 = this.f4495a;
        String str = this.f4496b;
        boolean z10 = this.f4501h;
        boolean z11 = this.f4502i;
        StringBuilder sbN = androidx.media3.common.d.n("bitNumber=", i10, ", flashLayoutName=", str, ", ota=");
        sbN.append(z10);
        sbN.append(", bank=");
        sbN.append(z11);
        sb2.append(sbN.toString());
        if (z10) {
            sb2.append(String.format(locale, ", imageId=0x%04X", Integer.valueOf(i3)));
        } else {
            sb2.append(String.format(locale, ", imageId=0x%04X, subBinId=0x%04X", Integer.valueOf(i3), Integer.valueOf(this.f4497d)));
        }
        sb2.append(String.format(locale, ", versionCheckSupported=%b, format=0x%04X, configEnabled=%b", Boolean.valueOf(this.f4498e), Integer.valueOf(this.f4499f), Boolean.valueOf(this.f4500g)));
        return sb2.toString();
    }

    public a(int i3, String str, int i10, int i11, boolean z10, int i12, boolean z11) {
        this.f4502i = true;
        this.f4495a = i3;
        this.f4496b = str;
        this.c = i10;
        this.f4497d = i11;
        this.f4498e = z10;
        this.f4499f = i12;
        this.f4500g = z11;
        this.f4501h = true;
    }

    public a(int i3, boolean z10, String str, int i10, int i11) {
        this(i3, str, 0, i10, z10, i11, false);
    }
}
