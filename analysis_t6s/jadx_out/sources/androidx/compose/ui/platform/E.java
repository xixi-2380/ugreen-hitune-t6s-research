package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.C0863b;
import androidx.p011lifecycle.InterfaceC0949g;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.protobuf.DescriptorProtos;
import com.tencent.bugly.BuglyStrategy;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends C0863b implements InterfaceC0949g {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final int[] f11796N = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Object f11797A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final androidx.collection.g f11798B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashMap f11799C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final HashMap f11800D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f11801E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f11802F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final p056e1.h f11803G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final LinkedHashMap f11804H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public B f11805I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f11806J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final RunnableC0826q f11807K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList f11808L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Function1 f11809M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11811b = Integer.MIN_VALUE;
    public final Function1 c = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(this.this$0.f11810a.getParent().requestSendAccessibilityEvent(this.this$0.f11810a, accessibilityEvent));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityManager f11812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0831t f11813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0833u f11814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f11815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus f11816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f11817i;
    public final o0.h j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AccessibilityNodeInfo f11818l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11819m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f11820n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f11821o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.collection.E f11822p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.collection.E f11823q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11824r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f11825s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.collection.g f11826t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f11827u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11828v;
    public N.e w;
    public final androidx.collection.f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.collection.g f11829y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public A f11830z;

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.platform.t] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.platform.u] */
    public E(r rVar) {
        this.f11810a = rVar;
        Object systemService = rVar.getContext().getSystemService("accessibility");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f11812d = accessibilityManager;
        this.f11813e = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.t
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z10) {
                E e10 = this.f12059a;
                e10.f11815g = z10 ? e10.f11812d.getEnabledAccessibilityServiceList(-1) : EmptyList.INSTANCE;
            }
        };
        this.f11814f = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.u
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                E e10 = this.f12061a;
                e10.f11815g = e10.f11812d.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f11815g = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f11816h = AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_ORIGINAL;
        this.f11817i = new Handler(Looper.getMainLooper());
        this.j = new o0.h(new C0841y(this));
        this.k = Integer.MIN_VALUE;
        this.f11820n = new HashMap();
        this.f11821o = new HashMap();
        this.f11822p = new androidx.collection.E(0);
        this.f11823q = new androidx.collection.E(0);
        this.f11824r = -1;
        this.f11826t = new androidx.collection.g(0);
        this.f11827u = kotlinx.coroutines.channels.l.a(1, 6, null);
        this.f11828v = true;
        this.x = new androidx.collection.f(0);
        this.f11829y = new androidx.collection.g(0);
        this.f11797A = kotlin.collections.E.J();
        this.f11798B = new androidx.collection.g(0);
        this.f11799C = new HashMap();
        this.f11800D = new HashMap();
        this.f11801E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f11802F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f11803G = new p056e1.h(16);
        this.f11804H = new LinkedHashMap();
        this.f11805I = new B(rVar.getSemanticsOwner().a(), kotlin.collections.E.J());
        rVar.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0835v(this, 0));
        this.f11807K = new RunnableC0826q(this, 1);
        this.f11808L = new ArrayList();
        this.f11809M = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((G0) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(G0 g3) {
                E e10 = this.this$0;
                int[] iArr = E.f11796N;
                e10.getClass();
                if (g3.f11837b.contains(g3)) {
                    e10.f11810a.getSnapshotObserver().b(g3, e10.f11809M, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(g3, e10));
                }
            }
        };
    }

    public static /* synthetic */ void F(E e10, int i3, int i10, Integer num, int i11) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        e10.E(i3, i10, num, null);
    }

    public static CharSequence M(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int length = charSequence.length();
        int i3 = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
        if (length <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(DescriptorProtos.Edition.EDITION_99999_TEST_ONLY_VALUE)) && Character.isLowSurrogate(charSequence.charAt(BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH))) {
            i3 = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i3);
        kotlin.jvm.internal.h.e(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    public static boolean o(androidx.compose.ui.semantics.p pVar) {
        ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.f12138B);
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        androidx.compose.ui.semantics.h hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12157s);
        boolean z10 = toggleableState != null;
        if (((Boolean) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12137A)) == null || (hVar != null && hVar.f12103a == 4)) {
            return z10;
        }
        return true;
    }

    public static String r(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.text.f fVar;
        if (pVar == null) {
            return null;
        }
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        LinkedHashMap linkedHashMap = kVar.f12126a;
        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12142a;
        if (linkedHashMap.containsKey(uVar)) {
            return p195p6.a.o(",", (List) kVar.a(uVar));
        }
        if (linkedHashMap.containsKey(androidx.compose.ui.semantics.j.f12112h)) {
            androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.x);
            if (fVar2 != null) {
                return fVar2.f12237a;
            }
            return null;
        }
        List list = (List) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12159u);
        if (list == null || (fVar = (androidx.compose.ui.text.f) kotlin.collections.s.E0(list)) == null) {
            return null;
        }
        return fVar.f12237a;
    }

    public static androidx.compose.ui.text.z s(androidx.compose.ui.semantics.k kVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.f12106a);
        if (aVar == null || (function1 = (Function1) aVar.f12091b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (androidx.compose.ui.text.z) arrayList.get(0);
    }

    public static final boolean x(androidx.compose.ui.semantics.i iVar, float f10) {
        p051dc.a aVar = iVar.f12104a;
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO || ((Number) aVar.invoke()).floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return f10 > CropImageView.DEFAULT_ASPECT_RATIO && ((Number) aVar.invoke()).floatValue() < ((Number) iVar.f12105b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean y(androidx.compose.ui.semantics.i iVar) {
        p051dc.a aVar = iVar.f12104a;
        boolean z10 = iVar.c;
        if (((Number) aVar.invoke()).floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO || z10) {
            return ((Number) aVar.invoke()).floatValue() < ((Number) iVar.f12105b.invoke()).floatValue() && z10;
        }
        return true;
    }

    public static final boolean z(androidx.compose.ui.semantics.i iVar) {
        p051dc.a aVar = iVar.f12104a;
        boolean z10 = iVar.c;
        if (((Number) aVar.invoke()).floatValue() >= ((Number) iVar.f12105b.invoke()).floatValue() || z10) {
            return ((Number) aVar.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO && z10;
        }
        return true;
    }

    public final int A(int i3) {
        if (i3 == this.f11810a.getSemanticsOwner().a().f12135g) {
            return -1;
        }
        return i3;
    }

    public final void B(androidx.compose.ui.semantics.p pVar, B b10) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listG = pVar.g(false, true);
        androidx.compose.ui.node.B b11 = pVar.c;
        int size = listG.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) listG.get(i3);
            Map mapN = n();
            int i10 = pVar2.f12135g;
            if (mapN.containsKey(Integer.valueOf(i10))) {
                if (!b10.c.contains(Integer.valueOf(i10))) {
                    w(b11);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i10));
            }
        }
        Iterator it = b10.c.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                w(b11);
                return;
            }
        }
        List listG2 = pVar.g(false, true);
        int size2 = listG2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            androidx.compose.ui.semantics.p pVar3 = (androidx.compose.ui.semantics.p) listG2.get(i11);
            if (n().containsKey(Integer.valueOf(pVar3.f12135g))) {
                Object obj = this.f11804H.get(Integer.valueOf(pVar3.f12135g));
                kotlin.jvm.internal.h.d(obj);
                B(pVar3, (B) obj);
            }
        }
    }

    public final void C(androidx.compose.ui.semantics.p pVar, B b10) {
        List listG = pVar.g(false, true);
        int size = listG.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) listG.get(i3);
            if (n().containsKey(Integer.valueOf(pVar2.f12135g)) && !b10.c.contains(Integer.valueOf(pVar2.f12135g))) {
                N(pVar2);
            }
        }
        LinkedHashMap linkedHashMap = this.f11804H;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!n().containsKey(entry.getKey())) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue);
                androidx.collection.f fVar = this.x;
                if (fVar.containsKey(numValueOf)) {
                    fVar.remove(Integer.valueOf(iIntValue));
                } else {
                    this.f11829y.add(Integer.valueOf(iIntValue));
                }
            }
        }
        List listG2 = pVar.g(false, true);
        int size2 = listG2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            androidx.compose.ui.semantics.p pVar3 = (androidx.compose.ui.semantics.p) listG2.get(i10);
            Map mapN = n();
            int i11 = pVar3.f12135g;
            if (mapN.containsKey(Integer.valueOf(i11)) && linkedHashMap.containsKey(Integer.valueOf(i11))) {
                Object obj = linkedHashMap.get(Integer.valueOf(i11));
                kotlin.jvm.internal.h.d(obj);
                C(pVar3, (B) obj);
            }
        }
    }

    public final boolean D(AccessibilityEvent accessibilityEvent) {
        if (!t()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f11819m = true;
        }
        try {
            return ((Boolean) this.c.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f11819m = false;
        }
    }

    public final boolean E(int i3, int i10, Integer num, List list) {
        if (i3 == Integer.MIN_VALUE) {
            return false;
        }
        if (!t() && this.w == null) {
            return false;
        }
        AccessibilityEvent accessibilityEventH = h(i3, i10);
        if (num != null) {
            accessibilityEventH.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventH.setContentDescription(p195p6.a.o(",", list));
        }
        return D(accessibilityEventH);
    }

    public final void G(int i3, int i10, String str) {
        AccessibilityEvent accessibilityEventH = h(A(i3), 32);
        accessibilityEventH.setContentChangeTypes(i10);
        if (str != null) {
            accessibilityEventH.getText().add(str);
        }
        D(accessibilityEventH);
    }

    public final void H(int i3) {
        A a2 = this.f11830z;
        if (a2 != null) {
            androidx.compose.ui.semantics.p pVar = a2.f11767a;
            if (i3 != pVar.f12135g) {
                return;
            }
            if (SystemClock.uptimeMillis() - a2.f11771f <= 1000) {
                AccessibilityEvent accessibilityEventH = h(A(pVar.f12135g), 131072);
                accessibilityEventH.setFromIndex(a2.f11769d);
                accessibilityEventH.setToIndex(a2.f11770e);
                accessibilityEventH.setAction(a2.f11768b);
                accessibilityEventH.setMovementGranularity(a2.c);
                accessibilityEventH.getText().add(r(pVar));
                D(accessibilityEventH);
            }
        }
        this.f11830z = null;
    }

    public final void I(androidx.compose.ui.node.B b10, androidx.collection.g gVar) {
        androidx.compose.ui.semantics.k kVarM;
        androidx.compose.ui.node.B bE;
        if (b10.A() && !this.f11810a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(b10)) {
            androidx.collection.g gVar2 = this.f11826t;
            int i3 = gVar2.c;
            for (int i10 = 0; i10 < i3; i10++) {
                if (F.h((androidx.compose.ui.node.B) gVar2.f8050b[i10], b10)) {
                    return;
                }
            }
            if (!b10.f11577z.h(8)) {
                b10 = F.e(b10, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(androidx.compose.ui.node.B b11) {
                        return Boolean.valueOf(b11.f11577z.h(8));
                    }
                });
            }
            if (b10 == null || (kVarM = b10.m()) == null) {
                return;
            }
            if (!kVarM.f12127b && (bE = F.e(b10, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(androidx.compose.ui.node.B b11) {
                    androidx.compose.ui.semantics.k kVarM2 = b11.m();
                    boolean z10 = false;
                    if (kVarM2 != null && kVarM2.f12127b) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
            })) != null) {
                b10 = bE;
            }
            int i11 = b10.f11558b;
            if (gVar.add(Integer.valueOf(i11))) {
                F(this, A(i11), 2048, 1, 8);
            }
        }
    }

    public final void J(androidx.compose.ui.node.B b10) {
        if (b10.A() && !this.f11810a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(b10)) {
            int i3 = b10.f11558b;
            androidx.compose.ui.semantics.i iVar = (androidx.compose.ui.semantics.i) this.f11820n.get(Integer.valueOf(i3));
            androidx.compose.ui.semantics.i iVar2 = (androidx.compose.ui.semantics.i) this.f11821o.get(Integer.valueOf(i3));
            if (iVar == null && iVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventH = h(i3, 4096);
            if (iVar != null) {
                accessibilityEventH.setScrollX((int) ((Number) iVar.f12104a.invoke()).floatValue());
                accessibilityEventH.setMaxScrollX((int) ((Number) iVar.f12105b.invoke()).floatValue());
            }
            if (iVar2 != null) {
                accessibilityEventH.setScrollY((int) ((Number) iVar2.f12104a.invoke()).floatValue());
                accessibilityEventH.setMaxScrollY((int) ((Number) iVar2.f12105b.invoke()).floatValue());
            }
            D(accessibilityEventH);
        }
    }

    public final boolean K(androidx.compose.ui.semantics.p pVar, int i3, int i10, boolean z10) {
        String strR;
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        int i11 = pVar.f12135g;
        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.j.f12111g;
        if (kVar.f12126a.containsKey(uVar) && F.a(pVar)) {
            p051dc.o oVar = (p051dc.o) ((androidx.compose.ui.semantics.a) pVar.f12132d.a(uVar)).f12091b;
            if (oVar != null) {
                return ((Boolean) oVar.invoke(Integer.valueOf(i3), Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
            }
        } else if ((i3 != i10 || i10 != this.f11824r) && (strR = r(pVar)) != null) {
            if (i3 < 0 || i3 != i10 || i10 > strR.length()) {
                i3 = -1;
            }
            this.f11824r = i3;
            boolean z11 = strR.length() > 0;
            D(i(A(i11), z11 ? Integer.valueOf(this.f11824r) : null, z11 ? Integer.valueOf(this.f11824r) : null, z11 ? Integer.valueOf(strR.length()) : null, strR));
            H(i11);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00be A[EDGE_INSN: B:28:0x00be->B:29:0x00d2 BREAK  A[LOOP:2: B:17:0x0050->B:27:0x00bb]] */
    public final ArrayList L(ArrayList arrayList, boolean z10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            j((androidx.compose.ui.semantics.p) arrayList.get(i3), arrayList2, linkedHashMap);
        }
        ArrayList arrayList3 = new ArrayList();
        int iA0 = kotlin.collections.t.a0(arrayList2);
        if (iA0 >= 0) {
            int i10 = 0;
            while (true) {
                androidx.compose.ui.semantics.p pVar = (androidx.compose.ui.semantics.p) arrayList2.get(i10);
                if (i10 == 0) {
                    arrayList3.add(new Pair(pVar.f(), kotlin.collections.t.d0(pVar)));
                    break;
                }
                float f10 = pVar.f().f1556b;
                float f11 = pVar.f().f1557d;
                boolean z11 = f10 >= f11;
                int iA1 = kotlin.collections.t.a0(arrayList3);
                if (iA1 < 0) {
                    arrayList3.add(new Pair(pVar.f(), kotlin.collections.t.d0(pVar)));
                    break;
                }
                int i11 = 0;
                while (true) {
                    F.d dVar = (F.d) ((Pair) arrayList3.get(i11)).getFirst();
                    float f12 = dVar.f1556b;
                    float f13 = dVar.f1557d;
                    boolean z12 = f12 >= f13;
                    if (!z11 && !z12 && Math.max(f10, f12) < Math.min(f11, f13)) {
                        arrayList3.set(i11, new Pair(new F.d(Math.max(dVar.f1555a, CropImageView.DEFAULT_ASPECT_RATIO), Math.max(dVar.f1556b, f10), Math.min(dVar.c, Float.POSITIVE_INFINITY), Math.min(f13, f11)), ((Pair) arrayList3.get(i11)).getSecond()));
                        ((List) ((Pair) arrayList3.get(i11)).getSecond()).add(pVar);
                        break;
                    }
                    if (i11 == iA1) {
                        arrayList3.add(new Pair(pVar.f(), kotlin.collections.t.d0(pVar)));
                        break;
                    }
                    i11++;
                }
                if (i10 == iA0) {
                    break;
                }
                i10++;
            }
        }
        kotlin.collections.x.k0(arrayList3, C0843z.f12081d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i12 = 0; i12 < size2; i12++) {
            Pair pair = (Pair) arrayList3.get(i12);
            kotlin.collections.x.k0((List) pair.getSecond(), new N4.d(new P5.k(z10 ? C0843z.c : C0843z.f12080b, androidx.compose.ui.node.B.f11547M), 1));
            arrayList4.addAll((Collection) pair.getSecond());
        }
        final AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2 androidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2 = new Function2() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2
            @Override // kotlin.jvm.functions.Function2
            public final Integer invoke(androidx.compose.ui.semantics.p pVar2, androidx.compose.ui.semantics.p pVar3) {
                androidx.compose.ui.semantics.k kVarH = pVar2.h();
                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12152n;
                AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1 androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1 = new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1
                    @Override // p051dc.a
                    public final Float invoke() {
                        return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                };
                return Integer.valueOf(Float.compare(((Number) kVarH.b(uVar, androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1)).floatValue(), ((Number) pVar3.h().b(uVar, androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1)).floatValue()));
            }
        };
        kotlin.collections.x.k0(arrayList4, new Comparator() { // from class: androidx.compose.ui.platform.s
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) androidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2.invoke(obj, obj2)).intValue();
            }
        });
        int size3 = 0;
        while (size3 <= kotlin.collections.t.a0(arrayList4)) {
            List list = (List) linkedHashMap.get(Integer.valueOf(((androidx.compose.ui.semantics.p) arrayList4.get(size3)).f12135g));
            if (list != null) {
                if (u((androidx.compose.ui.semantics.p) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void N(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        N.a aVarC;
        AutofillId autofillIdD;
        androidx.compose.ui.node.Y yC;
        String strB;
        Function1 function2;
        if (this.w == null) {
            return;
        }
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        int i3 = pVar.f12135g;
        Boolean bool = (Boolean) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.w);
        if (this.f11816h == AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_ORIGINAL && kotlin.jvm.internal.h.b(bool, Boolean.TRUE)) {
            androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.j);
            if (aVar2 != null && (function2 = (Function1) aVar2.f12091b) != null) {
            }
        } else if (this.f11816h == AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_TRANSLATED && kotlin.jvm.internal.h.b(bool, Boolean.FALSE) && (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.j)) != null && (function1 = (Function1) aVar.f12091b) != null) {
        }
        N.e eVar = this.w;
        N.j jVar = null;
        jVar = null;
        jVar = null;
        jVar = null;
        jVar = null;
        jVar = null;
        if (eVar != null && Build.VERSION.SDK_INT >= 29 && (aVarC = F0.a.C(this.f11810a)) != null) {
            androidx.compose.ui.semantics.p pVarI = pVar.i();
            if (pVarI != null) {
                autofillIdD = eVar.c(pVarI.f12135g);
                if (autofillIdD != null) {
                }
            } else {
                autofillIdD = aVarC.d();
            }
            N.j jVarG = eVar.g(autofillIdD, i3);
            if (jVarG != null) {
                ViewStructure viewStructure = jVarG.f3509a;
                ViewStructure viewStructure2 = jVarG.f3509a;
                androidx.compose.ui.semantics.k kVar2 = pVar.f12132d;
                if (!kVar2.f12126a.containsKey(androidx.compose.ui.semantics.r.f12139C)) {
                    List list = (List) androidx.compose.ui.semantics.l.c(kVar2, androidx.compose.ui.semantics.r.f12159u);
                    if (list != null) {
                        N.i.a(viewStructure, "android.widget.TextView");
                        N.i.d(viewStructure, p195p6.a.o(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, list));
                    }
                    androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.l.c(kVar2, androidx.compose.ui.semantics.r.x);
                    if (fVar != null) {
                        N.i.a(viewStructure, "android.widget.EditText");
                        N.i.d(viewStructure, fVar);
                    }
                    List list2 = (List) androidx.compose.ui.semantics.l.c(kVar2, androidx.compose.ui.semantics.r.f12142a);
                    if (list2 != null) {
                        N.i.b(viewStructure2, p195p6.a.o(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, list2));
                    }
                    androidx.compose.ui.semantics.h hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.l.c(kVar2, androidx.compose.ui.semantics.r.f12157s);
                    if (hVar != null && (strB = F.b(hVar.f12103a)) != null) {
                        N.i.a(viewStructure, strB);
                    }
                    androidx.compose.ui.text.z zVarS = s(kVar2);
                    if (zVarS != null) {
                        androidx.compose.ui.text.y yVar = zVarS.f12468a;
                        androidx.compose.ui.text.B b10 = yVar.f12461b;
                        T.b bVar = yVar.f12465g;
                        N.i.e(viewStructure2, bVar.i0() * bVar.b() * T.m.c(b10.f12170a.f12444b), 0, 0, 0);
                    }
                    androidx.compose.ui.semantics.p pVarI2 = pVar.i();
                    F.d dVarY = F.d.f1554e;
                    if (pVarI2 != null && (yC = pVar.c()) != null) {
                        androidx.compose.ui.node.Y y6 = yC.O0().f11766m ? yC : null;
                        if (y6 != null) {
                            dVarY = androidx.compose.ui.node.E.y(pVarI2.f12130a, 8).y(y6, true);
                        }
                    }
                    N.i.c(viewStructure2, (int) dVarY.f1555a, (int) dVarY.f1556b, 0, 0, (int) dVarY.g(), (int) dVarY.d());
                    jVar = jVarG;
                }
            }
        }
        if (jVar != null) {
            Integer numValueOf = Integer.valueOf(i3);
            androidx.collection.g gVar = this.f11829y;
            if (gVar.contains(numValueOf)) {
                gVar.remove(Integer.valueOf(i3));
            } else {
                this.x.put(Integer.valueOf(i3), jVar);
            }
        }
        List listG = pVar.g(false, true);
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            N((androidx.compose.ui.semantics.p) listG.get(i10));
        }
    }

    public final void O(androidx.compose.ui.semantics.p pVar) {
        if (this.w == null) {
            return;
        }
        int i3 = pVar.f12135g;
        Integer numValueOf = Integer.valueOf(i3);
        androidx.collection.f fVar = this.x;
        if (fVar.containsKey(numValueOf)) {
            fVar.remove(Integer.valueOf(i3));
        } else {
            this.f11829y.add(Integer.valueOf(i3));
        }
        List listG = pVar.g(false, true);
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            O((androidx.compose.ui.semantics.p) listG.get(i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    public final void b(int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        androidx.compose.ui.semantics.p pVar;
        long jO;
        H0 h10 = (H0) n().get(Integer.valueOf(i3));
        if (h10 == null || (pVar = h10.f11842a) == null) {
            return;
        }
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        LinkedHashMap linkedHashMap = kVar.f12126a;
        String strR = r(pVar);
        if (kotlin.jvm.internal.h.b(str, this.f11801E)) {
            Integer num = (Integer) this.f11799C.get(Integer.valueOf(i3));
            if (num != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.h.b(str, this.f11802F)) {
            Integer num2 = (Integer) this.f11800D.get(Integer.valueOf(i3));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!linkedHashMap.containsKey(androidx.compose.ui.semantics.j.f12106a) || bundle == null || !kotlin.jvm.internal.h.b(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12158t;
            if (!linkedHashMap.containsKey(uVar) || bundle == null || !kotlin.jvm.internal.h.b(str, "androidx.compose.ui.semantics.testTag")) {
                if (kotlin.jvm.internal.h.b(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, pVar.f12135g);
                    return;
                }
                return;
            } else {
                String str2 = (String) androidx.compose.ui.semantics.l.c(kVar, uVar);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i10 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i11 > 0 && i10 >= 0) {
            if (i10 < (strR != null ? strR.length() : Integer.MAX_VALUE)) {
                androidx.compose.ui.text.z zVarS = s(kVar);
                if (zVarS == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i12 = 0; i12 < i11; i12++) {
                    int i13 = i10 + i12;
                    RectF rectF = null;
                    if (i13 >= zVarS.f12468a.f12460a.f12237a.length()) {
                        arrayList.add(null);
                    } else {
                        F.d dVarB = zVarS.b(i13);
                        androidx.compose.ui.node.Y yC = pVar.c();
                        if (yC == null) {
                            jO = F.c.f1550b;
                        } else {
                            if (!yC.O0().f11766m) {
                                yC = null;
                            }
                            if (yC != null) {
                                jO = AbstractC0760q.o(yC);
                            } else {
                                jO = F.c.f1550b;
                            }
                        }
                        F.d dVarK = dVarB.k(jO);
                        F.d dVarE = pVar.e();
                        F.d dVarH = dVarK.i(dVarE) ? dVarK.h(dVarE) : null;
                        if (dVarH != null) {
                            long jB = p000a.a.b(dVarH.f1555a, dVarH.f1556b);
                            r rVar = this.f11810a;
                            long jQ = rVar.q(jB);
                            long jQ2 = rVar.q(p000a.a.b(dVarH.c, dVarH.f1557d));
                            rectF = new RectF(F.c.d(jQ), F.c.e(jQ), F.c.d(jQ2), F.c.e(jQ2));
                        }
                        arrayList.add(rectF);
                    }
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect e(H0 h10) {
        Rect rect = h10.f11843b;
        long jB = p000a.a.b(rect.left, rect.top);
        r rVar = this.f11810a;
        long jQ = rVar.q(jB);
        long jQ2 = rVar.q(p000a.a.b(rect.right, rect.bottom));
        return new Rect((int) Math.floor(F.c.d(jQ)), (int) Math.floor(F.c.e(jQ)), (int) Math.ceil(F.c.d(jQ2)), (int) Math.ceil(F.c.e(jQ2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0033, B:25:0x0067, B:29:0x007b, B:31:0x0083, B:37:0x0091, B:38:0x0094, B:40:0x009a, B:42:0x009f, B:43:0x00ae, B:45:0x00b5, B:46:0x00be, B:20:0x0050), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0033, B:25:0x0067, B:29:0x007b, B:31:0x0083, B:37:0x0091, B:38:0x0094, B:40:0x009a, B:42:0x009f, B:43:0x00ae, B:45:0x00b5, B:46:0x00be, B:20:0x0050), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0033, B:25:0x0067, B:29:0x007b, B:31:0x0083, B:37:0x0091, B:38:0x0094, B:40:0x009a, B:42:0x009f, B:43:0x00ae, B:45:0x00b5, B:46:0x00be, B:20:0x0050), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0039, LOOP:0: B:41:0x009d->B:42:0x009f, LOOP_END, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0033, B:25:0x0067, B:29:0x007b, B:31:0x0083, B:37:0x0091, B:38:0x0094, B:40:0x009a, B:42:0x009f, B:43:0x00ae, B:45:0x00b5, B:46:0x00be, B:20:0x0050), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0033, B:25:0x0067, B:29:0x007b, B:31:0x0083, B:37:0x0091, B:38:0x0094, B:40:0x009a, B:42:0x009f, B:43:0x00ae, B:45:0x00b5, B:46:0x00be, B:20:0x0050), top: B:58:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
    
        if (kotlinx.coroutines.D.m(100, r0) == r1) goto L48;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00d9 -> B:14:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.E.f(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    public final boolean g(int i3, long j, boolean z10) {
        androidx.compose.ui.semantics.u uVar;
        boolean z11;
        androidx.compose.ui.semantics.i iVar;
        if (kotlin.jvm.internal.h.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Collection collectionValues = n().values();
            if (!F.c.b(j, F.c.f1551d)) {
                if (Float.isNaN(F.c.d(j)) || Float.isNaN(F.c.e(j))) {
                    throw new IllegalStateException("Offset argument contained a NaN value.");
                }
                if (z10) {
                    uVar = androidx.compose.ui.semantics.r.f12154p;
                } else {
                    if (z10) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uVar = androidx.compose.ui.semantics.r.f12153o;
                }
                Collection<H0> collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (H0 h10 : collection) {
                        Rect rect = h10.f11843b;
                        float f10 = rect.left;
                        float f11 = rect.top;
                        float f12 = rect.right;
                        float f13 = rect.bottom;
                        if (F.c.d(j) < f10 || F.c.d(j) >= f12 || F.c.e(j) < f11 || F.c.e(j) >= f13 || (iVar = (androidx.compose.ui.semantics.i) androidx.compose.ui.semantics.l.c(h10.f11842a.h(), uVar)) == null) {
                            z11 = false;
                        } else {
                            p051dc.a aVar = iVar.f12104a;
                            boolean z12 = iVar.c;
                            int i10 = z12 ? -i3 : i3;
                            if (i3 == 0 && z12) {
                                i10 = -1;
                            }
                            if (i10 >= 0 ? ((Number) aVar.invoke()).floatValue() >= ((Number) iVar.f12105b.invoke()).floatValue() : ((Number) aVar.invoke()).floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                        }
                        if (z11) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.core.view.C0863b
    public final o0.h getAccessibilityNodeProvider(View view) {
        return this.j;
    }

    public final AccessibilityEvent h(int i3, int i10) {
        H0 h10;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        r rVar = this.f11810a;
        accessibilityEventObtain.setPackageName(rVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(rVar, i3);
        if (t() && (h10 = (H0) n().get(Integer.valueOf(i3))) != null) {
            accessibilityEventObtain.setPassword(h10.f11842a.h().f12126a.containsKey(androidx.compose.ui.semantics.r.f12139C));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent i(int i3, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventH = h(i3, 8192);
        if (num != null) {
            accessibilityEventH.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventH.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventH.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventH.getText().add(charSequence);
        }
        return accessibilityEventH;
    }

    public final void j(androidx.compose.ui.semantics.p pVar, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        androidx.compose.ui.node.B b10 = pVar.c;
        boolean z10 = pVar.f12131b;
        int i3 = pVar.f12135g;
        boolean z11 = b10.f11573t == LayoutDirection.Rtl;
        boolean zBooleanValue = ((Boolean) pVar.h().b(androidx.compose.ui.semantics.r.f12150l, new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1
            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        })).booleanValue();
        if ((zBooleanValue || u(pVar)) && n().keySet().contains(Integer.valueOf(i3))) {
            arrayList.add(pVar);
        }
        if (zBooleanValue) {
            linkedHashMap.put(Integer.valueOf(i3), L(kotlin.collections.s.g1(pVar.g(!z10, false)), z11));
            return;
        }
        List listG = pVar.g(!z10, false);
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            j((androidx.compose.ui.semantics.p) listG.get(i10), arrayList, linkedHashMap);
        }
    }

    public final int k(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        if (!kVar.f12126a.containsKey(androidx.compose.ui.semantics.r.f12142a)) {
            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12161y;
            if (kVar.f12126a.containsKey(uVar)) {
                return (int) (((androidx.compose.ui.text.A) kVar.a(uVar)).f12168a & 4294967295L);
            }
        }
        return this.f11824r;
    }

    public final int m(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        if (!kVar.f12126a.containsKey(androidx.compose.ui.semantics.r.f12142a)) {
            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12161y;
            if (kVar.f12126a.containsKey(uVar)) {
                return (int) (((androidx.compose.ui.text.A) kVar.a(uVar)).f12168a >> 32);
            }
        }
        return this.f11824r;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final Map n() {
        if (this.f11828v) {
            this.f11828v = false;
            androidx.compose.ui.semantics.p pVarA = this.f11810a.getSemanticsOwner().a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            androidx.compose.ui.node.B b10 = pVarA.c;
            if (b10.B() && b10.A()) {
                F.d dVarE = pVarA.e();
                F.f(new Region(p078fc.b.X(dVarE.f1555a), p078fc.b.X(dVarE.f1556b), p078fc.b.X(dVarE.c), p078fc.b.X(dVarE.f1557d)), pVarA, linkedHashMap, pVarA, new Region());
            }
            this.f11797A = linkedHashMap;
            if (t()) {
                HashMap map = this.f11799C;
                map.clear();
                HashMap map2 = this.f11800D;
                map2.clear();
                H0 h10 = (H0) n().get(-1);
                androidx.compose.ui.semantics.p pVar = h10 != null ? h10.f11842a : null;
                kotlin.jvm.internal.h.d(pVar);
                int i3 = 1;
                ArrayList arrayListL = L(kotlin.collections.t.d0(pVar), pVar.c.f11573t == LayoutDirection.Rtl);
                int iA0 = kotlin.collections.t.a0(arrayListL);
                if (1 <= iA0) {
                    while (true) {
                        int i10 = ((androidx.compose.ui.semantics.p) arrayListL.get(i3 - 1)).f12135g;
                        int i11 = ((androidx.compose.ui.semantics.p) arrayListL.get(i3)).f12135g;
                        map.put(Integer.valueOf(i10), Integer.valueOf(i11));
                        map2.put(Integer.valueOf(i11), Integer.valueOf(i10));
                        if (i3 == iA0) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        return this.f11797A;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStart(androidx.p011lifecycle.C c) {
        N(this.f11810a.getSemanticsOwner().a());
        v();
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStop(androidx.p011lifecycle.C c) {
        O(this.f11810a.getSemanticsOwner().a());
        v();
    }

    public final String p(androidx.compose.ui.semantics.p pVar) {
        int iP;
        Object objC = androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.f12143b);
        androidx.compose.ui.semantics.k kVar = pVar.f12132d;
        ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12138B);
        androidx.compose.ui.semantics.h hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12157s);
        r rVar = this.f11810a;
        if (toggleableState != null) {
            int i3 = D.f11783a[toggleableState.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3 && objC == null) {
                        objC = rVar.getContext().getResources().getString(R.string.indeterminate);
                    }
                } else if (hVar != null && hVar.f12103a == 2 && objC == null) {
                    objC = rVar.getContext().getResources().getString(R.string.off);
                }
            } else if (hVar != null && hVar.f12103a == 2 && objC == null) {
                objC = rVar.getContext().getResources().getString(R.string.on);
            }
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.f12137A);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((hVar == null || hVar.f12103a != 4) && objC == null) {
                objC = zBooleanValue ? rVar.getContext().getResources().getString(R.string.selected) : rVar.getContext().getResources().getString(R.string.not_selected);
            }
        }
        androidx.compose.ui.semantics.g gVar = (androidx.compose.ui.semantics.g) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.c);
        if (gVar != null) {
            if (gVar != androidx.compose.ui.semantics.g.f12100d) {
                if (objC == null) {
                    p119ic.e eVar = (p119ic.e) gVar.f12102b;
                    float f10 = eVar.f31152b;
                    float f11 = eVar.f31151a;
                    float fO = p000a.a.o(f10 - f11 == CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : (gVar.f12101a - f11) / (eVar.f31152b - f11), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                    if (fO == CropImageView.DEFAULT_ASPECT_RATIO) {
                        iP = 0;
                    } else {
                        iP = fO == 1.0f ? 100 : p000a.a.p(p078fc.b.X(fO * 100), 1, 99);
                    }
                    objC = rVar.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iP));
                }
            } else if (objC == null) {
                objC = rVar.getContext().getResources().getString(R.string.in_progress);
            }
        }
        return (String) objC;
    }

    public final SpannableString q(androidx.compose.ui.semantics.p pVar) {
        androidx.compose.ui.text.f fVar;
        r rVar = this.f11810a;
        rVar.getFontFamilyResolver();
        androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.x);
        SpannableString spannableStringB = null;
        p056e1.h hVar = this.f11803G;
        SpannableString spannableString = (SpannableString) M(fVar2 != null ? androidx.compose.ui.text.platform.h.b(fVar2, rVar.getDensity(), hVar) : null);
        List list = (List) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.f12159u);
        if (list != null && (fVar = (androidx.compose.ui.text.f) kotlin.collections.s.E0(list)) != null) {
            spannableStringB = androidx.compose.ui.text.platform.h.b(fVar, rVar.getDensity(), hVar);
        }
        return spannableString == null ? (SpannableString) M(spannableStringB) : spannableString;
    }

    public final boolean t() {
        return this.f11812d.isEnabled() && !this.f11815g.isEmpty();
    }

    public final boolean u(androidx.compose.ui.semantics.p pVar) {
        List list = (List) androidx.compose.ui.semantics.l.c(pVar.f12132d, androidx.compose.ui.semantics.r.f12142a);
        return pVar.f12132d.f12127b || (pVar.k() && ((list != null ? (String) kotlin.collections.s.E0(list) : null) != null || q(pVar) != null || p(pVar) != null || o(pVar)));
    }

    public final void v() {
        N.e eVar = this.w;
        if (eVar != null && Build.VERSION.SDK_INT >= 29) {
            androidx.collection.f fVar = this.x;
            if (!fVar.isEmpty()) {
                List listE1 = kotlin.collections.s.e1(fVar.values());
                ArrayList arrayList = new ArrayList(listE1.size());
                int size = listE1.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(((N.j) listE1.get(i3)).f3509a);
                }
                eVar.i(arrayList);
                fVar.clear();
            }
            androidx.collection.g gVar = this.f11829y;
            if (gVar.isEmpty()) {
                return;
            }
            List listE2 = kotlin.collections.s.e1(gVar);
            ArrayList arrayList2 = new ArrayList(listE2.size());
            int size2 = listE2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                arrayList2.add(Long.valueOf(((Number) listE2.get(i10)).intValue()));
            }
            eVar.j(kotlin.collections.s.f1(arrayList2));
            gVar.clear();
        }
    }

    public final void w(androidx.compose.ui.node.B b10) {
        if (this.f11826t.add(b10)) {
            this.f11827u.g(kotlin.m.f33901a);
        }
    }
}
