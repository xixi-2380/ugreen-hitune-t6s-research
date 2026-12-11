import {
  _ as G,
  f as N,
  g as x,
  c as y,
  o as n,
  a as _,
  e as U,
  bu as w,
  q as I,
  b as e,
  t as i,
  u as t,
  n as r,
  bf as o,
  d as R,
  al as q,
  ao as V
} from "./index-BoplerB3.js";
const E = {
    class: "page-content"
  },
  L = {
    class: "container"
  },
  z = {
    key: 0
  },
  D = {
    class: "tip1"
  },
  F = {
    class: "tip1"
  },
  M = {
    class: "card card1"
  },
  P = {
    class: "box-image"
  },
  T = ["src"],
  j = {
    class: "box-image"
  },
  A = ["src"],
  H = {
    key: 1
  },
  J = {
    class: "function-title"
  },
  K = {
    key: 0
  },
  O = {
    class: "card"
  },
  Q = {
    class: "step-title"
  },
  W = {
    class: "step-title-text"
  },
  X = {
    class: "box-image"
  },
  Y = ["src"],
  Z = {
    key: 1
  },
  ee = {
    class: "card"
  },
  se = {
    class: "step-title"
  },
  te = {
    class: "step-title-text"
  },
  ie = {
    class: "box-image"
  },
  ae = ["src"],
  oe = {
    class: "box-image"
  },
  ce = ["src"],
  ne = {
    class: "box-image"
  },
  _e = ["src"],
  de = {
    key: 2
  },
  le = {
    class: "card"
  },
  re = {
    class: "step-title"
  },
  pe = {
    class: "step-title-text"
  },
  ue = {
    class: "box-image"
  },
  ge = ["src"],
  me = {
    class: "tip"
  },
  he = {
    class: "function-tip"
  },
  ve = {
    class: "update"
  },
  fe = {
    __name: "box-userguide",
    setup(be) {
      const {
        earphoneStore: d,
        uniappConfig: u,
        router: l,
        t: ke
      } = N(), g = u.platform === "android" ? 1 : 4, c = x(1), p = x(c.value === g), m = q(), h = y(() => ({
        bottom: d.config.is_h6_magic_box ? "0px" : "-14px"
      })), v = y(() => ({
        marginBottom: d.config.is_h6_magic_box ? "20px" : "0px"
      }));

      function f() {
        return m.query.from === "userguide"
      }

      function b() {
        const a = {
          type: "updateUserGuide",
          payload: {
            readUserGuide: !0
          }
        };
        uni.postMessage({
          data: a
        }), u.setReadUserGuide(!0, !1)
      }

      function k() {
        f() && p.value ? (l.replace({
          name: "earphone-case"
        }), b()) : l.back()
      }

      function $() {
        m.params, m.query, k()
      }

      function S() {
        f() ? (l.replace({
          name: "earphone-case"
        }), b()) : l.back()
      }

      function C() {
        c.value < g ? (c.value++, p.value = c.value === g) : k()
      }
      return (s, a) => {
        const B = V;
        return n(), _("div", {
          class: "page",
          style: r({
            height: "calc(100vh - ".concat(t(u).statusbar, "px)")
          })
        }, [U(B, {
          title: s.$t("earphone.magic.user_help"),
          border: !1,
          "left-arrow": "",
          onClickLeft: $
        }, w({
          _: 2
        }, [p.value ? void 0 : {
          name: "right",
          fn: I(() => [e("span", {
            class: "skip-btn",
            onClick: S
          }, i(s.$t("earphone.common.skip")), 1)]),
          key: "0"
        }]), 1032, ["title"]), e("div", E, [e("div", L, [c.value === 1 ? (n(), _("div", z, [e("div", D, i(s.$t("earphone.magic.user_guide_step1_tip1", {
          boxName: t(d).config.box_name
        })), 1), e("div", F, i(s.$t("earphone.magic.user_guide_step1_tip2")), 1), e("div", M, [e("div", P, [e("div", {
          class: "title",
          style: r(h.value)
        }, i(s.$t("earphone.magic.take_photo")), 5), e("img", {
          class: "box-img",
          src: t(d).config.is_h6_magic_box ? t(o).magic_help_guide_h6_m_1 : t(o).magic_help_guide1,
          style: r(v.value)
        }, null, 12, T)]), e("div", j, [e("div", {
          class: "title",
          style: r(h.value)
        }, i(s.$t("earphone.magic.page_turner")), 5), e("img", {
          class: "box-img",
          src: t(d).config.is_h6_magic_box ? t(o).magic_help_guide_h6_m_2 : t(o).magic_help_guide2,
          style: r(v.value)
        }, null, 12, A)])])])) : (n(), _("div", H, [e("div", J, i(s.$t("earphone.magic.page_turner")), 1), c.value === 2 ? (n(), _("div", K, [e("div", O, [e("div", Q, [a[1] || (a[1] = e("div", {
          class: "step-title-icon"
        }, "1", -1)), e("div", W, i(s.$t("earphone.magic.user_guide_step2_tip2")), 1)]), e("div", X, [e("img", {
          class: "img",
          src: t(o).magic_help_step2_guide
        }, null, 8, Y)])])])) : c.value === 3 ? (n(), _("div", Z, [e("div", ee, [e("div", se, [a[2] || (a[2] = e("div", {
          class: "step-title-icon"
        }, "2", -1)), e("div", te, i(s.$t("earphone.magic.user_guide_step3")), 1)]), e("div", ie, [e("img", {
          class: "img",
          src: t(o).magic_help_step3_guide1
        }, null, 8, ae)]), e("div", oe, [e("img", {
          class: "arrow",
          src: t(o).magic_help_arrow
        }, null, 8, ce)]), e("div", ne, [e("img", {
          class: "img",
          src: t(o).magic_help_step3_guide2
        }, null, 8, _e)])])])) : c.value === 4 ? (n(), _("div", de, [e("div", le, [e("div", re, [a[3] || (a[3] = e("div", {
          class: "step-title-icon"
        }, "3 ", -1)), e("div", pe, i(s.$t("earphone.magic.user_guide_step4")), 1)]), e("div", ue, [e("img", {
          class: "img",
          src: t(o).magic_help_step4_guide
        }, null, 8, ge)]), e("div", me, i(s.$t("earphone.magic.user_guide_step4_tip")), 1)])])) : R("", !0), e("div", he, i(s.$t("earphone.magic.user_guide_step2_tip1")), 1)]))]), e("div", ve, [e("div", {
          class: "update-btn",
          onClick: a[0] || (a[0] = xe => C())
        }, i(p.value ? s.$t("earphone.common.confirm") : s.$t("earphone.common.next_step")), 1)])])], 4)
      }
    }
  },
  $e = G(fe, [
    ["__scopeId", "data-v-393f4935"]
  ]);
export {
  $e as
  default
};