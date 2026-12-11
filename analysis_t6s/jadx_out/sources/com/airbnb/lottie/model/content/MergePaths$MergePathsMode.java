package com.airbnb.lottie.model.content;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum MergePaths$MergePathsMode {
    MERGE,
    ADD,
    SUBTRACT,
    INTERSECT,
    EXCLUDE_INTERSECTIONS;

    public static MergePaths$MergePathsMode forId(int i3) {
        if (i3 == 1) {
            return MERGE;
        }
        if (i3 == 2) {
            return ADD;
        }
        if (i3 == 3) {
            return SUBTRACT;
        }
        if (i3 != 4) {
            return i3 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
        }
        return INTERSECT;
    }
}
