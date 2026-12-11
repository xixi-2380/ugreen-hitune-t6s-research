package com.jieli.jl_filebrowse.util;

import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceChoseUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f22989a = "DeviceChoseUtil";

    public static List<SDCardBean> getSdOfUsbDev() {
        List<SDCardBean> onlineDev = FileBrowseManager.getInstance().getOnlineDev();
        ArrayList arrayList = new ArrayList();
        for (SDCardBean sDCardBean : onlineDev) {
            if (sDCardBean.getType() == 0 || sDCardBean.getType() == 1) {
                arrayList.add(sDCardBean);
            }
        }
        return arrayList;
    }

    public static SDCardBean getTargetDev() {
        if (FileBrowseManager.getInstance().getOnlineDev().isEmpty()) {
            JL_Log.e(f22989a, "getTargetDev", "no online device");
            return null;
        }
        List<SDCardBean> onlineDev = FileBrowseManager.getInstance().getOnlineDev();
        for (SDCardBean sDCardBean : onlineDev) {
            if (sDCardBean.getType() == 0) {
                return sDCardBean;
            }
        }
        for (SDCardBean sDCardBean2 : onlineDev) {
            if (sDCardBean2.getType() == 1) {
                return sDCardBean2;
            }
        }
        return null;
    }

    public static SDCardBean getTargetDevFlash2First() {
        if (FileBrowseManager.getInstance().getOnlineDev().isEmpty()) {
            JL_Log.e(f22989a, "getTargetDevFlash2First", "no online device");
            return null;
        }
        for (SDCardBean sDCardBean : FileBrowseManager.getInstance().getOnlineDev()) {
            if (sDCardBean.getType() == 4) {
                return sDCardBean;
            }
        }
        return getTargetDev();
    }
}
