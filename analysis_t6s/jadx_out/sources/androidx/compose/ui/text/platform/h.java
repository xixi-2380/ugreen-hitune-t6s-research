package androidx.compose.ui.text.platform;

import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.text.C0849e;
import androidx.compose.ui.text.D;
import androidx.compose.ui.text.E;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k;
import androidx.compose.ui.text.style.l;
import androidx.compose.ui.text.style.m;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.v;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12392a = new i(false);

    public static final void a(androidx.compose.ui.text.i iVar, InterfaceC0735s interfaceC0735s, AbstractC0734q abstractC0734q, float f10, V v3, androidx.compose.ui.text.style.i iVar2, G.f fVar) {
        ArrayList arrayList = iVar.f12277h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            k kVar = (k) arrayList.get(i3);
            kVar.f12354a.f(interfaceC0735s, abstractC0734q, f10, v3, iVar2, fVar);
            interfaceC0735s.g(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12354a.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    public static final SpannableString b(androidx.compose.ui.text.f fVar, T.b bVar, p056e1.h hVar) {
        ?? arrayList;
        int i3;
        List list;
        int i10;
        String str = fVar.f12237a;
        List list2 = fVar.f12239d;
        SpannableString spannableString = new SpannableString(str);
        List list3 = fVar.f12238b;
        if (list3 != null) {
            int size = list3.size();
            int i11 = 0;
            while (i11 < size) {
                C0849e c0849e = (C0849e) list3.get(i11);
                v vVar = (v) c0849e.f12234a;
                int i12 = c0849e.f12235b;
                int i13 = c0849e.c;
                long jB = vVar.f12443a.b();
                int i14 = size;
                long j = vVar.f12444b;
                s sVar = vVar.c;
                p pVar = vVar.f12445d;
                n nVar = vVar.j;
                String str2 = str;
                S.b bVar2 = vVar.k;
                long j2 = vVar.f12451l;
                List list4 = list3;
                androidx.compose.ui.text.style.i iVar = vVar.f12452m;
                m mVar = vVar.f12443a;
                androidx.compose.ui.text.platform.extensions.b.b(spannableString, (C0737u.c(jB, mVar.b()) ? mVar : jB != C0737u.f11263f ? new androidx.compose.ui.text.style.c(jB) : l.f12418a).b(), i12, i13);
                s sVar2 = sVar;
                SpannableString spannableString2 = spannableString;
                androidx.compose.ui.text.platform.extensions.b.c(spannableString2, j, bVar, i12, i13);
                if (sVar2 == null && pVar == null) {
                    i10 = 33;
                } else {
                    if (sVar2 == null) {
                        sVar2 = s.c;
                    }
                    i10 = 33;
                    spannableString2.setSpan(new StyleSpan(p289y3.a.z(sVar2, pVar != null ? pVar.f12263a : 0)), i12, i13, 33);
                }
                if (iVar != null) {
                    int i15 = iVar.f12416a;
                    if ((i15 | 1) == i15) {
                        spannableString2.setSpan(new UnderlineSpan(), i12, i13, i10);
                    }
                    if ((i15 | 2) == i15) {
                        spannableString2.setSpan(new StrikethroughSpan(), i12, i13, i10);
                    }
                }
                if (nVar != null) {
                    spannableString2.setSpan(new ScaleXSpan(nVar.f12419a), i12, i13, i10);
                }
                if (bVar2 != null) {
                    spannableString2.setSpan(androidx.compose.ui.text.platform.extensions.a.f12389a.a(bVar2), i12, i13, i10);
                }
                if (j2 != C0737u.f11263f) {
                    spannableString2.setSpan(new BackgroundColorSpan(C.s(j2)), i12, i13, i10);
                }
                i11++;
                spannableString = spannableString2;
                size = i14;
                str = str2;
                list3 = list4;
            }
        }
        SpannableString spannableString3 = spannableString;
        String str3 = str;
        int length = str3.length();
        if (list2 != null) {
            arrayList = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                Object obj = list2.get(i16);
                C0849e c0849e2 = (C0849e) obj;
                if ((c0849e2.f12234a instanceof E) && androidx.compose.ui.text.g.c(0, length, c0849e2.f12235b, c0849e2.c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        kotlin.jvm.internal.h.e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        int size3 = arrayList.size();
        for (int i17 = 0; i17 < size3; i17++) {
            C0849e c0849e3 = (C0849e) arrayList.get(i17);
            E e10 = (E) c0849e3.f12234a;
            int i18 = c0849e3.f12235b;
            int i19 = c0849e3.c;
            if (!(e10 instanceof E)) {
                throw new NoWhenBranchMatchedException();
            }
            spannableString3.setSpan(new TtsSpan.VerbatimBuilder(e10.f12174a).build(), i18, i19, 33);
        }
        int length2 = str3.length();
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size4 = list2.size();
            for (int i20 = 0; i20 < size4; i20++) {
                Object obj2 = list2.get(i20);
                C0849e c0849e4 = (C0849e) obj2;
                if ((c0849e4.f12234a instanceof D) && androidx.compose.ui.text.g.c(0, length2, c0849e4.f12235b, c0849e4.c)) {
                    arrayList2.add(obj2);
                }
            }
            i3 = 0;
            list = arrayList2;
        } else {
            i3 = 0;
            list = EmptyList.INSTANCE;
        }
        kotlin.jvm.internal.h.e(list, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        int size5 = list.size();
        for (int i21 = i3; i21 < size5; i21++) {
            C0849e c0849e5 = (C0849e) list.get(i21);
            D d10 = (D) c0849e5.f12234a;
            int i22 = c0849e5.f12235b;
            int i23 = c0849e5.c;
            WeakHashMap weakHashMap = (WeakHashMap) hVar.f30184b;
            Object uRLSpan = weakHashMap.get(d10);
            if (uRLSpan == null) {
                uRLSpan = new URLSpan(d10.f12173a);
                weakHashMap.put(d10, uRLSpan);
            }
            spannableString3.setSpan((URLSpan) uRLSpan, i22, i23, 33);
        }
        return spannableString3;
    }
}
