import {
  _ as V,
  f as H,
  g as x,
  w as c,
  c as T,
  j as U,
  Q as _,
  s as M,
  S as z,
  o as l,
  a as u,
  e as i,
  u as d,
  t as p,
  d as f,
  b as a,
  F as k,
  q as C,
  r as D,
  l as E,
  n as F,
  D as w,
  ao as G,
  R as j,
  J as q,
  K as A
} from "./index-BoplerB3.js";
import {
  C as I
} from "./index-C2ykhS48.js";
const J = "" + new URL("videoType.png", import.meta.url).href,
  K = "" + new URL("booksType.png", import.meta.url).href,
  Q = {
    key: 0,
    class: "title"
  },
  O = {
    key: 1,
    class: "mode-switch"
  },
  W = {
    class: "mode-name"
  },
  X = {
    class: "mode-desc"
  },
  Y = {
    class: "mode-name"
  },
  Z = {
    class: "mode-desc"
  },
  ee = {
    class: "title"
  },
  oe = {
    class: "preset-tips"
  },
  te = {
    __name: "box-remote-control",
    setup(ae) {
      const {
        earphoneStore: o,
        uniappConfig: h,
        router: g,
        clickLeft: R,
        t: m
      } = H(), s = x(o.headphoneBox.remoteMode);
      c(() => o.headphoneBox.remoteMode, e => {
        s.value = e
      });
      const y = e => {
          if (!o.headphoneBox.remoteModeSupported && o.config.is_page_preset_firmware_support) {
            w(h, g, m, !0);
            return
          }
          s.value = e, o.setHeadphoneBox({
            remoteMode: e
          }), uni.postMessage({
            data: {
              type: "earphoneCaseChange",
              payload: {
                type: "setBoxRemoteControlMode",
                mode: e
              }
            }
          })
        },
        S = T(() => Array.from({
          length: o.headphoneBox.remotePresetTotal
        }).map((e, t) => ({
          label: m("earphone.magic.preset") + (t + 1),
          value: t
        }))),
        r = x(o.headphoneBox.remotePreset);
      c(() => o.headphoneBox.remotePreset, e => {
        r.value = e
      });
      const B = e => {
        if (!o.headphoneBox.remotePresetSupported && o.config.is_page_preset_firmware_support) {
          r.value = o.headphoneBox.remotePreset, w(h, g, m, !0);
          return
        }
        r.value = e, o.setHeadphoneBox({
          remotePreset: e
        }), uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "setBoxRemoteControlPreset",
              preset: e
            }
          }
        })
      };
      return U(() => {
        _.on("setRemoteModeSuccess", e => {
          e ? o.setHeadphoneBox({
            remoteMode: s.value
          }) : (s.value = o.headphoneBox.remoteMode || "short-video", M({
            message: m("earphone.more.failed"),
            className: "particulars-detail-popup",
            duration: 2e3
          }))
        }), _.on("setRemotePresetSuccess", e => {
          e ? o.setHeadphoneBox({
            remotePreset: r.value
          }) : (r.value = o.headphoneBox.remotePreset, M({
            message: m("earphone.more.failed"),
            className: "particulars-detail-popup",
            duration: 2e3
          }))
        })
      }), z(() => {
        _.off("setRemoteModeSuccess"), _.off("setRemotePresetSuccess")
      }), c(() => o.headphoneBox.remoteModeSupported, e => {
        e ? uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "getBoxRemoteControlMode"
            }
          }
        }) : uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "isSupportBoxRemoteControlMode"
            }
          }
        })
      }, {
        immediate: !0
      }), c(() => o.headphoneBox.remotePresetSupported, e => {
        e || !o.config.is_page_preset_firmware_support ? (uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "getBoxRemoteControlPreset"
            }
          }
        }), uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "getBoxRemoteControlMode"
            }
          }
        })) : uni.postMessage({
          data: {
            type: "earphoneCaseChange",
            payload: {
              type: "isSupportBoxRemoteControlPreset"
            }
          }
        })
      }, {
        immediate: !0
      }), c(() => o.headphoneBox.connected, e => {
        e !== 1 && g.go(-1)
      }), (e, t) => {
        const P = G,
          v = j,
          $ = q,
          b = I,
          L = A;
        return l(), u("div", {
          class: "page",
          style: F({
            height: "calc(100vh - ".concat(d(h).statusbar, "px)")
          })
        }, [i(P, {
          title: e.$t("earphone.magic.page_turner"),
          border: !1,
          "left-arrow": "",
          onClickLeft: d(R)
        }, null, 8, ["title", "onClickLeft"]), d(o).config.is_page_preset_mode ? (l(), u("h2", Q, p(e.$t("earphone.magic.mode_switch")), 1)) : f("", !0), d(o).config.is_page_preset_mode ? (l(), u("div", O, [a("div", {
          class: "mode-item",
          onClick: t[0] || (t[0] = n => y(0))
        }, [t[3] || (t[3] = a("div", {
          class: "mode-icon"
        }, [a("img", {
          src: J,
          alt: "video mode"
        })], -1)), a("div", W, p(e.$t("earphone.magic.short_video_mode")), 1), a("div", X, p(e.$t("earphone.magic.swipe_up")), 1), i(v, {
          "model-value": s.value === 0,
          checked: s.value === 0,
          "icon-size": "20px"
        }, null, 8, ["model-value", "checked"])]), a("div", {
          class: "mode-item",
          onClick: t[1] || (t[1] = n => y(1))
        }, [t[4] || (t[4] = a("div", {
          class: "mode-icon"
        }, [a("img", {
          src: K,
          alt: "novel mode"
        })], -1)), a("div", Y, p(e.$t("earphone.magic.novel_mode")), 1), a("div", Z, p(e.$t("earphone.magic.swipe_left_right")), 1), i(v, {
          "model-value": s.value === 1,
          checked: s.value === 1,
          "icon-size": "20px"
        }, null, 8, ["model-value", "checked"])])])) : f("", !0), d(o).config.is_preset_switch && d(h).platform !== "ios" ? (l(), u(k, {
          key: 2
        }, [a("h2", ee, p(e.$t("earphone.magic.preset_switch")), 1), i(L, {
          class: "preset-list",
          modelValue: r.value,
          "onUpdate:modelValue": t[2] || (t[2] = n => r.value = n),
          onChange: B
        }, {
          default: C(() => [i(b, {
            inset: ""
          }, {
            default: C(() => [(l(!0), u(k, null, D(S.value, (n, N) => (l(), E($, {
              key: N,
              title: n.label,
              clickable: "",
              onClick: se => B(n.value)
            }, {
              "right-icon": C(() => [i(v, {
                name: n.value
              }, null, 8, ["name"])]),
              _: 2
            }, 1032, ["title", "onClick"]))), 128))]),
            _: 1
          })]),
          _: 1
        }, 8, ["modelValue"]), a("div", oe, p(e.$t("earphone.magic.remote_control_tips")), 1)], 64)) : f("", !0)], 4)
      }
    }
  },
  pe = V(te, [
    ["__scopeId", "data-v-e43c5197"]
  ]);
export {
  pe as
  default
};