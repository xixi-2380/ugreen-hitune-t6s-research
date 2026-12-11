package com.aliyun.alink.linksdk.tmp.data.auth;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SetupData {
    public String configType = TmpConstant.CONFIG_TYPE_PROVISION_RECEIVER;
    public List<ProvisionAuthData> configValue = new ArrayList();

    public String toString() {
        boolean zIsEmpty = TextUtils.isEmpty(this.configType);
        String string = TmpConstant.GROUP_ROLE_UNKNOWN;
        StringBuilder sb2 = new StringBuilder(zIsEmpty ? TmpConstant.GROUP_ROLE_UNKNOWN : this.configType);
        List<ProvisionAuthData> list = this.configValue;
        if (list != null) {
            string = list.toString();
        }
        sb2.append(string);
        sb2.append(super.toString());
        return sb2.toString();
    }
}
