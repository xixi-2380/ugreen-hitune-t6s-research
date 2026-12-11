package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0924k0 f12950a;

    public U(AbstractC0924k0 abstractC0924k0) {
        this.f12950a = abstractC0924k0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        t0 t0VarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        AbstractC0924k0 abstractC0924k0 = this.f12950a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, abstractC0924k0);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p297z0.a.f39428a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = H.class.isAssignableFrom(C0904a0.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    H hD = resourceId != -1 ? abstractC0924k0.D(resourceId) : null;
                    if (hD == null && string != null) {
                        hD = abstractC0924k0.E(string);
                    }
                    if (hD == null && id2 != -1) {
                        hD = abstractC0924k0.D(id2);
                    }
                    if (hD == null) {
                        C0904a0 c0904a0K = abstractC0924k0.K();
                        context.getClassLoader();
                        hD = c0904a0K.a(attributeValue);
                        hD.mFromLayout = true;
                        hD.mFragmentId = resourceId != 0 ? resourceId : id2;
                        hD.mContainerId = id2;
                        hD.mTag = string;
                        hD.mInLayout = true;
                        hD.mFragmentManager = abstractC0924k0;
                        S s10 = abstractC0924k0.x;
                        hD.mHost = s10;
                        hD.onInflate((Context) s10.f12946b, attributeSet, hD.mSavedFragmentState);
                        t0VarG = abstractC0924k0.a(hD);
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Fragment " + hD + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (hD.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        hD.mInLayout = true;
                        hD.mFragmentManager = abstractC0924k0;
                        S s11 = abstractC0924k0.x;
                        hD.mHost = s11;
                        hD.onInflate((Context) s11.f12946b, attributeSet, hD.mSavedFragmentState);
                        t0VarG = abstractC0924k0.g(hD);
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + hD + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    A0.b bVar = A0.c.f45a;
                    FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(hD, viewGroup);
                    A0.c.c(fragmentTagUsageViolation);
                    A0.b bVarA = A0.c.a(hD);
                    if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE) && A0.c.e(bVarA, hD.getClass(), FragmentTagUsageViolation.class)) {
                        A0.c.b(bVarA, fragmentTagUsageViolation);
                    }
                    hD.mContainer = viewGroup;
                    t0VarG.k();
                    t0VarG.j();
                    View view2 = hD.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(androidx.compose.foundation.text.o.C("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (hD.mView.getTag() == null) {
                        hD.mView.setTag(string);
                    }
                    hD.mView.addOnAttachStateChangeListener(new T(this, t0VarG));
                    return hD.mView;
                }
            }
        }
        return null;
    }
}
