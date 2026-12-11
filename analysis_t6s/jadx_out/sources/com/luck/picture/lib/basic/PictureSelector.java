package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PictureSelector {
    private final SoftReference<Activity> mActivity;
    private final SoftReference<H> mFragment;

    private PictureSelector(Activity activity) {
        this(activity, null);
    }

    public static PictureSelector create(Context context) {
        return new PictureSelector((Activity) context);
    }

    public static ArrayList<LocalMedia> obtainSelectorList(Intent intent) {
        if (intent == null) {
            return new ArrayList<>();
        }
        ArrayList<LocalMedia> parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_RESULT_SELECTION);
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : new ArrayList<>();
    }

    public static Intent putIntentResult(ArrayList<LocalMedia> arrayList) {
        return new Intent().putParcelableArrayListExtra(PictureConfig.EXTRA_RESULT_SELECTION, arrayList);
    }

    public PictureSelectionQueryModel dataSource(int i3) {
        return new PictureSelectionQueryModel(this, i3);
    }

    public Activity getActivity() {
        return this.mActivity.get();
    }

    public H getFragment() {
        SoftReference<H> softReference = this.mFragment;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public PictureSelectionCameraModel openCamera(int i3) {
        return new PictureSelectionCameraModel(this, i3);
    }

    public PictureSelectionModel openGallery(int i3) {
        return new PictureSelectionModel(this, i3);
    }

    public PictureSelectionPreviewModel openPreview() {
        return new PictureSelectionPreviewModel(this);
    }

    public PictureSelectionSystemModel openSystemGallery(int i3) {
        return new PictureSelectionSystemModel(this, i3);
    }

    private PictureSelector(H h10) {
        this(h10.getActivity(), h10);
    }

    public static PictureSelector create(AbstractActivityC1757j abstractActivityC1757j) {
        return new PictureSelector(abstractActivityC1757j);
    }

    private PictureSelector(Activity activity, H h10) {
        this.mActivity = new SoftReference<>(activity);
        this.mFragment = new SoftReference<>(h10);
    }

    public static PictureSelector create(M m2) {
        return new PictureSelector(m2);
    }

    public static PictureSelector create(H h10) {
        return new PictureSelector(h10);
    }
}
