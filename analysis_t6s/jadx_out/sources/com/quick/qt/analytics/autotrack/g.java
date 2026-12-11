package com.quick.qt.analytics.autotrack;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class g implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23779a = "QT.FragmentAPI";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23780b = true;
    private boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<Integer> f23781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<Integer> f23782e;

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableAutoTrackFragment(Class<?> cls) {
        if (cls == null) {
            return;
        }
        try {
            if (this.f23781d == null) {
                this.f23781d = new CopyOnWriteArraySet();
            }
            String canonicalName = cls.getCanonicalName();
            if (TextUtils.isEmpty(canonicalName)) {
                return;
            }
            this.f23781d.add(Integer.valueOf(canonicalName.hashCode()));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableAutoTrackFragments(List<Class<?>> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f23781d == null) {
            this.f23781d = new CopyOnWriteArraySet();
        }
        try {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                String canonicalName = it.next().getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName)) {
                    this.f23781d.add(Integer.valueOf(canonicalName.hashCode()));
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableFragmentPageCollection(boolean z10) {
        this.c = z10;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void ignoreAutoTrackFragment(Class<?> cls) {
        if (cls == null) {
            return;
        }
        try {
            if (this.f23782e == null) {
                this.f23782e = new CopyOnWriteArraySet();
            }
            String canonicalName = cls.getCanonicalName();
            if (TextUtils.isEmpty(canonicalName)) {
                return;
            }
            this.f23782e.add(Integer.valueOf(canonicalName.hashCode()));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void ignoreAutoTrackFragments(List<Class<?>> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                if (this.f23782e == null) {
                    this.f23782e = new CopyOnWriteArraySet();
                }
                for (Class<?> cls : list) {
                    if (cls != null) {
                        String canonicalName = cls.getCanonicalName();
                        if (!TextUtils.isEmpty(canonicalName)) {
                            this.f23782e.add(Integer.valueOf(canonicalName.hashCode()));
                        }
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isFragmentAutoTrackAppViewScreen(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        try {
            Set<Integer> set = this.f23781d;
            if (set != null && set.size() > 0) {
                String canonicalName = cls.getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName)) {
                    return this.f23781d.contains(Integer.valueOf(canonicalName.hashCode()));
                }
            }
            Set<Integer> set2 = this.f23782e;
            if (set2 != null && set2.size() > 0) {
                String canonicalName2 = cls.getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName2)) {
                    return !this.f23782e.contains(Integer.valueOf(canonicalName2.hashCode()));
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return true;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isFragmentPageCollectionEnabled() {
        return this.c;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isTrackFragmentAppViewScreenEnabled() {
        return this.f23780b;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void resumeIgnoredAutoTrackFragment(Class<?> cls) {
        if (cls != null) {
            try {
                if (this.f23782e == null) {
                    return;
                }
                String canonicalName = cls.getCanonicalName();
                if (TextUtils.isEmpty(canonicalName)) {
                    return;
                }
                this.f23782e.remove(Integer.valueOf(canonicalName.hashCode()));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void resumeIgnoredAutoTrackFragments(List<Class<?>> list) {
        if (list != null) {
            try {
                if (list.size() != 0 && this.f23782e != null) {
                    for (Class<?> cls : list) {
                        if (cls != null) {
                            String canonicalName = cls.getCanonicalName();
                            if (TextUtils.isEmpty(canonicalName)) {
                                continue;
                            } else {
                                this.f23782e.remove(Integer.valueOf(canonicalName.hashCode()));
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void trackFragmentAppViewScreen() {
        this.f23780b = true;
    }
}
