package com.ugreen.iot.ui.user;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1603x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UStateInputView f29050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f29051b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f29052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.ugreen.iot.adapter.D f29055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f29056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29057i;
    public final ViewTreeObserverOnPreDrawListenerC1600u j;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.ViewTreeObserver$OnPreDrawListener, com.ugreen.iot.ui.user.u] */
    public C1603x(UStateInputView uStateInputView, RecyclerView recyclerView, View view, Function1 function1) {
        this.f29050a = uStateInputView;
        this.f29051b = recyclerView;
        this.c = view;
        this.f29052d = function1;
        this.f29053e = uStateInputView.getResources().getDimensionPixelSize(R.dimen.dp_54);
        this.f29054f = uStateInputView.getResources().getDimensionPixelSize(R.dimen.dp_8);
        com.ugreen.iot.adapter.D d10 = new com.ugreen.iot.adapter.D(new EmailSuffixSuggestionController$adapter$1(this));
        this.f29055g = d10;
        this.f29056h = EmptyList.INSTANCE;
        ?? r3 = new ViewTreeObserver.OnPreDrawListener() { // from class: com.ugreen.iot.ui.user.u
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C1603x c1603x = this.f29045a;
                if (!c1603x.f29057i) {
                    return true;
                }
                c1603x.d();
                return true;
            }
        };
        this.j = r3;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(d10);
        recyclerView.setItemAnimator(null);
        recyclerView.setOverScrollMode(2);
        recyclerView.setVerticalScrollBarEnabled(false);
        recyclerView.setNestedScrollingEnabled(true);
        view.setOnTouchListener(new ViewOnTouchListenerC1581a(this, 2));
        uStateInputView.getViewTreeObserver().addOnPreDrawListener(r3);
    }

    public final void a() {
        b();
        this.c.setOnTouchListener(null);
        this.f29051b.setAdapter(null);
        UStateInputView uStateInputView = this.f29050a;
        if (uStateInputView.getViewTreeObserver().isAlive()) {
            uStateInputView.getViewTreeObserver().removeOnPreDrawListener(this.j);
        }
    }

    public final void b() {
        this.f29057i = false;
        this.f29051b.setVisibility(8);
        this.c.setVisibility(8);
    }

    public final void c(final String str, boolean z10) {
        List listD0;
        if (!this.f29050a.getEditText().hasFocus() || !z10) {
            b();
            return;
        }
        List list = AbstractC1605z.f29060a;
        Regex regex = AbstractC1605z.f29061b;
        if (str.length() == 0) {
            listD0 = EmptyList.INSTANCE;
        } else {
            int iK0 = kotlin.text.q.K0(str, '@', 0, 6);
            if (iK0 < 0) {
                if (regex.matches(str)) {
                    final int i3 = 0;
                    listD0 = kotlin.sequences.m.d0(kotlin.sequences.m.c0(kotlin.sequences.m.a0(kotlin.collections.s.u0(list), new Function1() { // from class: com.ugreen.iot.ui.user.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String it = (String) obj;
                            switch (i3) {
                                case 0:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return str + "@" + it;
                                case 1:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(kotlin.text.x.v0(it, str, true));
                                case 2:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return str + "@" + it;
                                default:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(it.equalsIgnoreCase(str));
                            }
                        }
                    })));
                } else {
                    listD0 = EmptyList.INSTANCE;
                }
            } else if (iK0 == 0 || iK0 != kotlin.text.q.P0(str, '@', 0, 6)) {
                listD0 = EmptyList.INSTANCE;
            } else {
                final String strSubstring = str.substring(0, iK0);
                kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                final String strSubstring2 = str.substring(iK0 + 1);
                kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                if (regex.matches(strSubstring) && AbstractC1605z.c.matches(strSubstring2)) {
                    final int i10 = 1;
                    kotlin.sequences.h hVarT = kotlin.sequences.m.T(kotlin.collections.s.u0(list), new Function1() { // from class: com.ugreen.iot.ui.user.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String it = (String) obj;
                            switch (i10) {
                                case 0:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return strSubstring2 + "@" + it;
                                case 1:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(kotlin.text.x.v0(it, strSubstring2, true));
                                case 2:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return strSubstring2 + "@" + it;
                                default:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(it.equalsIgnoreCase(strSubstring2));
                            }
                        }
                    });
                    final int i11 = 2;
                    kotlin.sequences.q qVarA0 = kotlin.sequences.m.a0(hVarT, new Function1() { // from class: com.ugreen.iot.ui.user.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String it = (String) obj;
                            switch (i11) {
                                case 0:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return strSubstring + "@" + it;
                                case 1:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(kotlin.text.x.v0(it, strSubstring, true));
                                case 2:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return strSubstring + "@" + it;
                                default:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(it.equalsIgnoreCase(strSubstring));
                            }
                        }
                    });
                    final int i12 = 3;
                    listD0 = kotlin.sequences.m.d0(kotlin.sequences.m.c0(kotlin.sequences.m.U(qVarA0, new Function1() { // from class: com.ugreen.iot.ui.user.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String it = (String) obj;
                            switch (i12) {
                                case 0:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return str + "@" + it;
                                case 1:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(kotlin.text.x.v0(it, str, true));
                                case 2:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return str + "@" + it;
                                default:
                                    kotlin.jvm.internal.h.g(it, "it");
                                    return Boolean.valueOf(it.equalsIgnoreCase(str));
                            }
                        }
                    })));
                } else {
                    listD0 = EmptyList.INSTANCE;
                }
            }
        }
        this.f29056h = listD0;
        if (listD0.isEmpty()) {
            b();
            return;
        }
        this.f29057i = true;
        List newItems = this.f29056h;
        com.ugreen.iot.adapter.D d10 = this.f29055g;
        d10.getClass();
        kotlin.jvm.internal.h.g(newItems, "newItems");
        d10.f28231b = newItems;
        d10.notifyDataSetChanged();
        this.f29051b.scrollToPosition(0);
        d();
    }

    public final void d() {
        int i3;
        if (!this.f29057i || this.f29056h.isEmpty()) {
            return;
        }
        UStateInputView uStateInputView = this.f29050a;
        if (!uStateInputView.isLaidOut()) {
            uStateInputView.post(new m0(this, 7));
            return;
        }
        int[] iArr = new int[2];
        uStateInputView.getLocationOnScreen(iArr);
        int height = uStateInputView.getHeight() + iArr[1] + this.f29054f;
        View rootView = uStateInputView.getRootView();
        int[] iArr2 = new int[2];
        rootView.getLocationOnScreen(iArr2);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        L0 l0A = androidx.core.view.X.a(rootView);
        if (l0A == null) {
            i3 = 0;
        } else {
            I0 i10 = l0A.f12715a;
            i3 = i10.q(8) ? i10.g(8).f30717d : i10.g(2).f30717d;
        }
        int height2 = ((rootView.getHeight() + iArr2[1]) - i3) - height;
        if (height2 < 0) {
            height2 = 0;
        }
        int size = this.f29056h.size();
        if (size < 0) {
            size = 0;
        }
        if (height2 < 0) {
            height2 = 0;
        }
        int i11 = this.f29053e;
        int iMin = Math.min(size, Math.min(height2 / (i11 >= 1 ? i11 : 1), 4));
        View view = this.c;
        RecyclerView recyclerView = this.f29051b;
        if (iMin == 0) {
            recyclerView.setVisibility(8);
            view.setVisibility(8);
            return;
        }
        int i12 = iMin * i11;
        if (recyclerView.getLayoutParams().height != i12) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = i12;
            recyclerView.setLayoutParams(layoutParams);
        }
        view.setVisibility(0);
        recyclerView.setVisibility(0);
    }
}
