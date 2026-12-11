import {
  _ as k,
  f as w,
  g as B,
  w as u,
  o as E,
  a as b,
  e as _,
  u as l,
  b as t,
  t as i,
  n as y,
  G as M,
  aK as r,
  ao as O,
  L as $
} from "./index-BoplerB3.js";
import {
  S as D
} from "./index-B2hV2pVi.js";
const L = {
    class: "card"
  },
  N = {
    class: "rich-text"
  },
  V = {
    __name: "game-mode",
    setup(q) {
      const {
        clickLeft: p,
        write: d,
        WRITE_GAME_MODE: f,
        earphoneStore: o,
        uniappConfig: m,
        isMagic: T,
        router: g,
        t: n,
        audioSharingTip: v
      } = w(), {
        proxy: h
      } = $(), e = B(!!o.deviceInfo.game_mode), C = () => {
        if (v()) return e.value = !1;
        o.deviceInfo.acoustics_code ? (e.value = !1, M({
          title: n("earphone.common.tip"),
          message: n("earphone.equipment.game_mode_cannot_switch"),
          theme: "round-button",
          showConfirmButton: !1,
          closeOnClickOverlay: !0
        })) : o.config.protocol_type === 2 ? (o.setDeviceInfo({
          game_mode: e.value
        }), d(f, {
          value: +e.value
        })) : (o.setDeviceInfo({
          game_mode: e.value
        }), h.$keyVoiceStatusChange(r.INSTRUCTION, e.value ? r.OPEN : r.CLOSE))
      };
      return u(() => o.is_classic_bluetooth_state, a => {
        a != 2 && (m.setBleLinkState(!1), g.back())
      }), u(() => o.deviceInfo.game_mode, a => {
        !!a != e.value && (e.value = !!a)
      }), (a, s) => {
        const I = O,
          S = D;
        return E(), b("div", {
          class: "page",
          style: y({
            height: "calc(100vh - ".concat(l(m).statusbar, "px)")
          })
        }, [_(I, {
          title: a.$t("earphone.equipment.game_mode"),
          border: !1,
          "left-arrow": "",
          onClickLeft: l(p)
        }, null, 8, ["title", "onClickLeft"]), t("div", L, [t("span", null, i(a.$t("earphone.equipment.game_mode")), 1), _(S, {
          modelValue: e.value,
          "onUpdate:modelValue": s[0] || (s[0] = c => e.value = c),
          size: "20px",
          onChange: s[1] || (s[1] = c => C())
        }, null, 8, ["modelValue"])]), t("ul", N, [t("li", null, i(a.$t(l(n)("earphone.equipment.game_mode_hint_1"))), 1), t("li", null, i(a.$t(l(n)("earphone.equipment.game_mode_hint_2"))), 1)])], 4)
      }
    }
  },
  z = k(V, [
    ["__scopeId", "data-v-86134f1e"]
  ]);
export {
  z as
  default
};