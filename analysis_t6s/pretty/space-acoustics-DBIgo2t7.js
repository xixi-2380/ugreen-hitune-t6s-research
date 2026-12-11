import {
  _ as E,
  f as b,
  g as k,
  w as r,
  aM as O,
  at as w,
  o as y,
  a as B,
  e as _,
  u as p,
  b as n,
  t as f,
  n as N,
  G as d,
  aN as T,
  aO as c,
  ao as A,
  L as D
} from "./index-BoplerB3.js";
import {
  S as L
} from "./index-B2hV2pVi.js";
const V = {
    class: "card"
  },
  q = {
    class: "rich-text"
  },
  $ = {
    __name: "space-acoustics",
    setup(x) {
      const {
        clickLeft: h,
        write: i,
        WRITE_GAME_MODE: M,
        earphoneStore: o,
        uniappConfig: l,
        isMagic: R,
        router: v,
        t,
        audioSharingTip: m
      } = b(), {
        proxy: g
      } = D(), e = k(!!o.deviceInfo.space_acoustics), C = () => {
        var a;
        if (m()) return e.value = !1;
        if (o.deviceInfo.acoustics_code && e.value && (o.config.protocol_type === 2 || (a = o.config) != null && a.spatial_audio_exclusive_high_quality_decoding)) {
          e.value = !1, d({
            title: t("earphone.common.tip"),
            message: t("earphone.equipment.dual_switch_hint"),
            theme: "round-button",
            showConfirmButton: !1,
            closeOnClickOverlay: !0
          }).then(() => {});
          return
        }
        if (o.config.is_dual_link_conflict && o.deviceInfo.double_link_mode && e.value) {
          e.value = !1, d({
            title: t("earphone.common.tip"),
            message: t("earphone.equipment.dual_switch_hint_2"),
            theme: "round-button",
            showConfirmButton: !1,
            closeOnClickOverlay: !0
          }).then(() => {});
          return
        }
        o.setDeviceInfo({
          space_acoustics: e.value
        }), o.config.protocol_type === 2 ? i(T, {
          value: +e.value
        }) : g.$keyVoiceStatusChange(c.INSTRUCTION, e.value ? c.OPEN : c.CLOSE)
      };
      return r(() => o.is_classic_bluetooth_state, a => {
        a != 2 && (l.setBleLinkState(!1), v.back())
      }), r(() => o.deviceInfo.space_acoustics, a => {
        console.log("earphoneStore.deviceInfo.space_acoustics", a, e.value), !!a != e.value && (e.value = !!a)
      }), O(() => {
        o.config.protocol_type === 2 && i(w, {
          list: ["spatialSoundEffects", "connectedDeviceInfo"]
        })
      }), (a, s) => {
        const I = A,
          S = L;
        return y(), B("div", {
          class: "page",
          style: N({
            height: "calc(100vh - ".concat(p(l).statusbar, "px)")
          })
        }, [_(I, {
          title: a.$t("earphone.equipment.space_sound"),
          border: !1,
          "left-arrow": "",
          onClickLeft: p(h)
        }, null, 8, ["title", "onClickLeft"]), n("div", V, [n("span", null, f(a.$t("earphone.equipment.space_sound")), 1), _(S, {
          modelValue: e.value,
          "onUpdate:modelValue": s[0] || (s[0] = u => e.value = u),
          size: "20px",
          onChange: s[1] || (s[1] = u => C())
        }, null, 8, ["modelValue"])]), n("ul", q, [n("li", null, f(a.$t("earphone.equipment.earbuds_space_hint_1")), 1)])], 4)
      }
    }
  },
  P = E($, [
    ["__scopeId", "data-v-447e1b36"]
  ]);
export {
  P as
  default
};