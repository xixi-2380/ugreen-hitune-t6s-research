package androidx.compose.ui.platform;

import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.AbstractC0872f0;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.Lifecycle$State;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0841y extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f12079a;

    public C0841y(E e10) {
        this.f12079a = e10;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f12079a.b(i3, accessibilityNodeInfo, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:215:0x0462  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i10;
        boolean z10;
        boolean z11;
        androidx.compose.ui.viewinterop.c cVarL;
        boolean z12;
        boolean zBooleanValue;
        AbstractC0960s lifecycle;
        E e10 = this.f12079a;
        r rVar = e10.f11810a;
        C0820n viewTreeOwners = rVar.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.f11977a.getLifecycle()) == null) ? null : lifecycle.b()) == Lifecycle$State.DESTROYED) {
            accessibilityNodeInfo = null;
        } else {
            o0.e eVarL = o0.e.l();
            AccessibilityNodeInfo accessibilityNodeInfo2 = eVarL.f36228a;
            H0 h10 = (H0) e10.n().get(Integer.valueOf(i3));
            if (h10 == null) {
                accessibilityNodeInfo = null;
            } else {
                androidx.compose.ui.semantics.p pVar = h10.f11842a;
                if (i3 == -1) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    Object parentForAccessibility = rVar.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    eVarL.f36229b = -1;
                    accessibilityNodeInfo2.setParent(view);
                } else {
                    androidx.compose.ui.semantics.p pVarI = pVar.i();
                    Integer numValueOf = pVarI != null ? Integer.valueOf(pVarI.f12135g) : null;
                    if (numValueOf == null) {
                        throw new IllegalStateException(androidx.appcompat.widget.d1.m(i3, "semanticsNode ", " has null parent").toString());
                    }
                    int iIntValue = numValueOf.intValue();
                    int i11 = iIntValue != rVar.getSemanticsOwner().a().f12135g ? iIntValue : -1;
                    eVarL.f36229b = i11;
                    accessibilityNodeInfo2.setParent(rVar, i11);
                }
                eVarL.c = i3;
                accessibilityNodeInfo2.setSource(rVar, i3);
                accessibilityNodeInfo2.setBoundsInScreen(e10.e(h10));
                int[] iArr = E.f11796N;
                androidx.collection.E e11 = e10.f11823q;
                eVarL.p("android.view.View");
                androidx.compose.ui.semantics.k kVar = pVar.f12132d;
                androidx.compose.ui.semantics.k kVar2 = pVar.f12132d;
                androidx.compose.ui.node.B b10 = pVar.c;
                androidx.compose.ui.semantics.h hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12157s);
                int i12 = 0;
                if (hVar != null) {
                    int i13 = hVar.f12103a;
                    if (pVar.f12133e || pVar.g(false, true).isEmpty()) {
                        if (i13 == 4) {
                            eVarL.x(rVar.getContext().getResources().getString(R.string.tab));
                        } else if (i13 == 2) {
                            eVarL.x(rVar.getContext().getResources().getString(R.string.switch_role));
                        } else {
                            String strB = F.b(i13);
                            if (i13 != 5 || pVar.k() || kVar.f12127b) {
                                eVarL.p(strB);
                            }
                        }
                    }
                }
                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.j.f12112h;
                LinkedHashMap linkedHashMap = kVar.f12126a;
                if (linkedHashMap.containsKey(uVar)) {
                    eVarL.p("android.widget.EditText");
                }
                if (pVar.h().f12126a.containsKey(androidx.compose.ui.semantics.r.f12159u)) {
                    eVarL.p("android.widget.TextView");
                }
                accessibilityNodeInfo2.setPackageName(rVar.getContext().getPackageName());
                accessibilityNodeInfo2.setImportantForAccessibility(F.i(pVar));
                List listG = pVar.g(false, true);
                int size = listG.size();
                while (i12 < size) {
                    int i14 = size;
                    androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) listG.get(i12);
                    int[] iArr2 = iArr;
                    List list = listG;
                    if (e10.n().containsKey(Integer.valueOf(pVar2.f12135g))) {
                        androidx.compose.ui.viewinterop.c cVar = rVar.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(pVar2.c);
                        if (cVar != null) {
                            accessibilityNodeInfo2.addChild(cVar);
                        } else {
                            accessibilityNodeInfo2.addChild(rVar, pVar2.f12135g);
                        }
                    }
                    i12++;
                    iArr = iArr2;
                    size = i14;
                    listG = list;
                }
                int[] iArr3 = iArr;
                if (i3 == e10.k) {
                    accessibilityNodeInfo2.setAccessibilityFocused(true);
                    eVarL.b(o0.d.j);
                } else {
                    accessibilityNodeInfo2.setAccessibilityFocused(false);
                    eVarL.b(o0.d.f36213i);
                }
                eVarL.B(e10.q(pVar));
                androidx.compose.ui.semantics.u uVar2 = androidx.compose.ui.semantics.r.f12140D;
                if (linkedHashMap.containsKey(uVar2)) {
                    accessibilityNodeInfo2.setContentInvalid(true);
                    accessibilityNodeInfo2.setError((CharSequence) androidx.compose.ui.semantics.l.c(kVar, uVar2));
                }
                String strP = e10.p(pVar);
                if (Build.VERSION.SDK_INT >= 30) {
                    com.th3rdwave.safeareacontext.h.d(accessibilityNodeInfo2, strP);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strP);
                }
                eVarL.o(E.o(pVar));
                ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12138B);
                if (toggleableState != null) {
                    if (toggleableState == ToggleableState.On) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (toggleableState == ToggleableState.Off) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Boolean bool = (Boolean) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12137A);
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (hVar != null && hVar.f12103a == 4) {
                        accessibilityNodeInfo2.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo2.setChecked(zBooleanValue2);
                    }
                }
                if (!kVar.f12127b || pVar.g(false, true).isEmpty()) {
                    List list2 = (List) androidx.compose.ui.semantics.l.c(kVar2, androidx.compose.ui.semantics.r.f12142a);
                    eVarL.t(list2 != null ? (String) kotlin.collections.s.E0(list2) : null);
                }
                String str = (String) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12158t);
                if (str != null) {
                    androidx.compose.ui.semantics.p pVarI2 = pVar;
                    while (true) {
                        if (pVarI2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        androidx.compose.ui.semantics.k kVar3 = pVarI2.f12132d;
                        androidx.compose.ui.semantics.u uVar3 = androidx.compose.ui.semantics.s.f12163a;
                        if (kVar3.f12126a.containsKey(uVar3)) {
                            zBooleanValue = ((Boolean) kVar3.a(uVar3)).booleanValue();
                            break;
                        }
                        pVarI2 = pVarI2.i();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfo2.setViewIdResourceName(str);
                    }
                }
                if (((kotlin.m) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12148h)) != null) {
                    eVarL.u(true);
                }
                accessibilityNodeInfo2.setPassword(pVar.h().f12126a.containsKey(androidx.compose.ui.semantics.r.f12139C));
                androidx.compose.ui.semantics.u uVar4 = androidx.compose.ui.semantics.j.f12112h;
                accessibilityNodeInfo2.setEditable(linkedHashMap.containsKey(uVar4));
                accessibilityNodeInfo2.setEnabled(F.a(pVar));
                androidx.compose.ui.semantics.u uVar5 = androidx.compose.ui.semantics.r.k;
                accessibilityNodeInfo2.setFocusable(linkedHashMap.containsKey(uVar5));
                if (accessibilityNodeInfo2.isFocusable()) {
                    accessibilityNodeInfo2.setFocused(((Boolean) kVar.a(uVar5)).booleanValue());
                    if (accessibilityNodeInfo2.isFocused()) {
                        i10 = 2;
                        eVarL.a(2);
                    } else {
                        i10 = 2;
                        eVarL.a(1);
                    }
                } else {
                    i10 = 2;
                }
                androidx.compose.ui.node.Y yC = pVar.c();
                if (yC != null ? yC.U0() : false) {
                    z10 = false;
                } else if (kVar2.f12126a.containsKey(androidx.compose.ui.semantics.r.f12151m)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                accessibilityNodeInfo2.setVisibleToUser(z10);
                androidx.compose.ui.semantics.f fVar = (androidx.compose.ui.semantics.f) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.j);
                if (fVar != null) {
                    int i15 = fVar.f12099a;
                    if (i15 == 0) {
                        i10 = 1;
                    } else if (!(i15 == 1)) {
                        i10 = 1;
                    }
                    accessibilityNodeInfo2.setLiveRegion(i10);
                }
                eVarL.q(false);
                androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12107b);
                if (aVar != null) {
                    boolean zB = kotlin.jvm.internal.h.b(androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12137A), Boolean.TRUE);
                    eVarL.q(!zB);
                    if (F.a(pVar) && !zB) {
                        eVarL.b(new o0.d(16, aVar.f12090a));
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.c);
                if (aVar2 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (F.a(pVar)) {
                        eVarL.b(new o0.d(32, aVar2.f12090a));
                    }
                }
                androidx.compose.ui.semantics.a aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12116n);
                if (aVar3 != null) {
                    eVarL.b(new o0.d(16384, aVar3.f12090a));
                }
                if (F.a(pVar)) {
                    androidx.compose.ui.semantics.a aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, uVar4);
                    if (aVar4 != null) {
                        eVarL.b(new o0.d(2097152, aVar4.f12090a));
                    }
                    androidx.compose.ui.semantics.a aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12115m);
                    if (aVar5 != null) {
                        eVarL.b(new o0.d(android.R.id.accessibilityActionImeEnter, aVar5.f12090a));
                    }
                    androidx.compose.ui.semantics.a aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12117o);
                    if (aVar6 != null) {
                        eVarL.b(new o0.d(DataUtil.SIZE_64K, aVar6.f12090a));
                    }
                    androidx.compose.ui.semantics.a aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12118p);
                    if (aVar7 != null && accessibilityNodeInfo2.isFocused()) {
                        ClipDescription primaryClipDescription = rVar.getClipboardManager().f11960a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            eVarL.b(new o0.d(32768, aVar7.f12090a));
                        }
                    }
                }
                String strR = E.r(pVar);
                if (!(strR == null || strR.length() == 0)) {
                    accessibilityNodeInfo2.setTextSelection(e10.m(pVar), e10.k(pVar));
                    androidx.compose.ui.semantics.a aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12111g);
                    eVarL.b(new o0.d(131072, aVar8 != null ? aVar8.f12090a : null));
                    eVarL.a(256);
                    eVarL.a(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    List list3 = (List) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12142a);
                    if ((list3 == null || list3.isEmpty()) && linkedHashMap.containsKey(androidx.compose.ui.semantics.j.f12106a)) {
                        if (!linkedHashMap.containsKey(uVar4) || kotlin.jvm.internal.h.b(androidx.compose.ui.semantics.l.c(kVar, uVar5), Boolean.TRUE)) {
                            androidx.compose.ui.node.B bE = F.e(b10, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1
                                /* JADX WARN: Code duplicated, block: B:9:0x0016  */
                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(androidx.compose.ui.node.B b11) {
                                    boolean z13;
                                    androidx.compose.ui.semantics.k kVarM = b11.m();
                                    if (kVarM != null) {
                                        if (kVarM.f12127b) {
                                            z13 = kVarM.f12126a.containsKey(androidx.compose.ui.semantics.j.f12112h);
                                        }
                                    }
                                    return Boolean.valueOf(z13);
                                }
                            });
                            if (bE != null) {
                                androidx.compose.ui.semantics.k kVarM = bE.m();
                                z12 = kVarM != null ? kotlin.jvm.internal.h.b(androidx.compose.ui.semantics.l.c(kVarM, uVar5), Boolean.TRUE) : false ? false : true;
                            }
                        }
                        if (!z12) {
                            accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    CharSequence charSequenceI = eVarL.i();
                    if (!(charSequenceI == null || charSequenceI.length() == 0) && linkedHashMap.containsKey(androidx.compose.ui.semantics.j.f12106a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (linkedHashMap.containsKey(androidx.compose.ui.semantics.r.f12158t)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    C0806g.f11951a.a(accessibilityNodeInfo2, arrayList);
                }
                androidx.compose.ui.semantics.g gVar = (androidx.compose.ui.semantics.g) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.c);
                if (gVar != null) {
                    float f10 = gVar.f12101a;
                    p119ic.f fVar2 = gVar.f12102b;
                    androidx.compose.ui.semantics.u uVar6 = androidx.compose.ui.semantics.j.f12110f;
                    if (linkedHashMap.containsKey(uVar6)) {
                        eVarL.p("android.widget.SeekBar");
                    } else {
                        eVarL.p("android.widget.ProgressBar");
                    }
                    if (gVar != androidx.compose.ui.semantics.g.f12100d) {
                        p119ic.e eVar = (p119ic.e) fVar2;
                        accessibilityNodeInfo2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, eVar.f31151a, eVar.f31152b, f10));
                    }
                    if (linkedHashMap.containsKey(uVar6) && F.a(pVar)) {
                        p119ic.e eVar2 = (p119ic.e) fVar2;
                        float f11 = eVar2.f31152b;
                        float f12 = eVar2.f31151a;
                        if (f11 < f12) {
                            f11 = f12;
                        }
                        if (f10 < f11) {
                            eVarL.b(o0.d.k);
                        }
                        float f13 = eVar2.f31152b;
                        if (f12 > f13) {
                            f12 = f13;
                        }
                        if (f10 > f12) {
                            eVarL.b(o0.d.f36214l);
                        }
                    }
                }
                AbstractC0837w.a(eVarL, pVar);
                androidx.compose.ui.semantics.b bVar = (androidx.compose.ui.semantics.b) androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12146f);
                if (bVar != null) {
                    eVarL.r(com.ugreen.unisdk.h6magic.custom.ota.e.n(bVar.f12092a, bVar.f12093b, 0, false));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12145e) != null) {
                        List listG2 = pVar.g(false, true);
                        int size2 = listG2.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            androidx.compose.ui.semantics.p pVar3 = (androidx.compose.ui.semantics.p) listG2.get(i16);
                            List list4 = listG2;
                            if (pVar3.h().f12126a.containsKey(androidx.compose.ui.semantics.r.f12137A)) {
                                arrayList2.add(pVar3);
                            }
                            i16++;
                            listG2 = list4;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        boolean zA = androidx.compose.ui.platform.accessibility.a.a(arrayList2);
                        eVarL.r(com.ugreen.unisdk.h6magic.custom.ota.e.n(zA ? 1 : arrayList2.size(), zA ? arrayList2.size() : 1, 0, false));
                    }
                }
                androidx.compose.ui.platform.accessibility.a.b(eVarL, pVar);
                androidx.compose.ui.semantics.i iVar = (androidx.compose.ui.semantics.i) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12153o);
                androidx.compose.ui.semantics.a aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12108d);
                if (iVar != null && aVar9 != null) {
                    if (!((androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12146f) == null && androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12145e) == null) ? false : true)) {
                        eVarL.p("android.widget.HorizontalScrollView");
                    }
                    if (((Number) iVar.f12105b.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                        eVarL.z(true);
                    }
                    if (F.a(pVar)) {
                        if (E.z(iVar)) {
                            eVarL.b(o0.d.k);
                            eVarL.b(!(b10.f11573t == LayoutDirection.Rtl) ? o0.d.f36222t : o0.d.f36220r);
                        }
                        if (E.y(iVar)) {
                            eVarL.b(o0.d.f36214l);
                            eVarL.b(!(b10.f11573t == LayoutDirection.Rtl) ? o0.d.f36220r : o0.d.f36222t);
                        }
                    }
                }
                androidx.compose.ui.semantics.i iVar2 = (androidx.compose.ui.semantics.i) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12154p);
                if (iVar2 == null || aVar9 == null) {
                    z11 = true;
                } else {
                    if (!((androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12146f) == null && androidx.compose.ui.semantics.l.c(pVar.h(), androidx.compose.ui.semantics.r.f12145e) == null) ? false : true)) {
                        eVarL.p("android.widget.ScrollView");
                    }
                    z11 = true;
                    if (((Number) iVar2.f12105b.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                        eVarL.z(true);
                    }
                    if (F.a(pVar)) {
                        if (E.z(iVar2)) {
                            eVarL.b(o0.d.k);
                            eVarL.b(o0.d.f36221s);
                        }
                        if (E.y(iVar2)) {
                            eVarL.b(o0.d.f36214l);
                            eVarL.b(o0.d.f36219q);
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0839x.a(eVarL, pVar);
                }
                eVarL.w((CharSequence) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12144d));
                if (F.a(pVar)) {
                    androidx.compose.ui.semantics.a aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12119q);
                    if (aVar10 != null) {
                        eVarL.b(new o0.d(262144, aVar10.f12090a));
                    }
                    androidx.compose.ui.semantics.a aVar11 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12120r);
                    if (aVar11 != null) {
                        eVarL.b(new o0.d(524288, aVar11.f12090a));
                    }
                    androidx.compose.ui.semantics.a aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12121s);
                    if (aVar12 != null) {
                        eVarL.b(new o0.d(1048576, aVar12.f12090a));
                    }
                    androidx.compose.ui.semantics.u uVar7 = androidx.compose.ui.semantics.j.f12123u;
                    if (linkedHashMap.containsKey(uVar7)) {
                        List list5 = (List) kVar.a(uVar7);
                        if (list5.size() >= 32) {
                            throw new IllegalStateException("Can't have more than 32 custom actions for one widget");
                        }
                        androidx.collection.E e12 = new androidx.collection.E(0);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (p239t.a.a(e11.c, i3, e11.f8033a) < 0) {
                            z11 = false;
                        }
                        if (z11) {
                            Map map = (Map) e11.d(i3);
                            ArrayList arrayListS0 = kotlin.collections.p.S0(iArr3);
                            ArrayList arrayList3 = new ArrayList();
                            int size3 = list5.size();
                            int i17 = 0;
                            while (i17 < size3) {
                                androidx.compose.ui.semantics.d dVar = (androidx.compose.ui.semantics.d) list5.get(i17);
                                kotlin.jvm.internal.h.d(map);
                                int i18 = size3;
                                String str2 = dVar.f12097a;
                                if (map.containsKey(str2)) {
                                    Integer num = (Integer) map.get(str2);
                                    kotlin.jvm.internal.h.d(num);
                                    e12.e(num.intValue(), str2);
                                    linkedHashMap2.put(str2, num);
                                    arrayListS0.remove(num);
                                    eVarL.b(new o0.d(num.intValue(), str2));
                                } else {
                                    arrayList3.add(dVar);
                                }
                                i17++;
                                size3 = i18;
                                map = map;
                            }
                            int size4 = arrayList3.size();
                            for (int i19 = 0; i19 < size4; i19++) {
                                androidx.compose.ui.semantics.d dVar2 = (androidx.compose.ui.semantics.d) arrayList3.get(i19);
                                int iIntValue2 = ((Number) arrayListS0.get(i19)).intValue();
                                String str3 = dVar2.f12097a;
                                e12.e(iIntValue2, str3);
                                linkedHashMap2.put(str3, Integer.valueOf(iIntValue2));
                                eVarL.b(new o0.d(iIntValue2, str3));
                            }
                        } else {
                            int size5 = list5.size();
                            for (int i20 = 0; i20 < size5; i20++) {
                                androidx.compose.ui.semantics.d dVar3 = (androidx.compose.ui.semantics.d) list5.get(i20);
                                int i21 = iArr3[i20];
                                String str4 = dVar3.f12097a;
                                e12.e(i21, str4);
                                linkedHashMap2.put(str4, Integer.valueOf(i21));
                                eVarL.b(new o0.d(i21, str4));
                            }
                        }
                        e10.f11822p.e(i3, e12);
                        e11.e(i3, linkedHashMap2);
                    }
                }
                eVarL.y(e10.u(pVar));
                Integer num2 = (Integer) e10.f11799C.get(Integer.valueOf(i3));
                if (num2 != null) {
                    androidx.compose.ui.viewinterop.c cVarL2 = F.l(rVar.getAndroidViewsHandler$ui_release(), num2.intValue());
                    if (cVarL2 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(cVarL2);
                    } else {
                        accessibilityNodeInfo2.setTraversalBefore(rVar, num2.intValue());
                    }
                    e10.b(i3, accessibilityNodeInfo2, e10.f11801E, null);
                }
                Integer num3 = (Integer) e10.f11800D.get(Integer.valueOf(i3));
                if (num3 != null && (cVarL = F.l(rVar.getAndroidViewsHandler$ui_release(), num3.intValue())) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(cVarL);
                    e10.b(i3, accessibilityNodeInfo2, e10.f11802F, null);
                }
                accessibilityNodeInfo = accessibilityNodeInfo2;
            }
        }
        if (e10.f11819m && i3 == e10.k) {
            e10.f11818l = accessibilityNodeInfo;
        }
        return accessibilityNodeInfo;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i3) {
        return createAccessibilityNodeInfo(this.f12079a.k);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:182:0x031d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0321  */
    /* JADX WARN: Code duplicated, block: B:185:0x0323  */
    /* JADX WARN: Code duplicated, block: B:188:0x0328  */
    /* JADX WARN: Code duplicated, block: B:189:0x032a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0330  */
    /* JADX WARN: Code duplicated, block: B:193:0x0332  */
    /* JADX WARN: Code duplicated, block: B:196:0x0338  */
    /* JADX WARN: Code duplicated, block: B:197:0x033a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0340  */
    /* JADX WARN: Code duplicated, block: B:201:0x0342  */
    /* JADX WARN: Code duplicated, block: B:204:0x0348  */
    /* JADX WARN: Code duplicated, block: B:205:0x034a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0356  */
    /* JADX WARN: Code duplicated, block: B:219:0x0362  */
    /* JADX WARN: Code duplicated, block: B:222:0x0367  */
    /* JADX WARN: Code duplicated, block: B:224:0x0379  */
    /* JADX WARN: Code duplicated, block: B:226:0x037d  */
    /* JADX WARN: Code duplicated, block: B:228:0x0387  */
    /* JADX WARN: Code duplicated, block: B:229:0x0389  */
    /* JADX WARN: Code duplicated, block: B:233:0x038f  */
    /* JADX WARN: Code duplicated, block: B:236:0x0394  */
    /* JADX WARN: Code duplicated, block: B:238:0x0399  */
    /* JADX WARN: Code duplicated, block: B:240:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:243:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:245:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:248:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:250:0x03df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:269:0x0413  */
    /* JADX WARN: Code duplicated, block: B:271:0x041d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x0425 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0427  */
    /* JADX WARN: Code duplicated, block: B:278:0x042c  */
    /* JADX WARN: Code duplicated, block: B:281:0x0433  */
    /* JADX WARN: Code duplicated, block: B:357:0x054b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0567  */
    /* JADX WARN: Code duplicated, block: B:369:0x0579  */
    /* JADX WARN: Code duplicated, block: B:371:0x057d  */
    /* JADX WARN: Code duplicated, block: B:373:0x0592  */
    /* JADX WARN: Code duplicated, block: B:375:0x0596  */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x016d, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Type inference failed for: r0v185, types: [dc.a, kotlin.jvm.internal.Lambda] */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAction(int r21, int r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instruction units count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.C0841y.performAction(int, int, android.os.Bundle):boolean");
    }
}
