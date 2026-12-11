package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0970b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0977e0 f13450d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pools$SimplePool f13448a = new Pools$SimplePool(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13449b = new ArrayList();
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13452f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0972c f13451e = new C0972c(this);

    public C0970b(C0977e0 c0977e0) {
        this.f13450d = c0977e0;
    }

    public final boolean a(int i3) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0968a c0968a = (C0968a) arrayList.get(i10);
            int i11 = c0968a.f13441a;
            if (i11 != 8) {
                if (i11 == 1) {
                    int i12 = c0968a.f13442b;
                    int i13 = c0968a.f13443d + i12;
                    while (i12 < i13) {
                        if (f(i12, i10 + 1) == i3) {
                            return true;
                        }
                        i12++;
                    }
                } else {
                    continue;
                }
            } else {
                if (f(c0968a.f13443d, i10 + 1) == i3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f13450d.a((C0968a) arrayList.get(i3));
        }
        k(arrayList);
        this.f13452f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f13449b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0968a c0968a = (C0968a) arrayList.get(i3);
            int i10 = c0968a.f13441a;
            C0977e0 c0977e0 = this.f13450d;
            if (i10 == 1) {
                c0977e0.a(c0968a);
                int i11 = c0968a.f13442b;
                int i12 = c0968a.f13443d;
                RecyclerView recyclerView = c0977e0.f13461a;
                recyclerView.offsetPositionRecordsForInsert(i11, i12);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i10 == 2) {
                c0977e0.a(c0968a);
                int i13 = c0968a.f13442b;
                int i14 = c0968a.f13443d;
                RecyclerView recyclerView2 = c0977e0.f13461a;
                recyclerView2.offsetPositionRecordsForRemove(i13, i14, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.c += i14;
            } else if (i10 == 4) {
                c0977e0.a(c0968a);
                int i15 = c0968a.f13442b;
                int i16 = c0968a.f13443d;
                Object obj = c0968a.c;
                RecyclerView recyclerView3 = c0977e0.f13461a;
                recyclerView3.viewRangeUpdate(i15, i16, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i10 == 8) {
                c0977e0.a(c0968a);
                int i17 = c0968a.f13442b;
                int i18 = c0968a.f13443d;
                RecyclerView recyclerView4 = c0977e0.f13461a;
                recyclerView4.offsetPositionRecordsForMove(i17, i18);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        k(arrayList);
        this.f13452f = 0;
    }

    public final void d(C0968a c0968a) {
        int i3;
        Pools$SimplePool pools$SimplePool;
        int i10 = c0968a.f13441a;
        if (i10 == 1 || i10 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iL = l(c0968a.f13442b, i10);
        int i11 = c0968a.f13442b;
        int i12 = c0968a.f13441a;
        if (i12 == 2) {
            i3 = 0;
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c0968a);
            }
            i3 = 1;
        }
        int i13 = 1;
        int i14 = 1;
        while (true) {
            int i15 = c0968a.f13443d;
            pools$SimplePool = this.f13448a;
            if (i13 >= i15) {
                break;
            }
            int iL2 = l((i3 * i13) + c0968a.f13442b, c0968a.f13441a);
            int i16 = c0968a.f13441a;
            if (i16 == 2 ? iL2 != iL : !(i16 == 4 && iL2 == iL + 1)) {
                C0968a c0968aH = h(i16, c0968a.c, iL, i14);
                e(c0968aH, i11);
                c0968aH.c = null;
                pools$SimplePool.release(c0968aH);
                if (c0968a.f13441a == 4) {
                    i11 += i14;
                }
                i14 = 1;
                iL = iL2;
            } else {
                i14++;
            }
            i13++;
        }
        Object obj = c0968a.c;
        c0968a.c = null;
        pools$SimplePool.release(c0968a);
        if (i14 > 0) {
            C0968a c0968aH2 = h(c0968a.f13441a, obj, iL, i14);
            e(c0968aH2, i11);
            c0968aH2.c = null;
            pools$SimplePool.release(c0968aH2);
        }
    }

    public final void e(C0968a c0968a, int i3) {
        C0977e0 c0977e0 = this.f13450d;
        c0977e0.a(c0968a);
        RecyclerView recyclerView = c0977e0.f13461a;
        int i10 = c0968a.f13441a;
        if (i10 != 2) {
            if (i10 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            recyclerView.viewRangeUpdate(i3, c0968a.f13443d, c0968a.c);
            recyclerView.mItemsChanged = true;
            return;
        }
        int i11 = c0968a.f13443d;
        recyclerView.offsetPositionRecordsForRemove(i3, i11, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.c += i11;
    }

    public final int f(int i3, int i10) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i10 < size) {
            C0968a c0968a = (C0968a) arrayList.get(i10);
            int i11 = c0968a.f13441a;
            if (i11 == 8) {
                int i12 = c0968a.f13442b;
                if (i12 == i3) {
                    i3 = c0968a.f13443d;
                } else {
                    if (i12 < i3) {
                        i3--;
                    }
                    if (c0968a.f13443d <= i3) {
                        i3++;
                    }
                }
            } else {
                int i13 = c0968a.f13442b;
                if (i13 > i3) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = c0968a.f13443d;
                    if (i3 < i13 + i14) {
                        return -1;
                    }
                    i3 -= i14;
                } else if (i11 == 1) {
                    i3 += c0968a.f13443d;
                }
            }
            i10++;
        }
        return i3;
    }

    public final boolean g() {
        return this.f13449b.size() > 0;
    }

    public final C0968a h(int i3, Object obj, int i10, int i11) {
        C0968a c0968a = (C0968a) this.f13448a.acquire();
        if (c0968a != null) {
            c0968a.f13441a = i3;
            c0968a.f13442b = i10;
            c0968a.f13443d = i11;
            c0968a.c = obj;
            return c0968a;
        }
        C0968a c0968a2 = new C0968a();
        c0968a2.f13441a = i3;
        c0968a2.f13442b = i10;
        c0968a2.f13443d = i11;
        c0968a2.c = obj;
        return c0968a2;
    }

    public final void i(C0968a c0968a) {
        this.c.add(c0968a);
        int i3 = c0968a.f13441a;
        C0977e0 c0977e0 = this.f13450d;
        if (i3 == 1) {
            int i10 = c0968a.f13442b;
            int i11 = c0968a.f13443d;
            RecyclerView recyclerView = c0977e0.f13461a;
            recyclerView.offsetPositionRecordsForInsert(i10, i11);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i3 == 2) {
            int i12 = c0968a.f13442b;
            int i13 = c0968a.f13443d;
            RecyclerView recyclerView2 = c0977e0.f13461a;
            recyclerView2.offsetPositionRecordsForRemove(i12, i13, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i3 == 4) {
            int i14 = c0968a.f13442b;
            int i15 = c0968a.f13443d;
            Object obj = c0968a.c;
            RecyclerView recyclerView3 = c0977e0.f13461a;
            recyclerView3.viewRangeUpdate(i14, i15, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i3 != 8) {
            throw new IllegalArgumentException("Unknown update op type for " + c0968a);
        }
        int i16 = c0968a.f13442b;
        int i17 = c0968a.f13443d;
        RecyclerView recyclerView4 = c0977e0.f13461a;
        recyclerView4.offsetPositionRecordsForMove(i16, i17);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:186:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    public final void j() {
        ArrayList arrayList;
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        C0968a c0968aH;
        int i14;
        int i15;
        int i16;
        C0968a c0968aH2;
        boolean z10;
        boolean z11;
        Object obj;
        C0968a c0968a;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        C0972c c0972c = this.f13451e;
        c0972c.getClass();
        while (true) {
            arrayList = this.f13449b;
            i3 = 1;
            int size = arrayList.size() - 1;
            boolean z12 = false;
            while (true) {
                i10 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((C0968a) arrayList.get(size)).f13441a != 8) {
                    z12 = true;
                } else if (z12) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i25 = size + 1;
            C0970b c0970b = (C0970b) c0972c.f13455a;
            Pools$SimplePool pools$SimplePool = c0970b.f13448a;
            C0968a c0968a2 = (C0968a) arrayList.get(size);
            C0968a c0968a3 = (C0968a) arrayList.get(i25);
            int i26 = c0968a3.f13441a;
            if (i26 == 1) {
                int i27 = c0968a2.f13443d;
                int i28 = c0968a3.f13442b;
                int i29 = i27 < i28 ? -1 : 0;
                int i30 = c0968a2.f13442b;
                if (i30 < i28) {
                    i29++;
                }
                if (i28 <= i30) {
                    c0968a2.f13442b = i30 + c0968a3.f13443d;
                }
                int i31 = c0968a3.f13442b;
                if (i31 <= i27) {
                    c0968a2.f13443d = i27 + c0968a3.f13443d;
                }
                c0968a3.f13442b = i31 + i29;
                arrayList.set(size, c0968a3);
                arrayList.set(i25, c0968a2);
            } else if (i26 == 2) {
                int i32 = c0968a2.f13442b;
                int i33 = c0968a2.f13443d;
                if (i32 < i33) {
                    z11 = c0968a3.f13442b == i32 && c0968a3.f13443d == i33 - i32;
                    z10 = false;
                } else if (c0968a3.f13442b == i33 + 1 && c0968a3.f13443d == i32 - i33) {
                    z11 = true;
                    z10 = true;
                } else {
                    z10 = true;
                    z11 = false;
                }
                int i34 = c0968a3.f13442b;
                if (i33 < i34) {
                    c0968a3.f13442b = i34 - 1;
                } else {
                    int i35 = c0968a3.f13443d;
                    if (i33 < i34 + i35) {
                        c0968a3.f13443d = i35 - 1;
                        c0968a2.f13441a = 2;
                        c0968a2.f13443d = 1;
                        if (c0968a3.f13443d == 0) {
                            arrayList.remove(i25);
                            c0968a3.c = null;
                            pools$SimplePool.release(c0968a3);
                        }
                    }
                }
                int i36 = c0968a2.f13442b;
                int i37 = c0968a3.f13442b;
                if (i36 <= i37) {
                    c0968a3.f13442b = i37 + 1;
                } else {
                    int i38 = i37 + c0968a3.f13443d;
                    if (i36 < i38) {
                        obj = null;
                        C0968a c0968aH3 = c0970b.h(2, null, i36 + 1, i38 - i36);
                        c0968a3.f13443d = c0968a2.f13442b - c0968a3.f13442b;
                        c0968a = c0968aH3;
                    }
                    if (z11) {
                        arrayList.set(size, c0968a3);
                        arrayList.remove(i25);
                        c0968a2.c = obj;
                        pools$SimplePool.release(c0968a2);
                    } else {
                        if (z10) {
                            if (c0968a != null) {
                                i23 = c0968a2.f13442b;
                                if (i23 > c0968a.f13442b) {
                                    c0968a2.f13442b = i23 - c0968a.f13443d;
                                }
                                i24 = c0968a2.f13443d;
                                if (i24 > c0968a.f13442b) {
                                    c0968a2.f13443d = i24 - c0968a.f13443d;
                                }
                            }
                            i21 = c0968a2.f13442b;
                            if (i21 > c0968a3.f13442b) {
                                c0968a2.f13442b = i21 - c0968a3.f13443d;
                            }
                            i22 = c0968a2.f13443d;
                            if (i22 > c0968a3.f13442b) {
                                c0968a2.f13443d = i22 - c0968a3.f13443d;
                            }
                        } else {
                            if (c0968a != null) {
                                i19 = c0968a2.f13442b;
                                if (i19 >= c0968a.f13442b) {
                                    c0968a2.f13442b = i19 - c0968a.f13443d;
                                }
                                i20 = c0968a2.f13443d;
                                if (i20 >= c0968a.f13442b) {
                                    c0968a2.f13443d = i20 - c0968a.f13443d;
                                }
                            }
                            i17 = c0968a2.f13442b;
                            if (i17 >= c0968a3.f13442b) {
                                c0968a2.f13442b = i17 - c0968a3.f13443d;
                            }
                            i18 = c0968a2.f13443d;
                            if (i18 >= c0968a3.f13442b) {
                                c0968a2.f13443d = i18 - c0968a3.f13443d;
                            }
                        }
                        arrayList.set(size, c0968a3);
                        if (c0968a2.f13442b != c0968a2.f13443d) {
                            arrayList.set(i25, c0968a2);
                        } else {
                            arrayList.remove(i25);
                        }
                        if (c0968a != null) {
                            arrayList.add(size, c0968a);
                        }
                    }
                }
                obj = null;
                c0968a = null;
                if (z11) {
                    arrayList.set(size, c0968a3);
                    arrayList.remove(i25);
                    c0968a2.c = obj;
                    pools$SimplePool.release(c0968a2);
                } else {
                    if (z10) {
                        if (c0968a != null) {
                            i23 = c0968a2.f13442b;
                            if (i23 > c0968a.f13442b) {
                                c0968a2.f13442b = i23 - c0968a.f13443d;
                            }
                            i24 = c0968a2.f13443d;
                            if (i24 > c0968a.f13442b) {
                                c0968a2.f13443d = i24 - c0968a.f13443d;
                            }
                        }
                        i21 = c0968a2.f13442b;
                        if (i21 > c0968a3.f13442b) {
                            c0968a2.f13442b = i21 - c0968a3.f13443d;
                        }
                        i22 = c0968a2.f13443d;
                        if (i22 > c0968a3.f13442b) {
                            c0968a2.f13443d = i22 - c0968a3.f13443d;
                        }
                    } else {
                        if (c0968a != null) {
                            i19 = c0968a2.f13442b;
                            if (i19 >= c0968a.f13442b) {
                                c0968a2.f13442b = i19 - c0968a.f13443d;
                            }
                            i20 = c0968a2.f13443d;
                            if (i20 >= c0968a.f13442b) {
                                c0968a2.f13443d = i20 - c0968a.f13443d;
                            }
                        }
                        i17 = c0968a2.f13442b;
                        if (i17 >= c0968a3.f13442b) {
                            c0968a2.f13442b = i17 - c0968a3.f13443d;
                        }
                        i18 = c0968a2.f13443d;
                        if (i18 >= c0968a3.f13442b) {
                            c0968a2.f13443d = i18 - c0968a3.f13443d;
                        }
                    }
                    arrayList.set(size, c0968a3);
                    if (c0968a2.f13442b != c0968a2.f13443d) {
                        arrayList.set(i25, c0968a2);
                    } else {
                        arrayList.remove(i25);
                    }
                    if (c0968a != null) {
                        arrayList.add(size, c0968a);
                    }
                }
            } else if (i26 == 4) {
                int i39 = c0968a2.f13443d;
                int i40 = c0968a3.f13442b;
                if (i39 < i40) {
                    c0968a3.f13442b = i40 - 1;
                } else {
                    int i41 = c0968a3.f13443d;
                    if (i39 < i40 + i41) {
                        c0968a3.f13443d = i41 - 1;
                        c0968aH = c0970b.h(4, c0968a3.c, c0968a2.f13442b, 1);
                    }
                    i14 = c0968a2.f13442b;
                    i15 = c0968a3.f13442b;
                    if (i14 <= i15) {
                        c0968a3.f13442b = i15 + 1;
                    } else {
                        i16 = i15 + c0968a3.f13443d;
                        if (i14 < i16) {
                            int i42 = i16 - i14;
                            c0968aH2 = c0970b.h(4, c0968a3.c, i14 + 1, i42);
                            c0968a3.f13443d -= i42;
                        }
                        arrayList.set(i25, c0968a2);
                        if (c0968a3.f13443d > 0) {
                            arrayList.set(size, c0968a3);
                        } else {
                            arrayList.remove(size);
                            c0968a3.c = null;
                            pools$SimplePool.release(c0968a3);
                        }
                        if (c0968aH != null) {
                            arrayList.add(size, c0968aH);
                        }
                        if (c0968aH2 != null) {
                            arrayList.add(size, c0968aH2);
                        }
                    }
                    c0968aH2 = null;
                    arrayList.set(i25, c0968a2);
                    if (c0968a3.f13443d > 0) {
                        arrayList.set(size, c0968a3);
                    } else {
                        arrayList.remove(size);
                        c0968a3.c = null;
                        pools$SimplePool.release(c0968a3);
                    }
                    if (c0968aH != null) {
                        arrayList.add(size, c0968aH);
                    }
                    if (c0968aH2 != null) {
                        arrayList.add(size, c0968aH2);
                    }
                }
                c0968aH = null;
                i14 = c0968a2.f13442b;
                i15 = c0968a3.f13442b;
                if (i14 <= i15) {
                    c0968a3.f13442b = i15 + 1;
                } else {
                    i16 = i15 + c0968a3.f13443d;
                    if (i14 < i16) {
                        int i43 = i16 - i14;
                        c0968aH2 = c0970b.h(4, c0968a3.c, i14 + 1, i43);
                        c0968a3.f13443d -= i43;
                    }
                    arrayList.set(i25, c0968a2);
                    if (c0968a3.f13443d > 0) {
                        arrayList.set(size, c0968a3);
                    } else {
                        arrayList.remove(size);
                        c0968a3.c = null;
                        pools$SimplePool.release(c0968a3);
                    }
                    if (c0968aH != null) {
                        arrayList.add(size, c0968aH);
                    }
                    if (c0968aH2 != null) {
                        arrayList.add(size, c0968aH2);
                    }
                }
                c0968aH2 = null;
                arrayList.set(i25, c0968a2);
                if (c0968a3.f13443d > 0) {
                    arrayList.set(size, c0968a3);
                } else {
                    arrayList.remove(size);
                    c0968a3.c = null;
                    pools$SimplePool.release(c0968a3);
                }
                if (c0968aH != null) {
                    arrayList.add(size, c0968aH);
                }
                if (c0968aH2 != null) {
                    arrayList.add(size, c0968aH2);
                }
            }
        }
        int size2 = arrayList.size();
        int i44 = 0;
        while (i44 < size2) {
            C0968a c0968aH4 = (C0968a) arrayList.get(i44);
            int i45 = c0968aH4.f13441a;
            if (i45 != i3) {
                Pools$SimplePool pools$SimplePool2 = this.f13448a;
                C0977e0 c0977e0 = this.f13450d;
                if (i45 != 2) {
                    if (i45 == 4) {
                        int i46 = c0968aH4.f13442b;
                        int i47 = c0968aH4.f13443d + i46;
                        int i48 = i46;
                        int i49 = -1;
                        int i50 = 0;
                        while (i46 < i47) {
                            if (c0977e0.b(i46) != null || a(i46)) {
                                if (i49 == 0) {
                                    d(h(4, c0968aH4.c, i48, i50));
                                    i48 = i46;
                                    i50 = 0;
                                }
                                i49 = i3;
                            } else {
                                if (i49 == i3) {
                                    i(h(4, c0968aH4.c, i48, i50));
                                    i48 = i46;
                                    i50 = 0;
                                }
                                i49 = 0;
                            }
                            i50 += i3;
                            i46++;
                        }
                        if (i50 != c0968aH4.f13443d) {
                            Object obj2 = c0968aH4.c;
                            c0968aH4.c = null;
                            pools$SimplePool2.release(c0968aH4);
                            c0968aH4 = h(4, obj2, i48, i50);
                        }
                        if (i49 == 0) {
                            d(c0968aH4);
                        } else {
                            i(c0968aH4);
                        }
                    } else if (i45 == i10) {
                        i(c0968aH4);
                    }
                    i11 = i3;
                } else {
                    int i51 = c0968aH4.f13442b;
                    int i52 = c0968aH4.f13443d + i51;
                    int i53 = i51;
                    int i54 = -1;
                    int i55 = 0;
                    while (i53 < i52) {
                        if (c0977e0.b(i53) != null || a(i53)) {
                            i12 = i3;
                            if (i54 == 0) {
                                d(h(2, null, i51, i55));
                                i13 = i12;
                            } else {
                                i13 = 0;
                            }
                            i54 = i12;
                        } else {
                            i12 = i3;
                            if (i54 == i3) {
                                i(h(2, null, i51, i55));
                                i13 = i12;
                            } else {
                                i13 = 0;
                            }
                            i54 = 0;
                        }
                        if (i13 != 0) {
                            i53 -= i55;
                            i52 -= i55;
                            i55 = i12;
                        } else {
                            i55++;
                        }
                        i53++;
                        i3 = i12;
                    }
                    i11 = i3;
                    if (i55 != c0968aH4.f13443d) {
                        c0968aH4.c = null;
                        pools$SimplePool2.release(c0968aH4);
                        c0968aH4 = h(2, null, i51, i55);
                    }
                    if (i54 == 0) {
                        d(c0968aH4);
                    } else {
                        i(c0968aH4);
                    }
                }
            } else {
                i11 = i3;
                i(c0968aH4);
            }
            i44++;
            i3 = i11;
            i10 = 8;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0968a c0968a = (C0968a) arrayList.get(i3);
            c0968a.c = null;
            this.f13448a.release(c0968a);
        }
        arrayList.clear();
    }

    public final int l(int i3, int i10) {
        int i11;
        int i12;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0968a c0968a = (C0968a) arrayList.get(size);
            int i13 = c0968a.f13441a;
            if (i13 == 8) {
                int i14 = c0968a.f13442b;
                int i15 = c0968a.f13443d;
                if (i14 < i15) {
                    i12 = i14;
                    i11 = i15;
                } else {
                    i11 = i14;
                    i12 = i15;
                }
                if (i3 < i12 || i3 > i11) {
                    if (i3 < i14) {
                        if (i10 == 1) {
                            c0968a.f13442b = i14 + 1;
                            c0968a.f13443d = i15 + 1;
                        } else if (i10 == 2) {
                            c0968a.f13442b = i14 - 1;
                            c0968a.f13443d = i15 - 1;
                        }
                    }
                } else if (i12 == i14) {
                    if (i10 == 1) {
                        c0968a.f13443d = i15 + 1;
                    } else if (i10 == 2) {
                        c0968a.f13443d = i15 - 1;
                    }
                    i3++;
                } else {
                    if (i10 == 1) {
                        c0968a.f13442b = i14 + 1;
                    } else if (i10 == 2) {
                        c0968a.f13442b = i14 - 1;
                    }
                    i3--;
                }
            } else {
                int i16 = c0968a.f13442b;
                if (i16 <= i3) {
                    if (i13 == 1) {
                        i3 -= c0968a.f13443d;
                    } else if (i13 == 2) {
                        i3 += c0968a.f13443d;
                    }
                } else if (i10 == 1) {
                    c0968a.f13442b = i16 + 1;
                } else if (i10 == 2) {
                    c0968a.f13442b = i16 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0968a c0968a2 = (C0968a) arrayList.get(size2);
            int i17 = c0968a2.f13441a;
            Pools$SimplePool pools$SimplePool = this.f13448a;
            if (i17 == 8) {
                int i18 = c0968a2.f13443d;
                if (i18 == c0968a2.f13442b || i18 < 0) {
                    arrayList.remove(size2);
                    c0968a2.c = null;
                    pools$SimplePool.release(c0968a2);
                }
            } else if (c0968a2.f13443d <= 0) {
                arrayList.remove(size2);
                c0968a2.c = null;
                pools$SimplePool.release(c0968a2);
            }
        }
        return i3;
    }
}
