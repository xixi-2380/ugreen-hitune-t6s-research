import {
  _ as w,
  f as g,
  c as S,
  w as l,
  o as C,
  a as k,
  e as c,
  u,
  b as d,
  t as b,
  n as E,
  aH as D,
  D as L,
  aI as V,
  aJ as o,
  ao as y,
  L as B
} from "./index-BoplerB3.js";
import {
  S as O
} from "./index-B2hV2pVi.js";
const T = {
    class: "card"
  },
  x = {
    __name: "wind-noise",
    setup($) {
      const {
        clickLeft: p,
        write: _,
        earphoneStore: a,
        uniappConfig: s,
        router: n,
        t: f,
        isMagic: W,
        audioSharingTip: i
      } = g(), {
        proxy: m
      } = B(), t = S({
        get() {
          return a.deviceInfo.windNoise
        },
        set(e) {
          i() || a.setDeviceInfo({
            windNoise: e
          })
        }
      }), v = () => {
        if (!i())
          if (D()) {
            if (!a.deviceInfo.supportedFeatures.windNoise) {
              t.value = !1, L(s, n, f);
              return
            }
            _(V, {
              value: +t.value
            })
          } else m.$keyVoiceStatusChange(o.INSTRUCTION, t.value ? o.OPEN : o.CLOSE)
      };
      return l(() => a.is_classic_bluetooth_state, e => {
        e !== 2 && (s.setBleLinkState(!1), n.back())
      }), l(() => a.deviceInfo.audio_sharing, e => {
        e && a.setDeviceInfo({
          windNoise: !1
        })
      }), (e, r) => {
        const N = y,
          h = O;
        return C(), k("div", {
          class: "page",
          style: E({
            height: "calc(100vh - ".concat(u(s).statusbar, "px)")
          })
        }, [c(N, {
          title: e.$t("earphone.equipment.wind_noise_mode"),
          border: !1,
          "left-arrow": "",
          onClickLeft: u(p)
        }, null, 8, ["title", "onClickLeft"]), d("div", T, [d("span", null, b(e.$t("earphone.equipment.wind_noise_mode")), 1), c(h, {
          modelValue: t.value,
          "onUpdate:modelValue": r[0] || (r[0] = I => t.value = I),
          size: "20px",
          onChange: v
        }, null, 8, ["modelValue"])])], 4)
      }
    }
  },
  M = w(x, [
    ["__scopeId", "data-v-ae987178"]
  ]);
export {
  M as
  default
};