package io.mimi.sdk.profile.results.mt;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.C;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.m;
import p095h3.d;
import p119ic.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/mimi/sdk/profile/results/mt/PersonalizationResultsWithLevelsBottomDialogFragment;", "Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "<init>", "()V", "ve/a", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationResultsWithLevelsBottomDialogFragment extends BaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f31951d = new p051dc.a() { // from class: io.mimi.sdk.profile.results.mt.PersonalizationResultsWithLevelsBottomDialogFragment$onDismissFun$1
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m603invoke() {
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m603invoke();
            return m.f33901a;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31952e = true;

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment
    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getF32340d() {
        return this.f31952e;
    }

    @Override // io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        inflater.inflate(R.layout.mimi_fragment_dialog_bottom_personalization_results, (ViewGroup) viewOnCreateView, true);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        h.g(dialog, "dialog");
        this.f31951d.invoke();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        List<PersonalizationLevelsItem> list;
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        int i3 = R.id.ctPersonalizationResultsView;
        PersonalizationResultsView personalizationResultsView = (PersonalizationResultsView) view.findViewById(R.id.ctPersonalizationResultsView);
        Bundle bundleRequireArguments = requireArguments();
        h.f(bundleRequireArguments, "requireArguments()");
        Bundle bundle2 = bundleRequireArguments.getBundle("extra_personalization_levels");
        if (bundle2 == null) {
            list = EmptyList.INSTANCE;
        } else {
            float[] floatArray = bundle2.getFloatArray("extra_personalization_levels_non_personalized");
            if (floatArray == null) {
                floatArray = new float[0];
            }
            float[] floatArray2 = bundle2.getFloatArray("extra_personalization_levels_personalized");
            if (floatArray2 == null) {
                floatArray2 = new float[0];
            }
            float[] floatArray3 = bundle2.getFloatArray("extra_personalization_levels_optimal");
            if (floatArray3 == null) {
                floatArray3 = new float[0];
            }
            if (floatArray.length != floatArray2.length || floatArray.length != floatArray3.length) {
                throw new IllegalArgumentException("PersonalizationLevels passed on the levelsBundle have to have the same dimension");
            }
            i iVar = new i(0, floatArray.length - 1, 1);
            ArrayList arrayList = new ArrayList(u.h0(iVar));
            Iterator it = iVar.iterator();
            while (((p119ic.h) it).c) {
                int iNextInt = ((C) it).nextInt();
                arrayList.add(new PersonalizationLevelsItem(floatArray[iNextInt], floatArray2[iNextInt], floatArray3[iNextInt]));
            }
            list = arrayList;
        }
        personalizationResultsView.setPersonalizationLevels$libprofile_release(list);
        ViewGroup viewGroup = (ViewGroup) view;
        if (!(viewGroup.getChildCount() > 0)) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            throw new IndexOutOfBoundsException();
        }
        ImageView imageView = (ImageView) d.t(R.id.closeBtn, childAt);
        if (imageView == null) {
            i3 = R.id.closeBtn;
        } else if (((PersonalizationResultsView) d.t(R.id.ctPersonalizationResultsView, childAt)) != null) {
            i3 = R.id.dialogTitle;
            if (((TextView) d.t(R.id.dialogTitle, childAt)) != null) {
                Pattern pattern = e.f32615a;
                e.c(imageView, new p051dc.a() { // from class: io.mimi.sdk.profile.results.mt.PersonalizationResultsWithLevelsBottomDialogFragment.onViewCreated.1
                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m604invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m604invoke() {
                        PersonalizationResultsWithLevelsBottomDialogFragment.this.dismiss();
                    }
                });
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(childAt.getResources().getResourceName(i3)));
    }
}
