package androidx.compose.ui.platform;

import B4.C0165e;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.text.C0849e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: renamed from: androidx.compose.ui.platform.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0810i implements InterfaceC0795a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f11960a;

    public C0810i(Context context) {
        Object systemService = context.getSystemService("clipboard");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f11960a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [androidx.compose.ui.text.font.p] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [androidx.compose.ui.text.font.q] */
    /* JADX WARN: Type inference failed for: r28v10 */
    /* JADX WARN: Type inference failed for: r28v11 */
    /* JADX WARN: Type inference failed for: r28v12 */
    /* JADX WARN: Type inference failed for: r28v13 */
    /* JADX WARN: Type inference failed for: r28v14 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v17 */
    /* JADX WARN: Type inference failed for: r28v18 */
    /* JADX WARN: Type inference failed for: r28v19 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v20 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r28v9 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [androidx.compose.ui.text.style.a] */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v11 */
    /* JADX WARN: Type inference failed for: r33v12 */
    /* JADX WARN: Type inference failed for: r33v13 */
    /* JADX WARN: Type inference failed for: r33v14 */
    /* JADX WARN: Type inference failed for: r33v15 */
    /* JADX WARN: Type inference failed for: r33v16 */
    /* JADX WARN: Type inference failed for: r33v17 */
    /* JADX WARN: Type inference failed for: r33v18 */
    /* JADX WARN: Type inference failed for: r33v19 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v20 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [androidx.compose.ui.text.style.n] */
    /* JADX WARN: Type inference failed for: r34v10 */
    /* JADX WARN: Type inference failed for: r34v11 */
    /* JADX WARN: Type inference failed for: r34v12 */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v14 */
    /* JADX WARN: Type inference failed for: r34v15 */
    /* JADX WARN: Type inference failed for: r34v16 */
    /* JADX WARN: Type inference failed for: r34v17 */
    /* JADX WARN: Type inference failed for: r34v18 */
    /* JADX WARN: Type inference failed for: r34v19 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v20 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v7 */
    /* JADX WARN: Type inference failed for: r34v8 */
    /* JADX WARN: Type inference failed for: r34v9 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [androidx.compose.ui.text.style.i] */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v11 */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r38v13 */
    /* JADX WARN: Type inference failed for: r38v14 */
    /* JADX WARN: Type inference failed for: r38v15 */
    /* JADX WARN: Type inference failed for: r38v16 */
    /* JADX WARN: Type inference failed for: r38v17 */
    /* JADX WARN: Type inference failed for: r38v18 */
    /* JADX WARN: Type inference failed for: r38v19 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v20 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r38v9 */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1, types: [androidx.compose.ui.graphics.V] */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r39v4 */
    /* JADX WARN: Type inference failed for: r39v5 */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* JADX WARN: Type inference failed for: r39v8 */
    public final androidx.compose.ui.text.f a() {
        androidx.compose.ui.text.font.s sVar;
        ?? v3;
        ?? r38;
        ?? r34;
        ?? r33;
        ?? r28;
        ?? r39;
        ?? nVar;
        ?? aVar;
        ?? qVar;
        ClipData primaryClip = this.f11960a.getPrimaryClip();
        androidx.compose.ui.text.font.s sVar2 = null;
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            int i3 = 0;
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            CharSequence text = itemAt != null ? itemAt.getText() : null;
            if (text != null) {
                if (!(text instanceof Spanned)) {
                    return new androidx.compose.ui.text.f(6, text.toString(), null);
                }
                Spanned spanned = (Spanned) text;
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
                ArrayList arrayList = new ArrayList();
                kotlin.jvm.internal.h.g(annotationArr, "<this>");
                byte b10 = 1;
                int length = annotationArr.length - 1;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        Annotation annotation = annotationArr[i10];
                        if (kotlin.jvm.internal.h.b(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                            int spanStart = spanned.getSpanStart(annotation);
                            int spanEnd = spanned.getSpanEnd(annotation);
                            String value = annotation.getValue();
                            Parcel parcelObtain = Parcel.obtain();
                            byte[] bArrDecode = Base64.decode(value, i3);
                            sVar = sVar2;
                            parcelObtain.unmarshall(bArrDecode, i3, bArrDecode.length);
                            parcelObtain.setDataPosition(i3);
                            androidx.compose.ui.text.font.s sVar3 = sVar;
                            ?? pVar = sVar3;
                            ?? r29 = pVar;
                            ?? string = r29;
                            ?? r35 = string;
                            ?? r36 = r35;
                            ?? r310 = r36;
                            ?? r311 = r310;
                            long j = C0737u.f11263f;
                            long j2 = j;
                            long jF = T.m.c;
                            long jF2 = jF;
                            while (true) {
                                if (parcelObtain.dataAvail() > b10) {
                                    byte b11 = parcelObtain.readByte();
                                    if (b11 != b10) {
                                        i3 = i3;
                                        spanned = spanned;
                                        int i11 = 2;
                                        if (b11 == 2) {
                                            if (parcelObtain.dataAvail() < 5) {
                                                break;
                                            }
                                            byte b12 = parcelObtain.readByte();
                                            long j3 = b12 == b10 ? 4294967296L : b12 == 2 ? 8589934592L : 0L;
                                            jF = T.n.a(j3, 0L) ? T.m.c : G2.a.F(parcelObtain.readFloat(), j3);
                                            qVar = r29;
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            qVar = r29;
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            r28 = qVar;
                                            r33 = aVar;
                                            r34 = nVar;
                                            r38 = r39;
                                            v3 = r311;
                                            r29 = r28;
                                            string = string;
                                            r35 = r33;
                                            r36 = r34;
                                            r310 = r38;
                                            r311 = v3;
                                            b10 = 1;
                                        } else if (b11 == 3) {
                                            if (parcelObtain.dataAvail() < 4) {
                                                break;
                                            }
                                            sVar3 = new androidx.compose.ui.text.font.s(parcelObtain.readInt());
                                            qVar = r29;
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            qVar = r29;
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            r28 = qVar;
                                            r33 = aVar;
                                            r34 = nVar;
                                            r38 = r39;
                                            v3 = r311;
                                            r29 = r28;
                                            string = string;
                                            r35 = r33;
                                            r36 = r34;
                                            r310 = r38;
                                            r311 = v3;
                                            b10 = 1;
                                        } else if (b11 == 4) {
                                            if (parcelObtain.dataAvail() < 1) {
                                                break;
                                            }
                                            byte b13 = parcelObtain.readByte();
                                            pVar = new androidx.compose.ui.text.font.p((b13 != 0 && b13 == 1) ? 1 : i3);
                                            b10 = 1;
                                            i3 = i3;
                                            spanned = spanned;
                                        } else if (b11 != 5) {
                                            if (b11 == 6) {
                                                i3 = i3;
                                                spanned = spanned;
                                                r29 = r29;
                                                string = parcelObtain.readString();
                                                r35 = r35;
                                                r36 = r36;
                                                r310 = r310;
                                                r311 = r311;
                                            } else if (b11 == 7) {
                                                if (parcelObtain.dataAvail() < 5) {
                                                    break;
                                                }
                                                byte b14 = parcelObtain.readByte();
                                                long j9 = b14 == 1 ? 4294967296L : b14 == 2 ? 8589934592L : 0L;
                                                jF2 = T.n.a(j9, 0L) ? T.m.c : G2.a.F(parcelObtain.readFloat(), j9);
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                r28 = qVar;
                                                r33 = aVar;
                                                r34 = nVar;
                                                r38 = r39;
                                                v3 = r311;
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            } else if (b11 == 8) {
                                                if (parcelObtain.dataAvail() < 4) {
                                                    break;
                                                }
                                                aVar = new androidx.compose.ui.text.style.a(parcelObtain.readFloat());
                                                qVar = r29;
                                                nVar = r36;
                                                r39 = r310;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                r28 = qVar;
                                                r33 = aVar;
                                                r34 = nVar;
                                                r38 = r39;
                                                v3 = r311;
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            } else if (b11 == 9) {
                                                if (parcelObtain.dataAvail() < 8) {
                                                    break;
                                                }
                                                nVar = new androidx.compose.ui.text.style.n(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                qVar = r29;
                                                aVar = r35;
                                                r39 = r310;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                r28 = qVar;
                                                r33 = aVar;
                                                r34 = nVar;
                                                r38 = r39;
                                                v3 = r311;
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            } else if (b11 == 10) {
                                                if (parcelObtain.dataAvail() < 8) {
                                                    break;
                                                }
                                                j2 = parcelObtain.readLong();
                                                int i12 = C0737u.f11264g;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                r28 = qVar;
                                                r33 = aVar;
                                                r34 = nVar;
                                                r38 = r39;
                                                v3 = r311;
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            } else if (b11 != 11) {
                                                if (b11 != 12) {
                                                    qVar = r29;
                                                    aVar = r35;
                                                    nVar = r36;
                                                    r39 = r310;
                                                    r28 = qVar;
                                                    r33 = aVar;
                                                    r34 = nVar;
                                                    r38 = r39;
                                                    v3 = r311;
                                                } else {
                                                    if (parcelObtain.dataAvail() < 20) {
                                                        qVar = r29;
                                                        aVar = r35;
                                                        nVar = r36;
                                                        r39 = r310;
                                                        break;
                                                    }
                                                    qVar = r29;
                                                    aVar = r35;
                                                    nVar = r36;
                                                    r39 = r310;
                                                    long j10 = parcelObtain.readLong();
                                                    int i13 = C0737u.f11264g;
                                                    v3 = new androidx.compose.ui.graphics.V(j10, p000a.a.b(parcelObtain.readFloat(), parcelObtain.readFloat()), parcelObtain.readFloat());
                                                    r28 = r29;
                                                    r33 = r35;
                                                    r34 = r36;
                                                    r38 = r310;
                                                }
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            } else {
                                                if (parcelObtain.dataAvail() < 4) {
                                                    break;
                                                }
                                                int i14 = parcelObtain.readInt();
                                                int i15 = (i14 & 2) != 0 ? 1 : i3;
                                                int i16 = (i14 & 1) != 0 ? 1 : i3;
                                                androidx.compose.ui.text.style.i iVar = androidx.compose.ui.text.style.i.f12415d;
                                                androidx.compose.ui.text.style.i iVar2 = androidx.compose.ui.text.style.i.c;
                                                if (i15 == 0 || i16 == 0) {
                                                    if (i15 == 0) {
                                                        if (i16 != 0) {
                                                            r39 = iVar2;
                                                            qVar = r29;
                                                            aVar = r35;
                                                            nVar = r36;
                                                        } else {
                                                            r39 = androidx.compose.ui.text.style.i.f12414b;
                                                            qVar = r29;
                                                            aVar = r35;
                                                            nVar = r36;
                                                        }
                                                    }
                                                    qVar = r29;
                                                    aVar = r35;
                                                    nVar = r36;
                                                    r39 = r310;
                                                    r28 = qVar;
                                                    r33 = aVar;
                                                    r34 = nVar;
                                                    r38 = r39;
                                                    v3 = r311;
                                                    r29 = r28;
                                                    string = string;
                                                    r35 = r33;
                                                    r36 = r34;
                                                    r310 = r38;
                                                    r311 = v3;
                                                } else {
                                                    List listB0 = kotlin.collections.t.b0(iVar, iVar2);
                                                    Integer numValueOf = Integer.valueOf(i3);
                                                    int size = listB0.size();
                                                    for (int i17 = i3; i17 < size; i17++) {
                                                        numValueOf = Integer.valueOf(numValueOf.intValue() | ((androidx.compose.ui.text.style.i) listB0.get(i17)).f12416a);
                                                    }
                                                    iVar = new androidx.compose.ui.text.style.i(numValueOf.intValue());
                                                }
                                                r39 = iVar;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                qVar = r29;
                                                aVar = r35;
                                                nVar = r36;
                                                r39 = r310;
                                                r28 = qVar;
                                                r33 = aVar;
                                                r34 = nVar;
                                                r38 = r39;
                                                v3 = r311;
                                                r29 = r28;
                                                string = string;
                                                r35 = r33;
                                                r36 = r34;
                                                r310 = r38;
                                                r311 = v3;
                                            }
                                            b10 = 1;
                                        } else {
                                            if (parcelObtain.dataAvail() < 1) {
                                                break;
                                            }
                                            byte b15 = parcelObtain.readByte();
                                            if (b15 == 0) {
                                                i11 = i3;
                                            } else if (b15 == 1) {
                                                i11 = 1;
                                            } else if (b15 == 3) {
                                                i11 = 3;
                                            } else if (b15 != 2) {
                                                i11 = i3;
                                            }
                                            qVar = new androidx.compose.ui.text.font.q(i11);
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            qVar = r29;
                                            aVar = r35;
                                            nVar = r36;
                                            r39 = r310;
                                            r28 = qVar;
                                            r33 = aVar;
                                            r34 = nVar;
                                            r38 = r39;
                                            v3 = r311;
                                            r29 = r28;
                                            string = string;
                                            r35 = r33;
                                            r36 = r34;
                                            r310 = r38;
                                            r311 = v3;
                                            b10 = 1;
                                        }
                                    } else if (parcelObtain.dataAvail() >= 8) {
                                        j = parcelObtain.readLong();
                                        int i18 = C0737u.f11264g;
                                    }
                                }
                                i3 = i3;
                                spanned = spanned;
                                break;
                            }
                            arrayList.add(new C0849e(new androidx.compose.ui.text.v(j, jF, sVar3, (androidx.compose.ui.text.font.p) pVar, (androidx.compose.ui.text.font.q) r29, (androidx.compose.ui.text.font.k) null, (String) string, jF2, (androidx.compose.ui.text.style.a) r35, (androidx.compose.ui.text.style.n) r36, (S.b) null, j2, (androidx.compose.ui.text.style.i) r310, (androidx.compose.ui.graphics.V) r311, 49152), spanStart, spanEnd));
                        } else {
                            sVar = sVar2;
                            i3 = i3;
                            spanned = spanned;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        sVar2 = sVar;
                        i3 = i3;
                        spanned = spanned;
                        b10 = 1;
                    }
                }
                return new androidx.compose.ui.text.f(4, text.toString(), arrayList);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    public final void b(androidx.compose.ui.text.f fVar) {
        List list = fVar.f12238b;
        List list2 = list == null ? EmptyList.INSTANCE : list;
        CharSequence charSequence = fVar.f12237a;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            C0165e c0165e = new C0165e(21, false);
            c0165e.f234b = Parcel.obtain();
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                C0849e c0849e = (C0849e) list.get(i3);
                androidx.compose.ui.text.v vVar = (androidx.compose.ui.text.v) c0849e.f12234a;
                int i10 = c0849e.f12235b;
                int i11 = c0849e.c;
                ((Parcel) c0165e.f234b).recycle();
                c0165e.f234b = Parcel.obtain();
                androidx.compose.ui.text.style.m mVar = vVar.f12443a;
                long j = vVar.f12451l;
                long j2 = vVar.f12449h;
                long j3 = vVar.f12444b;
                int i12 = i3;
                long jB = mVar.b();
                List list3 = list;
                SpannableString spannableString2 = spannableString;
                long j9 = C0737u.f11263f;
                if (!C0737u.c(jB, j9)) {
                    c0165e.J((byte) 1);
                    ((Parcel) c0165e.f234b).writeLong(vVar.f12443a.b());
                }
                long j10 = T.m.c;
                int i13 = size;
                if (!T.m.a(j3, j10)) {
                    c0165e.J((byte) 2);
                    c0165e.L(j3);
                }
                androidx.compose.ui.text.font.s sVar = vVar.c;
                byte b10 = 3;
                if (sVar != null) {
                    c0165e.J((byte) 3);
                    ((Parcel) c0165e.f234b).writeInt(sVar.f12268a);
                }
                androidx.compose.ui.text.font.p pVar = vVar.f12445d;
                if (pVar != null) {
                    int i14 = pVar.f12263a;
                    c0165e.J((byte) 4);
                    c0165e.J((i14 != 0 && i14 == 1) ? (byte) 1 : (byte) 0);
                }
                androidx.compose.ui.text.font.q qVar = vVar.f12446e;
                if (qVar != null) {
                    int i15 = qVar.f12264a;
                    c0165e.J((byte) 5);
                    if (i15 == 0) {
                        b10 = 0;
                    } else if (i15 == 1) {
                        b10 = 1;
                    } else if (i15 == 2) {
                        b10 = 2;
                    } else if (i15 != 3) {
                        b10 = 0;
                    }
                    c0165e.J(b10);
                }
                String str = vVar.f12448g;
                if (str != null) {
                    c0165e.J((byte) 6);
                    ((Parcel) c0165e.f234b).writeString(str);
                }
                if (!T.m.a(j2, j10)) {
                    c0165e.J((byte) 7);
                    c0165e.L(j2);
                }
                androidx.compose.ui.text.style.a aVar = vVar.f12450i;
                if (aVar != null) {
                    float f10 = aVar.f12402a;
                    c0165e.J((byte) 8);
                    c0165e.K(f10);
                }
                androidx.compose.ui.text.style.n nVar = vVar.j;
                if (nVar != null) {
                    c0165e.J((byte) 9);
                    c0165e.K(nVar.f12419a);
                    c0165e.K(nVar.f12420b);
                }
                if (!C0737u.c(j, j9)) {
                    c0165e.J((byte) 10);
                    ((Parcel) c0165e.f234b).writeLong(j);
                }
                androidx.compose.ui.text.style.i iVar = vVar.f12452m;
                if (iVar != null) {
                    c0165e.J((byte) 11);
                    ((Parcel) c0165e.f234b).writeInt(iVar.f12416a);
                }
                androidx.compose.ui.graphics.V v3 = vVar.f12453n;
                if (v3 != null) {
                    c0165e.J((byte) 12);
                    ((Parcel) c0165e.f234b).writeLong(v3.f11147a);
                    long j11 = v3.f11148b;
                    c0165e.K(F.c.d(j11));
                    c0165e.K(F.c.e(j11));
                    c0165e.K(v3.c);
                }
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) c0165e.f234b).marshall(), 0)), i10, i11, 33);
                i3 = i12 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i13;
            }
            charSequence = spannableString;
        }
        this.f11960a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
