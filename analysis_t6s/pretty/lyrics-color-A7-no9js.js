import {
  X as Ze,
  Y as Je,
  g as D,
  L as Qe,
  c as ae,
  aY as ne,
  bk as et,
  w as ue,
  bl as tt,
  S as rt,
  j as Te,
  ah as me,
  e as R,
  a1 as G,
  a0 as ye,
  bm as pe,
  bn as nt,
  bo as it,
  ac as xe,
  I as ot,
  a6 as at,
  _ as $e,
  ai as st,
  o as K,
  a as q,
  ae as lt,
  af as ct,
  b as E,
  u as U,
  bf as we,
  m as ke,
  n as X,
  t as L,
  F as ht,
  r as ut,
  q as dt,
  ak as ft,
  ao as vt,
  P as gt
} from "./index-BoplerB3.js";
const [_t, B] = Ze("image"), bt = {
  src: String,
  alt: String,
  fit: String,
  position: String,
  round: Boolean,
  block: Boolean,
  width: G,
  height: G,
  radius: G,
  lazyLoad: Boolean,
  iconSize: G,
  showError: ye,
  errorIcon: pe("photo-fail"),
  iconPrefix: String,
  showLoading: ye,
  loadingIcon: pe("photo"),
  crossorigin: String,
  referrerpolicy: String
};
var mt = Je({
  name: _t,
  props: bt,
  emits: ["load", "error"],
  setup(e, {
    emit: r,
    slots: n
  }) {
    const t = D(!1),
      i = D(!0),
      o = D(),
      {
        $Lazyload: a
      } = Qe().proxy,
      s = ae(() => {
        const v = {
          width: ne(e.width),
          height: ne(e.height)
        };
        return et(e.radius) && (v.overflow = "hidden", v.borderRadius = ne(e.radius)), v
      });
    ue(() => e.src, () => {
      t.value = !1, i.value = !0
    });
    const c = v => {
        i.value && (i.value = !1, r("load", v))
      },
      u = () => {
        const v = new Event("load");
        Object.defineProperty(v, "target", {
          value: o.value,
          enumerable: !0
        }), c(v)
      },
      h = v => {
        t.value = !0, i.value = !1, r("error", v)
      },
      l = (v, y, g) => g ? g() : R(ot, {
        name: v,
        size: e.iconSize,
        class: y,
        classPrefix: e.iconPrefix
      }, null),
      f = () => {
        if (i.value && e.showLoading) return R("div", {
          class: B("loading")
        }, [l(e.loadingIcon, B("loading-icon"), n.loading)]);
        if (t.value && e.showError) return R("div", {
          class: B("error")
        }, [l(e.errorIcon, B("error-icon"), n.error)])
      },
      d = () => {
        if (t.value || !e.src) return;
        const v = {
          alt: e.alt,
          class: B("img"),
          style: {
            objectFit: e.fit,
            objectPosition: e.position
          },
          crossorigin: e.crossorigin,
          referrerpolicy: e.referrerpolicy
        };
        return e.lazyLoad ? nt(R("img", xe({
          ref: o
        }, v), null), [
          [it("lazy"), e.src]
        ]) : R("img", xe({
          ref: o,
          src: e.src,
          onLoad: c,
          onError: h
        }, v), null)
      },
      b = ({
        el: v
      }) => {
        const y = () => {
          v === o.value && i.value && u()
        };
        o.value ? y() : me(y)
      },
      _ = ({
        el: v
      }) => {
        v === o.value && !t.value && h()
      };
    return a && tt && (a.$on("loaded", b), a.$on("error", _), rt(() => {
      a.$off("loaded", b), a.$off("error", _)
    })), Te(() => {
      me(() => {
        var v;
        (v = o.value) != null && v.complete && !e.lazyLoad && u()
      })
    }), () => {
      var v;
      return R("div", {
        class: B({
          round: e.round,
          block: e.block
        }),
        style: s.value
      }, [d(), f(), (v = n.default) == null ? void 0 : v.call(n)])
    }
  }
});
const yt = at(mt);
/*!
 * iro.js v5.5.2
 * 2016-2021 James Daniel
 * Licensed under MPL 2.0
 * github.com/jaames/iro.js
 */
var p, Y, He, se, Ne, T = {},
  de = [],
  pt = /acit|ex(?:s|g|n|p|$)|rph|grid|ows|mnc|ntw|ine[ch]|zoo|^ord|^--/i;

function A(e, r) {
  for (var n in r) e[n] = r[n];
  return e
}

function Me(e) {
  var r = e.parentNode;
  r && r.removeChild(e)
}

function m(e, r, n) {
  var t, i, o, a, s = arguments;
  if (r = A({}, r), arguments.length > 3)
    for (n = [n], t = 3; t < arguments.length; t++) n.push(s[t]);
  if (n != null && (r.children = n), e != null && e.defaultProps != null)
    for (i in e.defaultProps) r[i] === void 0 && (r[i] = e.defaultProps[i]);
  return a = r.key, (o = r.ref) != null && delete r.ref, a != null && delete r.key, le(e, r, a, o)
}

function le(e, r, n, t) {
  var i = {
    type: e,
    props: r,
    key: n,
    ref: t,
    __k: null,
    __p: null,
    __b: 0,
    __e: null,
    l: null,
    __c: null,
    constructor: void 0
  };
  return p.vnode && p.vnode(i), i
}

function Q(e) {
  return e.children
}

function xt(e) {
  if (e == null || typeof e == "boolean") return null;
  if (typeof e == "string" || typeof e == "number") return le(null, e, null, null);
  if (e.__e != null || e.__c != null) {
    var r = le(e.type, e.props, e.key, null);
    return r.__e = e.__e, r
  }
  return e
}

function z(e, r) {
  this.props = e, this.context = r
}

function Z(e, r) {
  if (r == null) return e.__p ? Z(e.__p, e.__p.__k.indexOf(e) + 1) : null;
  for (var n; r < e.__k.length; r++)
    if ((n = e.__k[r]) != null && n.__e != null) return n.__e;
  return typeof e.type == "function" ? Z(e) : null
}

function De(e) {
  var r, n;
  if ((e = e.__p) != null && e.__c != null) {
    for (e.__e = e.__c.base = null, r = 0; r < e.__k.length; r++)
      if ((n = e.__k[r]) != null && n.__e != null) {
        e.__e = e.__c.base = n.__e;
        break
      } return De(e)
  }
}

function ie(e) {
  (!e.__d && (e.__d = !0) && Y.push(e) === 1 || se !== p.debounceRendering) && (se = p.debounceRendering, (p.debounceRendering || He)(wt))
}

function wt() {
  var e, r, n, t, i, o, a, s;
  for (Y.sort(function(c, u) {
      return u.__v.__b - c.__v.__b
    }); e = Y.pop();) e.__d && (n = void 0, t = void 0, o = (i = (r = e).__v).__e, a = r.__P, s = r.u, r.u = !1, a && (n = [], t = ve(a, i, A({}, i), r.__n, a.ownerSVGElement !== void 0, null, n, s, o == null ? Z(i) : o), Le(n, i), t != o && De(i)))
}

