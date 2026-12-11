import {
  _ as L,
  f as M,
  g as V,
  at as $,
  aD as u,
  w as D,
  o as _,
  a as h,
  e as g,
  u as a,
  b as i,
  t as s,
  d as I,
  n as q,
  L as A,
  G as k,
  ao as U,
  s as R,
  aP as y,
  aF as v,
  B as N,
  aQ as x,
  aR as z,
  aS as F
} from "./index-BoplerB3.js";
import {
  S as H
} from "./index-B2hV2pVi.js";
import {
  d as T
} from "./device-BzJN8uQx.js";
const W = {
    class: "card"
  },
  Q = {
    class: "rich-text"
  },
  G = {
    class: "card1"
  },
  K = {
    class: "title"
  },
  Y = {
    key: 0,
    class: "phone-name"
  },
  j = ["src"],
  J = {
    class: "device-name"
  },
  X = {
    key: 0,
    class: "device-type"
  },
  Z = {
    key: 1,
    class: "phone-name"
  },
  ee = ["src"],
  oe = {
    class: "device-name"
  },
  ne = {
    key: 0,
    class: "device-type"
  },
  ae = {
    __name: "double-link",
    setup(te) {
      const {
        clickLeft: B,
        write: p,
        earphoneStore: e,
        uniappConfig: l,
        isMagic: ie,
        router: w,
        t,
        audioSharingTip: E
      } = M(), {
        proxy: m
      } = A(), o = V(!!e.deviceInfo.double_link_mode);
      let P = 5e3,
        C = 0;
      e.config.protocol_type === 2 ? p($, {
        list: ["deviceDualConnection", "connectedDeviceInfo"]
      }) : m.$keyVoiceStatusChange(u.INSTRUCTION, u.CMD_DATA);
      const S = async () => {
        if (E()) return o.value = !1;
        const n = async () => {
          if (new Date().getTime() - C < P) {
            o.value = !o.value, R({
              message: t("earphone.equipment.operate_freeze"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          if (e.setDeviceInfo({
              double_link_mode: o.value
            }), e.config.protocol_type === 2) p(y, {
            value: +o.value
          });
          else {
            const r = o.value ? v.OPEN : new Uint8Array([...v.CLOSE]);
            m.$keyVoiceStatusChange(v.INSTRUCTION, r), o.value || e.setDeviceInfo({
              mobilePhoneName2: null
            }), await N(200), m.$keyVoiceStatusChange(u.INSTRUCTION, u.CMD_DATA)
          }
        }, c = async () => {
          const r = l.phoneBleName === e.deviceInfo.mobilePhoneName1 ? e.deviceInfo.mobilePhoneName2 : e.deviceInfo.mobilePhoneName1,
            d = l.phoneBleName === e.deviceInfo.mobilePhoneName1 ? e.deviceInfo.mobileMac2 : e.deviceInfo.mobileMac1,
            O = l.phoneBleName === e.deviceInfo.mobilePhoneName1 ? 2 : 1;
          x({
            title: t("earphone.equipment.colse_earbuds_dual_hint_tip"),
            message: t("earphone.equipment.colse_earbuds_dual_hint", {
              deviceName: r
            }),
            theme: "round-button",
            confirmButtonText: t("earphone.common.confirm"),
            cancelButtonText: t("earphone.common.cancel"),
            confirmButtonColor: "var(--primary-color)",
            cancelButtonColor: "#999999"
          }).then(async () => {
            if (C = new Date().getTime(), e.setDeviceInfo({
                double_link_mode: o.value
              }), e.config.protocol_type === 2) {
              p(y, {
                value: +o.value
              }), await N(25);
              const b = z(d);
              p(F, {
                value: b
              }), o.value || f()
            } else {
              const b = new Uint8Array([...v.CLOSE, O, ...d]);
              m.$keyVoiceStatusChange(v.INSTRUCTION, b), o.value || f(), await N(200), m.$keyVoiceStatusChange(u.INSTRUCTION, u.CMD_DATA)
            }
          }).catch(() => {
            o.value = !0, e.setDeviceInfo({
              double_link_mode: !0
            })
          })
        }, f = () => {
          l.phoneBleName === e.deviceInfo.mobilePhoneName1 ? e.setDeviceInfo({
            mobilePhoneName2: null
          }) : (e.setDeviceInfo({
            mobilePhoneName1: e.deviceInfo.mobilePhoneName2
          }), e.setDeviceInfo({
            mobileMac1: e.deviceInfo.mobileMac2
          }), e.setDeviceInfo({
            mobilePhoneName2: null
          }), e.setDeviceInfo({
            mobileMac2: null
          }))
        };
        if (e.config.is_dual_link_conflict && e.deviceInfo.space_acoustics && o.value) {
          o.value = !1, k({
            title: t("earphone.common.tip"),
            message: t("earphone.equipment.dual_switch_hint_3"),
            theme: "round-button",
            showConfirmButton: !1,
            closeOnClickOverlay: !0
          });
          return
        }
        e.deviceInfo.acoustics_code && o.value ? (o.value = !1, k({
          title: t("earphone.common.tip"),
          message: t("earphone.equipment.dual_switch_hint"),
          theme: "round-button",
          showConfirmButton: !1,
          closeOnClickOverlay: !0
        })) : !o.value && e.deviceInfo.mobilePhoneName2 ? await c() : await n()
      };
      return D(() => e.is_classic_bluetooth_state, n => {
        n != 2 && (l.setBleLinkState(!1), w.back())
      }), D(() => e.deviceInfo.double_link_mode, n => {
        !!n != o.value && (o.value = !!n)
      }), (n, c) => {
        const f = U,
          r = H;
        return _(), h("div", {
          class: "page",
          style: q({
            height: "calc(100vh - ".concat(a(l).statusbar, "px)")
          })
        }, [g(f, {
          title: n.$t("earphone.equipment.earbuds_dual"),
          border: !1,
          "left-arrow": "",
          onClickLeft: a(B)
        }, null, 8, ["title", "onClickLeft"]), i("div", W, [i("span", null, s(n.$t("earphone.equipment.earbuds_dual")), 1), g(r, {
          modelValue: o.value,
          "onUpdate:modelValue": c[0] || (c[0] = d => o.value = d),
          size: "20px",
          onChange: c[1] || (c[1] = d => S())
        }, null, 8, ["modelValue"])]), i("ul", Q, [i("li", null, s(n.$t(a(t)("earphone.equipment.earbuds_dual_hint_1"))), 1), i("li", null, s(n.$t(a(t)("earphone.equipment.earbuds_dual_hint_2"))), 1)]), i("div", G, [i("div", K, s(n.$t("earphone.equipment.device_connected")), 1), a(e).deviceInfo.mobilePhoneName1 ? (_(), h("div", Y, [i("img", {
          class: "device-icon",
          src: a(T),
          alt: "icon"
        }, null, 8, j), i("span", J, s(a(e).deviceInfo.mobilePhoneName1), 1), a(e).deviceInfo.mobilePhoneName1 === a(l).phoneBleName ? (_(), h("span", X, s(n.$t("earphone.equipment.current_device")), 1)) : I("", !0)])) : I("", !0), a(e).deviceInfo.mobilePhoneName2 ? (_(), h("div", Z, [i("img", {
          class: "device-icon",
          src: a(T),
          alt: "icon"
        }, null, 8, ee), i("span", oe, s(a(e).deviceInfo.mobilePhoneName2), 1), a(e).deviceInfo.mobilePhoneName2 === a(l).phoneBleName ? (_(), h("span", ne, s(n.$t("earphone.equipment.current_device")), 1)) : I("", !0)])) : I("", !0)])], 4)
      }
    }
  },
  ue = L(ae, [
    ["__scopeId", "data-v-59b6de2c"]
  ]);
export {
  ue as
  default
};