package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0863b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f13265b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f13266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1018z0 f13269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f13270h;

    public A0(RecyclerView recyclerView) {
        this.f13270h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f13264a = arrayList;
        this.f13265b = null;
        this.c = new ArrayList();
        this.f13266d = Collections.unmodifiableList(arrayList);
        this.f13267e = 2;
        this.f13268f = 2;
    }

    public static void d(ViewGroup viewGroup, boolean z10) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt, true);
            }
        }
        if (z10) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    public final void a(M0 m2, boolean z10) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(m2);
        View view = m2.itemView;
        RecyclerView recyclerView = this.f13270h;
        O0 o3 = recyclerView.mAccessibilityDelegate;
        if (o3 != null) {
            N0 n6 = o3.f13371b;
            AbstractC0872f0.o(view, n6 != null ? (C0863b) n6.f13365b.remove(view) : null);
        }
        if (z10) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                throw new ClassCastException();
            }
            AbstractC0979f0 abstractC0979f0 = recyclerView.mAdapter;
            if (abstractC0979f0 != null) {
                abstractC0979f0.onViewRecycled(m2);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.d(m2);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + m2);
            }
        }
        m2.mBindingAdapter = null;
        m2.mOwnerRecyclerView = null;
        C1018z0 c1018z0C = c();
        c1018z0C.getClass();
        int itemViewType = m2.getItemViewType();
        ArrayList arrayList = c1018z0C.a(itemViewType).f13552a;
        if (((C1016y0) c1018z0C.f13580a.get(itemViewType)).f13553b <= arrayList.size()) {
            com.bumptech.glide.d.j(m2.itemView);
        } else {
            if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(m2)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            m2.resetInternal();
            arrayList.add(m2);
        }
    }

    public final int b(int i3) {
        RecyclerView recyclerView = this.f13270h;
        if (i3 >= 0 && i3 < recyclerView.mState.b()) {
            return !recyclerView.mState.f13318g ? i3 : recyclerView.mAdapterHelper.f(i3, 0);
        }
        StringBuilder sbP = D0.c.p(i3, "invalid position ", ". State item count is ");
        sbP.append(recyclerView.mState.b());
        sbP.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public final C1018z0 c() {
        if (this.f13269g == null) {
            C1018z0 c1018z0 = new C1018z0();
            c1018z0.f13580a = new SparseArray();
            c1018z0.f13581b = 0;
            c1018z0.c = Collections.newSetFromMap(new IdentityHashMap());
            this.f13269g = c1018z0;
            e();
        }
        return this.f13269g;
    }

    public final void e() {
        if (this.f13269g != null) {
            RecyclerView recyclerView = this.f13270h;
            if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            C1018z0 c1018z0 = this.f13269g;
            c1018z0.c.add(recyclerView.mAdapter);
        }
    }

    public final void f(AbstractC0979f0 abstractC0979f0, boolean z10) {
        C1018z0 c1018z0 = this.f13269g;
        if (c1018z0 != null) {
            SparseArray sparseArray = c1018z0.f13580a;
            Set set = c1018z0.c;
            set.remove(abstractC0979f0);
            if (set.size() != 0 || z10) {
                return;
            }
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                ArrayList arrayList = ((C1016y0) sparseArray.get(sparseArray.keyAt(i3))).f13552a;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    com.bumptech.glide.d.j(((M0) arrayList.get(i10)).itemView);
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            A a2 = this.f13270h.mPrefetchRegistry;
            int[] iArr = a2.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            a2.f13263d = 0;
        }
    }

    public final void h(int i3) {
        if (RecyclerView.sVerboseLoggingEnabled) {
            p167n.B.i(i3, "Recycling cached view at index ", "RecyclerView");
        }
        ArrayList arrayList = this.c;
        M0 m2 = (M0) arrayList.get(i3);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + m2);
        }
        a(m2, true);
        arrayList.remove(i3);
    }

    public final void i(View view) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zIsTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f13270h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        j(childViewHolderInt);
        if (recyclerView.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
            return;
        }
        recyclerView.mItemAnimator.d(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7 A[LOOP:2: B:57:0x00cc->B:61:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x00da A[EDGE_INSN: B:87:0x00da->B:62:0x00da BREAK  A[LOOP:1: B:53:0x00b7->B:60:0x00d4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00da A[EDGE_INSN: B:88:0x00da->B:62:0x00da BREAK  A[LOOP:1: B:53:0x00b7->B:60:0x00d4, LOOP_LABEL: LOOP:1: B:53:0x00b7->B:60:0x00d4], SYNTHETIC] */
    public final void j(M0 m2) {
        boolean z10;
        int i3;
        int i10;
        A a2;
        int i11;
        int i12;
        boolean zIsScrap = m2.isScrap();
        boolean z11 = false;
        boolean z12 = true;
        RecyclerView recyclerView = this.f13270h;
        if (zIsScrap || m2.itemView.getParent() != null) {
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(m2.isScrap());
            sb2.append(" isAttached:");
            sb2.append(m2.itemView.getParent() != null);
            sb2.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb2.toString());
        }
        if (m2.isTmpDetached()) {
            StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb3.append(m2);
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb3));
        }
        if (m2.shouldIgnore()) {
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        boolean zDoesTransientStatePreventRecycling = m2.doesTransientStatePreventRecycling();
        AbstractC0979f0 abstractC0979f0 = recyclerView.mAdapter;
        boolean z13 = abstractC0979f0 != null && zDoesTransientStatePreventRecycling && abstractC0979f0.onFailedToRecycleView(m2);
        boolean z14 = RecyclerView.sDebugAssertionsEnabled;
        ArrayList arrayList = this.c;
        if (z14 && arrayList.contains(m2)) {
            StringBuilder sb4 = new StringBuilder("cached view received recycle internal? ");
            sb4.append(m2);
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb4));
        }
        if (z13 || m2.isRecyclable()) {
            if (this.f13268f <= 0 || m2.hasAnyOfTheFlags(526)) {
                z10 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f13268f && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                    A a10 = recyclerView.mPrefetchRegistry;
                    int i13 = m2.mPosition;
                    if (a10.c != null) {
                        int i14 = a10.f13263d * 2;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                i3 = size - 1;
                                loop1: while (i3 >= 0) {
                                    i10 = ((M0) arrayList.get(i3)).mPosition;
                                    a2 = recyclerView.mPrefetchRegistry;
                                    if (a2.c != null) {
                                        break;
                                    }
                                    i11 = a2.f13263d * 2;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < i11) {
                                            break loop1;
                                        } else if (a2.c[i12] == i10) {
                                            break;
                                        } else {
                                            i12 += 2;
                                        }
                                    }
                                    i3--;
                                }
                                size = i3 + 1;
                            } else if (a10.c[i15] != i13) {
                                i15 += 2;
                            }
                        }
                    } else {
                        i3 = size - 1;
                        loop1: while (i3 >= 0) {
                            i10 = ((M0) arrayList.get(i3)).mPosition;
                            a2 = recyclerView.mPrefetchRegistry;
                            if (a2.c != null) {
                                break;
                                break;
                            }
                            i11 = a2.f13263d * 2;
                            i12 = 0;
                            while (true) {
                                if (i12 < i11) {
                                    break loop1;
                                    break loop1;
                                } else if (a2.c[i12] == i10) {
                                    break;
                                } else {
                                    i12 += 2;
                                }
                            }
                            i3--;
                        }
                        size = i3 + 1;
                    }
                }
                arrayList.add(size, m2);
                z10 = true;
            }
            if (z10) {
                z12 = false;
            } else {
                a(m2, true);
            }
            z11 = z10;
        } else {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.exceptionLabel());
            }
            z12 = false;
        }
        recyclerView.mViewInfoStore.d(m2);
        if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        com.bumptech.glide.d.j(m2.itemView);
        m2.mBindingAdapter = null;
        m2.mOwnerRecyclerView = null;
    }

    public final void k(View view) {
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zHasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f13270h;
        if (!zHasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f13265b == null) {
                this.f13265b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.f13265b.add(childViewHolderInt);
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        childViewHolderInt.setScrapContainer(this, false);
        this.f13264a.add(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:121:0x0218  */
    /* JADX WARN: Code duplicated, block: B:123:0x0222  */
    /* JADX WARN: Code duplicated, block: B:124:0x022b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0231  */
    /* JADX WARN: Code duplicated, block: B:128:0x0239  */
    /* JADX WARN: Code duplicated, block: B:131:0x0250  */
    /* JADX WARN: Code duplicated, block: B:134:0x025b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0263  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:140:0x027b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0289  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:170:0x030d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0312  */
    /* JADX WARN: Code duplicated, block: B:173:0x0316  */
    /* JADX WARN: Code duplicated, block: B:175:0x031a  */
    /* JADX WARN: Code duplicated, block: B:178:0x033e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0346  */
    /* JADX WARN: Code duplicated, block: B:182:0x034e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0361 A[LOOP:3: B:181:0x034c->B:185:0x0361, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0364 A[EDGE_INSN: B:186:0x0364->B:187:0x0365 BREAK  A[LOOP:3: B:181:0x034c->B:185:0x0361]] */
    /* JADX WARN: Code duplicated, block: B:188:0x0367  */
    /* JADX WARN: Code duplicated, block: B:190:0x036e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0374  */
    /* JADX WARN: Code duplicated, block: B:195:0x037c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0384  */
    /* JADX WARN: Code duplicated, block: B:203:0x0398  */
    /* JADX WARN: Code duplicated, block: B:205:0x039c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:217:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:221:0x0400  */
    /* JADX WARN: Code duplicated, block: B:229:0x041d  */
    /* JADX WARN: Code duplicated, block: B:235:0x0442  */
    /* JADX WARN: Code duplicated, block: B:237:0x0448  */
    /* JADX WARN: Code duplicated, block: B:243:0x045a  */
    /* JADX WARN: Code duplicated, block: B:245:0x045e  */
    /* JADX WARN: Code duplicated, block: B:252:0x048f  */
    /* JADX WARN: Code duplicated, block: B:254:0x049b  */
    /* JADX WARN: Code duplicated, block: B:258:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:259:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:262:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:266:0x04db  */
    /* JADX WARN: Code duplicated, block: B:269:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:271:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:272:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:276:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:278:0x0503  */
    /* JADX WARN: Code duplicated, block: B:283:0x0514  */
    /* JADX WARN: Code duplicated, block: B:286:0x051c  */
    /* JADX WARN: Code duplicated, block: B:290:0x0527  */
    /* JADX WARN: Code duplicated, block: B:291:0x0533  */
    /* JADX WARN: Code duplicated, block: B:293:0x0539  */
    /* JADX WARN: Code duplicated, block: B:294:0x0545  */
    /* JADX WARN: Code duplicated, block: B:297:0x054c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:299:0x0550  */
    /* JADX WARN: Code duplicated, block: B:310:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[EDGE_INSN: B:35:0x0082->B:36:0x0083 BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120 A[EDGE_INSN: B:74:0x0120->B:95:0x01b1 BREAK  A[LOOP:1: B:43:0x0096->B:55:0x00c4]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x016c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x031a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0144, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0158, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v63 */
    public final M0 l(int i3, long j) {
        M0 m2;
        int i10;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i11;
        long j2;
        long j3;
        int itemViewType;
        int i12;
        long nanoTime;
        long j9;
        int i13;
        int i14;
        View view;
        O0 o3;
        N0 n6;
        C0863b c0863bD;
        long j10;
        ViewGroup.LayoutParams layoutParams;
        C1006t0 c1006t0;
        ?? r8;
        int iF;
        int itemViewType2;
        M0 m0CreateViewHolder;
        long nanoTime2;
        long j11;
        RecyclerView recyclerViewFindNestedRecyclerView;
        long j12;
        int i15;
        C1016y0 c1016y0;
        M0 m3;
        View view2;
        ArrayList arrayList3;
        int size;
        long itemId;
        int size2;
        int size3;
        M0 m10;
        M0 m11;
        int size4;
        int i16;
        ArrayList arrayList4;
        int size5;
        int i17;
        View view3;
        int size6;
        int i18;
        M0 m12;
        M0 childViewHolderInt;
        C0984i c0984i;
        Gb.a aVar;
        int iIndexOfChild;
        int iJ;
        M0 childViewHolderInt2;
        int i19;
        ?? r10;
        M0 m13;
        int size7;
        int iF2;
        RecyclerView recyclerView = this.f13270h;
        if (i3 < 0 || i3 >= recyclerView.mState.b()) {
            StringBuilder sbL = androidx.media3.common.d.l(i3, i3, "Invalid item position ", "(", "). Item count:");
            sbL.append(recyclerView.mState.b());
            sbL.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (recyclerView.mState.f13318g) {
            ArrayList arrayList5 = this.f13265b;
            if (arrayList5 != null && (size7 = arrayList5.size()) != 0) {
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        if (recyclerView.mAdapter.hasStableIds() && (iF2 = recyclerView.mAdapterHelper.f(i3, 0)) > 0 && iF2 < recyclerView.mAdapter.getItemCount()) {
                            long itemId2 = recyclerView.mAdapter.getItemId(iF2);
                            int i21 = 0;
                            while (true) {
                                if (i21 >= size7) {
                                    m2 = null;
                                    break;
                                }
                                M0 m14 = (M0) this.f13265b.get(i21);
                                if (!m14.wasReturnedFromScrap() && m14.getItemId() == itemId2) {
                                    m14.addFlags(32);
                                    m2 = m14;
                                    break;
                                }
                                i21++;
                            }
                        } else {
                            m2 = null;
                            break;
                        }
                    } else {
                        m2 = (M0) this.f13265b.get(i20);
                        if (!m2.wasReturnedFromScrap() && m2.getLayoutPosition() == i3) {
                            m2.addFlags(32);
                            break;
                        }
                        i20++;
                    }
                }
            } else {
                m2 = null;
                break;
            }
            if (m2 != null) {
                i10 = 1;
            }
            arrayList = this.f13264a;
            arrayList2 = this.c;
            if (m2 == null) {
                size4 = arrayList.size();
                i16 = 0;
                while (true) {
                    if (i16 < size4) {
                        arrayList4 = recyclerView.mChildHelper.c;
                        size5 = arrayList4.size();
                        i17 = 0;
                        while (true) {
                            if (i17 < size5) {
                                i11 = 1;
                                view3 = null;
                                break;
                            }
                            view3 = (View) arrayList4.get(i17);
                            childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view3);
                            i11 = 1;
                            if (childViewHolderInt2.getLayoutPosition() != i3 && !childViewHolderInt2.isInvalid() && !childViewHolderInt2.isRemoved()) {
                                break;
                            }
                            i17++;
                        }
                        if (view3 != null) {
                            size6 = arrayList2.size();
                            i18 = 0;
                            while (true) {
                                if (i18 < size6) {
                                    m2 = null;
                                    break;
                                }
                                m12 = (M0) arrayList2.get(i18);
                                if (m12.isInvalid() && m12.getLayoutPosition() == i3 && !m12.isAttachedToTransitionOverlay()) {
                                    arrayList2.remove(i18);
                                    if (RecyclerView.sVerboseLoggingEnabled) {
                                        Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i3 + ") found match in cache: " + m12);
                                    }
                                    m2 = m12;
                                    break;
                                }
                                i18++;
                            }
                        } else {
                            childViewHolderInt = RecyclerView.getChildViewHolderInt(view3);
                            c0984i = recyclerView.mChildHelper;
                            aVar = c0984i.f13475b;
                            iIndexOfChild = c0984i.f13474a.f13461a.indexOfChild(view3);
                            if (iIndexOfChild >= 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view3);
                            }
                            if (aVar.s(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view3);
                            }
                            aVar.p(iIndexOfChild);
                            c0984i.l(view3);
                            iJ = recyclerView.mChildHelper.j(view3);
                            if (iJ != -1) {
                                StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb2.append(childViewHolderInt);
                                throw new IllegalStateException(androidx.media3.common.d.e(recyclerView, sb2));
                            }
                            recyclerView.mChildHelper.c(iJ);
                            k(view3);
                            childViewHolderInt.addFlags(8224);
                            m2 = childViewHolderInt;
                            break;
                        }
                    } else {
                        m13 = (M0) arrayList.get(i16);
                        if (m13.wasReturnedFromScrap() && m13.getLayoutPosition() == i3 && !m13.isInvalid() && (recyclerView.mState.f13318g || !m13.isRemoved())) {
                            m13.addFlags(32);
                            m2 = m13;
                            i11 = 1;
                            break;
                        }
                        i16++;
                    }
                }
                if (m2 != null) {
                    if (m2.isRemoved()) {
                        i19 = m2.mPosition;
                        if (i19 >= 0 || i19 >= recyclerView.mAdapter.getItemCount()) {
                            StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb3.append(m2);
                            throw new IndexOutOfBoundsException(androidx.media3.common.d.e(recyclerView, sb3));
                        }
                        r10 = ((recyclerView.mState.f13318g || recyclerView.mAdapter.getItemViewType(m2.mPosition) == m2.getItemViewType()) && (!recyclerView.mAdapter.hasStableIds() || m2.getItemId() == recyclerView.mAdapter.getItemId(m2.mPosition))) ? i11 : 0;
                    } else {
                        if (!RecyclerView.sDebugAssertionsEnabled && !recyclerView.mState.f13318g) {
                            throw new IllegalStateException(androidx.media3.common.d.e(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                        }
                        r10 = recyclerView.mState.f13318g;
                    }
                    if (r10 == 0) {
                        m2.addFlags(4);
                        if (m2.isScrap()) {
                            recyclerView.removeDetachedView(m2.itemView, false);
                            m2.unScrap();
                        } else if (m2.wasReturnedFromScrap()) {
                            m2.clearReturnedFromScrapFlag();
                        }
                        j(m2);
                        m2 = null;
                    } else {
                        i10 = i11;
                    }
                }
            } else {
                i11 = 1;
            }
            if (m2 == null) {
                iF = recyclerView.mAdapterHelper.f(i3, 0);
                if (iF >= 0) {
                    j2 = 3;
                    if (iF < recyclerView.mAdapter.getItemCount()) {
                        itemViewType2 = recyclerView.mAdapter.getItemViewType(iF);
                        if (recyclerView.mAdapter.hasStableIds()) {
                            itemId = recyclerView.mAdapter.getItemId(iF);
                            size2 = arrayList.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    j3 = 4;
                                    size3 = arrayList2.size() - 1;
                                    while (true) {
                                        if (size3 >= 0) {
                                            m10 = (M0) arrayList2.get(size3);
                                            if (m10.getItemId() == itemId || m10.isAttachedToTransitionOverlay()) {
                                                size3--;
                                            } else {
                                                if (itemViewType2 == m10.getItemViewType()) {
                                                    arrayList2.remove(size3);
                                                    m2 = m10;
                                                    break;
                                                }
                                                h(size3);
                                            }
                                        }
                                        m2 = null;
                                        break;
                                    }
                                }
                                m11 = (M0) arrayList.get(size2);
                                if (m11.getItemId() != itemId && !m11.wasReturnedFromScrap()) {
                                    j3 = 4;
                                    if (itemViewType2 == m11.getItemViewType()) {
                                        m11.addFlags(32);
                                        if (m11.isRemoved() && !recyclerView.mState.f13318g) {
                                            m11.setFlags(2, 14);
                                        }
                                        m2 = m11;
                                        break;
                                    }
                                    arrayList.remove(size2);
                                    recyclerView.removeDetachedView(m11.itemView, false);
                                    M0 childViewHolderInt3 = RecyclerView.getChildViewHolderInt(m11.itemView);
                                    childViewHolderInt3.mScrapContainer = null;
                                    childViewHolderInt3.mInChangeScrap = false;
                                    childViewHolderInt3.clearReturnedFromScrapFlag();
                                    j(childViewHolderInt3);
                                }
                                size2--;
                            }
                            if (m2 != null) {
                                m2.mPosition = iF;
                                i10 = i11;
                            }
                        } else {
                            j3 = 4;
                        }
                        if (m2 == null) {
                            if (RecyclerView.sVerboseLoggingEnabled) {
                                Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i3 + ") fetching from shared pool");
                            }
                            c1016y0 = (C1016y0) c().f13580a.get(itemViewType2);
                            if (c1016y0 != null) {
                                m3 = null;
                                break;
                            }
                            arrayList3 = c1016y0.f13552a;
                            if (arrayList3.isEmpty()) {
                                size = arrayList3.size() - 1;
                                while (true) {
                                    if (size >= 0) {
                                        m3 = null;
                                        break;
                                    }
                                    if (!((M0) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                        m3 = (M0) arrayList3.remove(size);
                                        break;
                                    }
                                    size--;
                                }
                            } else {
                                m3 = null;
                                break;
                            }
                            if (m3 != null) {
                                m3.resetInternal();
                                if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                    view2 = m3.itemView;
                                    if (view2 instanceof ViewGroup) {
                                        d((ViewGroup) view2, false);
                                    }
                                }
                            }
                            m2 = m3;
                        }
                        if (m2 == null) {
                            long nanoTime3 = recyclerView.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                j12 = this.f13269g.a(itemViewType2).c;
                                if (j12 != 0 || j12 + nanoTime3 < j) {
                                    i15 = i11;
                                } else {
                                    i15 = 0;
                                }
                                if (i15 == 0) {
                                    return null;
                                }
                            }
                            m0CreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType2);
                            if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(m0CreateViewHolder.itemView)) != null) {
                                m0CreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                            }
                            nanoTime2 = recyclerView.getNanoTime() - nanoTime3;
                            C1016y0 c1016y0A = this.f13269g.a(itemViewType2);
                            j11 = c1016y0A.c;
                            if (j11 != 0) {
                                nanoTime2 = (nanoTime2 / j3) + ((j11 / j3) * 3);
                            }
                            c1016y0A.c = nanoTime2;
                            if (RecyclerView.sVerboseLoggingEnabled) {
                                Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                            }
                            m2 = m0CreateViewHolder;
                        }
                    }
                }
                StringBuilder sbL2 = androidx.media3.common.d.l(i3, iF, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                sbL2.append(recyclerView.mState.b());
                sbL2.append(recyclerView.exceptionLabel());
                throw new IndexOutOfBoundsException(sbL2.toString());
            }
            j2 = 3;
            j3 = 4;
            if (i10 != 0 && !recyclerView.mState.f13318g && m2.hasAnyOfTheFlags(8192)) {
                m2.setFlags(0, 8192);
                if (recyclerView.mState.j) {
                    AbstractC0995n0.b(m2);
                    AbstractC0995n0 abstractC0995n0 = recyclerView.mItemAnimator;
                    m2.getUnmodifiedPayloads();
                    abstractC0995n0.getClass();
                    C0993m0 c0993m0 = new C0993m0();
                    c0993m0.a(m2);
                    recyclerView.recordAnimationInfoIfBouncedHiddenView(m2, c0993m0);
                }
            }
            if (recyclerView.mState.f13318g || !m2.isBound()) {
                if (m2.isBound() || m2.needsUpdate() || m2.isInvalid()) {
                    if (!RecyclerView.sDebugAssertionsEnabled && m2.isRemoved()) {
                        StringBuilder sb4 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                        sb4.append(m2);
                        throw new IllegalStateException(androidx.media3.common.d.e(recyclerView, sb4));
                    }
                    int iF3 = recyclerView.mAdapterHelper.f(i3, 0);
                    m2.mBindingAdapter = null;
                    m2.mOwnerRecyclerView = recyclerView;
                    itemViewType = m2.getItemViewType();
                    long nanoTime4 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j10 = this.f13269g.a(itemViewType).f13554d;
                        if (j10 != 0 || j10 + nanoTime4 < j) {
                        }
                    }
                    if (m2.isTmpDetached()) {
                        recyclerView.attachViewToParent(m2.itemView, recyclerView.getChildCount(), m2.itemView.getLayoutParams());
                        i12 = i11;
                    } else {
                        i12 = 0;
                    }
                    recyclerView.mAdapter.bindViewHolder(m2, iF3);
                    if (i12 != 0) {
                        recyclerView.detachViewFromParent(m2.itemView);
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    C1016y0 c1016y0A2 = this.f13269g.a(m2.getItemViewType());
                    j9 = c1016y0A2.f13554d;
                    if (j9 != 0) {
                        nanoTime = (nanoTime / j3) + ((j9 / j3) * j2);
                    }
                    c1016y0A2.f13554d = nanoTime;
                    if (recyclerView.isAccessibilityEnabled()) {
                        view = m2.itemView;
                        if (view.getImportantForAccessibility() == 0) {
                            i13 = i11;
                            view.setImportantForAccessibility(i13);
                        } else {
                            i13 = i11;
                        }
                        o3 = recyclerView.mAccessibilityDelegate;
                        if (o3 != null) {
                            n6 = o3.f13371b;
                            if (n6 != null && (c0863bD = AbstractC0872f0.d(view)) != null && c0863bD != n6) {
                                n6.f13365b.put(view, c0863bD);
                            }
                            AbstractC0872f0.o(view, n6);
                        }
                    } else {
                        i13 = i11;
                    }
                    if (recyclerView.mState.f13318g) {
                        m2.mPreLayoutPosition = i3;
                    }
                    i14 = i13;
                }
                layoutParams = m2.itemView.getLayoutParams();
                if (layoutParams == null) {
                    c1006t0 = (C1006t0) recyclerView.generateDefaultLayoutParams();
                    m2.itemView.setLayoutParams(c1006t0);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    c1006t0 = (C1006t0) layoutParams;
                } else {
                    c1006t0 = (C1006t0) recyclerView.generateLayoutParams(layoutParams);
                    m2.itemView.setLayoutParams(c1006t0);
                }
                c1006t0.f13536a = m2;
                if (i10 != 0 || i14 == 0) {
                    r8 = 0;
                } else {
                    r8 = i13;
                }
                c1006t0.f13538d = r8;
                return m2;
            }
            m2.mPreLayoutPosition = i3;
            i14 = 0;
            i13 = i11;
            layoutParams = m2.itemView.getLayoutParams();
            if (layoutParams == null) {
                c1006t0 = (C1006t0) recyclerView.generateDefaultLayoutParams();
                m2.itemView.setLayoutParams(c1006t0);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                c1006t0 = (C1006t0) recyclerView.generateLayoutParams(layoutParams);
                m2.itemView.setLayoutParams(c1006t0);
            } else {
                c1006t0 = (C1006t0) layoutParams;
            }
            c1006t0.f13536a = m2;
            if (i10 != 0) {
                r8 = 0;
            } else {
                r8 = 0;
            }
            c1006t0.f13538d = r8;
            return m2;
        }
        m2 = null;
        i10 = 0;
        arrayList = this.f13264a;
        arrayList2 = this.c;
        if (m2 == null) {
            size4 = arrayList.size();
            i16 = 0;
            while (true) {
                if (i16 < size4) {
                    arrayList4 = recyclerView.mChildHelper.c;
                    size5 = arrayList4.size();
                    i17 = 0;
                    while (true) {
                        if (i17 < size5) {
                            i11 = 1;
                            view3 = null;
                            break;
                        }
                        view3 = (View) arrayList4.get(i17);
                        childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view3);
                        i11 = 1;
                        if (childViewHolderInt2.getLayoutPosition() != i3) {
                        }
                        i17++;
                    }
                    if (view3 != null) {
                        size6 = arrayList2.size();
                        i18 = 0;
                        while (true) {
                            if (i18 < size6) {
                                m2 = null;
                                break;
                            }
                            m12 = (M0) arrayList2.get(i18);
                            if (m12.isInvalid()) {
                            }
                            i18++;
                        }
                    } else {
                        childViewHolderInt = RecyclerView.getChildViewHolderInt(view3);
                        c0984i = recyclerView.mChildHelper;
                        aVar = c0984i.f13475b;
                        iIndexOfChild = c0984i.f13474a.f13461a.indexOfChild(view3);
                        if (iIndexOfChild >= 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view3);
                        }
                        if (aVar.s(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view3);
                        }
                        aVar.p(iIndexOfChild);
                        c0984i.l(view3);
                        iJ = recyclerView.mChildHelper.j(view3);
                        if (iJ != -1) {
                            StringBuilder sb5 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb5.append(childViewHolderInt);
                            throw new IllegalStateException(androidx.media3.common.d.e(recyclerView, sb5));
                        }
                        recyclerView.mChildHelper.c(iJ);
                        k(view3);
                        childViewHolderInt.addFlags(8224);
                        m2 = childViewHolderInt;
                        break;
                    }
                } else {
                    m13 = (M0) arrayList.get(i16);
                    if (m13.wasReturnedFromScrap()) {
                    }
                    i16++;
                }
            }
            if (m2 != null) {
                if (m2.isRemoved()) {
                    i19 = m2.mPosition;
                    if (i19 >= 0) {
                    }
                    StringBuilder sb6 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                    sb6.append(m2);
                    throw new IndexOutOfBoundsException(androidx.media3.common.d.e(recyclerView, sb6));
                }
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                r10 = recyclerView.mState.f13318g;
                if (r10 == 0) {
                    m2.addFlags(4);
                    if (m2.isScrap()) {
                        recyclerView.removeDetachedView(m2.itemView, false);
                        m2.unScrap();
                    } else if (m2.wasReturnedFromScrap()) {
                        m2.clearReturnedFromScrapFlag();
                    }
                    j(m2);
                    m2 = null;
                } else {
                    i10 = i11;
                }
            }
        } else {
            i11 = 1;
        }
        if (m2 == null) {
            iF = recyclerView.mAdapterHelper.f(i3, 0);
            if (iF >= 0) {
                j2 = 3;
                if (iF < recyclerView.mAdapter.getItemCount()) {
                    itemViewType2 = recyclerView.mAdapter.getItemViewType(iF);
                    if (recyclerView.mAdapter.hasStableIds()) {
                        itemId = recyclerView.mAdapter.getItemId(iF);
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                j3 = 4;
                                size3 = arrayList2.size() - 1;
                                while (true) {
                                    if (size3 >= 0) {
                                        m10 = (M0) arrayList2.get(size3);
                                        if (m10.getItemId() == itemId) {
                                        }
                                        size3--;
                                    }
                                    m2 = null;
                                    break;
                                }
                            }
                            m11 = (M0) arrayList.get(size2);
                            if (m11.getItemId() != itemId) {
                            }
                            size2--;
                        }
                        if (m2 != null) {
                            m2.mPosition = iF;
                            i10 = i11;
                        }
                    } else {
                        j3 = 4;
                    }
                    if (m2 == null) {
                        if (RecyclerView.sVerboseLoggingEnabled) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i3 + ") fetching from shared pool");
                        }
                        c1016y0 = (C1016y0) c().f13580a.get(itemViewType2);
                        if (c1016y0 != null) {
                            m3 = null;
                            break;
                        }
                        arrayList3 = c1016y0.f13552a;
                        if (arrayList3.isEmpty()) {
                            m3 = null;
                            break;
                        }
                        size = arrayList3.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                m3 = null;
                                break;
                            }
                            if (!((M0) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                m3 = (M0) arrayList3.remove(size);
                                break;
                            }
                            size--;
                        }
                        if (m3 != null) {
                            m3.resetInternal();
                            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                view2 = m3.itemView;
                                if (view2 instanceof ViewGroup) {
                                    d((ViewGroup) view2, false);
                                }
                            }
                        }
                        m2 = m3;
                    }
                    if (m2 == null) {
                        long nanoTime5 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j12 = this.f13269g.a(itemViewType2).c;
                            if (j12 != 0) {
                                i15 = i11;
                            } else {
                                i15 = i11;
                            }
                            if (i15 == 0) {
                                return null;
                            }
                        }
                        m0CreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType2);
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                            m0CreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                        }
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime5;
                        C1016y0 c1016y0A3 = this.f13269g.a(itemViewType2);
                        j11 = c1016y0A3.c;
                        if (j11 != 0) {
                            nanoTime2 = (nanoTime2 / j3) + ((j11 / j3) * 3);
                        }
                        c1016y0A3.c = nanoTime2;
                        if (RecyclerView.sVerboseLoggingEnabled) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                        m2 = m0CreateViewHolder;
                    }
                }
            }
            StringBuilder sbL3 = androidx.media3.common.d.l(i3, iF, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
            sbL3.append(recyclerView.mState.b());
            sbL3.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbL3.toString());
        }
        j2 = 3;
        j3 = 4;
        if (i10 != 0) {
            m2.setFlags(0, 8192);
            if (recyclerView.mState.j) {
                AbstractC0995n0.b(m2);
                AbstractC0995n0 abstractC0995n1 = recyclerView.mItemAnimator;
                m2.getUnmodifiedPayloads();
                abstractC0995n1.getClass();
                C0993m0 c0993m1 = new C0993m0();
                c0993m1.a(m2);
                recyclerView.recordAnimationInfoIfBouncedHiddenView(m2, c0993m1);
            }
        }
        if (recyclerView.mState.f13318g) {
            if (m2.isBound()) {
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                int iF4 = recyclerView.mAdapterHelper.f(i3, 0);
                m2.mBindingAdapter = null;
                m2.mOwnerRecyclerView = recyclerView;
                itemViewType = m2.getItemViewType();
                long nanoTime6 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j10 = this.f13269g.a(itemViewType).f13554d;
                    if (j10 != 0) {
                    }
                }
                if (m2.isTmpDetached()) {
                    recyclerView.attachViewToParent(m2.itemView, recyclerView.getChildCount(), m2.itemView.getLayoutParams());
                    i12 = i11;
                } else {
                    i12 = 0;
                }
                recyclerView.mAdapter.bindViewHolder(m2, iF4);
                if (i12 != 0) {
                    recyclerView.detachViewFromParent(m2.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime6;
                C1016y0 c1016y0A4 = this.f13269g.a(m2.getItemViewType());
                j9 = c1016y0A4.f13554d;
                if (j9 != 0) {
                    nanoTime = (nanoTime / j3) + ((j9 / j3) * j2);
                }
                c1016y0A4.f13554d = nanoTime;
                if (recyclerView.isAccessibilityEnabled()) {
                    view = m2.itemView;
                    if (view.getImportantForAccessibility() == 0) {
                        i13 = i11;
                        view.setImportantForAccessibility(i13);
                    } else {
                        i13 = i11;
                    }
                    o3 = recyclerView.mAccessibilityDelegate;
                    if (o3 != null) {
                        n6 = o3.f13371b;
                        if (n6 != null) {
                            n6.f13365b.put(view, c0863bD);
                        }
                        AbstractC0872f0.o(view, n6);
                    }
                } else {
                    i13 = i11;
                }
                if (recyclerView.mState.f13318g) {
                    m2.mPreLayoutPosition = i3;
                }
                i14 = i13;
            } else {
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                int iF5 = recyclerView.mAdapterHelper.f(i3, 0);
                m2.mBindingAdapter = null;
                m2.mOwnerRecyclerView = recyclerView;
                itemViewType = m2.getItemViewType();
                long nanoTime7 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j10 = this.f13269g.a(itemViewType).f13554d;
                    if (j10 != 0) {
                    }
                }
                if (m2.isTmpDetached()) {
                    recyclerView.attachViewToParent(m2.itemView, recyclerView.getChildCount(), m2.itemView.getLayoutParams());
                    i12 = i11;
                } else {
                    i12 = 0;
                }
                recyclerView.mAdapter.bindViewHolder(m2, iF5);
                if (i12 != 0) {
                    recyclerView.detachViewFromParent(m2.itemView);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime7;
                C1016y0 c1016y0A5 = this.f13269g.a(m2.getItemViewType());
                j9 = c1016y0A5.f13554d;
                if (j9 != 0) {
                    nanoTime = (nanoTime / j3) + ((j9 / j3) * j2);
                }
                c1016y0A5.f13554d = nanoTime;
                if (recyclerView.isAccessibilityEnabled()) {
                    view = m2.itemView;
                    if (view.getImportantForAccessibility() == 0) {
                        i13 = i11;
                        view.setImportantForAccessibility(i13);
                    } else {
                        i13 = i11;
                    }
                    o3 = recyclerView.mAccessibilityDelegate;
                    if (o3 != null) {
                        n6 = o3.f13371b;
                        if (n6 != null) {
                            n6.f13365b.put(view, c0863bD);
                        }
                        AbstractC0872f0.o(view, n6);
                    }
                } else {
                    i13 = i11;
                }
                if (recyclerView.mState.f13318g) {
                    m2.mPreLayoutPosition = i3;
                }
                i14 = i13;
            }
        } else if (m2.isBound()) {
            if (!RecyclerView.sDebugAssertionsEnabled) {
            }
            int iF6 = recyclerView.mAdapterHelper.f(i3, 0);
            m2.mBindingAdapter = null;
            m2.mOwnerRecyclerView = recyclerView;
            itemViewType = m2.getItemViewType();
            long nanoTime8 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j10 = this.f13269g.a(itemViewType).f13554d;
                if (j10 != 0) {
                }
            }
            if (m2.isTmpDetached()) {
                recyclerView.attachViewToParent(m2.itemView, recyclerView.getChildCount(), m2.itemView.getLayoutParams());
                i12 = i11;
            } else {
                i12 = 0;
            }
            recyclerView.mAdapter.bindViewHolder(m2, iF6);
            if (i12 != 0) {
                recyclerView.detachViewFromParent(m2.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime8;
            C1016y0 c1016y0A6 = this.f13269g.a(m2.getItemViewType());
            j9 = c1016y0A6.f13554d;
            if (j9 != 0) {
                nanoTime = (nanoTime / j3) + ((j9 / j3) * j2);
            }
            c1016y0A6.f13554d = nanoTime;
            if (recyclerView.isAccessibilityEnabled()) {
                view = m2.itemView;
                if (view.getImportantForAccessibility() == 0) {
                    i13 = i11;
                    view.setImportantForAccessibility(i13);
                } else {
                    i13 = i11;
                }
                o3 = recyclerView.mAccessibilityDelegate;
                if (o3 != null) {
                    n6 = o3.f13371b;
                    if (n6 != null) {
                        n6.f13365b.put(view, c0863bD);
                    }
                    AbstractC0872f0.o(view, n6);
                }
            } else {
                i13 = i11;
            }
            if (recyclerView.mState.f13318g) {
                m2.mPreLayoutPosition = i3;
            }
            i14 = i13;
        } else {
            if (!RecyclerView.sDebugAssertionsEnabled) {
            }
            int iF7 = recyclerView.mAdapterHelper.f(i3, 0);
            m2.mBindingAdapter = null;
            m2.mOwnerRecyclerView = recyclerView;
            itemViewType = m2.getItemViewType();
            long nanoTime9 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j10 = this.f13269g.a(itemViewType).f13554d;
                if (j10 != 0) {
                }
            }
            if (m2.isTmpDetached()) {
                recyclerView.attachViewToParent(m2.itemView, recyclerView.getChildCount(), m2.itemView.getLayoutParams());
                i12 = i11;
            } else {
                i12 = 0;
            }
            recyclerView.mAdapter.bindViewHolder(m2, iF7);
            if (i12 != 0) {
                recyclerView.detachViewFromParent(m2.itemView);
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime9;
            C1016y0 c1016y0A7 = this.f13269g.a(m2.getItemViewType());
            j9 = c1016y0A7.f13554d;
            if (j9 != 0) {
                nanoTime = (nanoTime / j3) + ((j9 / j3) * j2);
            }
            c1016y0A7.f13554d = nanoTime;
            if (recyclerView.isAccessibilityEnabled()) {
                view = m2.itemView;
                if (view.getImportantForAccessibility() == 0) {
                    i13 = i11;
                    view.setImportantForAccessibility(i13);
                } else {
                    i13 = i11;
                }
                o3 = recyclerView.mAccessibilityDelegate;
                if (o3 != null) {
                    n6 = o3.f13371b;
                    if (n6 != null) {
                        n6.f13365b.put(view, c0863bD);
                    }
                    AbstractC0872f0.o(view, n6);
                }
            } else {
                i13 = i11;
            }
            if (recyclerView.mState.f13318g) {
                m2.mPreLayoutPosition = i3;
            }
            i14 = i13;
        }
        layoutParams = m2.itemView.getLayoutParams();
        if (layoutParams == null) {
            c1006t0 = (C1006t0) recyclerView.generateDefaultLayoutParams();
            m2.itemView.setLayoutParams(c1006t0);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            c1006t0 = (C1006t0) recyclerView.generateLayoutParams(layoutParams);
            m2.itemView.setLayoutParams(c1006t0);
        } else {
            c1006t0 = (C1006t0) layoutParams;
        }
        c1006t0.f13536a = m2;
        if (i10 != 0) {
            r8 = 0;
        } else {
            r8 = 0;
        }
        c1006t0.f13538d = r8;
        return m2;
    }

    public final void m(M0 m2) {
        if (m2.mInChangeScrap) {
            this.f13265b.remove(m2);
        } else {
            this.f13264a.remove(m2);
        }
        m2.mScrapContainer = null;
        m2.mInChangeScrap = false;
        m2.clearReturnedFromScrapFlag();
    }

    public final void n() {
        AbstractC1004s0 abstractC1004s0 = this.f13270h.mLayout;
        this.f13268f = this.f13267e + (abstractC1004s0 != null ? abstractC1004s0.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f13268f; size--) {
            h(size);
        }
    }
}
