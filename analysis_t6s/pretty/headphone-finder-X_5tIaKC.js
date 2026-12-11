import {
  _ as W,
  f as M,
  g as a,
  c as p,
  at as Q,
  w as m,
  S as Y,
  o as H,
  a as $,
  e as r,
  u as i,
  b as n,
  p as j,
  t as o,
  d as x,
  aq as q,
  bf as c,
  q as k,
  m as B,
  n as J,
  bg as V,
  bh as f,
  ao as K,
  I as X,
  bi as Z,
  P as ee,
  L as te
} from "./index-BoplerB3.js";
const ne = {
    class: "tips"
  },
  ie = {
    class: "fail"
  },
  se = {
    class: "card"
  },
  ae = ["data-device-name"],
  oe = {
    class: "left"
  },
  le = {
    class: "imgs"
  },
  re = ["src"],
  ce = ["src"],
  de = ["src"],
  _e = {
    class: "right"
  },
  fe = {
    class: "imgs"
  },
  ue = ["src"],
  ve = ["src"],
  he = ["src"],
  ge = {
    class: "rich-text"
  },
  pe = {
    class: "buttom"
  },
  me = {
    class: "finder"
  },
  Ie = {
    class: "btn-text"
  },
  be = {
    class: "btn-icon"
  },
  ye = {
    class: "btn-text"
  },
  Ee = {
    class: "btn-icon"
  },
  Re = {
    class: "content"
  },
  Ne = {
    class: "tip"
  },
  Ce = {
    class: "text"
  },
  De = {
    class: "btn"
  },
  Te = {
    __name: "headphone-finder",
    setup(He) {
      const {
        clickLeft: P,
        write: I,
        earphoneStore: e,
        uniappConfig: u,
        isMagic: $e,
        router: z,
        t: ke
      } = M(), {
        proxy: S
      } = te(), b = a([1, 3].includes(e.deviceInfo.inbox_state)), y = a([2, 3].includes(e.deviceInfo.inbox_state)), E = a(!1), R = a(!1), d = a(0), _ = a(0), v = a(null), h = a(null), w = [c.ringingAnimation1, c.ringingAnimation2, c.ringingAnimation3], L = p(() => e.deviceInfo.battery === 255 || e.deviceInfo.battery === 0 || b.value && e.config.protocol_type === 2), A = p(() => e.deviceInfo.right_battery === 255 || e.deviceInfo.right_battery === 0 || y.value && e.config.protocol_type === 2), N = p(() => e.deviceInfo.is_headphone_finder_left && !(b.value && e.config.protocol_type === 2) && e.deviceInfo.battery !== 0 && e.deviceInfo.battery !== 255), C = p(() => e.deviceInfo.is_headphone_finder_right && !(y.value && e.config.protocol_type === 2) && e.deviceInfo.right_battery !== 0 && e.deviceInfo.right_battery !== 255), l = a({
        state: !1,
        type: "left"
      }), F = t => {
        t == "left" ? e.deviceInfo.is_headphone_finder_left ? D(t) : l.value = {
          state: !0,
          type: t
        } : t == "right" && (e.deviceInfo.is_headphone_finder_right ? D(t) : l.value = {
          state: !0,
          type: t
        })
      };
      e.config.protocol_type === 2 && I(Q, {
        list: ["findHeadphonesLeft", "findHeadphonesRight"]
      });
      const D = t => {
        l.value.state = !1, t == "left" ? (e.deviceInfo.is_headphone_finder_left = !e.deviceInfo.is_headphone_finder_left, e.config.protocol_type === 2 ? I(V, {
          type: "left",
          value: e.deviceInfo.is_headphone_finder_left ? "start" : "stop"
        }) : S.$keyVoiceStatusChange(f.INSTRUCTION, e.deviceInfo.is_headphone_finder_left ? f.FIND_THE_LEFT_EARPHONE : f.CLOSE_FIND_THE_LEFT_EARPHONE)) : t == "right" && (e.deviceInfo.is_headphone_finder_right = !e.deviceInfo.is_headphone_finder_right, e.config.protocol_type === 2 ? I(V, {
          type: "right",
          value: e.deviceInfo.is_headphone_finder_right ? "start" : "stop"
        }) : S.$keyVoiceStatusChange(f.INSTRUCTION, e.deviceInfo.is_headphone_finder_right ? f.FIND_THE_RIGHT_EARPHONE : f.CLOSE_FIND_THE_RIGHT_EARPHONE))
      };
      return m(() => e.is_classic_bluetooth_state, t => {
        t != 2 && (u.setBleLinkState(!1), e.setDeviceInfo({
          is_headphone_finder_right: !1,
          is_headphone_finder_left: !1
        }), R.value = !1, _.value = 0, clearInterval(h.value), E.value = !1, d.value = 0, clearInterval(v.value), z.back())
      }), m(() => e.deviceInfo.inbox_state, t => {
        b.value = [1, 3].includes(t), y.value = [2, 3].includes(t)
      }), m(() => e.deviceInfo.is_headphone_finder_left, t => {
        t ? (E.value = !0, v.value = setInterval(() => {
          d.value++, d.value === 3 && (d.value = 0)
        }, 1e3 * .9)) : (E.value = !1, d.value = 0, clearInterval(v.value))
      }, {
        immediate: !0
      }), m(() => e.deviceInfo.is_headphone_finder_right, t => {
        t ? (R.value = !0, h.value = setInterval(() => {
          _.value++, _.value === 3 && (_.value = 0)
        }, 1e3 * .9)) : (R.value = !1, _.value = 0, clearInterval(h.value))
      }, {
        immediate: !0
      }), Y(() => {
        v.value && clearInterval(v.value), h.value && clearInterval(h.value)
      }), (t, s) => {
        const U = K,
          T = X,
          O = Z,
          G = ee;
        return H(), $("div", {
          class: "page",
          style: J({
            height: "calc(100vh - ".concat(i(u).statusbar, "px)")
          })
        }, [r(U, {
          title: t.$t("earphone.equipment.find_earbuds"),
          border: !1,
          "left-arrow": "",
          onClickLeft: i(P)
        }, null, 8, ["title", "onClickLeft"]), n("div", ne, [n("div", ie, [r(T, {
          name: "fail",
          color: "#fff",
          size: "14"
        })]), j(" " + o(t.$t("earphone.equipment.find_earbuds_warming")), 1)]), n("div", se, [n("div", {
          class: "device-img",
          "data-device-name": i(u).locale_name
        }, [n("div", oe, [n("div", le, [N.value ? (H(), $("img", {
          key: 0,
          src: w[d.value],
          alt: "",
          class: "ringing-img ringing-left"
        }, null, 8, re)) : x("", !0), n("img", {
          src: i(q)(i(u).locale_name).right,
          alt: "",
          srcset: ""
        }, null, 8, ce), n("img", {
          class: "Direction",
          src: N.value ? i(c).detail_left_hilight : i(c).detail_left,
          alt: "",
          srcset: ""
        }, null, 8, de)])]), n("div", _e, [n("div", fe, [C.value ? (H(), $("img", {
          key: 0,
          src: w[_.value],
          alt: "",
          class: "ringing-img ringing-right"
        }, null, 8, ue)) : x("", !0), n("img", {
          src: i(q)(i(u).locale_name).left,
          alt: "",
          srcset: ""
        }, null, 8, ve), n("img", {
          class: "Direction",
          src: C.value ? i(c).detail_right_hilight : i(c).detail_right,
          alt: "",
          srcset: ""
        }, null, 8, he)])])], 8, ae), n("div", ge, o(t.$t("earphone.equipment.find_earbuds_hint")), 1)]), n("div", pe, [n("div", me, [r(O, {
          class: B(["btn", {
            disabledView: L.value
          }]),
          disabled: L.value,
          round: "",
          type: "success",
          onClick: s[0] || (s[0] = g => F("left"))
        }, {
          default: k(() => [n("span", Ie, o(t.$t("earphone.equipment.earbuds_left_ring")), 1), n("div", be, [r(T, {
            name: N.value ? "pause" : "play",
            color: "var(--secondary-color)",
            size: "14"
          }, null, 8, ["name"])])]),
          _: 1
        }, 8, ["class", "disabled"]), r(O, {
          class: B(["btn", {
            disabledView: A.value
          }]),
          disabled: A.value,
          round: "",
          type: "success",
          onClick: s[1] || (s[1] = g => F("right"))
        }, {
          default: k(() => [n("span", ye, o(t.$t("earphone.equipment.earbuds_right_ring")), 1), n("div", Ee, [r(T, {
            name: C.value ? "pause" : "play",
            color: "var(--secondary-color)",
            size: "14"
          }, null, 8, ["name"])])]),
          _: 1
        }, 8, ["class", "disabled"])])]), r(G, {
          class: "popup",
          show: l.value.state,
          "onUpdate:show": s[4] || (s[4] = g => l.value.state = g),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: k(() => [n("div", Re, [n("div", Ne, o(t.$t("earphone.common.tip")), 1), n("div", Ce, o(t.$t("earphone.equipment.finding_warning_tips")), 1), n("div", De, [n("div", {
            class: "cancel btn-cancel",
            onClick: s[2] || (s[2] = g => l.value.state = !1)
          }, o(t.$t("earphone.common.cancel")), 1), n("div", {
            class: "confirm btn-confirm",
            onClick: s[3] || (s[3] = g => D(l.value.type))
          }, o(t.$t("earphone.common.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  we = W(Te, [
    ["__scopeId", "data-v-4cf3d527"]
  ]);
export {
  we as
  default
};