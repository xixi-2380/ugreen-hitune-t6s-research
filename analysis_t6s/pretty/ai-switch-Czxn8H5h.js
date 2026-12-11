import {
  _ as y,
  f as E,
  g as $,
  at as L,
  aD as N,
  c as D,
  w as R,
  o as U,
  a as V,
  e as h,
  u as l,
  b as a,
  t as _,
  v as B,
  q,
  n as P,
  L as A,
  G as b,
  aE as s,
  aF as m,
  Q as I,
  ao as M,
  P as H
} from "./index-BoplerB3.js";
import {
  S as x
} from "./index-B2hV2pVi.js";
const z = {
    class: "card"
  },
  F = {
    class: "rich-text"
  },
  Q = {
    class: "content"
  },
  G = {
    class: "tip"
  },
  K = {
    class: "text"
  },
  W = {
    class: "btn"
  },
  Y = {
    __name: "ai-switch",
    setup(j) {
      const {
        clickLeft: g,
        write: k,
        earphoneStore: e,
        uniappConfig: p,
        router: S,
        t: f,
        isMagic: J
      } = E(), {
        proxy: i
      } = A(), t = $(!1);
      e.config.protocol_type === 2 ? k(L, {
        list: ["connectedDeviceInfo"]
      }) : i.$keyVoiceStatusChange(N.INSTRUCTION, N.CMD_DATA);
      const v = D({
          get() {
            return e.deviceInfo.ai_control_state
          },
          set(o) {
            var n;
            e.deviceInfo.acoustics_code ? b({
              title: f("earphone.common.tip"),
              message: f("earphone.equipment.audio_sharing_available_tip2"),
              theme: "round-button",
              showConfirmButton: !1,
              closeOnClickOverlay: !0
            }) : (n = e.deviceInfo) != null && n.audio_sharing ? b({
              title: f("earphone.common.tip"),
              message: f("earphone.equipment.audio_sharing_available_tip1"),
              theme: "round-button",
              showConfirmButton: !1,
              closeOnClickOverlay: !0
            }) : o && (e.deviceInfo.space_acoustics || e.deviceInfo.double_link_mode || e.deviceInfo.windNoise) ? (console.log("openShow", t.value), t.value = !0) : e.setDeviceInfo({
              ai_control_state: o
            })
          }
        }),
        O = () => {
          v.value && !(e.deviceInfo.space_acoustics || e.deviceInfo.double_link_mode || e.deviceInfo.windNoise) ? (i.$keyVoiceStatusChange(s.INSTRUCTION, s.OPEN), e.setDeviceInfo({
            double_link_mode: !1,
            space_acoustics: !1,
            windNoise: !1
          })) : (console.log(e.deviceInfo.space_acoustics, e.deviceInfo.double_link_mode, e.deviceInfo.windNoise, "modeChange"), e.deviceInfo.space_acoustics || e.deviceInfo.double_link_mode || e.deviceInfo.windNoise || i.$keyVoiceStatusChange(s.INSTRUCTION, s.CLOSE))
        },
        w = () => {
          t.value = !1, e.setDeviceInfo({
            ai_control_state: !1
          })
        },
        T = async () => {
          const o = p.phoneBleName === e.deviceInfo.mobilePhoneName1 ? 2 : 1,
            n = p.phoneBleName === e.deviceInfo.mobilePhoneName1 ? e.deviceInfo.mobileMac2 : e.deviceInfo.mobileMac1;
          let u = null;
          const r = c => {
            I.remove("doubleLinkCommandResponse", r), u && clearTimeout(u), c ? (i.$keyVoiceStatusChange(s.INSTRUCTION, s.OPEN), t.value = !1, e.setDeviceInfo({
              ai_control_state: !0,
              double_link_mode: !1,
              space_acoustics: !1
            })) : (i.$keyVoiceStatusChange(s.INSTRUCTION, s.CLOSE), t.value = !1, e.setDeviceInfo({
              ai_control_state: !1
            }))
          };
          if (e.deviceInfo.double_link_mode) {
            if (e.deviceInfo.mobilePhoneName2) {
              const c = new Uint8Array([...m.CLOSE, o, ...n]);
              i.$keyVoiceStatusChange(m.INSTRUCTION, c)
            } else {
              const c = new Uint8Array([...m.CLOSE]);
              i.$keyVoiceStatusChange(m.INSTRUCTION, c)
            }
            I.on("doubleLinkCommandResponse", r), u = setTimeout(() => {
              I.remove("doubleLinkCommandResponse", r), t.value = !1, e.setDeviceInfo({
                ai_control_state: !1
              })
            }, 3e3)
          } else i.$keyVoiceStatusChange(s.INSTRUCTION, s.OPEN), t.value = !1, e.setDeviceInfo({
            ai_control_state: !0,
            double_link_mode: !1,
            space_acoustics: !1
          })
        };
      return R(() => e.is_classic_bluetooth_state, o => {
        o !== 2 && (p.setBleLinkState(!1), S.back())
      }), (o, n) => {
        var C;
        const u = M,
          r = x,
          c = H;
        return U(), V("div", {
          class: "page",
          style: P({
            height: "calc(100vh - ".concat(l(p).statusbar, "px)")
          })
        }, [h(u, {
          title: l(e).config.is_max6 ? o.$t("earphone.equipment.ai_assistant") : o.$t("earphone.equipment.ai_assistant1"),
          border: !1,
          "left-arrow": "",
          onClickLeft: l(g)
        }, null, 8, ["title", "onClickLeft"]), a("div", z, [a("span", null, _(l(e).config.is_max6 ? o.$t("earphone.equipment.ai_assistant") : o.$t("earphone.equipment.ai_assistant1")), 1), h(r, {
          modelValue: v.value,
          "onUpdate:modelValue": n[0] || (n[0] = d => v.value = d),
          size: "20px",
          disabled: l(B)(),
          onChange: O
        }, null, 8, ["modelValue", "disabled"])]), a("ul", F, [a("li", null, _((C = l(e).config) != null && C.is_ai_assistant_tip5 ? o.$t("earphone.equipment.ai_assistant_tip5") : o.$t("earphone.equipment.ai_assistant_tip")), 1)]), h(c, {
          class: "popup",
          position: "bottom",
          show: t.value,
          "onUpdate:show": n[1] || (n[1] = d => t.value = d),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: q(() => {
            var d;
            return [a("div", Q, [a("div", G, _(o.$t("earphone.common.tip")), 1), a("div", K, _((d = l(e).config) != null && d.is_ai_assistant_tip5 ? o.$t("earphone.equipment.ai_assistant_tip6") : o.$t("earphone.equipment.ai_assistant_tip2")), 1), a("div", W, [a("div", {
              class: "cancel btn-cancel",
              onClick: w
            }, _(o.$t("earphone.common.cancel")), 1), a("div", {
              class: "confirm btn-confirm",
              onClick: T
            }, _(o.$t("earphone.common.confirm")), 1)])])]
          }),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  ee = y(Y, [
    ["__scopeId", "data-v-62426e22"]
  ]);
export {
  ee as
  default
};