function Oe(e, r, n, t, i, o, a, s, c) {
  var u, h, l, f, d, b, _, v = n && n.__k || de,
    y = v.length;
  if (s == T && (s = o != null ? o[0] : y ? Z(n, 0) : null), u = 0, r.__k = fe(r.__k, function(g) {
      if (g != null) {
        if (g.__p = r, g.__b = r.__b + 1, (l = v[u]) === null || l && g.key == l.key && g.type === l.type) v[u] = void 0;
        else
          for (h = 0; h < y; h++) {
            if ((l = v[h]) && g.key == l.key && g.type === l.type) {
              v[h] = void 0;
              break
            }
            l = null
          }
        if (f = ve(e, g, l = l || T, t, i, o, a, null, s, c), (h = g.ref) && l.ref != h && (_ || (_ = [])).push(h, g.__c || f, g), f != null) {
          if (b == null && (b = f), g.l != null) f = g.l, g.l = null;
          else if (o == l || f != s || f.parentNode == null) {
            e: if (s == null || s.parentNode !== e) e.appendChild(f);
              else {
                for (d = s, h = 0;
                  (d = d.nextSibling) && h < y; h += 2)
                  if (d == f) break e;
                e.insertBefore(f, s)
              }r.type == "option" && (e.value = "")
          }
          s = f.nextSibling, typeof r.type == "function" && (r.l = f)
        }
      }
      return u++, g
    }), r.__e = b, o != null && typeof r.type != "function")
    for (u = o.length; u--;) o[u] != null && Me(o[u]);
  for (u = y; u--;) v[u] != null && je(v[u], v[u]);
  if (_)
    for (u = 0; u < _.length; u++) Be(_[u], _[++u], _[++u])
}

function fe(e, r, n) {
  if (n == null && (n = []), e == null || typeof e == "boolean") r && n.push(r(null));
  else if (Array.isArray(e))
    for (var t = 0; t < e.length; t++) fe(e[t], r, n);
  else n.push(r ? r(xt(e)) : e);
  return n
}

function kt(e, r, n, t, i) {
  var o;
  for (o in n) o in r || Ee(e, o, null, n[o], t);
  for (o in r) i && typeof r[o] != "function" || o === "value" || o === "checked" || n[o] === r[o] || Ee(e, o, r[o], n[o], t)
}

function Se(e, r, n) {
  r[0] === "-" ? e.setProperty(r, n) : e[r] = typeof n == "number" && pt.test(r) === !1 ? n + "px" : n == null ? "" : n
}

function Ee(e, r, n, t, i) {
  var o, a, s, c, u;
  if (!((r = i ? r === "className" ? "class" : r : r === "class" ? "className" : r) === "key" || r === "children"))
    if (r === "style")
      if (o = e.style, typeof n == "string") o.cssText = n;
      else {
        if (typeof t == "string" && (o.cssText = "", t = null), t)
          for (a in t) n && a in n || Se(o, a, "");
        if (n)
          for (s in n) t && n[s] === t[s] || Se(o, s, n[s])
      }
  else r[0] === "o" && r[1] === "n" ? (c = r !== (r = r.replace(/Capture$/, "")), u = r.toLowerCase(), r = (u in e ? u : r).slice(2), n ? (t || e.addEventListener(r, Ce, c), (e.t || (e.t = {}))[r] = n) : e.removeEventListener(r, Ce, c)) : r !== "list" && r !== "tagName" && r !== "form" && !i && r in e ? e[r] = n == null ? "" : n : typeof n != "function" && r !== "dangerouslySetInnerHTML" && (r !== (r = r.replace(/^xlink:?/, "")) ? n == null || n === !1 ? e.removeAttributeNS("http://www.w3.org/1999/xlink", r.toLowerCase()) : e.setAttributeNS("http://www.w3.org/1999/xlink", r.toLowerCase(), n) : n == null || n === !1 ? e.removeAttribute(r) : e.setAttribute(r, n))
}

function Ce(e) {
  return this.t[e.type](p.event ? p.event(e) : e)
}

function ve(e, r, n, t, i, o, a, s, c, u) {
  var h, l, f, d, b, _, v, y, g, P, I = r.type;
  if (r.constructor !== void 0) return null;
  (h = p.__b) && h(r);
  try {
    e: if (typeof I == "function") {
      if (y = r.props, g = (h = I.contextType) && t[h.__c], P = h ? g ? g.props.value : h.__p : t, n.__c ? v = (l = r.__c = n.__c).__p = l.__E : ("prototype" in I && I.prototype.render ? r.__c = l = new I(y, P) : (r.__c = l = new z(y, P), l.constructor = I, l.render = Et), g && g.sub(l), l.props = y, l.state || (l.state = {}), l.context = P, l.__n = t, f = l.__d = !0, l.__h = []), l.__s == null && (l.__s = l.state), I.getDerivedStateFromProps != null && A(l.__s == l.state ? l.__s = A({}, l.__s) : l.__s, I.getDerivedStateFromProps(y, l.__s)), f) I.getDerivedStateFromProps == null && l.componentWillMount != null && l.componentWillMount(), l.componentDidMount != null && a.push(l);
      else {
        if (I.getDerivedStateFromProps == null && s == null && l.componentWillReceiveProps != null && l.componentWillReceiveProps(y, P), !s && l.shouldComponentUpdate != null && l.shouldComponentUpdate(y, l.__s, P) === !1) {
          for (l.props = y, l.state = l.__s, l.__d = !1, l.__v = r, r.__e = c != null ? c !== n.__e ? c : n.__e : null, r.__k = n.__k, h = 0; h < r.__k.length; h++) r.__k[h] && (r.__k[h].__p = r);
          break e
        }
        l.componentWillUpdate != null && l.componentWillUpdate(y, l.__s, P)
      }
      for (d = l.props, b = l.state, l.context = P, l.props = y, l.state = l.__s, (h = p.__r) && h(r), l.__d = !1, l.__v = r, l.__P = e, h = l.render(l.props, l.state, l.context), r.__k = fe(h != null && h.type == Q && h.key == null ? h.props.children : h), l.getChildContext != null && (t = A(A({}, t), l.getChildContext())), f || l.getSnapshotBeforeUpdate == null || (_ = l.getSnapshotBeforeUpdate(d, b)), Oe(e, r, n, t, i, o, a, c, u), l.base = r.__e; h = l.__h.pop();) l.__s && (l.state = l.__s), h.call(l);
      f || d == null || l.componentDidUpdate == null || l.componentDidUpdate(d, b, _), v && (l.__E = l.__p = null)
    } else r.__e = St(n.__e, r, n, t, i, o, a, u);
    (h = p.diffed) && h(r)
  }
  catch (Ye) {
    p.__e(Ye, r, n)
  }
  return r.__e
}

function Le(e, r) {
  for (var n; n = e.pop();) try {
    n.componentDidMount()
  } catch (t) {
    p.__e(t, n.__v)
  }
  p.__c && p.__c(r)
}

function St(e, r, n, t, i, o, a, s) {
  var c, u, h, l, f = n.props,
    d = r.props;
  if (i = r.type === "svg" || i, e == null && o != null) {
    for (c = 0; c < o.length; c++)
      if ((u = o[c]) != null && (r.type === null ? u.nodeType === 3 : u.localName === r.type)) {
        e = u, o[c] = null;
        break
      }
  }
  if (e == null) {
    if (r.type === null) return document.createTextNode(d);
    e = i ? document.createElementNS("http://www.w3.org/2000/svg", r.type) : document.createElement(r.type), o = null
  }
  return r.type === null ? f !== d && (o != null && (o[o.indexOf(e)] = null), e.data = d) : r !== n && (o != null && (o = de.slice.call(e.childNodes)), h = (f = n.props || T).dangerouslySetInnerHTML, l = d.dangerouslySetInnerHTML, s || (l || h) && (l && h && l.__html == h.__html || (e.innerHTML = l && l.__html || "")), kt(e, d, f, i, s), r.__k = r.props.children, l || Oe(e, r, n, t, r.type !== "foreignObject" && i, o, a, T, s), s || ("value" in d && d.value !== void 0 && d.value !== e.value && (e.value = d.value == null ? "" : d.value), "checked" in d && d.checked !== void 0 && d.checked !== e.checked && (e.checked = d.checked))), e
}

