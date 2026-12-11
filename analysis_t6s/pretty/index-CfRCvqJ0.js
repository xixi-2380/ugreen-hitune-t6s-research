import {
  X as ae,
  Y as oe,
  g as p,
  Z as he,
  $ as ge,
  a0 as F,
  a1 as Q,
  a2 as Ce,
  e as v,
  a3 as ke,
  a4 as Te,
  a5 as ye,
  a6 as se,
  a7 as Ae,
  a8 as Be,
  a9 as Ie,
  L as ne,
  aa as xe,
  c as Se,
  ab as we,
  ac as Ne,
  ad as Oe,
  I as Re,
  _ as Le,
  f as $e,
  ae as Me,
  af as De,
  Q as Ue,
  ag as Ve,
  w as g,
  j as Ee,
  ah as Z,
  ai as Pe,
  o as N,
  a as E,
  b as s,
  u as i,
  q as C,
  t as m,
  v as qe,
  T as P,
  l as q,
  d as z,
  aj as ze,
  n as He,
  ak as We,
  al as je,
  V as G,
  B as Qe,
  am as K,
  s as H,
  an as W,
  D as Xe,
  M as J,
  ao as Ye,
  U as Fe,
  P as Ze,
  C as ee
} from "./index-BoplerB3.js";
const Ge = "" + new URL("../earbuds/tab/tab-device.png", import.meta.url).href,
  Ke = "" + new URL("../earbuds/tab/tab-device-active.png", import.meta.url).href,
  Je = "" + new URL("../earbuds/tab/tab-ai.png", import.meta.url).href,
  et = "" + new URL("../earbuds/tab/tab-ai-active.png", import.meta.url).href,
  tt = "" + new URL("../earbuds/tab/tab-operate.png", import.meta.url).href,
  at = "" + new URL("../earbuds/tab/tab-operate-active.png", import.meta.url).href,
  ot = "" + new URL("../earbuds/tab/tab-more.png", import.meta.url).href,
  st = "" + new URL("../earbuds/tab/tab-more-active.png", import.meta.url).href,
  [ie, te] = ae("tabbar"),
  nt = {
    route: Boolean,
    fixed: F,
    border: F,
    zIndex: Q,
    placeholder: Boolean,
    activeColor: String,
    beforeChange: Function,
    inactiveColor: String,
    modelValue: Ce(0),
    safeAreaInsetBottom: {
      type: Boolean,
      default: null
    }
  },
  ce = Symbol(ie);
var it = oe({
  name: ie,
  props: nt,
  emits: ["change", "update:modelValue"],
  setup(l, {
    emit: O,
    slots: T
  }) {
    const u = p(),
      {
        linkChildren: t
      } = he(ce),
      a = ge(u, te),
      y = () => {
        var c;
        return (c = l.safeAreaInsetBottom) != null ? c : l.fixed
      },
      f = () => {
        var c;
        const {
          fixed: n,
          zIndex: b,
          border: B
        } = l;
        return v("div", {
          ref: u,
          role: "tablist",
          style: ke(b),
          class: [te({
            fixed: n
          }), {
            [Te]: B,
            "van-safe-area-bottom": y()
          }]
        }, [(c = T.default) == null ? void 0 : c.call(T)])
      };
    return t({
      props: l,
      setActive: (c, n) => {
        ye(l.beforeChange, {
          args: [c],
          done() {
            O("update:modelValue", c), O("change", c), n()
          }
        })
      }
    }), () => l.fixed && l.placeholder ? a(f) : f()
  }
});
const ct = se(it),
  [lt, j] = ae("tabbar-item"),
  rt = Ae({}, Be, {
    dot: Boolean,
    icon: String,
    name: Q,
    badge: Q,
    badgeProps: Object,
    iconPrefix: String
  });
