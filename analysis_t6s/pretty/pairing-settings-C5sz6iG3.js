import {
  _ as T,
  f as B,
  g,
  w as p,
  o as $,
  a as w,
  e as n,
  u as h,
  b as s,
  t as i,
  q as d,
  m as C,
  p as S,
  n as x,
  bv as u,
  bw as _,
  ao as L,
  R as M,
  K as R,
  L as y
} from "./index-BoplerB3.js";
import {
  S as U
} from "./index-B2hV2pVi.js";
const D = {
    class: "card"
  },
  A = {
    class: "title"
  },
  z = {
    class: "card1"
  },
  G = {
    __name: "pairing-settings",
    setup(q) {
      const {
        clickLeft: b,
        write: H,
        WRITE_GAME_MODE: K,
        earphoneStore: o,
        uniappConfig: m,
        isMagic: P,
        router: k,
        t: W,
        audioSharingTip: X
      } = B(), {
        proxy: f
      } = y(), a = g(!!o.deviceInfo.box_status), r = g(o.deviceInfo.mono ? "mono" : "stereo");
      let c = !1;
      const I = () => {
          o.setDeviceInfo({
            box_status: a.value
          }), f.$keyVoiceStatusChange(u.INSTRUCTION, a.value ? u.OPEN : u.CLOSE)
        },
        N = e => {
          c = !0, o.setDeviceInfo({
            mono: e === "mono",
            stereo: e === "stereo"
          }), f.$keyVoiceStatusChange(_.INSTRUCTION, e === "mono" ? _.MONO : _.STEREO), c = !1
        };
      return p(() => o.deviceInfo.mono, e => {
        c || (r.value = e ? "mono" : "stereo")
      }), p(() => o.is_classic_bluetooth_state, e => {
        e != 2 && (m.setBleLinkState(!1), k.back())
      }), p(() => o.deviceInfo.box_status, e => {
        !!e != a.value && (a.value = !!e)
      }), (e, t) => {
        const E = L,
          V = U,
          v = M,
          O = R;
        return $(), w("div", {
          class: "page",
          style: x({
            height: "calc(100vh - ".concat(h(m).statusbar, "px)")
          })
        }, [n(E, {
          title: e.$t("earphone.speaker.pairing_settings"),
          border: !1,
          "left-arrow": "",
          onClickLeft: h(b)
        }, null, 8, ["title", "onClickLeft"]), s("div", D, [s("span", null, i(e.$t("earphone.speaker.pairing_settings")), 1), n(V, {
          modelValue: a.value,
          "onUpdate:modelValue": t[0] || (t[0] = l => a.value = l),
          size: "20px",
          onChange: t[1] || (t[1] = l => I())
        }, null, 8, ["modelValue"])]), s("div", A, i(e.$t("earphone.speaker.vocal_tract")), 1), n(O, {
          modelValue: r.value,
          "onUpdate:modelValue": t[2] || (t[2] = l => r.value = l),
          onChange: N
        }, {
          default: d(() => [s("div", z, [s("div", {
            class: C(["card", a.value ? "" : "parent-element"])
          }, [n(v, {
            name: "mono",
            "label-position": "left"
          }, {
            default: d(() => [S(i(e.$t("earphone.speaker.mono")), 1)]),
            _: 1
          })], 2), s("div", {
            class: C(["card", a.value ? "" : "parent-element"])
          }, [n(v, {
            name: "stereo",
            "label-position": "left"
          }, {
            default: d(() => [S(i(e.$t("earphone.speaker.stereo")), 1)]),
            _: 1
          })], 2)])]),
          _: 1
        }, 8, ["modelValue"])], 4)
      }
    }
  },
  J = T(G, [
    ["__scopeId", "data-v-86583517"]
  ]);
export {
  J as
  default
};