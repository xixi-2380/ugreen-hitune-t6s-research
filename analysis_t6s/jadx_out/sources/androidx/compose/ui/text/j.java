package androidx.compose.ui.text;

import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12351b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12353e;

    public j(f fVar, B b10, List list, T.b bVar, androidx.compose.ui.text.font.j jVar) {
        String strSubstring;
        int i3;
        f fVar2 = fVar;
        B b11 = b10;
        this.f12350a = fVar2;
        this.f12351b = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                Object obj;
                ArrayList arrayList = this.this$0.f12353e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fC = ((l) obj2).f12360a.c();
                    int iA0 = kotlin.collections.t.a0(arrayList);
                    int i10 = 1;
                    if (1 <= iA0) {
                        while (true) {
                            Object obj3 = arrayList.get(i10);
                            float fC2 = ((l) obj3).f12360a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj2 = obj3;
                                fC = fC2;
                            }
                            if (i10 == iA0) {
                                break;
                            }
                            i10++;
                        }
                    }
                    obj = obj2;
                }
                l lVar = (l) obj;
                return Float.valueOf(lVar != null ? lVar.f12360a.c() : CropImageView.DEFAULT_ASPECT_RATIO);
            }
        });
        this.f12352d = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                Object obj;
                ArrayList arrayList = this.this$0.f12353e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = arrayList.get(0);
                    float fB = ((l) obj2).f12360a.f12382i.b();
                    int iA0 = kotlin.collections.t.a0(arrayList);
                    int i10 = 1;
                    if (1 <= iA0) {
                        while (true) {
                            Object obj3 = arrayList.get(i10);
                            float fB2 = ((l) obj3).f12360a.f12382i.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj2 = obj3;
                                fB = fB2;
                            }
                            if (i10 == iA0) {
                                break;
                            }
                            i10++;
                        }
                    }
                    obj = obj2;
                }
                l lVar = (l) obj;
                return Float.valueOf(lVar != null ? lVar.f12360a.f12382i.b() : CropImageView.DEFAULT_ASPECT_RATIO);
            }
        });
        n nVar = b11.f12171b;
        f fVar3 = g.f12270a;
        int length = fVar2.f12237a.length();
        List list2 = fVar2.c;
        list2 = list2 == null ? EmptyList.INSTANCE : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            C0849e c0849e = (C0849e) list2.get(i10);
            n nVar2 = (n) c0849e.f12234a;
            int i12 = c0849e.f12235b;
            int i13 = c0849e.c;
            if (i12 != i11) {
                arrayList.add(new C0849e(nVar, i11, i12));
            }
            arrayList.add(new C0849e(nVar.a(nVar2), i12, i13));
            i10++;
            i11 = i13;
        }
        if (i11 != length) {
            arrayList.add(new C0849e(nVar, i11, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C0849e(nVar, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i14 = 0;
        for (int size2 = arrayList.size(); i14 < size2; size2 = size2) {
            C0849e c0849e2 = (C0849e) arrayList.get(i14);
            int i15 = c0849e2.f12235b;
            int i16 = c0849e2.c;
            if (i15 != i16) {
                strSubstring = fVar2.f12237a.substring(i15, i16);
                kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            String str = strSubstring;
            List listB = g.b(fVar2, i15, i16);
            n nVar3 = (n) c0849e2.f12234a;
            if (nVar3.f12363b == Integer.MIN_VALUE) {
                nVar3 = new n(nVar3.f12362a, nVar.f12363b, nVar3.c, nVar3.f12364d, nVar3.f12365e, nVar3.f12366f, nVar3.f12367g, nVar3.f12368h, nVar3.f12369i);
            }
            B b12 = new B(b11.f12170a, nVar.a(nVar3));
            List list3 = listB == null ? EmptyList.INSTANCE : listB;
            List list4 = this.f12351b;
            ArrayList arrayList3 = new ArrayList(list4.size());
            int size3 = list4.size();
            for (int i17 = 0; i17 < size3; i17++) {
                Object obj = list4.get(i17);
                C0849e c0849e3 = (C0849e) obj;
                if (g.c(i15, i16, c0849e3.f12235b, c0849e3.c)) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            int i18 = 0;
            while (i18 < size4) {
                C0849e c0849e4 = (C0849e) arrayList3.get(i18);
                int i19 = c0849e4.f12235b;
                if (i15 > i19 || (i3 = c0849e4.c) > i16) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
                arrayList4.add(new C0849e(c0849e4.f12234a, i19 - i15, i3 - i15));
                i18++;
                nVar = nVar;
            }
            arrayList2.add(new l(new androidx.compose.ui.text.platform.c(str, b12, list3, arrayList4, jVar, bVar), i15, i16));
            i14++;
            fVar2 = fVar;
            b11 = b10;
            arrayList = arrayList;
        }
        this.f12353e = arrayList2;
    }

    @Override // androidx.compose.ui.text.m
    public final boolean a() {
        ArrayList arrayList = this.f12353e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((l) arrayList.get(i3)).f12360a.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // androidx.compose.ui.text.m
    public final float b() {
        return ((Number) this.f12352d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // androidx.compose.ui.text.m
    public final float c() {
        return ((Number) this.c.getValue()).floatValue();
    }
}