var ut = oe({
  name: lt,
  props: rt,
  emits: ["click"],
  setup(l, {
    emit: O,
    slots: T
  }) {
    const u = Ie(),
      t = ne().proxy,
      {
        parent: a,
        index: y
      } = xe(ce);
    if (!a) return;
    const f = Se(() => {
        var n;
        const {
          route: b,
          modelValue: B
        } = a.props;
        if (b && "$route" in t) {
          const {
            $route: d
          } = t, {
            to: k
          } = l, _ = Oe(k) ? k : {
            path: k
          };
          return !!d.matched.find(I => {
            const h = "path" in _ && _.path === I.path,
              x = "name" in _ && _.name === I.name;
            return h || x
          })
        }
        return ((n = l.name) != null ? n : y.value) === B
      }),
      R = n => {
        var b;
        f.value || a.setActive((b = l.name) != null ? b : y.value, u), O("click", n)
      },
      c = () => {
        if (T.icon) return T.icon({
          active: f.value
        });
        if (l.icon) return v(Re, {
          name: l.icon,
          classPrefix: l.iconPrefix
        }, null)
      };
    return () => {
      var n;
      const {
        dot: b,
        badge: B
      } = l, {
        activeColor: d,
        inactiveColor: k
      } = a.props, _ = f.value ? d : k;
      return v("div", {
        role: "tab",
        class: j({
          active: f.value
        }),
        style: {
          color: _
        },
        tabindex: 0,
        "aria-selected": f.value,
        onClick: R
      }, [v(we, Ne({
        dot: b,
        class: j("icon"),
        content: B
      }, l.badgeProps), {
        default: c
      }), v("div", {
        class: j("text")
      }, [(n = T.default) == null ? void 0 : n.call(T, {
        active: f.value
      })])])
    }
  }
});
const dt = se(ut),
  pt = ["src"],
  ft = {
    key: 0
  },
  mt = {
    key: 1
  },
  vt = ["src"],
  bt = ["src"],
  _t = ["src"],
  ht = {
    class: "content"
  },
  gt = {
    class: "text"
  },
  Ct = {
    class: "btn"
  },
  kt = {
    class: "content"
  },
  Tt = {
    class: "tip"
  },
  yt = {
    class: "text"
  },
  At = {
    class: "btn"
  },
  Bt = 5,
  It = 3e3,
  xt = {
    __name: "index",
    setup(l) {
      const {
        write: O,
        isMagic: T,
        t: u
      } = $e(), t = Me(), a = De(), {
        proxy: y
      } = ne(), f = We(), R = je();
      p(!0);
      const c = p(t.activeTab),
        n = p(null),
        b = p(null),
        B = p(null),
        d = p(!1),
        k = p(""),
        _ = p(""),
        I = p(!1);
      p(!0);
      let h = 0,
        x = null;
      const S = p(null);
      let L = !1;
      const w = () => {
        x && (clearTimeout(x), x = null), S.value && (clearTimeout(S.value), S.value = null)
      };
      Ue.on("queryDeviceInfoCallbackReceived", e => {
        L = e
      }), t.config.is_xf_ai && Ve();
      const M = () => {
        t.config.protocol_type === 2 ? fe() : y.$keyVoiceStatusChange(ee.INSTRUCTION, ee.CMD_DATA), w(), x = setTimeout(() => {
          h < Bt ? (!t.batteryLoaded || !L) && (h++, console.info("未收到返回，重发第".concat(h, "次")), M()) : (console.info("以获取到设备信息或达到最大重试次数，停止重发"), w(), h = 0, R.path.includes("/update-ota") || (t.setClassicBluetoothState(0), H({
            message: u("earphone.common.connect_error"),
            className: "particulars-detail-popup",
            duration: 2e3
          }), W()))
        }, It + 1e3 * h)
      };
      g(() => t.batteryLoaded, async e => {
        e && (y.$keyVoiceStatusChange(G.INSTRUCTION, G.CMD_DATA), await Qe(1e3), t.config.is_box_screen && y.$keyVoiceStatusChange(K.INSTRUCTION, K.CMD_DATA))
      });
      const D = () => {
        n.value && clearTimeout(n.value), S.value && clearTimeout(S.value), n.value = setTimeout(() => {
          t.is_classic_bluetooth_state == 2 && a.ble_link_state || (t.setClassicBluetoothState(0), a.BTSwitch && (a.platform === "ios" || H({
            message: u("earphone.common.connect_error"),
            className: "particulars-detail-popup",
            duration: 2e3
          })), W())
        }, 1e3 * 30), S.value = setTimeout(() => {
          if (console.info("6s后重新连接连接", t.is_classic_bluetooth_state, a.ble_link_state, a.VW), !(t.is_classic_bluetooth_state == 2 && a.ble_link_state) && a.platform !== "ios") {
            const e = {
              type: "connectBluetoothDevice"
            };
            uni.postMessage({
              data: e
            })
          }
        }, 1e3 * 6)
      };
      D(), g(() => t.connectAttemptId, e => {
        e && a.platform !== "ios" && D()
      });
      const le = () => {
          me(), ve(), console.info("用户点击触发退出耳机详情界面事件 navigateBack"), uni.postMessage({
            data: {
              type: "navigateBack"
            }
          })
        },
        re = e => {
          let o;
          switch (e) {
            case "equipment":
              t.setActiveTab(e), o = "/earphone/index/equipment";
              break;
            case "ai-assistant":
              if (a.isVisitor) {
                Xe(a, f, u), c.value = t.activeTab;
                return
              } else t.setActiveTab(e), o = "/earphone/index/".concat(P() ? "ai-assistant-home" : t.config.is_xf_ai ? "ai-xf-home" : "");
              break;
            case "control":
              t.setActiveTab(e), o = "/earphone/index/control";
              break;
            case "more":
              t.setActiveTab(e), o = "/earphone/index/more";
              break;
            default:
              o = "/"
          }
          f.replace(o)
        },
        ue = () => {
          t.setIsOtaUpdateOnce(2), t.setOtaUpdate(!1)
        },
        de = () => {
          t.setIsOtaUpdateOnce(2), t.setOtaUpdate(!1), f.push({
            name: "update-ota"
          })
        },
        pe = () => {
          d.value = !1;
          const e = {
            type: "openAppAuthorizeSetting",
            payload: {
              dataBuffer: ""
            }
          };
          uni.postMessage({
            data: e
          })
        },
        fe = () => {
          t.deviceInfo.maxPacketLength ? L = !0 : J(["maxPacketLength", "battery", "firmwareVersion", "ANCType", "ANCDepth", "equalizer", "gameMode", "deviceName", "boxMac", "windNoise", 254, "highQualityDecoding", "inBox", "connectedDeviceInfo", "controlInfo"])
        };
      g(() => t.is_classic_bluetooth_state, e => {
        console.log("连接状态变化", e), e === 1 || e === 2 || e === !0 ? D() : n.value && clearTimeout(n.value)
      }), g(() => t.is_classic_bluetooth_state == 2 && a.ble_link_state === !0 && a.VW || a.ble_link_state && a.platform == "ios", async (e, o) => {
        if (console.info("newValue监听连接状态变化-device-index", e), console.info("监听连接状态变化-device-index", t.is_classic_bluetooth_state, a.ble_link_state, a.platform), e) {
          try {
            const A = a.platform == "ios";
            console.info("isIOS", A, a.askedClassicBluetoothLink), A && !a.askedClassicBluetoothLink && (uni.postMessage({
              data: {
                type: "queryClassicBluetoothLink"
              }
            }), a.setAskedClassicBluetoothLink(!0))
          } catch (A) {}
          w(), h = 0, console.info("准备发送消息"), M()
        } else L = !1
      }, {
        immediate: !0
      }), g(() => a.ble_link_state, e => {
        a.platform !== "ios" && e && t.is_classic_bluetooth_state === 1 && (w(), h = 0, M())
      }), g(() => a.isClassicBluetoothLink, e => {
        const o = t.is_classic_bluetooth_state == 2 && a.ble_link_state === !0 && a.VW || a.ble_link_state && a.platform == "ios";
        a.platform == "ios" && a.askedClassicBluetoothLink && o && e && (I.value = !0)
      }), g(() => t.deviceInfo.maxPacketLength, (e, o) => {
        e && (a.setBleLinkState(!0), t.setClassicBluetoothState(2), J(["battery", "firmwareVersion", "ANCType", "ANCDepth", "equalizer", "gameMode", "deviceName", "boxMac", "windNoise", 254, "highQualityDecoding", "inBox", "connectedDeviceInfo", "controlInfo"]))
      }), g(() => t.deviceOtaInfo.firmwareVersion, (e, o) => {
        var A;
        if (!t.is_ota_update_once && !a.isVisitor) {
          const V = {
            type: "earphoneOta",
            payload: {
              dataBuffer: "",
              type: "getOtaInfo",
              version: (A = t.deviceOtaInfo) == null ? void 0 : A.firmwareVersion,
              name: a.locale_name
            }
          };
          uni.postMessage({
            data: V
          })
        }
      });
      const me = g(() => a.BTSwitch, e => {
          e !== null && (d.value = !e, d.value && (k.value = u("bluetooth.disable"), _.value = u("bluetooth.goEnable")))
        }, {
          immediate: !0
        }),
        ve = g(() => a.iosErrorCode, e => {
          e === 0 ? d.value = !1 : e === 1 ? (k.value = u("bluetooth.disable"), _.value = u("bluetooth.goEnable"), d.value = !0) : e == 2 ? (k.value = u("bluetooth.notConnect"), _.value = u("bluetooth.goConnect"), d.value = !0) : (d.value = !1, H({
            message: u("earphone.common.connect_error"),
            className: "particulars-detail-popup",
            duration: 2e3
          }), W())
        }, {
          immediate: !0
        }),
        U = p(),
        be = async () => {
          U.value && (await Z(), U.value.scrollTop = 0)
        };
      g(() => R.path, (e, o) => {
        be(), e && e.includes("/update-ota") && (console.info("进入OTA升级页面，清除查询重试定时器"), w(), h = 0), e === "/earphone/index/equipment" && (t.setActiveTab("equipment"), c.value = "equipment"), e == "/earphone/index/control" && (t.setActiveTab("control"), c.value = "control"), e === "/earphone/index/more" && (t.setActiveTab("more"), c.value = "more")
      }, {
        immediate: !0
      });
      const X = p(0);
      return Ee(() => {
        console.log(" ==================== 》      耳机详情页初始化完成"), Z(() => {
          var e, o;
          X.value = ((o = (e = b.value) == null ? void 0 : e.$el) == null ? void 0 : o.getBoundingClientRect().height) || 0
        })
      }), Pe(() => {
        console.info("设备详情页卸载，清除所有定时器"), n.value && clearTimeout(n.value), w(), h = 0
      }), (e, o) => {
        const A = Ye,
          V = Fe("router-view"),
          $ = dt,
          _e = ct,
          Y = Ze;
        return N(), E("div", {
          class: "page",
          style: He({
            height: "calc(100% - ".concat(X.value, "px)")
          })
        }, [s("div", {
          class: "top",
          ref_key: "topNavBar",
          ref: B
        }, [v(A, {
          title: i(a).device_name,
          border: !1,
          "left-arrow": "",
          onClickLeft: le
        }, null, 8, ["title"])], 512), s("div", {
          ref_key: "contentRef",
          ref: U,
          class: "page-content"
        }, [v(V)], 512), v(_e, {
          ref_key: "tabbar",
          ref: b,
          modelValue: c.value,
          "onUpdate:modelValue": o[0] || (o[0] = r => c.value = r),
          onChange: re
        }, {
          default: C(() => [v($, {
            name: "equipment",
            icon: "home-o"
          }, {
            icon: C(r => [s("img", {
              class: "icon-img",
              src: r.active ? i(Ke) : i(Ge)
            }, null, 8, pt)]),
            default: C(() => [s("span", null, m(e.$t("device")), 1)]),
            _: 1
          }), !i(qe)() && (i(t).config.is_xf_ai || i(P)()) ? (N(), q($, {
            key: 0,
            name: "ai-assistant"
          }, {
            icon: C(r => [s("img", {
              class: "icon-img",
              src: r.active ? i(et) : i(Je)
            }, null, 8, vt)]),
            default: C(() => [i(P)() ? (N(), E("span", ft, m(i(t).config.is_max6 ? e.$t("ai.aiAssistant") : e.$t("earphone.equipment.ai_assistant1")), 1)) : (N(), E("span", mt, m(e.$t("ai.aiAssistant")), 1))]),
            _: 1
          })) : z("", !0), i(t).config.is_control ? (N(), q($, {
            key: 1,
            name: "control",
            icon: "search"
          }, {
            icon: C(r => [s("img", {
              class: "icon-img",
              src: r.active ? i(at) : i(tt)
            }, null, 8, bt)]),
            default: C(() => [s("span", null, m(e.$t("headphone_control")), 1)]),
            _: 1
          })) : z("", !0), v($, {
            name: "more",
            icon: "friends-o"
          }, {
            icon: C(r => [s("img", {
              class: "icon-img",
              src: r.active ? i(st) : i(ot)
            }, null, 8, _t)]),
            default: C(() => [s("span", null, m(e.$t("more")), 1)]),
            _: 1
          })]),
          _: 1
        }, 8, ["modelValue"]), v(Y, {
          show: d.value,
          "onUpdate:show": o[2] || (o[2] = r => d.value = r),
          position: "bottom",
          class: "popup",
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: C(() => [s("div", ht, [s("div", gt, m(k.value), 1), s("div", Ct, [s("div", {
            class: "cancel btn-cancel",
            onClick: o[1] || (o[1] = r => d.value = !1)
          }, m(e.$t("earphone.common.cancel")), 1), s("div", {
            class: "confirm btn-confirm",
            onClick: pe
          }, m(_.value), 1)])])]),
          _: 1
        }, 8, ["show"]), v(ze, {
          show: I.value,
          "onUpdate:show": o[3] || (o[3] = r => I.value = r)
        }, null, 8, ["show"]), i(t).is_ota_update_once === 1 ? (N(), q(Y, {
          key: 0,
          class: "popup",
          position: "bottom",
          show: i(t).is_ota_update,
          "onUpdate:show": o[4] || (o[4] = r => i(t).is_ota_update = r),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: C(() => [s("div", kt, [s("div", Tt, m(e.$t("earphone.common.tip")), 1), s("div", yt, m(e.$t("earphone.equipment.ota_update_tip", {
            size: i(t).deviceOtaInfo.size
          })), 1), s("div", At, [s("div", {
            class: "cancel btn-cancel",
            onClick: ue
          }, m(e.$t("earphone.common.cancel")), 1), s("div", {
            class: "confirm btn-confirm",
            onClick: de
          }, m(e.$t("earphone.common.upgrade")), 1)])])]),
          _: 1
        }, 8, ["show"])) : z("", !0)], 4)
      }
    }
  },
  wt = Le(xt, [
    ["__scopeId", "data-v-c1d16467"]
  ]);
export {
  wt as
  default
};