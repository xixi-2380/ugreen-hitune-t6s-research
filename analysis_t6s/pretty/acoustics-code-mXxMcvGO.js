import {
  af as Q,
  ae as F,
  _ as X,
  f as K,
  g as y,
  at as j,
  aD as $,
  B as J,
  aT as f,
  aM as Z,
  Q as D,
  w as ee,
  S as oe,
  o as h,
  a as I,
  e as L,
  u as o,
  b as t,
  t as s,
  d as O,
  n as ne,
  L as ae,
  aU as te,
  aV as S,
  aW as b,
  ao as ie
} from "./index-BoplerB3.js";
import {
  S as se
} from "./index-B2hV2pVi.js";
import {
  d as q
} from "./device-BzJN8uQx.js";
const w = {
    ENABLE_HI_RES_AUDIO_DECODE: "enable_hi_res_audio_decode"
  },
  ce = new Set([w.ENABLE_HI_RES_AUDIO_DECODE]),
  le = {
    pageName: "device_detail",
    eventType: "state_change",
    triggerSource: "user"
  };

function E(a) {
  var i;
  return (a == null || (i = a.trim) === null || i === void 0 ? void 0 : i.call(a)) || null
}

function re() {
  const a = Q(),
    i = F();
  return {
    product_model: E(a.locale_name) || E(a.device_name),
    product_mac_address: E(a.mac),
    firmware_version: E(i.deviceInfo.version) || E(i.deviceOtaInfo.firmwareVersion)
  }
}

function ue(a, i) {
  return ce.has(a) ? {
    ...re(),
    ...i
  } : i
}

function de(a, i) {
  let m = arguments.length > 2 && arguments[2] !== void 0 ? arguments[2] : {};
  if (!a) return !1;
  try {
    return typeof uni > "u" || typeof uni.postMessage != "function" ? !1 : (uni.postMessage({
      data: {
        type: "tracking",
        payload: {
          eventName: a,
          properties: ue(a, i),
          options: m
        }
      }
    }), !0)
  } catch (H) {
    return !1
  }
}

