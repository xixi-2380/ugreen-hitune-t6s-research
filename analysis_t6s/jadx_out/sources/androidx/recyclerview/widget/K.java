package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0997o0 implements InterfaceC1008u0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Rect f13326A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f13327B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f13330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13335i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f13337m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13339o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f13342r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public VelocityTracker f13344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f13345u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f13346v;
    public GestureDetector x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public J f13347y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13328a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f13329b = new float[2];
    public M0 c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13336l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13338n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f13340p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RunnableC1011w f13343s = new RunnableC1011w(this, 1);
    public View w = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final F f13348z = new F(this);

    public K(I i3) {
        this.f13337m = i3;
    }

    public static boolean h(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f13342r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        F f10 = this.f13348z;
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f13342r.removeOnItemTouchListener(f10);
            this.f13342r.removeOnChildAttachStateChangeListener(this);
            ArrayList arrayList = this.f13340p;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                G g3 = (G) arrayList.get(0);
                g3.f13295g.cancel();
                this.f13337m.clearView(this.f13342r, g3.f13293e);
            }
            arrayList.clear();
            this.w = null;
            VelocityTracker velocityTracker = this.f13344t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f13344t = null;
            }
            J j = this.f13347y;
            if (j != null) {
                j.f13325b = false;
                this.f13347y = null;
            }
            if (this.x != null) {
                this.x = null;
            }
        }
        this.f13342r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f13332f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.f13333g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            this.f13341q = ViewConfiguration.get(this.f13342r.getContext()).getScaledTouchSlop();
            this.f13342r.addItemDecoration(this);
            this.f13342r.addOnItemTouchListener(f10);
            this.f13342r.addOnChildAttachStateChangeListener(this);
            this.f13347y = new J(this);
            this.x = new GestureDetector(this.f13342r.getContext(), this.f13347y);
        }
    }

    public final int b(M0 m2, int i3) {
        if ((i3 & 12) == 0) {
            return 0;
        }
        int i10 = this.f13334h > CropImageView.DEFAULT_ASPECT_RATIO ? 8 : 4;
        VelocityTracker velocityTracker = this.f13344t;
        I i11 = this.f13337m;
        if (velocityTracker != null && this.f13336l > -1) {
            velocityTracker.computeCurrentVelocity(1000, i11.getSwipeVelocityThreshold(this.f13333g));
            float xVelocity = this.f13344t.getXVelocity(this.f13336l);
            float yVelocity = this.f13344t.getYVelocity(this.f13336l);
            int i12 = xVelocity > CropImageView.DEFAULT_ASPECT_RATIO ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i3) != 0 && i10 == i12 && fAbs >= i11.getSwipeEscapeVelocity(this.f13332f) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float swipeThreshold = i11.getSwipeThreshold(m2) * this.f13342r.getWidth();
        if ((i3 & i10) == 0 || Math.abs(this.f13334h) <= swipeThreshold) {
            return 0;
        }
        return i10;
    }

    public final void c(int i3, int i10, MotionEvent motionEvent) {
        int absoluteMovementFlags;
        View viewF;
        if (this.c == null && i3 == 2 && this.f13338n != 2) {
            I i11 = this.f13337m;
            if (i11.isItemViewSwipeEnabled() && this.f13342r.getScrollState() != 1) {
                AbstractC1004s0 layoutManager = this.f13342r.getLayoutManager();
                int i12 = this.f13336l;
                M0 childViewHolder = null;
                if (i12 != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i12);
                    float x = motionEvent.getX(iFindPointerIndex) - this.f13330d;
                    float y6 = motionEvent.getY(iFindPointerIndex) - this.f13331e;
                    float fAbs = Math.abs(x);
                    float fAbs2 = Math.abs(y6);
                    float f10 = this.f13341q;
                    if ((fAbs >= f10 || fAbs2 >= f10) && ((fAbs <= fAbs2 || !layoutManager.canScrollHorizontally()) && ((fAbs2 <= fAbs || !layoutManager.canScrollVertically()) && (viewF = f(motionEvent)) != null))) {
                        childViewHolder = this.f13342r.getChildViewHolder(viewF);
                    }
                }
                if (childViewHolder == null || (absoluteMovementFlags = (i11.getAbsoluteMovementFlags(this.f13342r, childViewHolder) & 65280) >> 8) == 0) {
                    return;
                }
                float x8 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                float f11 = x8 - this.f13330d;
                float f12 = y10 - this.f13331e;
                float fAbs3 = Math.abs(f11);
                float fAbs4 = Math.abs(f12);
                float f13 = this.f13341q;
                if (fAbs3 >= f13 || fAbs4 >= f13) {
                    if (fAbs3 > fAbs4) {
                        if (f11 < CropImageView.DEFAULT_ASPECT_RATIO && (absoluteMovementFlags & 4) == 0) {
                            return;
                        }
                        if (f11 > CropImageView.DEFAULT_ASPECT_RATIO && (absoluteMovementFlags & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f12 < CropImageView.DEFAULT_ASPECT_RATIO && (absoluteMovementFlags & 1) == 0) {
                            return;
                        }
                        if (f12 > CropImageView.DEFAULT_ASPECT_RATIO && (absoluteMovementFlags & 2) == 0) {
                            return;
                        }
                    }
                    this.f13335i = CropImageView.DEFAULT_ASPECT_RATIO;
                    this.f13334h = CropImageView.DEFAULT_ASPECT_RATIO;
                    this.f13336l = motionEvent.getPointerId(0);
                    k(childViewHolder, 1);
                }
            }
        }
    }

    public final int d(M0 m2, int i3) {
        if ((i3 & 3) == 0) {
            return 0;
        }
        int i10 = this.f13335i > CropImageView.DEFAULT_ASPECT_RATIO ? 2 : 1;
        VelocityTracker velocityTracker = this.f13344t;
        I i11 = this.f13337m;
        if (velocityTracker != null && this.f13336l > -1) {
            velocityTracker.computeCurrentVelocity(1000, i11.getSwipeVelocityThreshold(this.f13333g));
            float xVelocity = this.f13344t.getXVelocity(this.f13336l);
            float yVelocity = this.f13344t.getYVelocity(this.f13336l);
            int i12 = yVelocity > CropImageView.DEFAULT_ASPECT_RATIO ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i3) != 0 && i12 == i10 && fAbs >= i11.getSwipeEscapeVelocity(this.f13332f) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float swipeThreshold = i11.getSwipeThreshold(m2) * this.f13342r.getHeight();
        if ((i3 & i10) == 0 || Math.abs(this.f13335i) <= swipeThreshold) {
            return 0;
        }
        return i10;
    }

    public final void e(M0 m2, boolean z10) {
        ArrayList arrayList = this.f13340p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            G g3 = (G) arrayList.get(size);
            if (g3.f13293e == m2) {
                g3.k |= z10;
                if (!g3.f13298l) {
                    g3.f13295g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View f(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        M0 m2 = this.c;
        if (m2 != null) {
            View view = m2.itemView;
            if (h(view, x, y6, this.j + this.f13334h, this.k + this.f13335i)) {
                return view;
            }
        }
        ArrayList arrayList = this.f13340p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            G g3 = (G) arrayList.get(size);
            View view2 = g3.f13293e.itemView;
            if (h(view2, x, y6, g3.f13297i, g3.j)) {
                return view2;
            }
        }
        return this.f13342r.findChildViewUnder(x, y6);
    }

    public final void g(float[] fArr) {
        if ((this.f13339o & 12) != 0) {
            fArr[0] = (this.j + this.f13334h) - this.c.itemView.getLeft();
        } else {
            fArr[0] = this.c.itemView.getTranslationX();
        }
        if ((this.f13339o & 3) != 0) {
            fArr[1] = (this.k + this.f13335i) - this.c.itemView.getTop();
        } else {
            fArr[1] = this.c.itemView.getTranslationY();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, I0 i3) {
        rect.setEmpty();
    }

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
    public final void i(M0 m2) {
        int i3;
        if (this.f13342r.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.f13338n != 2) {
            return;
        }
        I i10 = this.f13337m;
        float moveThreshold = i10.getMoveThreshold(m2);
        int i11 = (int) (this.j + this.f13334h);
        int i12 = (int) (this.k + this.f13335i);
        if (Math.abs(i12 - m2.itemView.getTop()) >= m2.itemView.getHeight() * moveThreshold || Math.abs(i11 - m2.itemView.getLeft()) >= m2.itemView.getWidth() * moveThreshold) {
            ArrayList arrayList = this.f13345u;
            if (arrayList == null) {
                this.f13345u = new ArrayList();
                this.f13346v = new ArrayList();
            } else {
                arrayList.clear();
                this.f13346v.clear();
            }
            int boundingBoxMargin = i10.getBoundingBoxMargin();
            int iRound = Math.round(this.j + this.f13334h) - boundingBoxMargin;
            int iRound2 = Math.round(this.k + this.f13335i) - boundingBoxMargin;
            int i13 = boundingBoxMargin * 2;
            int width = m2.itemView.getWidth() + iRound + i13;
            int height = m2.itemView.getHeight() + iRound2 + i13;
            int i14 = (iRound + width) / 2;
            int i15 = (iRound2 + height) / 2;
            AbstractC1004s0 layoutManager = this.f13342r.getLayoutManager();
            int childCount = layoutManager.getChildCount();
            int i16 = 0;
            while (i16 < childCount) {
                char c10 = c;
                View childAt = layoutManager.getChildAt(i16);
                if (childAt != m2.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                    M0 childViewHolder = this.f13342r.getChildViewHolder(childAt);
                    i3 = i14;
                    if (i10.canDropOver(this.f13342r, this.c, childViewHolder)) {
                        int iAbs = Math.abs(i3 - ((childAt.getRight() + childAt.getLeft()) / 2));
                        int iAbs2 = Math.abs(i15 - ((childAt.getBottom() + childAt.getTop()) / 2));
                        int i17 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                        int size = this.f13345u.size();
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < size) {
                            int i20 = size;
                            if (i17 <= ((Integer) this.f13346v.get(i18)).intValue()) {
                                break;
                            }
                            i19++;
                            i18++;
                            size = i20;
                        }
                        this.f13345u.add(i19, childViewHolder);
                        this.f13346v.add(i19, Integer.valueOf(i17));
                    }
                    i16++;
                    c = c10;
                    iRound = iRound;
                    i14 = i3;
                    iRound2 = iRound2;
                } else {
                    i3 = i14;
                }
                i16++;
                c = c10;
                iRound = iRound;
                i14 = i3;
                iRound2 = iRound2;
            }
            ArrayList arrayList2 = this.f13345u;
            if (arrayList2.size() == 0) {
                return;
            }
            M0 m0ChooseDropTarget = i10.chooseDropTarget(m2, arrayList2, i11, i12);
            if (m0ChooseDropTarget == null) {
                this.f13345u.clear();
                this.f13346v.clear();
                return;
            }
            int absoluteAdapterPosition = m0ChooseDropTarget.getAbsoluteAdapterPosition();
            int absoluteAdapterPosition2 = m2.getAbsoluteAdapterPosition();
            if (i10.onMove(this.f13342r, m2, m0ChooseDropTarget)) {
                this.f13337m.onMoved(this.f13342r, m2, absoluteAdapterPosition2, m0ChooseDropTarget, absoluteAdapterPosition, i11, i12);
            }
        }
    }

    public final void j(View view) {
        if (view == this.w) {
            this.w = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.recyclerview.widget.I] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.recyclerview.widget.I] */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.recyclerview.widget.I] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.recyclerview.widget.I] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r20v0, types: [androidx.recyclerview.widget.K] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.M0] */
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
    public final void k(M0 m2, int i3) {
        ?? r13;
        ?? r12;
        boolean z10;
        ?? r14;
        ?? r15;
        ?? r16;
        int iD;
        char c;
        float fSignum;
        if (m2 == this.c && i3 == this.f13338n) {
            return;
        }
        this.f13327B = Long.MIN_VALUE;
        int i10 = this.f13338n;
        e(m2, true);
        this.f13338n = i3;
        if (i3 == 2) {
            if (m2 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.w = m2.itemView;
        }
        int i11 = (1 << ((i3 * 8) + 8)) - 1;
        ?? r3 = this.c;
        ?? r5 = this.f13337m;
        if (r3 != 0) {
            if (r3.itemView.getParent() != null) {
                if (i10 == 2 || this.f13338n == 2) {
                    iD = 0;
                } else {
                    int movementFlags = r5.getMovementFlags(this.f13342r, r3);
                    int iConvertToAbsoluteDirection = (r5.convertToAbsoluteDirection(movementFlags, this.f13342r.getLayoutDirection()) & 65280) >> 8;
                    if (iConvertToAbsoluteDirection == 0) {
                        iD = 0;
                    } else {
                        int i12 = (movementFlags & 65280) >> 8;
                        if (Math.abs(this.f13334h) > Math.abs(this.f13335i)) {
                            iD = b(r3, iConvertToAbsoluteDirection);
                            if (iD <= 0) {
                                iD = d(r3, iConvertToAbsoluteDirection);
                                if (iD <= 0) {
                                    iD = 0;
                                }
                            } else if ((i12 & iD) == 0) {
                                iD = I.convertToRelativeDirection(iD, this.f13342r.getLayoutDirection());
                            }
                        } else {
                            iD = d(r3, iConvertToAbsoluteDirection);
                            if (iD <= 0) {
                                iD = b(r3, iConvertToAbsoluteDirection);
                                if (iD <= 0) {
                                    iD = 0;
                                } else if ((i12 & iD) == 0) {
                                    iD = I.convertToRelativeDirection(iD, this.f13342r.getLayoutDirection());
                                }
                            }
                        }
                    }
                }
                VelocityTracker velocityTracker = this.f13344t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f13344t = null;
                }
                int i13 = 4;
                float fSignum2 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (iD == 1 || iD == 2) {
                    c = 0;
                    fSignum = Math.signum(this.f13335i) * this.f13342r.getHeight();
                } else if (iD == 4 || iD == 8 || iD == 16 || iD == 32) {
                    c = 0;
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f13334h) * this.f13342r.getWidth();
                } else {
                    fSignum = 0.0f;
                    c = 0;
                }
                if (i10 == 2) {
                    i13 = 8;
                } else if (iD > 0) {
                    i13 = 2;
                }
                float[] fArr = this.f13329b;
                g(fArr);
                float f10 = fSignum2;
                float f11 = fSignum;
                float f12 = fArr[c];
                float f13 = fArr[1];
                ?? r17 = c;
                ?? r18 = r5;
                G g3 = new G(this, r3, i10, f12, f13, f10, f11, iD, r3);
                long animationDuration = r18.getAnimationDuration(this.f13342r, i13, f10 - f12, f11 - f13);
                ValueAnimator valueAnimator = g3.f13295g;
                valueAnimator.setDuration(animationDuration);
                this.f13340p.add(g3);
                r3.setIsRecyclable(r17);
                valueAnimator.start();
                z10 = true;
                r15 = r17;
                r16 = r18;
            } else {
                ?? r19 = r5;
                r15 = 0;
                j(r3.itemView);
                r19.clearView(this.f13342r, r3);
                z10 = false;
                r16 = r19;
            }
            this.c = null;
            r12 = r15;
            r13 = r16;
        } else {
            r13 = r5;
            r12 = 0;
            z10 = false;
        }
        if (m2 != null) {
            this.f13339o = (r13.getAbsoluteMovementFlags(this.f13342r, m2) & i11) >> (this.f13338n * 8);
            this.j = m2.itemView.getLeft();
            this.k = m2.itemView.getTop();
            this.c = m2;
            if (i3 == 2) {
                m2.itemView.performHapticFeedback(r12 == true ? 1 : 0);
            }
        }
        ?? parent = this.f13342r.getParent();
        if (parent != 0) {
            if (this.c != null) {
                r14 = r12;
                r14 = 1;
            }
            r14 = r12;
            parent.requestDisallowInterceptTouchEvent(r14);
        }
        if (!z10) {
            this.f13342r.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        r13.onSelectedChanged(this.c, this.f13338n);
        this.f13342r.invalidate();
    }

    public final void l(M0 m2) {
        if (!this.f13337m.hasDragFlag(this.f13342r, m2)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (m2.itemView.getParent() != this.f13342r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker = this.f13344t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f13344t = VelocityTracker.obtain();
        this.f13335i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f13334h = CropImageView.DEFAULT_ASPECT_RATIO;
        k(m2, 2);
    }

    public final void m(int i3, int i10, MotionEvent motionEvent) {
        float x = motionEvent.getX(i10);
        float y6 = motionEvent.getY(i10);
        float f10 = x - this.f13330d;
        this.f13334h = f10;
        this.f13335i = y6 - this.f13331e;
        if ((i3 & 4) == 0) {
            this.f13334h = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f10);
        }
        if ((i3 & 8) == 0) {
            this.f13334h = Math.min(CropImageView.DEFAULT_ASPECT_RATIO, this.f13334h);
        }
        if ((i3 & 1) == 0) {
            this.f13335i = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, this.f13335i);
        }
        if ((i3 & 2) == 0) {
            this.f13335i = Math.min(CropImageView.DEFAULT_ASPECT_RATIO, this.f13335i);
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1008u0
    public final void onChildViewDetachedFromWindow(View view) {
        j(view);
        M0 childViewHolder = this.f13342r.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        M0 m2 = this.c;
        if (m2 != null && childViewHolder == m2) {
            k(null, 0);
            return;
        }
        e(childViewHolder, false);
        if (this.f13328a.remove(childViewHolder.itemView)) {
            this.f13337m.clearView(this.f13342r, childViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, I0 i3) {
        float f10;
        float f11;
        if (this.c != null) {
            float[] fArr = this.f13329b;
            g(fArr);
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f13337m.onDraw(canvas, recyclerView, this.c, this.f13340p, this.f13338n, f10, f11);
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, I0 i3) {
        float f10;
        float f11;
        if (this.c != null) {
            float[] fArr = this.f13329b;
            g(fArr);
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f13337m.onDrawOver(canvas, recyclerView, this.c, this.f13340p, this.f13338n, f10, f11);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1008u0
    public final void onChildViewAttachedToWindow(View view) {
    }
}
