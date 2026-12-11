import {
  _ as se,
  f as ne,
  g as h,
  Q as I,
  s as R,
  G as _,
  w as b,
  ai as ie,
  ba as re,
  o as u,
  a as c,
  b as t,
  e as S,
  u as l,
  bb as le,
  t as a,
  d as m,
  p as j,
  n as G,
  m as de,
  q as ue,
  bc as ce,
  ao as pe,
  I as ve,
  P as me,
  an as _e,
  bd as y,
  B as Q,
  be as X,
  L as fe
} from "./index-BoplerB3.js";
const he = {
    class: "container"
  },
  ge = {
    class: "device-img"
  },
  Oe = ["src"],
  we = {
    key: 0,
    class: "newVersion"
  },
  Ie = {
    key: 1,
    class: "card"
  },
  be = {
    key: 0,
    class: "latestVersion"
  },
  ye = {
    class: "version"
  },
  Be = {
    class: "title"
  },
  $e = {
    class: "version"
  },
  ke = {
    key: 0
  },
  Ce = {
    key: 2,
    class: "update-info"
  },
  Te = {
    class: "isUpdate"
  },
  Ve = {
    key: 0,
    class: "upgrade"
  },
  Se = {
    key: 1,
    class: "upgrade"
  },
  De = {
    class: "version"
  },
  Pe = {
    class: "size"
  },
  Ne = {
    class: "update-tip"
  },
  Le = {
    key: 0,
    class: "upDate-content"
  },
  Fe = {
    class: "title"
  },
  Ue = {
    class: "tip"
  },
  Me = {
    class: "tip"
  },
  Ae = {
    class: "tip"
  },
  qe = {
    class: "tip"
  },
  Ee = {
    key: 0,
    class: "tip"
  },
  He = {
    class: "title"
  },
  ze = ["innerHTML"],
  Ke = {
    key: 1,
    class: "upDate-content"
  },
  Re = {
    class: "title"
  },
  je = {
    class: "tip"
  },
  Ge = {
    class: "tip"
  },
  Qe = {
    class: "tip"
  },
  Xe = {
    class: "tip"
  },
  Je = {
    key: 0,
    class: "tip"
  },
  We = {
    class: "title"
  },
  Ye = ["innerHTML"],
  Ze = {
    class: "update"
  },
  xe = {
    class: "content"
  },
  eo = {
    class: "tip"
  },
  oo = {
    class: "text"
  },
  to = {
    class: "btn"
  },
  ao = 1e3,
  so = {
    __name: "update-ota",
    setup(no) {
      var F;
      const {
        earphoneStore: o,
        uniappConfig: p,
        router: g,
        isMagic: io,
        t: i,
        audioSharingTip: D
      } = ne(), {
        proxy: B
      } = fe(), n = h(0), f = h(!1), $ = h(0);
      let O = null,
        P = !0;
      const J = h(0),
        k = h(!1),
        W = () => {
          J.value = Date.now(), k.value = !1
        },
        C = e => {
          k.value || (k.value = !0, console.info("OTA升级失败，上报日志", e), _e())
        };
      I.on("headphoneVersion", e => {
        var s;
        if (P) {
          P = !1;
          return
        }
        if (!(r.value === 100 || r.value === 2))
          if (e.latestVersion) {
            if (n.value === 1) return n.value = 2;
            (s = o.deviceOtaInfo) != null && s.latestVersion && (n.value = 1)
          } else R({
            message: i("earphone.magic.latest_version"),
            className: "particulars-detail-popup",
            duration: 2e3
          })
      }), I.on("ota_back", () => {
        r.value && _({
          width: "100%",
          title: i("earphone.common.tip"),
          message: i("earphone.more.upgrading_warning"),
          theme: "round-button",
          confirmButtonText: i("earphone.common.OK"),
          confirmButtonColor: "#17B34F"
        })
      });
      const Y = () => {
          r.value ? _({
            width: "100%",
            title: i("earphone.common.tip"),
            message: i("earphone.more.upgrading_warning"),
            theme: "round-button",
            confirmButtonText: i("earphone.common.OK"),
            confirmButtonColor: "#17B34F"
          }) : n.value === 2 ? n.value = 1 : g.back()
        },
        r = h(0),
        Z = () => {
          f.value = !1, n.value = 2, r.value = 0, o.setDeviceOtaInfo({
            uplodaProgress: 0,
            uploadState: 100,
            downloadProgress: 0
          }), (!p.BTSwitch || !o.is_classic_bluetooth_state) && g.replace({
            name: "equipment"
          })
        },
        x = () => {
          if (!D()) {
            if (o.deviceInfo.ai_control_state) {
              _({
                title: i("earphone.common.tip"),
                message: i("earphone.equipment.ai_assistant_tip1"),
                theme: "round-button",
                showConfirmButton: !1,
                closeOnClickOverlay: !0
              });
              return
            }
            return f.value = !1, n.value = 2, r.value = 0, o.setDeviceOtaInfo({
              uplodaProgress: 0,
              uploadState: 100,
              downloadProgress: 0
            }), L("deleteOta"), g.replace({
              name: "equipment"
            })
          }
        },
        ee = async () => {
          const e = {
            type: "disconnectBluetoothDevice",
            payload: {
              isLink: !0
            }
          };
          uni.postMessage({
            data: e
          })
        }, N = () => {
          var s;
          const e = {
            type: "earphoneOta",
            payload: {
              dataBuffer: "",
              type: "getOtaInfo",
              version: (s = o.deviceOtaInfo) == null ? void 0 : s.firmwareVersion,
              name: p.locale_name,
              initOTA: !0
            }
          };
          uni.postMessage({
            data: e
          })
        };
      (F = o.deviceOtaInfo) != null && F.latestVersion && (n.value = 1), N();
      const oe = e => {
          var s, d, v;
          if (r.value) {
            console.log("升级中");
            return
          }
          if (!((s = o.deviceOtaInfo) != null && s.latestVersion)) N();
          else {
            if (n.value === 1) return n.value = 2;
            (d = o.deviceOtaInfo) != null && d.latestVersion && (n.value = 1)
          }
          if (n.value === 1) return n.value = 2;
          (v = o.deviceOtaInfo) != null && v.latestVersion && (n.value = 1)
        },
        T = () => {
          const e = {
            type: "earphoneOta",
            payload: {
              dataBuffer: "",
              type: "cancelFirmwareUpdate"
            }
          };
          uni.postMessage({
            data: e
          })
        },
        te = ce(async () => {
          var s;
          if (D()) return;
          if (o.deviceInfo.ai_control_state) {
            _({
              title: i("earphone.common.tip"),
              message: i("earphone.equipment.ai_assistant_tip1"),
              theme: "round-button",
              showConfirmButton: !1,
              closeOnClickOverlay: !0
            });
            return
          }
          if (navigator.onLine) console.log("网络已连接");
          else {
            console.log("网络已断开"), R({
              message: i("earphone.common.no_network"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          const e = Date.now();
          if (e - $.value < ao) {
            $.value = e;
            return
          }
          if (!(r.value == 2 || r.value == 100)) {
            if ($.value = e, n.value = 2, o.config.is_max6 ? p.platform !== "ios" && B.$keyVoiceStatusChange(y.INSTRUCTION, y.CMD_DATA) : B.$keyVoiceStatusChange(y.INSTRUCTION, y.CMD_DATA), await Q(500), o.config.protocol_type === 2) {
              if (o.deviceInfo.inbox_state != 3) return _({
                width: "100%",
                title: i("earphone.common.tip"),
                message: i("earphone.more.inbox_tip1"),
                theme: "round-button",
                confirmButtonText: i("earphone.common.OK"),
                confirmButtonColor: "#17B34F"
              }).then(() => {})
            } else if (!o.deviceInfo.ear_Phone_in_box && !o.config.is_head_phones) return _({
              width: "100%",
              title: i("earphone.common.tip"),
              message: i("earphone.more.inbox_tip1"),
              theme: "round-button",
              confirmButtonText: i("earphone.common.OK"),
              confirmButtonColor: "#17B34F"
            }).then(() => {});
            if (ae()) {
              W(), r.value = 100, o.setDeviceOtaInfo({
                uploadState: 2
              }), O = setTimeout(() => {
                r.value === 100 && (r.value = 0, o.setHeadphoneBox({
                  uplodaProgress: 0,
                  uploadState: 100,
                  downloadProgress: 0
                }), o.setDeviceOtaInfo({
                  uplodaProgress: 0,
                  uploadState: 100,
                  downloadProgress: 0
                }), f.value = !0, console.error("下载处理超时，ota升级失败"), C("download_timeout"), T())
              }, 1e3 * 30), o.config.is_disconnect_before_ota && p.platform !== "ios" && B.$keyVoiceStatusChange(X.INSTRUCTION, X.OPEN), p.platform !== "ios" && (ee(), await Q(2e3));
              const d = {
                type: "earphoneOta",
                payload: {
                  dataBuffer: "",
                  type: "startFirmwareUpdate",
                  version: (s = o.deviceOtaInfo) == null ? void 0 : s.firmwareVersion,
                  name: p.locale_name
                }
              };
              uni.postMessage({
                data: d
              })
            } else _({
              width: "100%",
              title: i("earphone.common.tip"),
              message: o.config.is_head_phones ? i("earphone.more.upgrade_tip8") : i("earphone.more.upgrade_tip"),
              theme: "round-button",
              confirmButtonText: i("earphone.common.OK"),
              confirmButtonColor: "#17B34F"
            }).then(() => {})
          }
        }, 300),
        ae = () => {
          const {
            box_battery: e,
            battery: s,
            right_battery: d
          } = o.deviceInfo, v = e > 100 ? e - 128 : e;
          return o.config.is_box_battery ? v > 20 && s > 20 && d > 20 : s > 20 && d > 20
        };
      b(() => o.deviceOtaInfo.latestVersion, e => {
        r.value === 100 || r.value === 2 || o.deviceOtaInfo.latestVersion && (n.value = 1)
      }), b(() => {
        var e;
        return (e = o.deviceOtaInfo) == null ? void 0 : e.uploadState
      }, (e, s) => {
        var d;
        e === 1 ? (r.value = 0, _({
          width: "100%",
          title: i("earphone.more.upgrading_success"),
          message: o.config.is_head_phones ? i("earphone.more.upgrading_success_tip1") : i("earphone.more.upgrading_success_tip"),
          closeOnClickOverlay: !1,
          theme: "round-button",
          confirmButtonText: i("earphone.common.OK"),
          confirmButtonColor: "#17B34F"
        }).then(() => {
          var v, w;
          o.setHeadphoneBox({
            uplodaProgress: 0,
            uploadState: 100,
            size: null,
            downloadProgress: 0,
            latestVersion: null
          }), n.value = 0, g.replace({
            name: "equipment"
          }), o.setDeviceInfo({
            version: (v = o.deviceOtaInfo) == null ? void 0 : v.latestVersion
          }), o.setDeviceOtaInfo({
            uplodaProgress: 0,
            uploadState: 100,
            downloadProgress: 0,
            latestVersion: null,
            firmwareVersion: (w = o.deviceOtaInfo) == null ? void 0 : w.latestVersion
          })
        })) : e === 0 && s === 2 && (console.error("升级界面，蓝牙连接断开，升级失败", (d = o.deviceOtaInfo) == null ? void 0 : d.uploadState), C("upload_state_failed"), r.value = 0, o.setHeadphoneBox({
          uplodaProgress: 0,
          uploadState: 100,
          downloadProgress: 0
        }), o.setDeviceOtaInfo({
          uplodaProgress: 0,
          uploadState: 100,
          downloadProgress: 0
        }), f.value = !0, T(), clearTimeout(O))
      }), b(() => {
        var e;
        return (e = o.deviceOtaInfo) == null ? void 0 : e.downloadProgress
      }, e => {
        e === 100 && (r.value = 2, clearTimeout(O), console.info("清除下载中的超时定时器"))
      }), b(() => o.is_classic_bluetooth_state, e => {
        e != 2 && (r.value == 2 || r.value == 100 ? (console.error("升级界面，蓝牙连接断开，升级失败"), C("classic_bluetooth_disconnected"), clearTimeout(O), r.value = 0, f.value = !0, T()) : (p.setBleLinkState(!1), g.replace({
          name: "equipment"
        })))
      });
      const L = e => {
        const s = {
          type: "earphoneOta",
          payload: {
            dataBuffer: "",
            type: e,
            name: p.locale_name
          }
        };
        uni.postMessage({
          data: s
        })
      };
      return ie(() => {
        I.off("headphoneVersion"), I.off("ota_back"), o.setDeviceOtaInfo({
          uploadState: 0
        }), L("deleteOta")
      }), re((e, s, d) => {
        console.info("【OTA】 离开详情页面"), r.value === 2 || r.value === 100 ? d(!1) : d()
      }), (e, s) => {
        var U, M, A, q, E, H, z, K;
        const d = pe,
          v = ve,
          w = me;
        return u(), c("div", {
          class: "page",
          style: G({
            height: "calc(100vh - ".concat(l(p).statusbar, "px)")
          })
        }, [t("div", he, [S(d, {
          title: n.value !== 2 ? e.$t("earphone.more.firmware_version") : e.$t("earphone.more.firmware_upgrade"),
          border: !1,
          "left-arrow": "",
          onClickLeft: Y
        }, null, 8, ["title"]), s[4] || (s[4] = t("div", {
          class: "box-image"
        }, null, -1)), t("div", ge, [t("img", {
          src: l(le)(l(p).locale_name),
          alt: "",
          srcset: ""
        }, null, 8, Oe)]), n.value === 1 ? (u(), c("div", we, a(e.$t("earphone.more.new_version_found")), 1)) : m("", !0), n.value !== 2 ? (u(), c("div", Ie, [n.value === 1 ? (u(), c("div", be, [t("div", {
          class: "title",
          onClick: s[0] || (s[0] = V => n.value = 2)
        }, [t("span", null, a(e.$t("earphone.more.new_version")), 1), s[3] || (s[3] = j()), S(v, {
          color: "#333",
          name: "arrow",
          size: "18"
        })]), t("div", ye, a((U = l(o).deviceOtaInfo) == null ? void 0 : U.latestVersion), 1)])) : m("", !0), t("div", {
          class: "firmwareVersion",
          style: G({
            paddingTop: n.value === 1 ? "20px" : "0px"
          })
        }, [t("div", Be, a(e.$t("earphone.more.current_version")), 1), t("div", $e, [j(a((M = l(o).deviceOtaInfo) == null ? void 0 : M.firmwareVersion) + " ", 1), n.value === 0 ? (u(), c("span", ke, "(" + a(e.$t("earphone.more.latest_version")) + ")", 1)) : m("", !0)])], 4)])) : m("", !0), n.value === 2 ? (u(), c("div", Ce, [t("div", Te, [r.value === 100 ? (u(), c("div", Ve, a(e.$t("earphone.more.Downloading")) + ":" + a((A = l(o).deviceOtaInfo) == null ? void 0 : A.downloadProgress) + "%", 1)) : m("", !0), r.value === 2 ? (u(), c("div", Se, a(e.$t("earphone.more.update")) + ": " + a((q = l(o).deviceOtaInfo) == null ? void 0 : q.uplodaProgress) + "%", 1)) : m("", !0), t("div", De, a((E = l(o).deviceOtaInfo) == null ? void 0 : E.latestVersion), 1), t("div", Pe, a(e.$t("earphone.more.size")) + "：" + a((H = l(o).deviceOtaInfo) == null ? void 0 : H.size), 1)]), t("div", Ne, a(e.$t("earphone.more.upgrade_description")), 1), l(o).config.is_box_battery ? (u(), c("div", Le, [t("div", Fe, "【" + a(e.$t("earphone.more.please_note")) + "】", 1), t("div", Ue, a(l(o).config.is_head_phones ? e.$t("earphone.more.upgrade_tip7") : e.$t("earphone.more.upgrade_tip1")), 1), t("div", Me, a(l(o).config.is_head_phones ? e.$t("earphone.more.upgrade_tip5") : e.$t("earphone.more.upgrade_tip2")), 1), t("div", Ae, a(l(o).config.is_head_phones ? e.$t("earphone.more.upgrade_tip6") : e.$t("earphone.more.upgrade_tip3")), 1), t("div", qe, a(e.$t("earphone.more.upgrade_tip4")), 1), l(o).config.is_audio_sharing_available ? (u(), c("div", Ee, a(e.$t("earphone.more.upgrade_tip9")), 1)) : m("", !0), t("div", He, a(e.$t("earphone.more.update_contents")), 1), t("div", {
          class: "tip",
          innerHTML: (z = l(o).deviceOtaInfo) == null ? void 0 : z.updateContent
        }, null, 8, ze)])) : (u(), c("div", Ke, [t("div", Re, "【" + a(e.$t("earphone.more.please_note")) + "】", 1), t("div", je, a(e.$t("earphone.more.upgrade_tip7")), 1), t("div", Ge, a(e.$t("earphone.more.upgrade_tip2")), 1), t("div", Qe, a(e.$t("earphone.more.upgrade_tip3")), 1), t("div", Xe, a(e.$t("earphone.more.upgrade_tip4")), 1), l(o).config.is_audio_sharing_available ? (u(), c("div", Je, a(e.$t("earphone.more.upgrade_tip9")), 1)) : m("", !0), t("div", We, a(e.$t("earphone.more.update_contents")), 1), t("div", {
          class: "tip",
          innerHTML: (K = l(o).deviceOtaInfo) == null ? void 0 : K.updateContent
        }, null, 8, Ye)]))])) : m("", !0)]), t("div", Ze, [t("div", {
          class: de(["update-btn", {
            "update-btndis": r.value
          }]),
          onClick: s[1] || (s[1] = V => n.value === 2 ? l(te)() : oe())
        }, a(n.value === 2 ? r.value ? e.$t("earphone.more.update") : e.$t("earphone.more.Download_Install") : n.value === 1 ? e.$t("earphone.more.one_click_update") : e.$t("earphone.more.check_update")), 3)]), S(w, {
          show: f.value,
          "onUpdate:show": s[2] || (s[2] = V => f.value = V),
          "close-on-click-overlay": !1,
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: ue(() => [t("div", xe, [t("div", eo, a(e.$t("earphone.more.update_error")), 1), t("div", oo, a(e.$t("earphone.more.try_again")), 1), t("div", to, [t("div", {
            class: "cancel btn-cancel",
            onClick: Z
          }, a(e.$t("earphone.common.cancel")), 1), t("div", {
            class: "confirm btn-confirm",
            onClick: x
          }, a(e.$t("earphone.common.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  lo = se(so, [
    ["__scopeId", "data-v-8b3b4664"]
  ]);
export {
  lo as
  default
};