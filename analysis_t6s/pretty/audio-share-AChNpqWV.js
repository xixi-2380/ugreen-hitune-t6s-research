import {
  _ as N,
  f as C,
  at as b,
  aD as m,
  c as S,
  w as F,
  o as $,
  a as w,
  e as _,
  u as i,
  b as e,
  t as n,
  n as y,
  L as k,
  G as E,
  aG as l,
  ao as O
} from "./index-BoplerB3.js";
import {
  S as U
} from "./index-B2hV2pVi.js";
const q = "" + new URL("tip1.png", import.meta.url).href,
  D = "" + new URL("tip2.png", import.meta.url).href,
  L = "" + new URL("tip3.png", import.meta.url).href,
  R = {
    class: "card"
  },
  T = {
    class: "tip"
  },
  V = {
    class: "tips"
  },
  B = {
    class: "tips"
  },
  x = {
    class: "rich-text"
  },
  A = {
    class: "tips"
  },
  M = {
    class: "tips tips-title"
  },
  P = {
    class: "tips"
  },
  G = {
    class: "rich-text"
  },
  z = {
    __name: "audio-share",
    setup(H) {
      const {
        clickLeft: d,
        write: h,
        earphoneStore: s,
        uniappConfig: p,
        router: f,
        t: o,
        isMagic: Q
      } = C(), {
        proxy: c
      } = k();
      s.config.protocol_type === 2 ? h(b, {
        list: ["connectedDeviceInfo"]
      }) : c.$keyVoiceStatusChange(m.INSTRUCTION, m.CMD_DATA);
      const u = S({
          get() {
            return s.deviceInfo.audio_sharing
          },
          set(t) {
            s.deviceInfo.acoustics_code ? E({
              title: o("earphone.common.tip"),
              message: o("earphone.equipment.audio_sharing_available_tip2"),
              theme: "round-button",
              showConfirmButton: !1,
              closeOnClickOverlay: !0
            }) : s.setDeviceInfo({
              audio_sharing: t
            })
          }
        }),
        g = () => {
          const t = p.phoneBleName === s.deviceInfo.mobilePhoneName1 ? 2 : 1,
            a = p.phoneBleName === s.deviceInfo.mobilePhoneName1 ? s.deviceInfo.mobileMac2 : s.deviceInfo.mobileMac1;
          if (u.value) {
            if (s.deviceInfo.mobilePhoneName2) {
              const r = new Uint8Array([l.OPEN, t, ...a]);
              c.$keyVoiceStatusChange(l.INSTRUCTION, r)
            } else {
              const r = new Uint8Array([l.OPEN, 255, 255, 255, 255, 255, 255, 255]);
              c.$keyVoiceStatusChange(l.INSTRUCTION, r)
            }
            s.setDeviceInfo({
              windNoise: !1
            })
          } else c.$keyVoiceStatusChange(l.INSTRUCTION, l.CLOSE)
        };
      return F(() => s.is_classic_bluetooth_state, t => {
        t !== 2 && (p.setBleLinkState(!1), f.back())
      }), (t, a) => {
        const r = O,
          v = U;
        return $(), w("div", {
          class: "page",
          style: y({
            height: "calc(100vh - ".concat(i(p).statusbar, "px)")
          })
        }, [_(r, {
          title: t.$t("earphone.equipment.audio_sharing_available"),
          border: !1,
          "left-arrow": "",
          onClickLeft: i(d)
        }, null, 8, ["title", "onClickLeft"]), e("div", R, [e("span", null, n(t.$t("earphone.equipment.audio_sharing_available")), 1), _(v, {
          modelValue: u.value,
          "onUpdate:modelValue": a[0] || (a[0] = I => u.value = I),
          size: "20px",
          onChange: g
        }, null, 8, ["modelValue"])]), e("div", T, [e("div", V, n(t.$t("earphone.equipment.sudio_share_tip", {
          name: i(s).config.share_name
        })), 1), e("div", B, [e("ul", x, [e("li", null, n(t.$t(i(o)("earphone.equipment.sudio_share_tip1"))), 1), a[1] || (a[1] = e("img", {
          class: "tip-img1",
          src: q,
          alt: "",
          srcset: ""
        }, null, -1)), e("li", null, n(t.$t(i(o)("earphone.equipment.sudio_share_tip2"))), 1), a[2] || (a[2] = e("img", {
          class: "tip-img1",
          src: D,
          alt: "",
          srcset: ""
        }, null, -1)), e("li", null, n(t.$t(i(o)("earphone.equipment.sudio_share_tip3"))), 1), a[3] || (a[3] = e("img", {
          class: "tip-img1",
          src: L,
          alt: "",
          srcset: ""
        }, null, -1))])]), e("div", A, n(t.$t(i(o)("earphone.equipment.sudio_share_tip4"))), 1), e("div", M, n(t.$t(i(o)("earphone.equipment.sudio_share_tip7"))), 1), e("div", P, [e("ul", G, [e("li", null, n(t.$t(i(o)("earphone.equipment.sudio_share_tip5"))), 1), e("li", null, n(t.$t(i(o)("earphone.equipment.sudio_share_tip6"))), 1)])])])], 4)
      }
    }
  },
  j = N(z, [
    ["__scopeId", "data-v-3dcb7faf"]
  ]);
export {
  j as
  default
};