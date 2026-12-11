package androidx.compose.ui.window;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f12507b = new b(0);
    public static final b c = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12508a;

    public /* synthetic */ b(int i3) {
        this.f12508a = i3;
    }

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        Object obj;
        int iMax;
        switch (this.f12508a) {
            case 0:
                final ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iF = 0;
                while (iF < size) {
                    iF = d1.f((G) list.get(iF), j2, arrayList, iF, 1);
                }
                int i3 = 1;
                Object obj2 = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i10 = ((V) obj).f11483a;
                    int iA0 = kotlin.collections.t.a0(arrayList);
                    if (1 <= iA0) {
                        int i11 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i11);
                            int i12 = ((V) obj3).f11483a;
                            if (i10 < i12) {
                                obj = obj3;
                                i10 = i12;
                            }
                            if (i11 != iA0) {
                                i11++;
                            }
                        }
                    }
                }
                V v3 = (V) obj;
                int iK = v3 != null ? v3.f11483a : T.a.k(j2);
                if (!arrayList.isEmpty()) {
                    obj2 = arrayList.get(0);
                    int i13 = ((V) obj2).f11484b;
                    int iA1 = kotlin.collections.t.a0(arrayList);
                    if (1 <= iA1) {
                        while (true) {
                            Object obj4 = arrayList.get(i3);
                            int i14 = ((V) obj4).f11484b;
                            if (i13 < i14) {
                                obj2 = obj4;
                                i13 = i14;
                            }
                            if (i3 != iA1) {
                                i3++;
                            }
                        }
                    }
                }
                V v8 = (V) obj2;
                return j.S(iK, v8 != null ? v8.f11484b : T.a.j(j2), E.J(), new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                        invoke((U) obj5);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(U u3) {
                        List<V> list2 = arrayList;
                        int size2 = list2.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            U.g(u3, list2.get(i15), 0, 0);
                        }
                    }
                });
            default:
                int size2 = list.size();
                int i15 = 0;
                if (size2 == 0) {
                    return j.S(0, 0, E.J(), new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$1
                        public final void invoke(U u3) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                            invoke((U) obj5);
                            return kotlin.m.f33901a;
                        }
                    });
                }
                if (size2 == 1) {
                    final V vC = ((G) list.get(0)).C(j2);
                    return j.S(vC.f11483a, vC.f11484b, E.J(), new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                            invoke((U) obj5);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(U u3) {
                            U.g(u3, vC, 0, 0);
                        }
                    });
                }
                final ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iF2 = 0;
                while (iF2 < size3) {
                    iF2 = d1.f((G) list.get(iF2), j2, arrayList2, iF2, 1);
                }
                int iA2 = kotlin.collections.t.a0(arrayList2);
                if (iA2 >= 0) {
                    int iMax2 = 0;
                    iMax = 0;
                    while (true) {
                        V v10 = (V) arrayList2.get(i15);
                        iMax2 = Math.max(iMax2, v10.f11483a);
                        iMax = Math.max(iMax, v10.f11484b);
                        if (i15 != iA2) {
                            i15++;
                        } else {
                            i15 = iMax2;
                        }
                    }
                } else {
                    iMax = 0;
                }
                return j.S(i15, iMax, E.J(), new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                        invoke((U) obj5);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(U u3) {
                        int iA3 = kotlin.collections.t.a0(arrayList2);
                        if (iA3 < 0) {
                            return;
                        }
                        int i16 = 0;
                        while (true) {
                            U.g(u3, arrayList2.get(i16), 0, 0);
                            if (i16 == iA3) {
                                return;
                            } else {
                                i16++;
                            }
                        }
                    }
                });
        }
    }
}
