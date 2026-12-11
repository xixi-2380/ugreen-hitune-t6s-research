import {
  _ as X,
  f as Y,
  g as _,
  Q as V,
  G as w,
  s as $,
  w as x,
  S as Z,
  o as c,
  a as u,
  b as a,
  e as v,
  q as P,
  t as s,
  u as d,
  bf as M,
  d as h,
  p as E,
  n as K,
  m as ee,
  I as oe,
  ao as ae,
  P as se,
  an as te
} from "./index-BoplerB3.js";
import {
  _ as ne
} from "./BoxImage-CH9LqlbN.js";
const re = {
    class: "container"
  },
  ie = {
    class: "top"
  },
  le = {
    class: "title"
  },
  de = {
    class: "box-image"
  },
  pe = {
    key: 0,
    class: "newVersion"
  },
  ce = {
    key: 1,
    class: "card"
  },
  ue = {
    key: 0,
    class: "latestVersion"
  },
  he = {
    class: "version"
  },
  me = {
    class: "title"
  },
  _e = {
    class: "version"
  },
  ge = {
    key: 0
  },
  ve = {
    key: 2,
    class: "update-info"
  },
  fe = {
    class: "isUpdate"
  },
  Be = {
    key: 0,
    class: "upgrade"
  },
  we = {
    key: 1,
    class: "upgrade"
  },
  xe = {
    class: "version"
  },
  be = {
    class: "size"
  },
  ke = {
    class: "update-tip"
  },
  ye = {
    class: "title"
  },
  Ce = {
    class: "tip"
  },
  Ve = {
    class: "tip"
  },
  $e = {
    class: "tip"
  },
  Pe = {
    class: "title"
  },
  Se = ["innerHTML"],
  Oe = {
    class: "update"
  },
  Te = {
    class: "content"
  },
  Ie = {
    class: "tip"
  },
  Ue = {
    class: "btn"
  },
  De = {
    __name: "box-ota",
    setup(Fe) {
      const {
        earphoneStore: o,
        uniappConfig: S,
        router: b,
        t: r
      } = Y(), m = _(!1), t = _(0);
      V.on("ota_back", () => {
        i.value && w({
          width: "100%",
          title: r("earphone.common.tip"),
          message: r("earphone.more.upgrading_warning"),
          theme: "round-button",
          confirmButtonText: r("earphone.common.OK"),
          confirmButtonColor: "#17B34F"
        })
      }), V.on("headphoneBoxVersion", e => {
        var n;
        if (e.latestVersion) {
          if (t.value === 1) return t.value = 2;
          (n = o.headphoneBox) != null && n.latestVersion && (t.value = 1)
        } else $({
          message: r("earphone.magic.latest_version"),
          className: "particulars-detail-popup",
          duration: 2e3
        })
      });
      const A = () => {
          i.value ? w({
            width: "100%",
            title: r("earphone.common.tip"),
            message: r("earphone.more.upgrading_warning"),
            theme: "round-button",
            confirmButtonText: r("earphone.common.OK"),
            confirmButtonColor: "#17B34F"
          }) : t.value === 2 ? t.value = 1 : b.back()
        },
        i = _(0),
        f = _(!1),
        q = _(0),
        k = _(!1),
        G = () => {
          q.value = Date.now(), k.value = !1
        },
        y = e => {
          k.value || (k.value = !0, console.info("耳机仓OTA升级失败，上报日志", e), te())
        },
        Q = () => {
          o.headphoneBox.connected !== 2 && (o.setHeadphoneBox({
            uplodaProgress: 0,
            uploadState: null,
            downloadProgress: 0
          }), b.go(-2)), m.value = !1
        },
        C = e => {
          var n, l, p, B;
          if (!i.value) {
            if (e)
              if ((n = o.headphoneBox) != null && n.latestVersion) {
                if (t.value === 1) return t.value = 2;
                (p = o.headphoneBox) != null && p.latestVersion && (t.value = 1)
              } else {
                const g = {
                  type: "earphoneCaseChange",
                  payload: {
                    dataBuffer: "",
                    type: "getFirmwareUpdate",
                    version: (l = o.headphoneBox) == null ? void 0 : l.firmwareVersion
                  }
                };
                uni.postMessage({
                  data: g
                })
              }
            else {
              const g = {
                type: "earphoneCaseChange",
                payload: {
                  dataBuffer: "",
                  type: "getFirmwareUpdate",
                  version: (B = o.headphoneBox) == null ? void 0 : B.firmwareVersion
                }
              };
              uni.postMessage({
                data: g
              })
            }
            navigator.onLine ? console.log("网络已连接") : (console.log("网络已断开"), $({
              message: r("earphone.common.no_network"),
              className: "particulars-detail-popup",
              duration: 2e3
            }))
          }
        };
      C();
      const j = () => {
          var e;
          if (navigator.onLine) console.log("网络已连接");
          else {
            console.log("网络已断开"), $({
              message: r("earphone.common.no_network"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          if (i.value) {
            console.log("升级中");
            return
          }
          if (J()) {
            G(), i.value = 100, o.setHeadphoneBox({
              uploadState: null
            });
            const n = {
              type: "earphoneCaseChange",
              payload: {
                dataBuffer: "",
                type: "startFirmwareUpdate",
                version: (e = o.headphoneBox) == null ? void 0 : e.firmwareVersion
              }
            };
            uni.postMessage({
              data: n
            })
          } else w({
            width: "100%",
            title: r("earphone.common.tip"),
            message: r("earphone.magic.case_upgrade_battery_tip"),
            theme: "round-button",
            confirmButtonText: r("earphone.common.OK"),
            confirmButtonColor: "#17B34F"
          }).then(() => {})
        },
        J = () => {
          const {
            battery: e
          } = o.headphoneBox;
          return e <= 100 && e > 20 ? e > 20 : !1
        },
        O = () => {
          i.value = 0, o.setHeadphoneBox({
            uplodaProgress: 0,
            uploadState: null,
            downloadProgress: 0
          }), o.setDeviceOtaInfo({
            uplodaProgress: 0,
            uploadState: 0,
            downloadProgress: 0
          })
        };
      x(() => {
        var e;
        return (e = o.headphoneBox) == null ? void 0 : e.uploadState
      }, (e, n) => {
        var l;
        e ? (i.value = 0, f.value = !0, w({
          width: "100%",
          title: r("earphone.common.tip"),
          message: o.config.is_h6_magic_box ? r("earphone.magic.upgrading_success_h6_magic") : r("earphone.more.upgrading_success"),
          theme: "round-button",
          closeOnClickOverlay: !1,
          confirmButtonText: r("earphone.common.OK"),
          confirmButtonColor: "#17B34F"
        }).then(() => {
          var p;
          o.setHeadphoneBox({
            uplodaProgress: 0,
            uploadState: null,
            size: null,
            downloadProgress: 0,
            firmwareVersion: (p = o.headphoneBox) == null ? void 0 : p.firmwareVersion,
            latestVersion: null
          }), o.setDeviceOtaInfo({
            uplodaProgress: 0,
            uploadState: 100,
            downloadProgress: 0
          }), b.go(-2)
        })) : e === 0 && (console.error("升级失败", (l = o.deviceOtaInfo) == null ? void 0 : l.uploadState), y("upload_state_failed"), o.setHeadphoneBox({
          uplodaProgress: 0,
          downloadProgress: 0
        }), o.setDeviceOtaInfo({
          uplodaProgress: 0,
          downloadProgress: 0
        }), i.value = 0, m.value = !0)
      }), x(() => {
        var e;
        return (e = o.headphoneBox) == null ? void 0 : e.downloadProgress
      }, e => {
        e === 100 && (i.value = 2)
      }), x(() => S.BTSwitch, e => {
        if (!e) {
          if (f.value) {
            console.warn("忽略升级成功后的蓝牙断开失败弹窗");
            return
          }
          O(), m.value = !0, console.error("蓝牙断开导致失败弹窗", e), y("bluetooth_switch_closed")
        }
      }), x(() => o.headphoneBox.connected, () => {
        var e;
        if (o.headphoneBox.connected === 0) {
          if (f.value) {
            console.warn("忽略升级成功后的仓连接断开失败弹窗");
            return
          }
          console.error("仓连接状态变更导致失败弹窗", o.headphoneBox.connected, (e = o.headphoneBox) == null ? void 0 : e.uploadState), O(), m.value = !0, y("headphone_box_disconnected")
        }
      }), Z(() => {
        V.off("headphoneBoxVersion"), f.value = !1
      });
      const R = ((e, n = 500) => {
          let l;
          return (...p) => {
            l && clearTimeout(l), l = setTimeout(() => {
              e(...p)
            }, n)
          }
        })(() => {
          C(!0)
        }, 600),
        W = () => {
          i.value || (t.value === 2 ? j() : t.value === 1 ? R() : C(!0))
        };
      return (e, n) => {
        var T, I, U, D, F, L, N, z;
        const l = oe,
          p = ae,
          B = ne,
          g = se;
        return c(), u("div", {
          class: "page",
          style: K({
            height: "calc(100vh - ".concat(d(S).statusbar, "px)")
          })
        }, [a("div", re, [a("div", ie, [v(p, {
          border: !1
        }, {
          left: P(() => [v(l, {
            onClick: A,
            color: "#333",
            name: "arrow-left",
            size: "18"
          })]),
          title: P(() => [a("span", le, s(e.$t("earphone.more.firmware_upgrade")), 1)]),
          _: 1
        })]), a("div", de, [v(B, {
          imgInfo: {
            headphone_box: d(o).config.is_h6_magic_box ? d(M).headphone_box_h6_m : d(M).headphone_box
          }
        }, null, 8, ["imgInfo"])]), t.value !== 2 && ((T = d(o).headphoneBox) != null && T.latestVersion) ? (c(), u("div", pe, s(e.$t("earphone.magic.new_version_found")), 1)) : h("", !0), t.value !== 2 ? (c(), u("div", ce, [t.value === 1 ? (c(), u("div", ue, [a("div", {
          class: "title",
          onClick: n[0] || (n[0] = H => t.value = 2)
        }, [a("span", null, s(e.$t("earphone.magic.new_version")), 1), n[2] || (n[2] = E()), v(l, {
          color: "#333",
          name: "arrow",
          size: "18"
        })]), a("div", he, s((I = d(o).headphoneBox) == null ? void 0 : I.latestVersion), 1)])) : h("", !0), a("div", {
          class: "firmwareVersion",
          style: K({
            paddingTop: t.value === 1 ? "20px" : "0px"
          })
        }, [a("div", me, s(e.$t("earphone.magic.current_version")), 1), a("div", _e, [E(s((U = d(o).headphoneBox) == null ? void 0 : U.firmwareVersion) + " ", 1), t.value === 0 ? (c(), u("span", ge, "(" + s(e.$t("earphone.magic.latest_version")) + ")", 1)) : h("", !0)])], 4)])) : h("", !0), t.value === 2 ? (c(), u("div", ve, [a("div", fe, [i.value === 100 ? (c(), u("div", Be, s(e.$t("earphone.magic.Downloading")) + ":" + s((D = d(o).headphoneBox) == null ? void 0 : D.downloadProgress) + "%", 1)) : h("", !0), i.value === 2 ? (c(), u("div", we, s(e.$t("earphone.magic.update")) + ": " + s((F = d(o).headphoneBox) == null ? void 0 : F.uplodaProgress) + "%", 1)) : h("", !0), a("div", xe, s((L = d(o).headphoneBox) == null ? void 0 : L.latestVersion), 1), a("div", be, "大小：" + s((N = d(o).headphoneBox) == null ? void 0 : N.size), 1)]), a("div", ke, s(e.$t("earphone.magic.upgrade_description")), 1), a("div", ye, "【" + s(e.$t("earphone.magic.please_note")) + "】", 1), a("div", Ce, s(e.$t("earphone.magic.case_upgrade_tip1")), 1), a("div", Ve, s(e.$t("earphone.magic.case_upgrade_tip2")), 1), a("div", $e, s(e.$t("earphone.magic.case_upgrade_tip3")), 1), a("div", Pe, "【" + s(e.$t("earphone.magic.update_contents")) + "】", 1), a("div", {
          class: "tip",
          innerHTML: (z = d(o).headphoneBox) == null ? void 0 : z.updateContent
        }, null, 8, Se)])) : h("", !0)]), a("div", Oe, [a("div", {
          class: ee(["update-btn", {
            "update-btndis": i.value
          }]),
          onClick: W
        }, s(t.value === 2 ? i.value ? e.$t("earphone.magic.update") : e.$t("earphone.magic.Download_Install") : t.value === 1 ? e.$t("earphone.magic.one_click_update") : e.$t("earphone.magic.check_update")), 3)]), v(g, {
          class: "popup",
          show: m.value,
          "onUpdate:show": n[1] || (n[1] = H => m.value = H),
          round: "",
          "close-on-click-overlay": !1,
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: P(() => [a("div", Te, [a("div", Ie, s(e.$t("earphone.more.update_error")), 1), a("div", Ue, [a("div", {
            class: "confirm btn-confirm",
            onClick: Q
          }, s(e.$t("earphone.common.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  He = X(De, [
    ["__scopeId", "data-v-e7e7c981"]
  ]);
export {
  He as
  default
};