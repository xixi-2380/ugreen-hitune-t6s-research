package com.ugreen.uikit.dialog;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/ugreen/uikit/dialog/UActionSheet;", "Lcom/ugreen/uikit/dialog/S;", "<init>", "()V", "com/ugreen/uikit/dialog/J", "Mode", "com/ugreen/uikit/dialog/I", "com/ugreen/uikit/dialog/E", "com/ugreen/uikit/dialog/K", "com/ugreen/uikit/dialog/M", "com/ugreen/uikit/dialog/F", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UActionSheet extends S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f29692A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f29693B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f29697q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public A f29700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public E f29701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public O f29702v;
    public x0 w;
    public LinearLayout x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RecyclerView f29703y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29704z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashSet f29694n = new LinkedHashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedHashMap f29695o = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f29696p = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Mode f29698r = Mode.SINGLE;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29699s = true;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/ugreen/uikit/dialog/UActionSheet$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE", "MULTIPLE", "INSTANT", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        SINGLE,
        MULTIPLE,
        INSTANT;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public static void J(UActionSheet uActionSheet, AbstractC0924k0 abstractC0924k0, androidx.p011lifecycle.C c, Function1 function1, int i3) {
        if ((i3 & 4) != 0) {
            c = null;
        }
        uActionSheet.getClass();
        O o3 = new O();
        function1.invoke(o3);
        o3.f29763a = new C1709h(1, o3, uActionSheet, o3.f29763a);
        uActionSheet.f29702v = o3;
        uActionSheet.G(abstractC0924k0, "UActionSheet", c, o3);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int C() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_560, contextRequireContext);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // com.ugreen.uikit.dialog.S
    public final void E(View view, Bundle bundle) {
        Object objM708constructorimpl;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        ArrayList<A> arrayList3;
        String str2;
        List listZ0;
        LinearLayout linearLayout = (LinearLayout) view;
        int i3 = R.id.rv_list;
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rv_list, view);
        if (recyclerView != null) {
            i3 = R.id.state_input_search;
            UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.state_input_search, view);
            if (uStateInputView != null) {
                Bundle arguments = getArguments();
                if (arguments == null) {
                    return;
                }
                Object objD = Build.VERSION.SDK_INT >= 34 ? D6.a.d(arguments, "arg_action_sheet_items", A.class) : arguments.getParcelableArrayList("arg_action_sheet_items");
                if (objD == null) {
                    objD = EmptyList.INSTANCE;
                }
                this.f29696p = objD;
                try {
                    String string = arguments.getString("arg_action_sheet_mode", "SINGLE");
                    if (string == null) {
                        string = "";
                    }
                    objM708constructorimpl = Result.m708constructorimpl(Mode.valueOf(string));
                } catch (Throwable th) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                }
                Mode mode = Mode.SINGLE;
                if (Result.m714isFailureimpl(objM708constructorimpl)) {
                    objM708constructorimpl = mode;
                }
                this.f29698r = (Mode) objM708constructorimpl;
                this.f29699s = arguments.getBoolean("arg_action_sheet_select_on_item_click", true);
                this.f29697q = F("arg_action_sheet_content", "arg_action_sheet_content_res", arguments);
                LinkedHashSet linkedHashSet = this.f29694n;
                linkedHashSet.clear();
                ?? r5 = this.f29696p;
                Mode mode2 = this.f29698r;
                if (mode2 == Mode.MULTIPLE && (r5 == 0 || !r5.isEmpty())) {
                    Iterator it = r5.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            A a2 = (A) it.next();
                            if (a2.f29654e && a2.f29653d) {
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : r5) {
                                    if (!((A) obj).f29654e) {
                                        arrayList4.add(obj);
                                    }
                                }
                                arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList4));
                                Iterator it2 = arrayList4.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((A) it2.next()).f29651a);
                                }
                            }
                        } else if (mode2 == Mode.MULTIPLE) {
                            arrayList3 = new ArrayList();
                            for (Object obj2 : r5) {
                                if (!((A) obj2).f29654e) {
                                    arrayList3.add(obj2);
                                }
                            }
                            arrayList2 = new ArrayList();
                            for (A a10 : arrayList3) {
                                str2 = a10.f29651a;
                                if (!a10.f29653d) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    arrayList2.add(str2);
                                }
                            }
                        } else {
                            arrayList = new ArrayList();
                            for (A a11 : r5) {
                                str = a11.f29651a;
                                if (!a11.f29653d) {
                                    str = null;
                                }
                                if (str != null) {
                                    arrayList.add(str);
                                }
                            }
                            arrayList2 = arrayList;
                        }
                    }
                } else if (mode2 == Mode.MULTIPLE) {
                    arrayList3 = new ArrayList();
                    while (r5.hasNext()) {
                        if (!((A) obj2).f29654e) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        str2 = a10.f29651a;
                        if (!a10.f29653d) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            arrayList2.add(str2);
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                    while (r5.hasNext()) {
                        str = a11.f29651a;
                        if (!a11.f29653d) {
                            str = null;
                        }
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    arrayList2 = arrayList;
                }
                int i10 = N.f29680a[mode2.ordinal()];
                if (i10 == 1) {
                    listZ0 = arrayList2;
                    listZ0 = kotlin.collections.s.Z0(arrayList2, 1);
                } else if (i10 != 2) {
                    if (i10 != 3) {
                        listZ0 = arrayList2;
                        throw new NoWhenBranchMatchedException();
                    }
                    listZ0 = arrayList2;
                    listZ0 = kotlin.collections.s.Z0(arrayList2, 1);
                }
                listZ0 = arrayList2;
                kotlin.collections.y.l0(listZ0, linkedHashSet);
                L(this.f29696p);
                this.f29701u = new E(this);
                this.x = linearLayout;
                this.f29703y = recyclerView;
                requireContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                RecyclerView recyclerView2 = this.f29703y;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.h.n("rvList");
                    throw null;
                }
                E e10 = this.f29701u;
                if (e10 == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                recyclerView2.setAdapter(e10);
                K(false);
                boolean z10 = arguments.getBoolean("arg_action_sheet_search_show", false);
                uStateInputView.setVisibility(z10 ? 0 : 8);
                if (z10) {
                    CharSequence charSequenceF = F("arg_action_sheet_search_hint", "arg_action_sheet_search_hint_res", arguments);
                    uStateInputView.setHint(charSequenceF != null ? charSequenceF : "");
                    uStateInputView.setOnTextChangedListener(new C(this, 0));
                    this.f29704z = true;
                    LinearLayout linearLayout2 = this.x;
                    if (linearLayout2 != null) {
                        linearLayout2.post(new B(this, 0));
                        return;
                    } else {
                        kotlin.jvm.internal.h.n("root");
                        throw null;
                    }
                }
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final boolean H() {
        ArrayList arrayListI = I();
        if (arrayListI.isEmpty()) {
            return false;
        }
        if (arrayListI.isEmpty()) {
            return true;
        }
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            if (!this.f29694n.contains(((A) it.next()).f29651a)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final ArrayList I() {
        ?? r3 = this.f29696p;
        ArrayList arrayList = new ArrayList();
        for (Object obj : r3) {
            if (!((A) obj).f29654e) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    public final void K(final boolean z10) {
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        CharSequence charSequence = this.f29697q;
        if (charSequence != null) {
            if (charSequence.length() <= 0) {
                charSequence = null;
            }
            if (charSequence != null) {
                listBuilderP.add(new G(charSequence));
            }
        }
        Iterator it = this.f29696p.iterator();
        final boolean z11 = false;
        int i3 = 0;
        while (true) {
            boolean z12 = true;
            if (!it.hasNext()) {
                List listBuild = listBuilderP.build();
                if (this.f29704z && this.f29696p.size() > this.f29693B) {
                    int iC = C();
                    if (iC <= 0 || ((p049da.b) n()).f30124h.getHeight() != iC) {
                        LinearLayout linearLayout = this.x;
                        if (linearLayout == null) {
                            kotlin.jvm.internal.h.n("root");
                            throw null;
                        }
                        if (linearLayout.getLayoutParams().height != -2) {
                            LinearLayout linearLayout2 = this.x;
                            if (linearLayout2 == null) {
                                kotlin.jvm.internal.h.n("root");
                                throw null;
                            }
                            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            layoutParams.height = -2;
                            linearLayout2.setLayoutParams(layoutParams);
                        }
                        z11 = true;
                    } else {
                        this.f29693B = this.f29696p.size();
                    }
                }
                E e10 = this.f29701u;
                if (e10 != null) {
                    e10.a(listBuild, new Runnable() { // from class: com.ugreen.uikit.dialog.D
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z13 = z10;
                            UActionSheet uActionSheet = this;
                            if (z13) {
                                RecyclerView recyclerView = uActionSheet.f29703y;
                                if (recyclerView == null) {
                                    kotlin.jvm.internal.h.n("rvList");
                                    throw null;
                                }
                                recyclerView.scrollToPosition(0);
                            }
                            if (z11 && uActionSheet.f29704z) {
                                LinearLayout linearLayout3 = uActionSheet.x;
                                if (linearLayout3 != null) {
                                    linearLayout3.post(new B(uActionSheet, 0));
                                } else {
                                    kotlin.jvm.internal.h.n("root");
                                    throw null;
                                }
                            }
                        }
                    });
                    return;
                } else {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
            }
            Object next = it.next();
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            A a2 = (A) next;
            boolean zH = (this.f29698r == Mode.MULTIPLE && a2.f29654e) ? H() : this.f29694n.contains(a2.f29651a);
            if (i3 == kotlin.collections.t.a0(this.f29696p)) {
                z12 = false;
            }
            listBuilderP.add(new H(a2, zH, z12));
            i3 = i10;
        }
    }

    public final void L(List list) {
        ArrayList<A> arrayList = new ArrayList();
        for (Object obj : list) {
            A a2 = (A) obj;
            if (this.f29694n.contains(a2.f29651a) && (this.f29698r != Mode.MULTIPLE || !a2.f29654e)) {
                arrayList.add(obj);
            }
        }
        for (A a10 : arrayList) {
            this.f29695o.put(a10.f29651a, a10);
        }
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        x0 x0Var = this.w;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.w = null;
        this.f29704z = false;
        this.f29692A = 0;
        this.f29693B = 0;
        ((p049da.b) n()).f30124h.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
        FrameLayout frameLayout = ((p049da.b) n()).f30118a;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.W.m(frameLayout, null);
        super.onDestroyView();
    }
}