function Be(e, r, n) {
  try {
    typeof e == "function" ? e(r) : e.current = r
  } catch (t) {
    p.__e(t, n)
  }
}

function je(e, r, n) {
  var t, i, o;
  if (p.unmount && p.unmount(e), (t = e.ref) && Be(t, null, r), n || typeof e.type == "function" || (n = (i = e.__e) != null), e.__e = e.l = null, (t = e.__c) != null) {
    if (t.componentWillUnmount) try {
      t.componentWillUnmount()
    } catch (a) {
      p.__e(a, r)
    }
    t.base = t.__P = null
  }
  if (t = e.__k)
    for (o = 0; o < t.length; o++) t[o] && je(t[o], r, n);
  i != null && Me(i)
}

function Et(e, r, n) {
  return this.constructor(e, n)
}

function Ct(e, r, n) {
  var t, i, o;
  p.__p && p.__p(e, r), i = (t = n === Ne) ? null : r.__k, e = m(Q, null, [e]), o = [], ve(r, r.__k = e, i || T, T, r.ownerSVGElement !== void 0, i ? null : de.slice.call(r.childNodes), o, !1, T, t), Le(o, e)
}
p = {}, z.prototype.setState = function(e, r) {
  var n = this.__s !== this.state && this.__s || (this.__s = A({}, this.state));
  (typeof e != "function" || (e = e(n, this.props))) && A(n, e), e != null && this.__v && (this.u = !1, r && this.__h.push(r), ie(this))
}, z.prototype.forceUpdate = function(e) {
  this.__v && (e && this.__h.push(e), this.u = !0, ie(this))
}, z.prototype.render = Q, Y = [], He = typeof Promise == "function" ? Promise.prototype.then.bind(Promise.resolve()) : setTimeout, se = p.debounceRendering, p.__e = function(e, r, n) {
  for (var t; r = r.__p;)
    if ((t = r.__c) && !t.__p) try {
      if (t.constructor && t.constructor.getDerivedStateFromError != null) t.setState(t.constructor.getDerivedStateFromError(e));
      else {
        if (t.componentDidCatch == null) continue;
        t.componentDidCatch(e)
      }
      return ie(t.__E = t)
    } catch (i) {
      e = i
    }
  throw e
}, Ne = T;

function It(e, r) {
  for (var n = 0; n < r.length; n++) {
    var t = r[n];
    t.enumerable = t.enumerable || !1, t.configurable = !0, "value" in t && (t.writable = !0), Object.defineProperty(e, t.key, t)
  }
}

function Rt(e, r, n) {
  return r && It(e.prototype, r), e
}

function S() {
  return S = Object.assign || function(e) {
    for (var r = arguments, n = 1; n < arguments.length; n++) {
      var t = r[n];
      for (var i in t) Object.prototype.hasOwnProperty.call(t, i) && (e[i] = t[i])
    }
    return e
  }, S.apply(this, arguments)
}
var Pt = "[-\\+]?\\d+%?",
  At = "[-\\+]?\\d*\\.\\d+%?",
  H = "(?:" + At + ")|(?:" + Pt + ")",
  We = "[\\s|\\(]+(" + H + ")[,|\\s]+(" + H + ")[,|\\s]+(" + H + ")\\s*\\)?",
  ze = "[\\s|\\(]+(" + H + ")[,|\\s]+(" + H + ")[,|\\s]+(" + H + ")[,|\\s]+(" + H + ")\\s*\\)?",
  Tt = new RegExp("rgb" + We),
  $t = new RegExp("rgba" + ze),
  Ht = new RegExp("hsl" + We),
  Nt = new RegExp("hsla" + ze),
  ee = "^(?:#?|0x?)",
  N = "([0-9a-fA-F]{1})",
  M = "([0-9a-fA-F]{2})",
  Mt = new RegExp(ee + N + N + N + "$"),
  Dt = new RegExp(ee + N + N + N + N + "$"),
  Ot = new RegExp(ee + M + M + M + "$"),
  Lt = new RegExp(ee + M + M + M + M + "$"),
  Bt = 2e3,
  jt = 4e4,
  V = Math.log,
  j = Math.round,
  F = Math.floor;

function C(e, r, n) {
  return Math.min(Math.max(e, r), n)
}

function w(e, r) {
  var n = e.indexOf("%") > -1,
    t = parseFloat(e);
  return n ? r / 100 * t : t
}

function k(e) {
  return parseInt(e, 16)
}

