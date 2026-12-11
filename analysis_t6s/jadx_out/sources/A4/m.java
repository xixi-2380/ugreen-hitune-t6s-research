package A4;

import android.R;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.AbstractC0319c1;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o1;
import com.google.android.exoplayer2.ui.TrackSelectionView;
import com.ugreen.qrcode.CaptureActivity;
import p107i.C1753f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f110b;

    public /* synthetic */ m(Object obj, int i3) {
        this.f109a = i3;
        this.f110b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message messageObtain;
        Message message;
        Message message2;
        Message message3;
        switch (this.f109a) {
            case 0:
                TrackSelectionView trackSelectionView = (TrackSelectionView) this.f110b;
                CheckedTextView checkedTextView = trackSelectionView.f20891b;
                SparseArray sparseArray = trackSelectionView.c;
                CheckedTextView checkedTextView2 = trackSelectionView.f20890a;
                if (view == checkedTextView2) {
                    trackSelectionView.f20894f = true;
                    sparseArray.clear();
                } else {
                    if (view != checkedTextView) {
                        trackSelectionView.f20894f = false;
                        view.getTag().getClass();
                        throw new ClassCastException();
                    }
                    trackSelectionView.f20894f = false;
                    sparseArray.clear();
                }
                checkedTextView2.setChecked(trackSelectionView.f20894f);
                checkedTextView.setChecked(!trackSelectionView.f20894f && sparseArray.size() == 0);
                throw null;
            case 1:
                M4.i iVar = (M4.i) this.f110b;
                if (iVar.j && iVar.isShowing()) {
                    if (!iVar.f3382l) {
                        TypedArray typedArrayObtainStyledAttributes = iVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        iVar.k = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        iVar.f3382l = true;
                    }
                    if (iVar.k) {
                        iVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((CaptureActivity) this.f110b).finish();
                return;
            case 3:
                p167n.l itemData = ((X4.c) view).getItemData();
                L4.b bVar = (L4.b) this.f110b;
                if (bVar.f5709E.q(itemData, bVar.f5708D, 0)) {
                    return;
                }
                itemData.setChecked(true);
                return;
            case 4:
                ((p154m.b) this.f110b).a();
                return;
            case 5:
                AbstractC0319c1 abstractC0319c1 = (AbstractC0319c1) this.f110b;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = abstractC0319c1.f7833p;
                if (view == abstractC0319c1.f7837t) {
                    abstractC0319c1.x(false);
                    searchView$SearchAutoComplete.requestFocus();
                    searchView$SearchAutoComplete.setImeVisibility(true);
                    View.OnClickListener onClickListener = abstractC0319c1.f7815N;
                    if (onClickListener != null) {
                        onClickListener.onClick(abstractC0319c1);
                        return;
                    }
                    return;
                }
                if (view == abstractC0319c1.f7839v) {
                    abstractC0319c1.m();
                    return;
                }
                if (view == abstractC0319c1.f7838u) {
                    abstractC0319c1.q();
                    return;
                }
                if (view != abstractC0319c1.w) {
                    if (view == searchView$SearchAutoComplete) {
                        abstractC0319c1.l();
                        return;
                    }
                    return;
                }
                SearchableInfo searchableInfo = abstractC0319c1.f7828e0;
                if (searchableInfo == null) {
                    return;
                }
                try {
                    if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                        if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                            abstractC0319c1.getContext().startActivity(abstractC0319c1.k(abstractC0319c1.f7810I, searchableInfo));
                            return;
                        }
                        return;
                    } else {
                        Intent intent = new Intent(abstractC0319c1.f7809H);
                        ComponentName searchActivity = searchableInfo.getSearchActivity();
                        intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                        abstractC0319c1.getContext().startActivity(intent);
                        return;
                    }
                } catch (ActivityNotFoundException unused) {
                    Log.w("SearchView", "Could not find voice search activity");
                    return;
                }
            case 6:
                o1 o1Var = ((Toolbar) this.f110b).f7740M;
                p167n.l lVar = o1Var == null ? null : o1Var.f7924b;
                if (lVar != null) {
                    lVar.collapseActionView();
                    return;
                }
                return;
            default:
                C1753f c1753f = (C1753f) this.f110b;
                if (view == c1753f.f30943i && (message3 = c1753f.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view != c1753f.f30944l || (message2 = c1753f.f30946n) == null) {
                    messageObtain = (view != c1753f.f30947o || (message = c1753f.f30949q) == null) ? null : Message.obtain(message);
                } else {
                    messageObtain = Message.obtain(message2);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                c1753f.f30934E.obtainMessage(1, c1753f.f30937b).sendToTarget();
                return;
        }
    }
}
