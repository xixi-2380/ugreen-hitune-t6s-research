package androidx.fragment.app;

import android.util.Log;
import androidx.p011lifecycle.Lifecycle$State;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0903a extends w0 implements InterfaceC0918h0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AbstractC0924k0 f12958t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12959u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12960v;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0903a(AbstractC0924k0 abstractC0924k0) {
        C0904a0 c0904a0K = abstractC0924k0.K();
        S s10 = abstractC0924k0.x;
        super(c0904a0K, s10 != null ? s10.f12946b.getClassLoader() : null);
        this.f12960v = -1;
        this.f12958t = abstractC0924k0;
    }

    @Override // androidx.fragment.app.InterfaceC0918h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f13122i) {
            return true;
        }
        this.f12958t.f13021d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.w0
    public final void d(int i3, H h10, String str, int i10) {
        String str2 = h10.mPreviousWho;
        if (str2 != null) {
            A0.c.d(h10, str2);
        }
        Class<?> cls = h10.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = h10.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(h10);
                sb2.append(": was ");
                throw new IllegalStateException(androidx.compose.foundation.text.o.u(sb2, h10.mTag, " now ", str));
            }
            h10.mTag = str;
        }
        if (i3 != 0) {
            if (i3 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + h10 + " with tag " + str + " to container view with no id");
            }
            int i11 = h10.mFragmentId;
            if (i11 != 0 && i11 != i3) {
                StringBuilder sb3 = new StringBuilder("Can't change container ID of fragment ");
                sb3.append(h10);
                sb3.append(": was ");
                throw new IllegalStateException(androidx.compose.foundation.text.o.h(h10.mFragmentId, i3, " now ", sb3));
            }
            h10.mFragmentId = i3;
            h10.mContainerId = i3;
        }
        b(new v0(i10, h10));
        h10.mFragmentManager = this.f12958t;
    }

    public final void g(int i3) {
        if (this.f13122i) {
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                v0 v0Var = (v0) arrayList.get(i10);
                H h10 = v0Var.f13108b;
                if (h10 != null) {
                    h10.mBackStackNesting += i3;
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + v0Var.f13108b + " to " + v0Var.f13108b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.c;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            v0 v0Var = (v0) arrayList.get(size);
            if (v0Var.c) {
                if (v0Var.f13107a == 8) {
                    v0Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i3 = v0Var.f13108b.mContainerId;
                    v0Var.f13107a = 2;
                    v0Var.c = false;
                    for (int i10 = size - 1; i10 >= 0; i10--) {
                        v0 v0Var2 = (v0) arrayList.get(i10);
                        if (v0Var2.c && v0Var2.f13108b.mContainerId == i3) {
                            arrayList.remove(i10);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int i() {
        return j(false, true);
    }

    public final int j(boolean z10, boolean z11) {
        if (this.f12959u) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new G0());
            m("  ", printWriter, true);
            printWriter.close();
        }
        this.f12959u = true;
        boolean z12 = this.f13122i;
        AbstractC0924k0 abstractC0924k0 = this.f12958t;
        if (z12) {
            this.f12960v = abstractC0924k0.k.getAndIncrement();
        } else {
            this.f12960v = -1;
        }
        if (z11) {
            abstractC0924k0.x(this, z10);
        }
        return this.f12960v;
    }

    public final void k() {
        if (this.f13122i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.j = false;
        this.f12958t.A(this, true);
    }

    public final C0903a l(H h10) {
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        if (abstractC0924k0 == null || abstractC0924k0 == this.f12958t) {
            b(new v0(6, h10));
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + h10.toString() + " is already attached to a FragmentManager.");
    }

    public final void m(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f12960v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f12959u);
            if (this.f13121h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f13121h));
            }
            if (this.f13117d != 0 || this.f13118e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13117d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13118e));
            }
            if (this.f13119f != 0 || this.f13120g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13119f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13120g));
            }
            if (this.f13123l != 0 || this.f13124m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13123l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f13124m);
            }
            if (this.f13125n != 0 || this.f13126o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13125n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f13126o);
            }
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            v0 v0Var = (v0) arrayList.get(i3);
            switch (v0Var.f13107a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + v0Var.f13107a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i3);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(v0Var.f13108b);
            if (z10) {
                if (v0Var.f13109d != 0 || v0Var.f13110e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(v0Var.f13109d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(v0Var.f13110e));
                }
                if (v0Var.f13111f != 0 || v0Var.f13112g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(v0Var.f13111f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(v0Var.f13112g));
                }
            }
        }
    }

    public final C0903a n(H h10) {
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        if (abstractC0924k0 == null || abstractC0924k0 == this.f12958t) {
            b(new v0(4, h10));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + h10.toString() + " is already attached to a FragmentManager.");
    }

    public final C0903a o(H h10) {
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        if (abstractC0924k0 == null || abstractC0924k0 == this.f12958t) {
            b(new v0(3, h10));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + h10.toString() + " is already attached to a FragmentManager.");
    }

    public final C0903a p(H h10, Lifecycle$State lifecycle$State) {
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        AbstractC0924k0 abstractC0924k1 = this.f12958t;
        if (abstractC0924k0 != abstractC0924k1) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + abstractC0924k1);
        }
        if (lifecycle$State == Lifecycle$State.INITIALIZED && h10.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State + " after the Fragment has been created");
        }
        if (lifecycle$State == Lifecycle$State.DESTROYED) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        v0 v0Var = new v0();
        v0Var.f13107a = 10;
        v0Var.f13108b = h10;
        v0Var.c = false;
        v0Var.f13113h = h10.mMaxState;
        v0Var.f13114i = lifecycle$State;
        b(v0Var);
        return this;
    }

    public final C0903a q(H h10) {
        AbstractC0924k0 abstractC0924k0 = h10.mFragmentManager;
        if (abstractC0924k0 == null || abstractC0924k0 == this.f12958t) {
            b(new v0(5, h10));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + h10.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f12960v >= 0) {
            sb2.append(" #");
            sb2.append(this.f12960v);
        }
        if (this.k != null) {
            sb2.append(" ");
            sb2.append(this.k);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