function $(e) {
  return e.toString(16).padStart(2, "0")
}
var W = function() {
    function e(n, t) {
      this.$ = {
        h: 0,
        s: 0,
        v: 0,
        a: 1
      }, n && this.set(n), this.onChange = t, this.initialValue = S({}, this.$)
    }
    var r = e.prototype;
    return r.set = function(t) {
      if (typeof t == "string") /^(?:#?|0x?)[0-9a-fA-F]{3,8}$/.test(t) ? this.hexString = t : /^rgba?/.test(t) ? this.rgbString = t : /^hsla?/.test(t) && (this.hslString = t);
      else if (typeof t == "object") t instanceof e ? this.hsva = t.hsva : "r" in t && "g" in t && "b" in t ? this.rgb = t : "h" in t && "s" in t && "v" in t ? this.hsv = t : "h" in t && "s" in t && "l" in t ? this.hsl = t : "kelvin" in t && (this.kelvin = t.kelvin);
      else throw new Error("Invalid color value")
    }, r.setChannel = function(t, i, o) {
      var a;
      this[t] = S({}, this[t], (a = {}, a[i] = o, a))
    }, r.reset = function() {
      this.hsva = this.initialValue
    }, r.clone = function() {
      return new e(this)
    }, r.unbind = function() {
      this.onChange = void 0
    }, e.hsvToRgb = function(t) {
      var i = t.h / 60,
        o = t.s / 100,
        a = t.v / 100,
        s = F(i),
        c = i - s,
        u = a * (1 - o),
        h = a * (1 - c * o),
        l = a * (1 - (1 - c) * o),
        f = s % 6,
        d = [a, h, u, u, l, a][f],
        b = [l, a, a, h, u, u][f],
        _ = [u, u, l, a, a, h][f];
      return {
        r: C(d * 255, 0, 255),
        g: C(b * 255, 0, 255),
        b: C(_ * 255, 0, 255)
      }
    }, e.rgbToHsv = function(t) {
      var i = t.r / 255,
        o = t.g / 255,
        a = t.b / 255,
        s = Math.max(i, o, a),
        c = Math.min(i, o, a),
        u = s - c,
        h = 0,
        l = s,
        f = s === 0 ? 0 : u / s;
      switch (s) {
        case c:
          h = 0;
          break;
        case i:
          h = (o - a) / u + (o < a ? 6 : 0);
          break;
        case o:
          h = (a - i) / u + 2;
          break;
        case a:
          h = (i - o) / u + 4;
          break
      }
      return {
        h: h * 60 % 360,
        s: C(f * 100, 0, 100),
        v: C(l * 100, 0, 100)
      }
    }, e.hsvToHsl = function(t) {
      var i = t.s / 100,
        o = t.v / 100,
        a = (2 - i) * o,
        s = a <= 1 ? a : 2 - a,
        c = s < 1e-9 ? 0 : i * o / s;
      return {
        h: t.h,
        s: C(c * 100, 0, 100),
        l: C(a * 50, 0, 100)
      }
    }, e.hslToHsv = function(t) {
      var i = t.l * 2,
        o = t.s * (i <= 100 ? i : 200 - i) / 100,
        a = i + o < 1e-9 ? 0 : 2 * o / (i + o);
      return {
        h: t.h,
        s: C(a * 100, 0, 100),
        v: C((i + o) / 2, 0, 100)
      }
    }, e.kelvinToRgb = function(t) {
      var i = t / 100,
        o, a, s;
      return i < 66 ? (o = 255, a = -155.25485562709179 - .44596950469579133 * (a = i - 2) + 104.49216199393888 * V(a), s = i < 20 ? 0 : -254.76935184120902 + .8274096064007395 * (s = i - 10) + 115.67994401066147 * V(s)) : (o = 351.97690566805693 + .114206453784165 * (o = i - 55) - 40.25366309332127 * V(o), a = 325.4494125711974 + .07943456536662342 * (a = i - 50) - 28.0852963507957 * V(a), s = 255), {
        r: C(F(o), 0, 255),
        g: C(F(a), 0, 255),
        b: C(F(s), 0, 255)
      }
    }, e.rgbToKelvin = function(t) {
      for (var i = t.r, o = t.b, a = .4, s = Bt, c = jt, u; c - s > a;) {
        u = (c + s) * .5;
        var h = e.kelvinToRgb(u);
        h.b / h.r >= o / i ? c = u : s = u
      }
      return u
    }, Rt(e, [{
      key: "hsv",
      get: function() {
        var t = this.$;
        return {
          h: t.h,
          s: t.s,
          v: t.v
        }
      },
      set: function(t) {
        var i = this.$;
        if (t = S({}, i, t), this.onChange) {
          var o = {
            h: !1,
            v: !1,
            s: !1,
            a: !1
          };
          for (var a in i) o[a] = t[a] != i[a];
          this.$ = t, (o.h || o.s || o.v || o.a) && this.onChange(this, o)
        } else this.$ = t
      }
    }, {
      key: "hsva",
      get: function() {
        return S({}, this.$)
      },
      set: function(t) {
        this.hsv = t
      }
    }, {
      key: "hue",
      get: function() {
        return this.$.h
      },
      set: function(t) {
        this.hsv = {
          h: t
        }
      }
    }, {
      key: "saturation",
      get: function() {
        return this.$.s
      },
      set: function(t) {
        this.hsv = {
          s: t
        }
      }
    }, {
      key: "value",
      get: function() {
        return this.$.v
      },
      set: function(t) {
        this.hsv = {
          v: t
        }
      }
    }, {
      key: "alpha",
      get: function() {
        return this.$.a
      },
      set: function(t) {
        this.hsv = S({}, this.hsv, {
          a: t
        })
      }
    }, {
      key: "kelvin",
      get: function() {
        return e.rgbToKelvin(this.rgb)
      },
      set: function(t) {
        this.rgb = e.kelvinToRgb(t)
      }
    }, {
      key: "red",
      get: function() {
        var t = this.rgb;
        return t.r
      },
      set: function(t) {
        this.rgb = S({}, this.rgb, {
          r: t
        })
      }
    }, {
      key: "green",
      get: function() {
        var t = this.rgb;
        return t.g
      },
      set: function(t) {
        this.rgb = S({}, this.rgb, {
          g: t
        })
      }
    }, {
      key: "blue",
      get: function() {
        var t = this.rgb;
        return t.b
      },
      set: function(t) {
        this.rgb = S({}, this.rgb, {
          b: t
        })
      }
    }, {
      key: "rgb",
      get: function() {
        var t = e.hsvToRgb(this.$),
          i = t.r,
          o = t.g,
          a = t.b;
        return {
          r: j(i),
          g: j(o),
          b: j(a)
        }
      },
      set: function(t) {
        this.hsv = S({}, e.rgbToHsv(t), {
          a: t.a === void 0 ? 1 : t.a
        })
      }
    }, {
      key: "rgba",
      get: function() {
        return S({}, this.rgb, {
          a: this.alpha
        })
      },
      set: function(t) {
        this.rgb = t
      }
    }, {
      key: "hsl",
      get: function() {
        var t = e.hsvToHsl(this.$),
          i = t.h,
          o = t.s,
          a = t.l;
        return {
          h: j(i),
          s: j(o),
          l: j(a)
        }
      },
      set: function(t) {
        this.hsv = S({}, e.hslToHsv(t), {
          a: t.a === void 0 ? 1 : t.a
        })
      }
    }, {
      key: "hsla",
      get: function() {
        return S({}, this.hsl, {
          a: this.alpha
        })
      },
      set: function(t) {
        this.hsl = t
      }
    }, {
      key: "rgbString",
      get: function() {
        var t = this.rgb;
        return "rgb(" + t.r + ", " + t.g + ", " + t.b + ")"
      },
      set: function(t) {
        var i, o, a, s, c = 1;
        if ((i = Tt.exec(t)) ? (o = w(i[1], 255), a = w(i[2], 255), s = w(i[3], 255)) : (i = $t.exec(t)) && (o = w(i[1], 255), a = w(i[2], 255), s = w(i[3], 255), c = w(i[4], 1)), i) this.rgb = {
          r: o,
          g: a,
          b: s,
          a: c
        };
        else throw new Error("Invalid rgb string")
      }
    }, {
      key: "rgbaString",
      get: function() {
        var t = this.rgba;
        return "rgba(" + t.r + ", " + t.g + ", " + t.b + ", " + t.a + ")"
      },
      set: function(t) {
        this.rgbString = t
      }
    }, {
      key: "hexString",
      get: function() {
        var t = this.rgb;
        return "#" + $(t.r) + $(t.g) + $(t.b)
      },
      set: function(t) {
        var i, o, a, s, c = 255;
        if ((i = Mt.exec(t)) ? (o = k(i[1]) * 17, a = k(i[2]) * 17, s = k(i[3]) * 17) : (i = Dt.exec(t)) ? (o = k(i[1]) * 17, a = k(i[2]) * 17, s = k(i[3]) * 17, c = k(i[4]) * 17) : (i = Ot.exec(t)) ? (o = k(i[1]), a = k(i[2]), s = k(i[3])) : (i = Lt.exec(t)) && (o = k(i[1]), a = k(i[2]), s = k(i[3]), c = k(i[4])), i) this.rgb = {
          r: o,
          g: a,
          b: s,
          a: c / 255
        };
        else throw new Error("Invalid hex string")
      }
    }, {
      key: "hex8String",
      get: function() {
        var t = this.rgba;
        return "#" + $(t.r) + $(t.g) + $(t.b) + $(F(t.a * 255))
      },
      set: function(t) {
        this.hexString = t
      }
    }, {
      key: "hslString",
      get: function() {
        var t = this.hsl;
        return "hsl(" + t.h + ", " + t.s + "%, " + t.l + "%)"
      },
      set: function(t) {
        var i, o, a, s, c = 1;
        if ((i = Ht.exec(t)) ? (o = w(i[1], 360), a = w(i[2], 100), s = w(i[3], 100)) : (i = Nt.exec(t)) && (o = w(i[1], 360), a = w(i[2], 100), s = w(i[3], 100), c = w(i[4], 1)), i) this.hsl = {
          h: o,
          s: a,
          l: s,
          a: c
        };
        else throw new Error("Invalid hsl string")
      }
    }, {
      key: "hslaString",
      get: function() {
        var t = this.hsla;
        return "hsla(" + t.h + ", " + t.s + "%, " + t.l + "%, " + t.a + ")"
      },
      set: function(t) {
        this.hslString = t
      }
    }]), e
  }(),
  Wt = {
    sliderShape: "bar",
    sliderType: "value",
    minTemperature: 2200,
    maxTemperature: 11e3
  };

function ge(e) {
  var r, n = e.width,
    t = e.sliderSize,
    i = e.borderWidth,
    o = e.handleRadius,
    a = e.padding,
    s = e.sliderShape,
    c = e.layoutDirection === "horizontal";
  return t = (r = t) != null ? r : a * 2 + o * 2, s === "circle" ? {
    handleStart: e.padding + e.handleRadius,
    handleRange: n - a * 2 - o * 2,
    width: n,
    height: n,
    cx: n / 2,
    cy: n / 2,
    radius: n / 2 - i / 2
  } : {
    handleStart: t / 2,
    handleRange: n - t,
    radius: t / 2,
    x: 0,
    y: 0,
    width: c ? t : n,
    height: c ? n : t
  }
}

function zt(e, r) {
  var n = r.hsva,
    t = r.rgb;
  switch (e.sliderType) {
    case "red":
      return t.r / 2.55;
    case "green":
      return t.g / 2.55;
    case "blue":
      return t.b / 2.55;
    case "alpha":
      return n.a * 100;
    case "kelvin":
      var i = e.minTemperature,
        o = e.maxTemperature,
        a = o - i,
        s = (r.kelvin - i) / a * 100;
      return Math.max(0, Math.min(s, 100));
    case "hue":
      return n.h /= 3.6;
    case "saturation":
      return n.s;
    case "value":
    default:
      return n.v
  }
}

function Ut(e, r, n) {
  var t = ge(e),
    i = t.handleRange,
    o = t.handleStart,
    a;
  e.layoutDirection === "horizontal" ? a = -1 * n + i + o : a = r - o, a = Math.max(Math.min(a, i), 0);
  var s = Math.round(100 / i * a);
  switch (e.sliderType) {
    case "kelvin":
      var c = e.minTemperature,
        u = e.maxTemperature,
        h = u - c;
      return c + h * (s / 100);
    case "alpha":
      return s / 100;
    case "hue":
      return s * 3.6;
    case "red":
    case "blue":
    case "green":
      return s * 2.55;
    default:
      return s
  }
}

function Ft(e, r) {
  var n = ge(e),
    t = n.width,
    i = n.height,
    o = n.handleRange,
    a = n.handleStart,
    s = e.layoutDirection === "horizontal",
    c = zt(e, r),
    u = s ? t / 2 : i / 2,
    h = a + c / 100 * o;
  return s && (h = -1 * h + o + a * 2), {
    x: s ? u : h,
    y: s ? h : u
  }
}

function Gt(e, r) {
  var n = r.hsv,
    t = r.rgb;
  switch (e.sliderType) {
    case "red":
      return [
        [0, "rgb(0," + t.g + "," + t.b + ")"],
        [100, "rgb(255," + t.g + "," + t.b + ")"]
      ];
    case "green":
      return [
        [0, "rgb(" + t.r + ",0," + t.b + ")"],
        [100, "rgb(" + t.r + ",255," + t.b + ")"]
      ];
    case "blue":
      return [
        [0, "rgb(" + t.r + "," + t.g + ",0)"],
        [100, "rgb(" + t.r + "," + t.g + ",255)"]
      ];
    case "alpha":
      return [
        [0, "rgba(" + t.r + "," + t.g + "," + t.b + ",0)"],
        [100, "rgb(" + t.r + "," + t.g + "," + t.b + ")"]
      ];
    case "kelvin":
      for (var i = [], o = e.minTemperature, a = e.maxTemperature, s = 8, c = a - o, u = o, h = 0; u < a; u += c / s, h += 1) {
        var l = W.kelvinToRgb(u),
          f = l.r,
          d = l.g,
          b = l.b;
        i.push([100 / s * h, "rgb(" + f + "," + d + "," + b + ")"])
      }
      return i;
    case "hue":
      return [
        [0, "#f00"],
        [16.666, "#ff0"],
        [33.333, "#0f0"],
        [50, "#0ff"],
        [66.666, "#00f"],
        [83.333, "#f0f"],
        [100, "#f00"]
      ];
    case "saturation":
      var _ = W.hsvToHsl({
          h: n.h,
          s: 0,
          v: n.v
        }),
        v = W.hsvToHsl({
          h: n.h,
          s: 100,
          v: n.v
        });
      return [
        [0, "hsl(" + _.h + "," + _.s + "%," + _.l + "%)"],
        [100, "hsl(" + v.h + "," + v.s + "%," + v.l + "%)"]
      ];
    case "value":
    default:
      var y = W.hsvToHsl({
        h: n.h,
        s: n.s,
        v: 100
      });
      return [
        [0, "#000"],
        [100, "hsl(" + y.h + "," + y.s + "%," + y.l + "%)"]
      ]
  }
}
var Ue = Math.PI * 2,
  Xt = function(r, n) {
    return (r % n + n) % n
  },
  Fe = function(r, n) {
    return Math.sqrt(r * r + n * n)
  };

function Ge(e) {
  return e.width / 2 - e.padding - e.handleRadius - e.borderWidth
}

function Vt(e, r, n) {
  var t = te(e),
    i = t.cx,
    o = t.cy,
    a = e.width / 2;
  return Fe(i - r, o - n) < a
}

function te(e) {
  var r = e.width / 2;
  return {
    width: e.width,
    radius: r - e.borderWidth,
    cx: r,
    cy: r
  }
}

function Xe(e, r, n) {
  var t = e.wheelAngle,
    i = e.wheelDirection;
  return n && i === "clockwise" ? r = t + r : i === "clockwise" ? r = 360 - t + r : n && i === "anticlockwise" ? r = t + 180 - r : i === "anticlockwise" && (r = t - r), Xt(r, 360)
}

function Kt(e, r) {
  var n = r.hsv,
    t = te(e),
    i = t.cx,
    o = t.cy,
    a = Ge(e),
    s = (180 + Xe(e, n.h, !0)) * (Ue / 360),
    c = n.s / 100 * a,
    u = e.wheelDirection === "clockwise" ? -1 : 1;
  return {
    x: i + c * Math.cos(s) * u,
    y: o + c * Math.sin(s) * u
  }
}

function Ie(e, r, n) {
  var t = te(e),
    i = t.cx,
    o = t.cy,
    a = Ge(e);
  r = i - r, n = o - n;
  var s = Xe(e, Math.atan2(-n, -r) * (360 / Ue)),
    c = Math.min(Fe(r, n), a);
  return {
    h: Math.round(s),
    s: Math.round(100 / a * c)
  }
}

function _e(e) {
  var r = e.width,
    n = e.boxHeight,
    t = e.padding,
    i = e.handleRadius;
  return {
    width: r,
    height: n != null ? n : r,
    radius: t + i
  }
}

function Re(e, r, n) {
  var t = _e(e),
    i = t.width,
    o = t.height,
    a = t.radius,
    s = a,
    c = i - a * 2,
    u = o - a * 2,
    h = (r - s) / c * 100,
    l = (n - s) / u * 100;
  return {
    s: Math.max(0, Math.min(h, 100)),
    v: Math.max(0, Math.min(100 - l, 100))
  }
}

function qt(e, r) {
  var n = _e(e),
    t = n.width,
    i = n.height,
    o = n.radius,
    a = r.hsv,
    s = o,
    c = t - o * 2,
    u = i - o * 2;
  return {
    x: s + a.s / 100 * c,
    y: s + (u - a.v / 100 * u)
  }
}

function Yt(e, r) {
  var n = r.hue;
  return [
    [
      [0, "#fff"],
      [100, "hsl(" + n + ",100%,50%)"]
    ],
    [
      [0, "rgba(0,0,0,0)"],
      [100, "#000"]
    ]
  ]
}
var oe;

function Zt(e) {
  oe || (oe = document.getElementsByTagName("base"));
  var r = window.navigator.userAgent,
    n = /^((?!chrome|android).)*safari/i.test(r),
    t = /iPhone|iPod|iPad/i.test(r),
    i = window.location;
  return (n || t) && oe.length > 0 ? i.protocol + "//" + i.host + i.pathname + i.search + e : e
}

function Ve(e, r, n, t) {
  for (var i = 0; i < t.length; i++) {
    var o = t[i].x - r,
      a = t[i].y - n,
      s = Math.sqrt(o * o + a * a);
    if (s < e.handleRadius) return i
  }
  return null
}

function be(e) {
  return {
    boxSizing: "border-box",
    border: e.borderWidth + "px solid " + e.borderColor
  }
}

function ce(e, r, n) {
  return e + "-gradient(" + r + ", " + n.map(function(t) {
    var i = t[0],
      o = t[1];
    return o + " " + i + "%"
  }).join(",") + ")"
}

function x(e) {
  return typeof e == "string" ? e : e + "px"
}
var Jt = {
    width: 300,
    height: 300,
    color: "#fff",
    colors: [],
    padding: 6,
    layoutDirection: "vertical",
    borderColor: "#fff",
    borderWidth: 0,
    handleRadius: 8,
    activeHandleRadius: null,
    handleSvg: null,
    handleProps: {
      x: 0,
      y: 0
    },
    wheelLightness: !0,
    wheelAngle: 0,
    wheelDirection: "anticlockwise",
    sliderSize: null,
    sliderMargin: 12,
    boxHeight: null
  },
  Pe = ["mousemove", "touchmove", "mouseup", "touchend"],
  re = function(e) {
    function r(n) {
      e.call(this, n), this.uid = (Math.random() + 1).toString(36).substring(5)
    }
    return e && (r.__proto__ = e), r.prototype = Object.create(e && e.prototype), r.prototype.constructor = r, r.prototype.render = function(t) {
      var i = this.handleEvent.bind(this),
        o = {
          onMouseDown: i,
          ontouchstart: i
        },
        a = t.layoutDirection === "horizontal",
        s = t.margin === null ? t.sliderMargin : t.margin,
        c = {
          overflow: "visible",
          display: a ? "inline-block" : "block"
        };
      return t.index > 0 && (c[a ? "marginLeft" : "marginTop"] = s), m(Q, null, t.children(this.uid, o, c))
    }, r.prototype.handleEvent = function(t) {
      var i = this,
        o = this.props.onInput,
        a = this.base.getBoundingClientRect();
      t.preventDefault();
      var s = t.touches ? t.changedTouches[0] : t,
        c = s.clientX - a.left,
        u = s.clientY - a.top;
      switch (t.type) {
        case "mousedown":
        case "touchstart":
          var h = o(c, u, 0);
          h !== !1 && Pe.forEach(function(l) {
            document.addEventListener(l, i, {
              passive: !1
            })
          });
          break;
        case "mousemove":
        case "touchmove":
          o(c, u, 1);
          break;
        case "mouseup":
        case "touchend":
          o(c, u, 2), Pe.forEach(function(l) {
            document.removeEventListener(l, i, {
              passive: !1
            })
          });
          break
      }
    }, r
  }(z);

function O(e) {
  var r = e.r,
    n = e.url,
    t = r,
    i = r;
  return m("svg", {
    className: "IroHandle IroHandle--" + e.index + " " + (e.isActive ? "IroHandle--isActive" : ""),
    style: {
      "-webkit-tap-highlight-color": "rgba(0, 0, 0, 0);",
      transform: "translate(" + x(e.x) + ", " + x(e.y) + ")",
      willChange: "transform",
      top: x(-r),
      left: x(-r),
      width: x(r * 2),
      height: x(r * 2),
      position: "absolute",
      overflow: "visible"
    }
  }, n && m("use", Object.assign({
    xlinkHref: Zt(n)
  }, e.props)), !n && m("circle", {
    cx: t,
    cy: i,
    r,
    fill: "none",
    "stroke-width": 2,
    stroke: "#000"
  }), !n && m("circle", {
    cx: t,
    cy: i,
    r: r - 2,
    fill: e.fill,
    "stroke-width": 2,
    stroke: "#fff"
  }))
}
O.defaultProps = {
  fill: "none",
  x: 0,
  y: 0,
  r: 8,
  url: null,
  props: {
    x: 0,
    y: 0
  }
};

function J(e) {
  var r = e.activeIndex,
    n = r !== void 0 && r < e.colors.length ? e.colors[r] : e.color,
    t = ge(e),
    i = t.width,
    o = t.height,
    a = t.radius,
    s = Ft(e, n),
    c = Gt(e, n);

  function u(h, l, f) {
    var d = Ut(e, h, l);
    e.parent.inputActive = !0, n[e.sliderType] = d, e.onInput(f, e.id)
  }
  return m(re, Object.assign({}, e, {
    onInput: u
  }), function(h, l, f) {
    return m("div", Object.assign({}, l, {
      className: "IroSlider",
      style: Object.assign({}, {
        position: "relative",
        width: x(i),
        height: x(o),
        borderRadius: x(a),
        background: "conic-gradient(#ccc 25%, #fff 0 50%, #ccc 0 75%, #fff 0)",
        backgroundSize: "8px 8px"
      }, f)
    }), m("div", {
      className: "IroSliderGradient",
      style: Object.assign({}, {
        position: "absolute",
        top: 0,
        left: 0,
        width: "100%",
        height: "100%",
        borderRadius: x(a),
        background: ce("linear", e.layoutDirection === "horizontal" ? "to top" : "to right", c)
      }, be(e))
    }), m(O, {
      isActive: !0,
      index: n.index,
      r: e.handleRadius,
      url: e.handleSvg,
      props: e.handleProps,
      x: s.x,
      y: s.y
    }))
  })
}
J.defaultProps = Object.assign({}, Wt);

function Qt(e) {
  var r = _e(e),
    n = r.width,
    t = r.height,
    i = r.radius,
    o = e.colors,
    a = e.parent,
    s = e.activeIndex,
    c = s !== void 0 && s < e.colors.length ? e.colors[s] : e.color,
    u = Yt(e, c),
    h = o.map(function(f) {
      return qt(e, f)
    });

  function l(f, d, b) {
    if (b === 0) {
      var _ = Ve(e, f, d, h);
      _ !== null ? a.setActiveColor(_) : (a.inputActive = !0, c.hsv = Re(e, f, d), e.onInput(b, e.id))
    } else b === 1 && (a.inputActive = !0, c.hsv = Re(e, f, d));
    e.onInput(b, e.id)
  }
  return m(re, Object.assign({}, e, {
    onInput: l
  }), function(f, d, b) {
    return m("div", Object.assign({}, d, {
      className: "IroBox",
      style: Object.assign({}, {
        width: x(n),
        height: x(t),
        position: "relative"
      }, b)
    }), m("div", {
      className: "IroBox",
      style: Object.assign({}, {
        width: "100%",
        height: "100%",
        borderRadius: x(i)
      }, be(e), {
        background: ce("linear", "to bottom", u[1]) + "," + ce("linear", "to right", u[0])
      })
    }), o.filter(function(_) {
      return _ !== c
    }).map(function(_) {
      return m(O, {
        isActive: !1,
        index: _.index,
        fill: _.hslString,
        r: e.handleRadius,
        url: e.handleSvg,
        props: e.handleProps,
        x: h[_.index].x,
        y: h[_.index].y
      })
    }), m(O, {
      isActive: !0,
      index: c.index,
      fill: c.hslString,
      r: e.activeHandleRadius || e.handleRadius,
      url: e.handleSvg,
      props: e.handleProps,
      x: h[c.index].x,
      y: h[c.index].y
    }))
  })
}
var er = "conic-gradient(red, yellow, lime, aqua, blue, magenta, red)",
  tr = "conic-gradient(red, magenta, blue, aqua, lime, yellow, red)";

function Ke(e) {
  var r = te(e),
    n = r.width,
    t = e.colors;
  e.borderWidth;
  var i = e.parent,
    o = e.color,
    a = o.hsv,
    s = t.map(function(h) {
      return Kt(e, h)
    }),
    c = {
      position: "absolute",
      top: 0,
      left: 0,
      width: "100%",
      height: "100%",
      borderRadius: "50%",
      boxSizing: "border-box"
    };

  function u(h, l, f) {
    if (f === 0) {
      if (!Vt(e, h, l)) return !1;
      var d = Ve(e, h, l, s);
      d !== null ? i.setActiveColor(d) : (i.inputActive = !0, o.hsv = Ie(e, h, l), e.onInput(f, e.id))
    } else f === 1 && (i.inputActive = !0, o.hsv = Ie(e, h, l));
    e.onInput(f, e.id)
  }
  return m(re, Object.assign({}, e, {
    onInput: u
  }), function(h, l, f) {
    return m("div", Object.assign({}, l, {
      className: "IroWheel",
      style: Object.assign({}, {
        width: x(n),
        height: x(n),
        position: "relative"
      }, f)
    }), m("div", {
      className: "IroWheelHue",
      style: Object.assign({}, c, {
        transform: "rotateZ(" + (e.wheelAngle + 90) + "deg)",
        background: e.wheelDirection === "clockwise" ? er : tr
      })
    }), m("div", {
      className: "IroWheelSaturation",
      style: Object.assign({}, c, {
        background: "radial-gradient(circle closest-side, #fff, transparent)"
      })
    }), e.wheelLightness && m("div", {
      className: "IroWheelLightness",
      style: Object.assign({}, c, {
        background: "#000",
        opacity: 1 - a.v / 100
      })
    }), m("div", {
      className: "IroWheelBorder",
      style: Object.assign({}, c, be(e))
    }), t.filter(function(d) {
      return d !== o
    }).map(function(d) {
      return m(O, {
        isActive: !1,
        index: d.index,
        fill: d.hslString,
        r: e.handleRadius,
        url: e.handleSvg,
        props: e.handleProps,
        x: s[d.index].x,
        y: s[d.index].y
      })
    }), m(O, {
      isActive: !0,
      index: o.index,
      fill: o.hslString,
      r: e.activeHandleRadius || e.handleRadius,
      url: e.handleSvg,
      props: e.handleProps,
      x: s[o.index].x,
      y: s[o.index].y
    }))
  })
}

function rr(e) {
  var r = function(n, t) {
    var i, o = document.createElement("div");
    Ct(m(e, Object.assign({}, {
      ref: function(s) {
        return i = s
      }
    }, t)), o);

    function a() {
      var s = n instanceof Element ? n : document.querySelector(n);
      s.appendChild(i.base), i.onMount(s)
    }
    return document.readyState !== "loading" ? a() : document.addEventListener("DOMContentLoaded", a), i
  };
  return r.prototype = e.prototype, Object.assign(r, e), r.__component = e, r
}
var qe = function(e) {
  function r(n) {
    var t = this;
    e.call(this, n), this.colors = [], this.inputActive = !1, this.events = {}, this.activeEvents = {}, this.deferredEvents = {}, this.id = n.id;
    var i = n.colors.length > 0 ? n.colors : [n.color];
    i.forEach(function(o) {
      return t.addColor(o)
    }), this.setActiveColor(0), this.state = Object.assign({}, n, {
      color: this.color,
      colors: this.colors,
      layout: n.layout
    })
  }
  return e && (r.__proto__ = e), r.prototype = Object.create(e && e.prototype), r.prototype.constructor = r, r.prototype.addColor = function(t, i) {
    i === void 0 && (i = this.colors.length);
    var o = new W(t, this.onColorChange.bind(this));
    this.colors.splice(i, 0, o), this.colors.forEach(function(a, s) {
      return a.index = s
    }), this.state && this.setState({
      colors: this.colors
    }), this.deferredEmit("color:init", o)
  }, r.prototype.removeColor = function(t) {
    var i = this.colors.splice(t, 1)[0];
    i.unbind(), this.colors.forEach(function(o, a) {
      return o.index = a
    }), this.state && this.setState({
      colors: this.colors
    }), i.index === this.color.index && this.setActiveColor(0), this.emit("color:remove", i)
  }, r.prototype.setActiveColor = function(t) {
    this.color = this.colors[t], this.state && this.setState({
      color: this.color
    }), this.emit("color:setActive", this.color)
  }, r.prototype.setColors = function(t, i) {
    var o = this;
    i === void 0 && (i = 0), this.colors.forEach(function(a) {
      return a.unbind()
    }), this.colors = [], t.forEach(function(a) {
      return o.addColor(a)
    }), this.setActiveColor(i), this.emit("color:setAll", this.colors)
  }, r.prototype.on = function(t, i) {
    var o = this,
      a = this.events;
    (Array.isArray(t) ? t : [t]).forEach(function(s) {
      (a[s] || (a[s] = [])).push(i), o.deferredEvents[s] && (o.deferredEvents[s].forEach(function(c) {
        i.apply(null, c)
      }), o.deferredEvents[s] = [])
    })
  }, r.prototype.off = function(t, i) {
    var o = this;
    (Array.isArray(t) ? t : [t]).forEach(function(a) {
      var s = o.events[a];
      s && s.splice(s.indexOf(i), 1)
    })
  }, r.prototype.emit = function(t) {
    for (var i = this, o = [], a = arguments.length - 1; a-- > 0;) o[a] = arguments[a + 1];
    var s = this.activeEvents,
      c = s.hasOwnProperty(t) ? s[t] : !1;
    if (!c) {
      s[t] = !0;
      var u = this.events[t] || [];
      u.forEach(function(h) {
        return h.apply(i, o)
      }), s[t] = !1
    }
  }, r.prototype.deferredEmit = function(t) {
    for (var i, o = [], a = arguments.length - 1; a-- > 0;) o[a] = arguments[a + 1];
    var s = this.deferredEvents;
    (i = this).emit.apply(i, [t].concat(o)), (s[t] || (s[t] = [])).push(o)
  }, r.prototype.setOptions = function(t) {
    this.setState(t)
  }, r.prototype.resize = function(t) {
    this.setOptions({
      width: t
    })
  }, r.prototype.reset = function() {
    this.colors.forEach(function(t) {
      return t.reset()
    }), this.setState({
      colors: this.colors
    })
  }, r.prototype.onMount = function(t) {
    this.el = t, this.deferredEmit("mount", this)
  }, r.prototype.onColorChange = function(t, i) {
    this.setState({
      color: this.color
    }), this.inputActive && (this.inputActive = !1, this.emit("input:change", t, i)), this.emit("color:change", t, i)
  }, r.prototype.emitInputEvent = function(t, i) {
    t === 0 ? this.emit("input:start", this.color, i) : t === 1 ? this.emit("input:move", this.color, i) : t === 2 && this.emit("input:end", this.color, i)
  }, r.prototype.render = function(t, i) {
    var o = this,
      a = i.layout;
    if (!Array.isArray(a)) {
      switch (a) {
        default:
          a = [{
            component: Ke
          }, {
            component: J
          }]
      }
      i.transparency && a.push({
        component: J,
        options: {
          sliderType: "alpha"
        }
      })
    }
    return m("div", {
      class: "IroColorPicker",
      id: i.id,
      style: {
        display: i.display
      }
    }, a.map(function(s, c) {
      var u = s.component,
        h = s.options;
      return m(u, Object.assign({}, i, h, {
        ref: void 0,
        onInput: o.emitInputEvent.bind(o),
        parent: o,
        index: c
      }))
    }))
  }, r
}(z);
qe.defaultProps = Object.assign({}, Jt, {
  colors: [],
  display: "block",
  id: null,
  layout: "default",
  margin: null
});
var nr = rr(qe),
  he;
(function(e) {
  e.version = "5.5.2", e.Color = W, e.ColorPicker = nr,
    function(r) {
      r.h = m, r.ComponentBase = re, r.Handle = O, r.Slider = J, r.Wheel = Ke, r.Box = Qt
    }(e.ui || (e.ui = {}))
})(he || (he = {}));
var Ae = he;
const ir = {
    __name: "ColorPicker",
    props: {
      color: {
        type: String,
        default: "#fff"
      }
    },
    emits: ["update:color"],
    setup(e, {
      emit: r
    }) {
      const n = e,
        t = r,
        i = D(null);
      let o = null;
      return Te(() => {
        o = new Ae.ColorPicker(i.value, {
          width: 160,
          color: n.color,
          wheelLightness: !1,
          layout: [{
            component: Ae.ui.Wheel,
            options: {
              padding: 0,
              handleRadius: 12
            }
          }]
        }), o.on("color:change", a => {
          t("update:color", a.hexString)
        })
      }), st(() => {
        o && (o.off("color:change"), o = null)
      }), ue(() => n.color, a => {
        o && a !== o.color.hexString && (o.color.hexString = a)
      }), (a, s) => (K(), q("div", {
        ref_key: "colorPickerContainer",
        ref: i,
        class: "color-picker"
      }, null, 512))
    }
  },
  or = $e(ir, [
    ["__scopeId", "data-v-9a971cf7"]
  ]),
  ar = {
    class: "box-image"
  },
  sr = {
    class: "card"
  },
  lr = {
    class: "selected-color-list"
  },
  cr = ["onClick"],
  hr = {
    class: "content"
  },
  ur = {
    class: "tip"
  },
  dr = {
    class: "text"
  },
  fr = {
    class: "btn"
  },
  vr = {
    __name: "lyrics-color",
    setup(e) {
      const r = ft(),
        n = lt(),
        t = ct(),
        i = D(!1),
        o = D(n.headphoneBox.lyricColor),
        a = D([{
          color: "#17b250"
        }, {
          color: "#f4e76b"
        }, {
          color: "#ed50cb"
        }, {
          color: "#d0e2f4"
        }]),
        s = d => {
          o.value = d
        },
        c = ae(() => ({
          "parent-element": o.value === n.headphoneBox.lyricColor
        })),
        u = () => {
          r.back()
        },
        h = () => {
          i.value = !0
        },
        l = () => {
          n.setHeadphoneBox({
            lyricColor: o.value
          });
          const d = {
            type: "earphoneCaseChange",
            payload: {
              dataBuffer: "",
              type: "lyricColor",
              lyricColor: o.value
            }
          };
          uni.postMessage({
            data: d
          }), i.value = !1
        };
      ue(() => n.headphoneBox.connected, () => {
        n.headphoneBox.connected === 0 && u()
      });
      const f = ae(() => ({
        color: o.value
      }));
      return (d, b) => {
        const _ = vt,
          v = yt,
          y = gt;
        return K(), q("div", {
          class: "page",
          style: X({
            height: "calc(100vh - ".concat(U(t).statusbar, "px)")
          })
        }, [R(_, {
          title: d.$t("earphone.magic.lyrics_color"),
          border: !1,
          "left-arrow": "",
          onClickLeft: u
        }, null, 8, ["title"]), E("div", ar, [R(v, {
          class: "box-img",
          src: U(n).config.is_h6_magic_box ? U(we).headphone_box_h6_m : U(we).headphone_box
        }, null, 8, ["src"]), E("span", {
          class: ke(["lyrics-span", {
            h6: U(n).config.is_h6_magic_box
          }]),
          style: X(f.value)
        }, L(d.$t("earphone.magic.ugreen")), 7)]), E("div", sr, [R(or, {
          color: o.value,
          "onUpdate:color": b[0] || (b[0] = g => o.value = g)
        }, null, 8, ["color"]), E("div", lr, [(K(!0), q(ht, null, ut(a.value, g => (K(), q("div", {
          class: "selected-color-item",
          style: X({
            border: "1px solid ".concat(g.color)
          }),
          onClick: P => s(g.color)
        }, [E("div", {
          class: "selected-color",
          style: X({
            background: g.color
          })
        }, null, 4)], 12, cr))), 256))]), E("div", {
          class: ke(["save", c.value]),
          onClick: h
        }, L(d.$t("earphone.magic.save")), 3)]), R(y, {
          show: i.value,
          "onUpdate:show": b[2] || (b[2] = g => i.value = g),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: dt(() => [E("div", hr, [E("div", ur, L(d.$t("earphone.common.tip")), 1), E("div", dr, L(d.$t("earphone.magic.lyrics_color_change")), 1), E("div", fr, [E("div", {
            class: "cancel btn-cancel",
            onClick: b[1] || (b[1] = g => i.value = !1)
          }, L(d.$t("earphone.common.cancel")), 1), E("div", {
            class: "confirm btn-confirm",
            onClick: l
          }, L(d.$t("earphone.common.OK")), 1)])])]),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  _r = $e(vr, [
    ["__scopeId", "data-v-a5296158"]
  ]);
export {
  _r as
  default
};