function _e() {
  return de(w.ENABLE_HI_RES_AUDIO_DECODE, void 0, le)
}
const fe = {
    class: "card"
  },
  me = {
    class: "rich-text"
  },
  pe = {
    class: "card1"
  },
  ve = {
    class: "title"
  },
  he = {
    key: 0,
    class: "phone-name"
  },
  Ie = ["src"],
  Ee = {
    class: "device-name"
  },
  Ne = {
    key: 0,
    class: "device-type"
  },
  ge = {
    key: 1,
    class: "phone-name"
  },
  Ce = ["src"],
  Te = {
    class: "device-name"
  },
  ye = {
    key: 0,
    class: "device-type"
  },
  De = {
    class: "rich-text"
  },
  Oe = 3,
  Se = 2e3,
  be = {
    __name: "acoustics-code",
    setup(a) {
      const {
        clickLeft: i,
        write: m,
        WRITE_GAME_MODE: H,
        earphoneStore: e,
        uniappConfig: u,
        isMagic: Ae,
        router: x,
        t: G,
        audioSharingTip: Y
      } = K(), {
        proxy: d
      } = ae(), l = y(!!e.deviceInfo.acoustics_code), c = y(null), _ = y(0), p = y(!1);
      e.config.protocol_type === 2 ? m(j, {
        list: ["connectedDeviceInfo"]
      }) : (d.$keyVoiceStatusChange($.INSTRUCTION, $.CMD_DATA), J(500).then(() => {
        d.$keyVoiceStatusChange(f.INSTRUCTION, f.CMD_DATA)
      }));
      const W = n => {
          if (Y()) return l.value = !1;
          n && _e(), e.setDeviceInfo({
            acoustics_code: l.value
          }), c.value && (clearTimeout(c.value), c.value = null), _.value = 0, e.config.protocol_type === 2 ? m(te, {
            value: +l.value
          }) : (p.value = !0, A())
        },
        A = () => {
          var n, v, g, C, T, R, P, k, U, M, B, V;
          if (l.value)
            if ((n = e.config) != null && n.is_ldac_mac_address) {
              let r;
              (v = e.deviceInfo) != null && v.double_link_mode ? (C = e.deviceInfo) != null && C.mobilePhoneName1 && ((T = e.deviceInfo) != null && T.mobilePhoneName2) ? u.phoneBleName === ((R = e.deviceInfo) == null ? void 0 : R.mobilePhoneName1) ? r = (P = e.deviceInfo) == null ? void 0 : P.mobileMac1 : u.phoneBleName === ((k = e.deviceInfo) == null ? void 0 : k.mobilePhoneName2) ? r = (U = e.deviceInfo) == null ? void 0 : U.mobileMac2 : r = (M = e.deviceInfo) == null ? void 0 : M.mobileMac1 : r = (B = e.deviceInfo) == null ? void 0 : B.mobileMac1 : r = (g = e.deviceInfo) == null ? void 0 : g.mobileMac1, r || uni.$ugLogger.error("mobileMac is null");
              const z = new Uint8Array([S.OPEN, ...r]);
              d.$keyVoiceStatusChange(S.INSTRUCTION, z)
            } else d.$keyVoiceStatusChange(b.INSTRUCTION, b.OPEN);
          else if ((V = e.config) != null && V.is_ldac_mac_address) {
            const r = new Uint8Array([S.CLOSE, 0, 0, 0, 0, 0, 0]);
            d.$keyVoiceStatusChange(S.INSTRUCTION, r)
          } else d.$keyVoiceStatusChange(b.INSTRUCTION, b.CLOSE);
          _.value++, _.value < Oe && p.value && (c.value = setTimeout(() => {
            p.value && (console.info("高音质解码命令重试第".concat(_.value + 1, "次")), A())
          }, Se))
        },
        N = n => {
          console.log("收到高音质解码响应", n), p.value = !1, c.value && (clearTimeout(c.value), c.value = null), _.value = 0, n.state === 0 && (uni.showToast({
            title: G("common.failed"),
            icon: "none",
            duration: 2e3
          }), l.value = !l.value, e.setDeviceInfo({
            acoustics_code: l.value
          }))
        };
      return Z(() => {
        D.on("acousticsResponse", N), D.on("highAudioDecodingResponse", N)
      }), ee(() => e.is_classic_bluetooth_state, n => {
        n != 2 && (u.setBleLinkState(!1), x.back())
      }), oe(() => {
        c.value && (clearTimeout(c.value), c.value = null), _.value = 0, p.value = !1, D.off("acousticsResponse", N), D.off("highAudioDecodingResponse", N)
      }), (n, v) => {
        const g = ie,
          C = se;
        return h(), I("div", {
          class: "page",
          style: ne({
            height: "calc(100vh - ".concat(o(u).statusbar, "px)")
          })
        }, [L(g, {
          title: n.$t("earphone.equipment.audio_decoder"),
          border: !1,
          "left-arrow": "",
          onClickLeft: o(i)
        }, null, 8, ["title", "onClickLeft"]), t("div", fe, [t("span", null, s(n.$t("earphone.equipment.ihq_decode")), 1), L(C, {
          modelValue: l.value,
          "onUpdate:modelValue": v[0] || (v[0] = T => l.value = T),
          size: "20px",
          onChange: W
        }, null, 8, ["modelValue"])]), t("ul", me, [t("li", null, s(n.$t("earphone.equipment.hq_decode_desc")), 1)]), t("div", pe, [t("div", ve, s(n.$t("earphone.equipment.device_connected")), 1), o(e).deviceInfo.mobilePhoneName1 ? (h(), I("div", he, [t("img", {
          class: "device-icon",
          src: o(q),
          alt: "icon"
        }, null, 8, Ie), t("span", Ee, s(o(e).deviceInfo.mobilePhoneName1), 1), o(e).deviceInfo.mobilePhoneName1 === o(u).phoneBleName ? (h(), I("span", Ne, s(o(e).config.protocol_type === 2 ? o(f).CODE_TYPE_LANXUN[o(e).deviceInfo.codeType1] : o(f).CODE_TYPE[o(e).deviceInfo.codeType1]), 1)) : O("", !0)])) : O("", !0), o(e).deviceInfo.mobilePhoneName2 ? (h(), I("div", ge, [t("img", {
          class: "device-icon",
          src: o(q),
          alt: "icon"
        }, null, 8, Ce), t("span", Te, s(o(e).deviceInfo.mobilePhoneName2), 1), o(e).deviceInfo.mobilePhoneName2 === o(u).phoneBleName ? (h(), I("span", ye, s(o(e).config.protocol_type === 2 ? o(f).CODE_TYPE_LANXUN[o(e).deviceInfo.codeType2] : o(f).CODE_TYPE[o(e).deviceInfo.codeType2]), 1)) : O("", !0)])) : O("", !0)]), t("ul", De, [t("li", null, s(n.$t("earphone.equipment.hq_decode_hint_1")), 1), t("li", null, s(n.$t("earphone.equipment.hq_decode_hint_2")), 1), t("li", null, s(n.$t("earphone.equipment.hq_decode_hint_3")), 1), t("li", null, s(n.$t("earphone.equipment.hq_decode_hint_4")), 1)])], 4)
      }
    }
  },
  Ue = X(be, [
    ["__scopeId", "data-v-046ef725"]
  ]);
export {
  Ue as
  default
};