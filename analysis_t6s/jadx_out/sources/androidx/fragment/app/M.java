package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M extends androidx.activity.o implements p055e0.a {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final Q mFragments = new Q(new L(this));
    final androidx.p011lifecycle.E mFragmentLifecycleRegistry = new androidx.p011lifecycle.E(this);
    boolean mStopped = true;

    public M() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new I(this, 0));
        final int i3 = 0;
        addOnConfigurationChangedListener(new androidx.core.util.a(this) { // from class: androidx.fragment.app.J

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f12923b;

            {
                this.f12923b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        this.f12923b.mFragments.a();
                        break;
                    default:
                        this.f12923b.mFragments.a();
                        break;
                }
            }
        });
        final int i10 = 1;
        addOnNewIntentListener(new androidx.core.util.a(this) { // from class: androidx.fragment.app.J

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f12923b;

            {
                this.f12923b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        this.f12923b.mFragments.a();
                        break;
                    default:
                        this.f12923b.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new androidx.activity.contextaware.d() { // from class: androidx.fragment.app.K
            @Override // androidx.activity.contextaware.d
            public final void a(androidx.activity.o oVar) {
                L l3 = this.f12933a.mFragments.f12944a;
                l3.f12947d.b(l3, l3, null);
            }
        });
    }

    public static boolean d(AbstractC0924k0 abstractC0924k0, Lifecycle$State lifecycle$State) {
        boolean zD = false;
        for (H h10 : abstractC0924k0.c.f()) {
            if (h10 != null) {
                if (h10.getHost() != null) {
                    zD |= d(h10.getChildFragmentManager(), lifecycle$State);
                }
                F0 f10 = h10.mViewLifecycleOwner;
                if (f10 != null) {
                    f10.b();
                    if (f10.f12907e.f13147d.isAtLeast(Lifecycle$State.STARTED)) {
                        h10.mViewLifecycleOwner.f12907e.h(lifecycle$State);
                        zD = true;
                    }
                }
                if (h10.mLifecycleRegistry.f13147d.isAtLeast(Lifecycle$State.STARTED)) {
                    h10.mLifecycleRegistry.h(lifecycle$State);
                    zD = true;
                }
            }
        }
        return zD;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f12944a.f12947d.f13023f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                E0.a.a(this).b(str2, printWriter);
            }
            this.mFragments.f12944a.f12947d.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public AbstractC0924k0 getSupportFragmentManager() {
        return this.mFragments.f12944a.f12947d;
    }

    @Deprecated
    public E0.a getSupportLoaderManager() {
        return E0.a.a(this);
    }

    public void markFragmentsCreated() {
        while (d(getSupportFragmentManager(), Lifecycle$State.CREATED)) {
        }
    }

    @Override // androidx.activity.o, android.app.Activity
    public void onActivityResult(int i3, int i10, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i3, i10, intent);
    }

    @Override // androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_CREATE);
        C0926l0 c0926l0 = this.mFragments.f12944a.f12947d;
        c0926l0.f13010I = false;
        c0926l0.f13011J = false;
        c0926l0.f13017P.f13058g = false;
        c0926l0.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f12944a.f12947d.l();
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_DESTROY);
    }

    @Override // androidx.activity.o, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 == 6) {
            return this.mFragments.f12944a.f12947d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f12944a.f12947d.u(5);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.o, android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f12944a.f12947d.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_RESUME);
        C0926l0 c0926l0 = this.mFragments.f12944a.f12947d;
        c0926l0.f13010I = false;
        c0926l0.f13011J = false;
        c0926l0.f13017P.f13058g = false;
        c0926l0.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            C0926l0 c0926l0 = this.mFragments.f12944a.f12947d;
            c0926l0.f13010I = false;
            c0926l0.f13011J = false;
            c0926l0.f13017P.f13058g = false;
            c0926l0.u(4);
        }
        this.mFragments.f12944a.f12947d.z(true);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_START);
        C0926l0 c0926l1 = this.mFragments.f12944a.f12947d;
        c0926l1.f13010I = false;
        c0926l1.f13011J = false;
        c0926l1.f13017P.f13058g = false;
        c0926l1.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        C0926l0 c0926l0 = this.mFragments.f12944a.f12947d;
        c0926l0.f13011J = true;
        c0926l0.f13017P.f13058g = true;
        c0926l0.u(4);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(p055e0.p pVar) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(p055e0.p pVar) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(H h10, Intent intent, int i3, Bundle bundle) {
        if (i3 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            h10.startActivityForResult(intent, i3, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(H h10, IntentSender intentSender, int i3, Intent intent, int i10, int i11, int i12, Bundle bundle) throws IntentSender.SendIntentException {
        if (i3 == -1) {
            startIntentSenderForResult(intentSender, i3, intent, i10, i11, i12, bundle);
        } else {
            h10.startIntentSenderForResult(intentSender, i3, intent, i10, i11, i12, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(H h10, Intent intent, int i3) {
        startActivityFromFragment(h10, intent, i3, (Bundle) null);
    }

    @Deprecated
    public void onAttachFragment(H h10) {
    }

    @Override // p055e0.a
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i3) {
    }
}
