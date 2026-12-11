package p103hb;

import io.mimi.sdk.core.api.group.MimiGroupMemberTypeDto;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30831a;

    static {
        int[] iArr = new int[MimiGroupMemberTypeDto.values().length];
        try {
            iArr[MimiGroupMemberTypeDto.ALIAS_USER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiGroupMemberTypeDto.MIMI_USER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f30831a = iArr;
    }
}
