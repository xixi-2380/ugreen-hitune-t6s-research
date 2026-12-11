package P4;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.appcompat.widget.d1;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends View.BaseSavedState {
    public static final Parcelable.Creator<a> CREATOR = new B8.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4009a;

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" CheckedState=");
        int i3 = this.f4009a;
        if (i3 != 1) {
            str = i3 != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
        } else {
            str = "checked";
        }
        return d1.p(str, "}", sb2);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeValue(Integer.valueOf(this.f4009a));
    }
}
