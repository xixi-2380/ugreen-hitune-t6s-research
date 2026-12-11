import {
  X as Xe,
  Y as Ue,
  c as Pt,
  e as Q,
  a0 as je,
  a1 as Jt,
  aY as $e,
  a6 as Ve,
  _ as Me,
  ae as Ce,
  g as B,
  h as Ee,
  j as Ge,
  o as V,
  a as F,
  b as k,
  u as lt,
  I as qe,
  f as Fe,
  af as Qe,
  Q as te,
  bp as ee,
  aM as Ke,
  S as Ze,
  ba as Je,
  w as Bt,
  bf as kt,
  F as ae,
  r as ie,
  m as _t,
  t as ut,
  d as dt,
  l as ta,
  q as re,
  n as ea,
  ak as aa,
  s as nt,
  bq as st,
  br as ia,
  bs as oe,
  bt as ne,
  ao as ra,
  P as oa
} from "./index-BoplerB3.js";
import {
  _ as na
} from "./BoxImage-CH9LqlbN.js";
const [sa, At] = Xe("progress"), ha = {
  color: String,
  inactive: Boolean,
  pivotText: String,
  textColor: String,
  showPivot: je,
  pivotColor: String,
  trackColor: String,
  strokeWidth: Jt,
  percentage: {
    type: Jt,
    default: 0,
    validator: i => +i >= 0 && +i <= 100
  }
};
var ca = Ue({
  name: sa,
  props: ha,
  setup(i) {
    const t = Pt(() => i.inactive ? void 0 : i.color),
      a = () => {
        const {
          textColor: e,
          pivotText: n,
          pivotColor: r,
          percentage: o
        } = i, s = n != null ? n : "".concat(o, "%");
        if (i.showPivot && s) {
          const p = {
            color: e,
            left: "".concat(+o, "%"),
            transform: "translate(-".concat(+o, "%,-50%)"),
            background: r || t.value
          };
          return Q("span", {
            style: p,
            class: At("pivot", {
              inactive: i.inactive
            })
          }, [s])
        }
      };
    return () => {
      const {
        trackColor: e,
        percentage: n,
        strokeWidth: r
      } = i, o = {
        background: e,
        height: $e(r)
      }, s = {
        width: "".concat(n, "%"),
        background: t.value
      };
      return Q("div", {
        class: At(),
        style: o
      }, [Q("span", {
        class: At("portion", {
          inactive: i.inactive
        }),
        style: s
      }, null), a()])
    }
  }
});
const la = Ve(ca);
/*!
 * Cropper.js v1.6.2
 * https://fengyuanchen.github.io/cropperjs
 *
 * Copyright 2015-present Chen Fengyuan
 * Released under the MIT license
 *
 * Date: 2024-04-21T07:43:05.335Z
 */
function se(i, t) {
  var a = Object.keys(i);
  if (Object.getOwnPropertySymbols) {
    var e = Object.getOwnPropertySymbols(i);
    t && (e = e.filter(function(n) {
      return Object.getOwnPropertyDescriptor(i, n).enumerable
    })), a.push.apply(a, e)
  }
  return a
}

function _e(i) {
  for (var t = 1; t < arguments.length; t++) {
    var a = arguments[t] != null ? arguments[t] : {};
    t % 2 ? se(Object(a), !0).forEach(function(e) {
      fa(i, e, a[e])
    }) : Object.getOwnPropertyDescriptors ? Object.defineProperties(i, Object.getOwnPropertyDescriptors(a)) : se(Object(a)).forEach(function(e) {
      Object.defineProperty(i, e, Object.getOwnPropertyDescriptor(a, e))
    })
  }
  return i
}

function pa(i, t) {
  if (typeof i != "object" || !i) return i;
  var a = i[Symbol.toPrimitive];
  if (a !== void 0) {
    var e = a.call(i, t || "default");
    if (typeof e != "object") return e;
    throw new TypeError("@@toPrimitive must return a primitive value.")
  }
  return (t === "string" ? String : Number)(i)
}

function Te(i) {
  var t = pa(i, "string");
  return typeof t == "symbol" ? t : t + ""
}

function Wt(i) {
  "@babel/helpers - typeof";
  return Wt = typeof Symbol == "function" && typeof Symbol.iterator == "symbol" ? function(t) {
    return typeof t
  } : function(t) {
    return t && typeof Symbol == "function" && t.constructor === Symbol && t !== Symbol.prototype ? "symbol" : typeof t
  }, Wt(i)
}

function ua(i, t) {
  if (!(i instanceof t)) throw new TypeError("Cannot call a class as a function")
}

function he(i, t) {
  for (var a = 0; a < t.length; a++) {
    var e = t[a];
    e.enumerable = e.enumerable || !1, e.configurable = !0, "value" in e && (e.writable = !0), Object.defineProperty(i, Te(e.key), e)
  }
}

function da(i, t, a) {
  return t && he(i.prototype, t), a && he(i, a), Object.defineProperty(i, "prototype", {
    writable: !1
  }), i
}

function fa(i, t, a) {
  return t = Te(t), t in i ? Object.defineProperty(i, t, {
    value: a,
    enumerable: !0,
    configurable: !0,
    writable: !0
  }) : i[t] = a, i
}

function Oe(i) {
  return ga(i) || ma(i) || va(i) || wa()
}

function ga(i) {
  if (Array.isArray(i)) return zt(i)
}

function ma(i) {
  if (typeof Symbol < "u" && i[Symbol.iterator] != null || i["@@iterator"] != null) return Array.from(i)
}

function va(i, t) {
  if (i) {
    if (typeof i == "string") return zt(i, t);
    var a = Object.prototype.toString.call(i).slice(8, -1);
    if (a === "Object" && i.constructor && (a = i.constructor.name), a === "Map" || a === "Set") return Array.from(i);
    if (a === "Arguments" || /^(?:Ui|I)nt(?:8|16|32)(?:Clamped)?Array$/.test(a)) return zt(i, t)
  }
}

function zt(i, t) {
  (t == null || t > i.length) && (t = i.length);
  for (var a = 0, e = new Array(t); a < t; a++) e[a] = i[a];
  return e
}

function wa() {
  throw new TypeError("Invalid attempt to spread non-iterable instance.\nIn order to be iterable, non-array objects must have a [Symbol.iterator]() method.")
}
var Nt = typeof window < "u" && typeof window.document < "u",
  Z = Nt ? window : {},
  qt = Nt && Z.document.documentElement ? "ontouchstart" in Z.document.documentElement : !1,
  Ft = Nt ? "PointerEvent" in Z : !1,
  M = "cropper",
  Qt = "all",
  Ie = "crop",
  Ne = "move",
  Se = "zoom",
  ht = "e",
  ct = "w",
  ft = "s",
  et = "n",
  bt = "ne",
  yt = "nw",
  xt = "se",
  Dt = "sw",
  Yt = "".concat(M, "-crop"),
  ce = "".concat(M, "-disabled"),
  W = "".concat(M, "-hidden"),
  le = "".concat(M, "-hide"),
  ba = "".concat(M, "-invisible"),
  It = "".concat(M, "-modal"),
  Ht = "".concat(M, "-move"),
  Ct = "".concat(M, "Action"),
  Tt = "".concat(M, "Preview"),
  Kt = "crop",
  Be = "move",
  ke = "none",
  Xt = "crop",
  Ut = "cropend",
  jt = "cropmove",
  $t = "cropstart",
  pe = "dblclick",
  ya = qt ? "touchstart" : "mousedown",
  xa = qt ? "touchmove" : "mousemove",
  Da = qt ? "touchend touchcancel" : "mouseup",
  ue = Ft ? "pointerdown" : ya,
  de = Ft ? "pointermove" : xa,
  fe = Ft ? "pointerup pointercancel" : Da,
  ge = "ready",
  me = "resize",
  ve = "wheel",
  Vt = "zoom",
  we = "image/jpeg",
  Ma = /^e|w|s|n|se|sw|ne|nw|all|crop|move|zoom$/,
  Ca = /^data:/,
  Ea = /^data:image\/jpeg;base64,/,
  _a = /^img|canvas$/i,
  Ae = 200,
  Re = 100,
  be = {
    viewMode: 0,
    dragMode: Kt,
    initialAspectRatio: NaN,
    aspectRatio: NaN,
    data: null,
    preview: "",
    responsive: !0,
    restore: !0,
    checkCrossOrigin: !0,
    checkOrientation: !0,
    modal: !0,
    guides: !0,
    center: !0,
    highlight: !0,
    background: !0,
    autoCrop: !0,
    autoCropArea: .8,
    movable: !0,
    rotatable: !0,
    scalable: !0,
    zoomable: !0,
    zoomOnTouch: !0,
    zoomOnWheel: !0,
    wheelZoomRatio: .1,
    cropBoxMovable: !0,
    cropBoxResizable: !0,
    toggleDragModeOnDblclick: !0,
    minCanvasWidth: 0,
    minCanvasHeight: 0,
    minCropBoxWidth: 0,
    minCropBoxHeight: 0,
    minContainerWidth: Ae,
    minContainerHeight: Re,
    ready: null,
    cropstart: null,
    cropmove: null,
    cropend: null,
    crop: null,
    zoom: null
  },
  Ta = '<div class="cropper-container" touch-action="none"><div class="cropper-wrap-box"><div class="cropper-canvas"></div></div><div class="cropper-drag-box"></div><div class="cropper-crop-box"><span class="cropper-view-box"></span><span class="cropper-dashed dashed-h"></span><span class="cropper-dashed dashed-v"></span><span class="cropper-center"></span><span class="cropper-face"></span><span class="cropper-line line-e" data-cropper-action="e"></span><span class="cropper-line line-n" data-cropper-action="n"></span><span class="cropper-line line-w" data-cropper-action="w"></span><span class="cropper-line line-s" data-cropper-action="s"></span><span class="cropper-point point-e" data-cropper-action="e"></span><span class="cropper-point point-n" data-cropper-action="n"></span><span class="cropper-point point-w" data-cropper-action="w"></span><span class="cropper-point point-s" data-cropper-action="s"></span><span class="cropper-point point-ne" data-cropper-action="ne"></span><span class="cropper-point point-nw" data-cropper-action="nw"></span><span class="cropper-point point-sw" data-cropper-action="sw"></span><span class="cropper-point point-se" data-cropper-action="se"></span></div></div>',
  Oa = Number.isNaN || Z.isNaN;

function v(i) {
  return typeof i == "number" && !Oa(i)
}
var ye = function(t) {
  return t > 0 && t < 1 / 0
};

function Rt(i) {
  return typeof i > "u"
}

function pt(i) {
  return Wt(i) === "object" && i !== null
}
var Ia = Object.prototype.hasOwnProperty;

function gt(i) {
  if (!pt(i)) return !1;
  try {
    var t = i.constructor,
      a = t.prototype;
    return t && a && Ia.call(a, "isPrototypeOf")
  } catch (e) {
    return !1
  }
}

function P(i) {
  return typeof i == "function"
}
var Na = Array.prototype.slice;

function Le(i) {
  return Array.from ? Array.from(i) : Na.call(i)
}

function O(i, t) {
  return i && P(t) && (Array.isArray(i) || v(i.length) ? Le(i).forEach(function(a, e) {
    t.call(i, a, e, i)
  }) : pt(i) && Object.keys(i).forEach(function(a) {
    t.call(i, i[a], a, i)
  })), i
}
var C = Object.assign || function(t) {
    for (var a = arguments.length, e = new Array(a > 1 ? a - 1 : 0), n = 1; n < a; n++) e[n - 1] = arguments[n];
    return pt(t) && e.length > 0 && e.forEach(function(r) {
      pt(r) && Object.keys(r).forEach(function(o) {
        t[o] = r[o]
      })
    }), t
  },
  Sa = /\.\d*(?:0|9){12}\d*$/;

function vt(i) {
  var t = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : 1e11;
  return Sa.test(i) ? Math.round(i * t) / t : i
}
var Ba = /^width|height|left|top|marginLeft|marginTop$/;

function at(i, t) {
  var a = i.style;
  O(t, function(e, n) {
    Ba.test(n) && v(e) && (e = "".concat(e, "px")), a[n] = e
  })
}

function ka(i, t) {
  return i.classList ? i.classList.contains(t) : i.className.indexOf(t) > -1
}

function I(i, t) {
  if (t) {
    if (v(i.length)) {
      O(i, function(e) {
        I(e, t)
      });
      return
    }
    if (i.classList) {
      i.classList.add(t);
      return
    }
    var a = i.className.trim();
    a ? a.indexOf(t) < 0 && (i.className = "".concat(a, " ").concat(t)) : i.className = t
  }
}

function K(i, t) {
  if (t) {
    if (v(i.length)) {
      O(i, function(a) {
        K(a, t)
      });
      return
    }
    if (i.classList) {
      i.classList.remove(t);
      return
    }
    i.className.indexOf(t) >= 0 && (i.className = i.className.replace(t, ""))
  }
}

function mt(i, t, a) {
  if (t) {
    if (v(i.length)) {
      O(i, function(e) {
        mt(e, t, a)
      });
      return
    }
    a ? I(i, t) : K(i, t)
  }
}
var Aa = /([a-z\d])([A-Z])/g;

function Zt(i) {
  return i.replace(Aa, "$1-$2").toLowerCase()
}

function Gt(i, t) {
  return pt(i[t]) ? i[t] : i.dataset ? i.dataset[t] : i.getAttribute("data-".concat(Zt(t)))
}

function Et(i, t, a) {
  pt(a) ? i[t] = a : i.dataset ? i.dataset[t] = a : i.setAttribute("data-".concat(Zt(t)), a)
}

function Ra(i, t) {
  if (pt(i[t])) try {
    delete i[t]
  } catch (a) {
    i[t] = void 0
  } else if (i.dataset) try {
    delete i.dataset[t]
  } catch (a) {
    i.dataset[t] = void 0
  } else i.removeAttribute("data-".concat(Zt(t)))
}
var Pe = /\s\s*/,
  We = function() {
    var i = !1;
    if (Nt) {
      var t = !1,
        a = function() {},
        e = Object.defineProperty({}, "once", {
          get: function() {
            return i = !0, t
          },
          set: function(r) {
            t = r
          }
        });
      Z.addEventListener("test", a, e), Z.removeEventListener("test", a, e)
    }
    return i
  }();

function $(i, t, a) {
  var e = arguments.length > 3 && arguments[3] !== void 0 ? arguments[3] : {},
    n = a;
  t.trim().split(Pe).forEach(function(r) {
    if (!We) {
      var o = i.listeners;
      o && o[r] && o[r][a] && (n = o[r][a], delete o[r][a], Object.keys(o[r]).length === 0 && delete o[r], Object.keys(o).length === 0 && delete i.listeners)
    }
    i.removeEventListener(r, n, e)
  })
}

function X(i, t, a) {
  var e = arguments.length > 3 && arguments[3] !== void 0 ? arguments[3] : {},
    n = a;
  t.trim().split(Pe).forEach(function(r) {
    if (e.once && !We) {
      var o = i.listeners,
        s = o === void 0 ? {} : o;
      n = function() {
        delete s[r][a], i.removeEventListener(r, n, e);
        for (var l = arguments.length, h = new Array(l), c = 0; c < l; c++) h[c] = arguments[c];
        a.apply(i, h)
      }, s[r] || (s[r] = {}), s[r][a] && i.removeEventListener(r, s[r][a], e), s[r][a] = n, i.listeners = s
    }
    i.addEventListener(r, n, e)
  })
}

function wt(i, t, a) {
  var e;
  return P(Event) && P(CustomEvent) ? e = new CustomEvent(t, {
    detail: a,
    bubbles: !0,
    cancelable: !0
  }) : (e = document.createEvent("CustomEvent"), e.initCustomEvent(t, !0, !0, a)), i.dispatchEvent(e)
}

function ze(i) {
  var t = i.getBoundingClientRect();
  return {
    left: t.left + (window.pageXOffset - document.documentElement.clientLeft),
    top: t.top + (window.pageYOffset - document.documentElement.clientTop)
  }
}
var Lt = Z.location,
  La = /^(\w+:)\/\/([^:/?#]*):?(\d*)/i;

function xe(i) {
  var t = i.match(La);
  return t !== null && (t[1] !== Lt.protocol || t[2] !== Lt.hostname || t[3] !== Lt.port)
}

function De(i) {
  var t = "timestamp=".concat(new Date().getTime());
  return i + (i.indexOf("?") === -1 ? "?" : "&") + t
}

function Mt(i) {
  var t = i.rotate,
    a = i.scaleX,
    e = i.scaleY,
    n = i.translateX,
    r = i.translateY,
    o = [];
  v(n) && n !== 0 && o.push("translateX(".concat(n, "px)")), v(r) && r !== 0 && o.push("translateY(".concat(r, "px)")), v(t) && t !== 0 && o.push("rotate(".concat(t, "deg)")), v(a) && a !== 1 && o.push("scaleX(".concat(a, ")")), v(e) && e !== 1 && o.push("scaleY(".concat(e, ")"));
  var s = o.length ? o.join(" ") : "none";
  return {
    WebkitTransform: s,
    msTransform: s,
    transform: s
  }
}

function Pa(i) {
  var t = _e({}, i),
    a = 0;
  return O(i, function(e, n) {
    delete t[n], O(t, function(r) {
      var o = Math.abs(e.startX - r.startX),
        s = Math.abs(e.startY - r.startY),
        p = Math.abs(e.endX - r.endX),
        l = Math.abs(e.endY - r.endY),
        h = Math.sqrt(o * o + s * s),
        c = Math.sqrt(p * p + l * l),
        u = (c - h) / h;
      Math.abs(u) > Math.abs(a) && (a = u)
    })
  }), a
}

function Ot(i, t) {
  var a = i.pageX,
    e = i.pageY,
    n = {
      endX: a,
      endY: e
    };
  return t ? n : _e({
    startX: a,
    startY: e
  }, n)
}

function Wa(i) {
  var t = 0,
    a = 0,
    e = 0;
  return O(i, function(n) {
    var r = n.startX,
      o = n.startY;
    t += r, a += o, e += 1
  }), t /= e, a /= e, {
    pageX: t,
    pageY: a
  }
}

function it(i) {
  var t = i.aspectRatio,
    a = i.height,
    e = i.width,
    n = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : "contain",
    r = ye(e),
    o = ye(a);
  if (r && o) {
    var s = a * t;
    n === "contain" && s > e || n === "cover" && s < e ? a = e / t : e = a * t
  } else r ? a = e / t : o && (e = a * t);
  return {
    width: e,
    height: a
  }
}

function za(i) {
  var t = i.width,
    a = i.height,
    e = i.degree;
  if (e = Math.abs(e) % 180, e === 90) return {
    width: a,
    height: t
  };
  var n = e % 90 * Math.PI / 180,
    r = Math.sin(n),
    o = Math.cos(n),
    s = t * o + a * r,
    p = t * r + a * o;
  return e > 90 ? {
    width: p,
    height: s
  } : {
    width: s,
    height: p
  }
}

function Ya(i, t, a, e) {
  var n = t.aspectRatio,
    r = t.naturalWidth,
    o = t.naturalHeight,
    s = t.rotate,
    p = s === void 0 ? 0 : s,
    l = t.scaleX,
    h = l === void 0 ? 1 : l,
    c = t.scaleY,
    u = c === void 0 ? 1 : c,
    m = a.aspectRatio,
    g = a.naturalWidth,
    x = a.naturalHeight,
    b = e.fillColor,
    w = b === void 0 ? "transparent" : b,
    T = e.imageSmoothingEnabled,
    D = T === void 0 ? !0 : T,
    H = e.imageSmoothingQuality,
    A = H === void 0 ? "low" : H,
    d = e.maxWidth,
    y = d === void 0 ? 1 / 0 : d,
    E = e.maxHeight,
    R = E === void 0 ? 1 / 0 : E,
    U = e.minWidth,
    G = U === void 0 ? 0 : U,
    J = e.minHeight,
    j = J === void 0 ? 0 : J,
    z = document.createElement("canvas"),
    N = z.getContext("2d"),
    q = it({
      aspectRatio: m,
      width: y,
      height: R
    }),
    f = it({
      aspectRatio: m,
      width: G,
      height: j
    }, "cover"),
    _ = Math.min(q.width, Math.max(f.width, g)),
    Y = Math.min(q.height, Math.max(f.height, x)),
    S = it({
      aspectRatio: n,
      width: y,
      height: R
    }),
    tt = it({
      aspectRatio: n,
      width: G,
      height: j
    }, "cover"),
    rt = Math.min(S.width, Math.max(tt.width, r)),
    ot = Math.min(S.height, Math.max(tt.height, o)),
    L = [-rt / 2, -ot / 2, rt, ot];
  return z.width = vt(_), z.height = vt(Y), N.fillStyle = w, N.fillRect(0, 0, _, Y), N.save(), N.translate(_ / 2, Y / 2), N.rotate(p * Math.PI / 180), N.scale(h, u), N.imageSmoothingEnabled = D, N.imageSmoothingQuality = A, N.drawImage.apply(N, [i].concat(Oe(L.map(function(St) {
    return Math.floor(vt(St))
  })))), N.restore(), z
}
var Ye = String.fromCharCode;

function Ha(i, t, a) {
  var e = "";
  a += t;
  for (var n = t; n < a; n += 1) e += Ye(i.getUint8(n));
  return e
}
var Xa = /^data:.*,/;

function Ua(i) {
  var t = i.replace(Xa, ""),
    a = atob(t),
    e = new ArrayBuffer(a.length),
    n = new Uint8Array(e);
  return O(n, function(r, o) {
    n[o] = a.charCodeAt(o)
  }), e
}

function ja(i, t) {
  for (var a = [], e = 8192, n = new Uint8Array(i); n.length > 0;) a.push(Ye.apply(null, Le(n.subarray(0, e)))), n = n.subarray(e);
  return "data:".concat(t, ";base64,").concat(btoa(a.join("")))
}

function $a(i) {
  var t = new DataView(i),
    a;
  try {
    var e, n, r;
    if (t.getUint8(0) === 255 && t.getUint8(1) === 216)
      for (var o = t.byteLength, s = 2; s + 1 < o;) {
        if (t.getUint8(s) === 255 && t.getUint8(s + 1) === 225) {
          n = s;
          break
        }
        s += 1
      }
    if (n) {
      var p = n + 4,
        l = n + 10;
      if (Ha(t, p, 4) === "Exif") {
        var h = t.getUint16(l);
        if (e = h === 18761, (e || h === 19789) && t.getUint16(l + 2, e) === 42) {
          var c = t.getUint32(l + 4, e);
          c >= 8 && (r = l + c)
        }
      }
    }
    if (r) {
      var u = t.getUint16(r, e),
        m, g;
      for (g = 0; g < u; g += 1)
        if (m = r + g * 12 + 2, t.getUint16(m, e) === 274) {
          m += 8, a = t.getUint16(m, e), t.setUint16(m, 1, e);
          break
        }
    }
  } catch (x) {
    a = 1
  }
  return a
}

function Va(i) {
  var t = 0,
    a = 1,
    e = 1;
  switch (i) {
    case 2:
      a = -1;
      break;
    case 3:
      t = -180;
      break;
    case 4:
      e = -1;
      break;
    case 5:
      t = 90, e = -1;
      break;
    case 6:
      t = 90;
      break;
    case 7:
      t = 90, a = -1;
      break;
    case 8:
      t = -90;
      break
  }
  return {
    rotate: t,
    scaleX: a,
    scaleY: e
  }
}
var Ga = {
    render: function() {
      this.initContainer(), this.initCanvas(), this.initCropBox(), this.renderCanvas(), this.cropped && this.renderCropBox()
    },
    initContainer: function() {
      var t = this.element,
        a = this.options,
        e = this.container,
        n = this.cropper,
        r = Number(a.minContainerWidth),
        o = Number(a.minContainerHeight);
      I(n, W), K(t, W);
      var s = {
        width: Math.max(e.offsetWidth, r >= 0 ? r : Ae),
        height: Math.max(e.offsetHeight, o >= 0 ? o : Re)
      };
      this.containerData = s, at(n, {
        width: s.width,
        height: s.height
      }), I(t, W), K(n, W)
    },
    initCanvas: function() {
      var t = this.containerData,
        a = this.imageData,
        e = this.options.viewMode,
        n = Math.abs(a.rotate) % 180 === 90,
        r = n ? a.naturalHeight : a.naturalWidth,
        o = n ? a.naturalWidth : a.naturalHeight,
        s = r / o,
        p = t.width,
        l = t.height;
      t.height * s > t.width ? e === 3 ? p = t.height * s : l = t.width / s : e === 3 ? l = t.width / s : p = t.height * s;
      var h = {
        aspectRatio: s,
        naturalWidth: r,
        naturalHeight: o,
        width: p,
        height: l
      };
      this.canvasData = h, this.limited = e === 1 || e === 2, this.limitCanvas(!0, !0), h.width = Math.min(Math.max(h.width, h.minWidth), h.maxWidth), h.height = Math.min(Math.max(h.height, h.minHeight), h.maxHeight), h.left = (t.width - h.width) / 2, h.top = (t.height - h.height) / 2, h.oldLeft = h.left, h.oldTop = h.top, this.initialCanvasData = C({}, h)
    },
    limitCanvas: function(t, a) {
      var e = this.options,
        n = this.containerData,
        r = this.canvasData,
        o = this.cropBoxData,
        s = e.viewMode,
        p = r.aspectRatio,
        l = this.cropped && o;
      if (t) {
        var h = Number(e.minCanvasWidth) || 0,
          c = Number(e.minCanvasHeight) || 0;
        s > 1 ? (h = Math.max(h, n.width), c = Math.max(c, n.height), s === 3 && (c * p > h ? h = c * p : c = h / p)) : s > 0 && (h ? h = Math.max(h, l ? o.width : 0) : c ? c = Math.max(c, l ? o.height : 0) : l && (h = o.width, c = o.height, c * p > h ? h = c * p : c = h / p));
        var u = it({
          aspectRatio: p,
          width: h,
          height: c
        });
        h = u.width, c = u.height, r.minWidth = h, r.minHeight = c, r.maxWidth = 1 / 0, r.maxHeight = 1 / 0
      }
      if (a)
        if (s > (l ? 0 : 1)) {
          var m = n.width - r.width,
            g = n.height - r.height;
          r.minLeft = Math.min(0, m), r.minTop = Math.min(0, g), r.maxLeft = Math.max(0, m), r.maxTop = Math.max(0, g), l && this.limited && (r.minLeft = Math.min(o.left, o.left + (o.width - r.width)), r.minTop = Math.min(o.top, o.top + (o.height - r.height)), r.maxLeft = o.left, r.maxTop = o.top, s === 2 && (r.width >= n.width && (r.minLeft = Math.min(0, m), r.maxLeft = Math.max(0, m)), r.height >= n.height && (r.minTop = Math.min(0, g), r.maxTop = Math.max(0, g))))
        } else r.minLeft = -r.width, r.minTop = -r.height, r.maxLeft = n.width, r.maxTop = n.height
    },
    renderCanvas: function(t, a) {
      var e = this.canvasData,
        n = this.imageData;
      if (a) {
        var r = za({
            width: n.naturalWidth * Math.abs(n.scaleX || 1),
            height: n.naturalHeight * Math.abs(n.scaleY || 1),
            degree: n.rotate || 0
          }),
          o = r.width,
          s = r.height,
          p = e.width * (o / e.naturalWidth),
          l = e.height * (s / e.naturalHeight);
        e.left -= (p - e.width) / 2, e.top -= (l - e.height) / 2, e.width = p, e.height = l, e.aspectRatio = o / s, e.naturalWidth = o, e.naturalHeight = s, this.limitCanvas(!0, !1)
      }(e.width > e.maxWidth || e.width < e.minWidth) && (e.left = e.oldLeft), (e.height > e.maxHeight || e.height < e.minHeight) && (e.top = e.oldTop), e.width = Math.min(Math.max(e.width, e.minWidth), e.maxWidth), e.height = Math.min(Math.max(e.height, e.minHeight), e.maxHeight), this.limitCanvas(!1, !0), e.left = Math.min(Math.max(e.left, e.minLeft), e.maxLeft), e.top = Math.min(Math.max(e.top, e.minTop), e.maxTop), e.oldLeft = e.left, e.oldTop = e.top, at(this.canvas, C({
        width: e.width,
        height: e.height
      }, Mt({
        translateX: e.left,
        translateY: e.top
      }))), this.renderImage(t), this.cropped && this.limited && this.limitCropBox(!0, !0)
    },
    renderImage: function(t) {
      var a = this.canvasData,
        e = this.imageData,
        n = e.naturalWidth * (a.width / a.naturalWidth),
        r = e.naturalHeight * (a.height / a.naturalHeight);
      C(e, {
        width: n,
        height: r,
        left: (a.width - n) / 2,
        top: (a.height - r) / 2
      }), at(this.image, C({
        width: e.width,
        height: e.height
      }, Mt(C({
        translateX: e.left,
        translateY: e.top
      }, e)))), t && this.output()
    },
    initCropBox: function() {
      var t = this.options,
        a = this.canvasData,
        e = t.aspectRatio || t.initialAspectRatio,
        n = Number(t.autoCropArea) || .8,
        r = {
          width: a.width,
          height: a.height
        };
      e && (a.height * e > a.width ? r.height = r.width / e : r.width = r.height * e), this.cropBoxData = r, this.limitCropBox(!0, !0), r.width = Math.min(Math.max(r.width, r.minWidth), r.maxWidth), r.height = Math.min(Math.max(r.height, r.minHeight), r.maxHeight), r.width = Math.max(r.minWidth, r.width * n), r.height = Math.max(r.minHeight, r.height * n), r.left = a.left + (a.width - r.width) / 2, r.top = a.top + (a.height - r.height) / 2, r.oldLeft = r.left, r.oldTop = r.top, this.initialCropBoxData = C({}, r)
    },
    limitCropBox: function(t, a) {
      var e = this.options,
        n = this.containerData,
        r = this.canvasData,
        o = this.cropBoxData,
        s = this.limited,
        p = e.aspectRatio;
      if (t) {
        var l = Number(e.minCropBoxWidth) || 0,
          h = Number(e.minCropBoxHeight) || 0,
          c = s ? Math.min(n.width, r.width, r.width + r.left, n.width - r.left) : n.width,
          u = s ? Math.min(n.height, r.height, r.height + r.top, n.height - r.top) : n.height;
        l = Math.min(l, n.width), h = Math.min(h, n.height), p && (l && h ? h * p > l ? h = l / p : l = h * p : l ? h = l / p : h && (l = h * p), u * p > c ? u = c / p : c = u * p), o.minWidth = Math.min(l, c), o.minHeight = Math.min(h, u), o.maxWidth = c, o.maxHeight = u
      }
      a && (s ? (o.minLeft = Math.max(0, r.left), o.minTop = Math.max(0, r.top), o.maxLeft = Math.min(n.width, r.left + r.width) - o.width, o.maxTop = Math.min(n.height, r.top + r.height) - o.height) : (o.minLeft = 0, o.minTop = 0, o.maxLeft = n.width - o.width, o.maxTop = n.height - o.height))
    },
    renderCropBox: function() {
      var t = this.options,
        a = this.containerData,
        e = this.cropBoxData;
      (e.width > e.maxWidth || e.width < e.minWidth) && (e.left = e.oldLeft), (e.height > e.maxHeight || e.height < e.minHeight) && (e.top = e.oldTop), e.width = Math.min(Math.max(e.width, e.minWidth), e.maxWidth), e.height = Math.min(Math.max(e.height, e.minHeight), e.maxHeight), this.limitCropBox(!1, !0), e.left = Math.min(Math.max(e.left, e.minLeft), e.maxLeft), e.top = Math.min(Math.max(e.top, e.minTop), e.maxTop), e.oldLeft = e.left, e.oldTop = e.top, t.movable && t.cropBoxMovable && Et(this.face, Ct, e.width >= a.width && e.height >= a.height ? Ne : Qt), at(this.cropBox, C({
        width: e.width,
        height: e.height
      }, Mt({
        translateX: e.left,
        translateY: e.top
      }))), this.cropped && this.limited && this.limitCanvas(!0, !0), this.disabled || this.output()
    },
    output: function() {
      this.preview(), wt(this.element, Xt, this.getData())
    }
  },
  qa = {
    initPreview: function() {
      var t = this.element,
        a = this.crossOrigin,
        e = this.options.preview,
        n = a ? this.crossOriginUrl : this.url,
        r = t.alt || "The image to preview",
        o = document.createElement("img");
      if (a && (o.crossOrigin = a), o.src = n, o.alt = r, this.viewBox.appendChild(o), this.viewBoxImage = o, !!e) {
        var s = e;
        typeof e == "string" ? s = t.ownerDocument.querySelectorAll(e) : e.querySelector && (s = [e]), this.previews = s, O(s, function(p) {
          var l = document.createElement("img");
          Et(p, Tt, {
            width: p.offsetWidth,
            height: p.offsetHeight,
            html: p.innerHTML
          }), a && (l.crossOrigin = a), l.src = n, l.alt = r, l.style.cssText = 'display:block;width:100%;height:auto;min-width:0!important;min-height:0!important;max-width:none!important;max-height:none!important;image-orientation:0deg!important;"', p.innerHTML = "", p.appendChild(l)
        })
      }
    },
    resetPreview: function() {
      O(this.previews, function(t) {
        var a = Gt(t, Tt);
        at(t, {
          width: a.width,
          height: a.height
        }), t.innerHTML = a.html, Ra(t, Tt)
      })
    },
    preview: function() {
      var t = this.imageData,
        a = this.canvasData,
        e = this.cropBoxData,
        n = e.width,
        r = e.height,
        o = t.width,
        s = t.height,
        p = e.left - a.left - t.left,
        l = e.top - a.top - t.top;
      !this.cropped || this.disabled || (at(this.viewBoxImage, C({
        width: o,
        height: s
      }, Mt(C({
        translateX: -p,
        translateY: -l
      }, t)))), O(this.previews, function(h) {
        var c = Gt(h, Tt),
          u = c.width,
          m = c.height,
          g = u,
          x = m,
          b = 1;
        n && (b = u / n, x = r * b), r && x > m && (b = m / r, g = n * b, x = m), at(h, {
          width: g,
          height: x
        }), at(h.getElementsByTagName("img")[0], C({
          width: o * b,
          height: s * b
        }, Mt(C({
          translateX: -p * b,
          translateY: -l * b
        }, t))))
      }))
    }
  },
  Fa = {
    bind: function() {
      var t = this.element,
        a = this.options,
        e = this.cropper;
      P(a.cropstart) && X(t, $t, a.cropstart), P(a.cropmove) && X(t, jt, a.cropmove), P(a.cropend) && X(t, Ut, a.cropend), P(a.crop) && X(t, Xt, a.crop), P(a.zoom) && X(t, Vt, a.zoom), X(e, ue, this.onCropStart = this.cropStart.bind(this)), a.zoomable && a.zoomOnWheel && X(e, ve, this.onWheel = this.wheel.bind(this), {
        passive: !1,
        capture: !0
      }), a.toggleDragModeOnDblclick && X(e, pe, this.onDblclick = this.dblclick.bind(this)), X(t.ownerDocument, de, this.onCropMove = this.cropMove.bind(this)), X(t.ownerDocument, fe, this.onCropEnd = this.cropEnd.bind(this)), a.responsive && X(window, me, this.onResize = this.resize.bind(this))
    },
    unbind: function() {
      var t = this.element,
        a = this.options,
        e = this.cropper;
      P(a.cropstart) && $(t, $t, a.cropstart), P(a.cropmove) && $(t, jt, a.cropmove), P(a.cropend) && $(t, Ut, a.cropend), P(a.crop) && $(t, Xt, a.crop), P(a.zoom) && $(t, Vt, a.zoom), $(e, ue, this.onCropStart), a.zoomable && a.zoomOnWheel && $(e, ve, this.onWheel, {
        passive: !1,
        capture: !0
      }), a.toggleDragModeOnDblclick && $(e, pe, this.onDblclick), $(t.ownerDocument, de, this.onCropMove), $(t.ownerDocument, fe, this.onCropEnd), a.responsive && $(window, me, this.onResize)
    }
  },
  Qa = {
    resize: function() {
      if (!this.disabled) {
        var t = this.options,
          a = this.container,
          e = this.containerData,
          n = a.offsetWidth / e.width,
          r = a.offsetHeight / e.height,
          o = Math.abs(n - 1) > Math.abs(r - 1) ? n : r;
        if (o !== 1) {
          var s, p;
          t.restore && (s = this.getCanvasData(), p = this.getCropBoxData()), this.render(), t.restore && (this.setCanvasData(O(s, function(l, h) {
            s[h] = l * o
          })), this.setCropBoxData(O(p, function(l, h) {
            p[h] = l * o
          })))
        }
      }
    },
    dblclick: function() {
      this.disabled || this.options.dragMode === ke || this.setDragMode(ka(this.dragBox, Yt) ? Be : Kt)
    },
    wheel: function(t) {
      var a = this,
        e = Number(this.options.wheelZoomRatio) || .1,
        n = 1;
      this.disabled || (t.preventDefault(), !this.wheeling && (this.wheeling = !0, setTimeout(function() {
        a.wheeling = !1
      }, 50), t.deltaY ? n = t.deltaY > 0 ? 1 : -1 : t.wheelDelta ? n = -t.wheelDelta / 120 : t.detail && (n = t.detail > 0 ? 1 : -1), this.zoom(-n * e, t)))
    },
    cropStart: function(t) {
      var a = t.buttons,
        e = t.button;
      if (!(this.disabled || (t.type === "mousedown" || t.type === "pointerdown" && t.pointerType === "mouse") && (v(a) && a !== 1 || v(e) && e !== 0 || t.ctrlKey))) {
        var n = this.options,
          r = this.pointers,
          o;
        t.changedTouches ? O(t.changedTouches, function(s) {
          r[s.identifier] = Ot(s)
        }) : r[t.pointerId || 0] = Ot(t), Object.keys(r).length > 1 && n.zoomable && n.zoomOnTouch ? o = Se : o = Gt(t.target, Ct), Ma.test(o) && wt(this.element, $t, {
          originalEvent: t,
          action: o
        }) !== !1 && (t.preventDefault(), this.action = o, this.cropping = !1, o === Ie && (this.cropping = !0, I(this.dragBox, It)))
      }
    },
    cropMove: function(t) {
      var a = this.action;
      if (!(this.disabled || !a)) {
        var e = this.pointers;
        t.preventDefault(), wt(this.element, jt, {
          originalEvent: t,
          action: a
        }) !== !1 && (t.changedTouches ? O(t.changedTouches, function(n) {
          C(e[n.identifier] || {}, Ot(n, !0))
        }) : C(e[t.pointerId || 0] || {}, Ot(t, !0)), this.change(t))
      }
    },
    cropEnd: function(t) {
      if (!this.disabled) {
        var a = this.action,
          e = this.pointers;
        t.changedTouches ? O(t.changedTouches, function(n) {
          delete e[n.identifier]
        }) : delete e[t.pointerId || 0], a && (t.preventDefault(), Object.keys(e).length || (this.action = ""), this.cropping && (this.cropping = !1, mt(this.dragBox, It, this.cropped && this.options.modal)), wt(this.element, Ut, {
          originalEvent: t,
          action: a
        }))
      }
    }
  },
  Ka = {
    change: function(t) {
      var a = this.options,
        e = this.canvasData,
        n = this.containerData,
        r = this.cropBoxData,
        o = this.pointers,
        s = this.action,
        p = a.aspectRatio,
        l = r.left,
        h = r.top,
        c = r.width,
        u = r.height,
        m = l + c,
        g = h + u,
        x = 0,
        b = 0,
        w = n.width,
        T = n.height,
        D = !0,
        H;
      !p && t.shiftKey && (p = c && u ? c / u : 1), this.limited && (x = r.minLeft, b = r.minTop, w = x + Math.min(n.width, e.width, e.left + e.width), T = b + Math.min(n.height, e.height, e.top + e.height));
      var A = o[Object.keys(o)[0]],
        d = {
          x: A.endX - A.startX,
          y: A.endY - A.startY
        },
        y = function(R) {
          switch (R) {
            case ht:
              m + d.x > w && (d.x = w - m);
              break;
            case ct:
              l + d.x < x && (d.x = x - l);
              break;
            case et:
              h + d.y < b && (d.y = b - h);
              break;
            case ft:
              g + d.y > T && (d.y = T - g);
              break
          }
        };
      switch (s) {
        case Qt:
          l += d.x, h += d.y;
          break;
        case ht:
          if (d.x >= 0 && (m >= w || p && (h <= b || g >= T))) {
            D = !1;
            break
          }
          y(ht), c += d.x, c < 0 && (s = ct, c = -c, l -= c), p && (u = c / p, h += (r.height - u) / 2);
          break;
        case et:
          if (d.y <= 0 && (h <= b || p && (l <= x || m >= w))) {
            D = !1;
            break
          }
          y(et), u -= d.y, h += d.y, u < 0 && (s = ft, u = -u, h -= u), p && (c = u * p, l += (r.width - c) / 2);
          break;
        case ct:
          if (d.x <= 0 && (l <= x || p && (h <= b || g >= T))) {
            D = !1;
            break
          }
          y(ct), c -= d.x, l += d.x, c < 0 && (s = ht, c = -c, l -= c), p && (u = c / p, h += (r.height - u) / 2);
          break;
        case ft:
          if (d.y >= 0 && (g >= T || p && (l <= x || m >= w))) {
            D = !1;
            break
          }
          y(ft), u += d.y, u < 0 && (s = et, u = -u, h -= u), p && (c = u * p, l += (r.width - c) / 2);
          break;
        case bt:
          if (p) {
            if (d.y <= 0 && (h <= b || m >= w)) {
              D = !1;
              break
            }
            y(et), u -= d.y, h += d.y, c = u * p
          } else y(et), y(ht), d.x >= 0 ? m < w ? c += d.x : d.y <= 0 && h <= b && (D = !1) : c += d.x, d.y <= 0 ? h > b && (u -= d.y, h += d.y) : (u -= d.y, h += d.y);
          c < 0 && u < 0 ? (s = Dt, u = -u, c = -c, h -= u, l -= c) : c < 0 ? (s = yt, c = -c, l -= c) : u < 0 && (s = xt, u = -u, h -= u);
          break;
        case yt:
          if (p) {
            if (d.y <= 0 && (h <= b || l <= x)) {
              D = !1;
              break
            }
            y(et), u -= d.y, h += d.y, c = u * p, l += r.width - c
          } else y(et), y(ct), d.x <= 0 ? l > x ? (c -= d.x, l += d.x) : d.y <= 0 && h <= b && (D = !1) : (c -= d.x, l += d.x), d.y <= 0 ? h > b && (u -= d.y, h += d.y) : (u -= d.y, h += d.y);
          c < 0 && u < 0 ? (s = xt, u = -u, c = -c, h -= u, l -= c) : c < 0 ? (s = bt, c = -c, l -= c) : u < 0 && (s = Dt, u = -u, h -= u);
          break;
        case Dt:
          if (p) {
            if (d.x <= 0 && (l <= x || g >= T)) {
              D = !1;
              break
            }
            y(ct), c -= d.x, l += d.x, u = c / p
          } else y(ft), y(ct), d.x <= 0 ? l > x ? (c -= d.x, l += d.x) : d.y >= 0 && g >= T && (D = !1) : (c -= d.x, l += d.x), d.y >= 0 ? g < T && (u += d.y) : u += d.y;
          c < 0 && u < 0 ? (s = bt, u = -u, c = -c, h -= u, l -= c) : c < 0 ? (s = xt, c = -c, l -= c) : u < 0 && (s = yt, u = -u, h -= u);
          break;
        case xt:
          if (p) {
            if (d.x >= 0 && (m >= w || g >= T)) {
              D = !1;
              break
            }
            y(ht), c += d.x, u = c / p
          } else y(ft), y(ht), d.x >= 0 ? m < w ? c += d.x : d.y >= 0 && g >= T && (D = !1) : c += d.x, d.y >= 0 ? g < T && (u += d.y) : u += d.y;
          c < 0 && u < 0 ? (s = yt, u = -u, c = -c, h -= u, l -= c) : c < 0 ? (s = Dt, c = -c, l -= c) : u < 0 && (s = bt, u = -u, h -= u);
          break;
        case Ne:
          this.move(d.x, d.y), D = !1;
          break;
        case Se:
          this.zoom(Pa(o), t), D = !1;
          break;
        case Ie:
          if (!d.x || !d.y) {
            D = !1;
            break
          }
          H = ze(this.cropper), l = A.startX - H.left, h = A.startY - H.top, c = r.minWidth, u = r.minHeight, d.x > 0 ? s = d.y > 0 ? xt : bt : d.x < 0 && (l -= c, s = d.y > 0 ? Dt : yt), d.y < 0 && (h -= u), this.cropped || (K(this.cropBox, W), this.cropped = !0, this.limited && this.limitCropBox(!0, !0));
          break
      }
      D && (r.width = c, r.height = u, r.left = l, r.top = h, this.action = s, this.renderCropBox()), O(o, function(E) {
        E.startX = E.endX, E.startY = E.endY
      })
    }
  },
  Za = {
    crop: function() {
      return this.ready && !this.cropped && !this.disabled && (this.cropped = !0, this.limitCropBox(!0, !0), this.options.modal && I(this.dragBox, It), K(this.cropBox, W), this.setCropBoxData(this.initialCropBoxData)), this
    },
    reset: function() {
      return this.ready && !this.disabled && (this.imageData = C({}, this.initialImageData), this.canvasData = C({}, this.initialCanvasData), this.cropBoxData = C({}, this.initialCropBoxData), this.renderCanvas(), this.cropped && this.renderCropBox()), this
    },
    clear: function() {
      return this.cropped && !this.disabled && (C(this.cropBoxData, {
        left: 0,
        top: 0,
        width: 0,
        height: 0
      }), this.cropped = !1, this.renderCropBox(), this.limitCanvas(!0, !0), this.renderCanvas(), K(this.dragBox, It), I(this.cropBox, W)), this
    },
    replace: function(t) {
      var a = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : !1;
      return !this.disabled && t && (this.isImg && (this.element.src = t), a ? (this.url = t, this.image.src = t, this.ready && (this.viewBoxImage.src = t, O(this.previews, function(e) {
        e.getElementsByTagName("img")[0].src = t
      }))) : (this.isImg && (this.replaced = !0), this.options.data = null, this.uncreate(), this.load(t))), this
    },
    enable: function() {
      return this.ready && this.disabled && (this.disabled = !1, K(this.cropper, ce)), this
    },
    disable: function() {
      return this.ready && !this.disabled && (this.disabled = !0, I(this.cropper, ce)), this
    },
    destroy: function() {
      var t = this.element;
      return t[M] ? (t[M] = void 0, this.isImg && this.replaced && (t.src = this.originalUrl), this.uncreate(), this) : this
    },
    move: function(t) {
      var a = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : t,
        e = this.canvasData,
        n = e.left,
        r = e.top;
      return this.moveTo(Rt(t) ? t : n + Number(t), Rt(a) ? a : r + Number(a))
    },
    moveTo: function(t) {
      var a = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : t,
        e = this.canvasData,
        n = !1;
      return t = Number(t), a = Number(a), this.ready && !this.disabled && this.options.movable && (v(t) && (e.left = t, n = !0), v(a) && (e.top = a, n = !0), n && this.renderCanvas(!0)), this
    },
    zoom: function(t, a) {
      var e = this.canvasData;
      return t = Number(t), t < 0 ? t = 1 / (1 - t) : t = 1 + t, this.zoomTo(e.width * t / e.naturalWidth, null, a)
    },
    zoomTo: function(t, a, e) {
      var n = this.options,
        r = this.canvasData,
        o = r.width,
        s = r.height,
        p = r.naturalWidth,
        l = r.naturalHeight;
      if (t = Number(t), t >= 0 && this.ready && !this.disabled && n.zoomable) {
        var h = p * t,
          c = l * t;
        if (wt(this.element, Vt, {
            ratio: t,
            oldRatio: o / p,
            originalEvent: e
          }) === !1) return this;
        if (e) {
          var u = this.pointers,
            m = ze(this.cropper),
            g = u && Object.keys(u).length ? Wa(u) : {
              pageX: e.pageX,
              pageY: e.pageY
            };
          r.left -= (h - o) * ((g.pageX - m.left - r.left) / o), r.top -= (c - s) * ((g.pageY - m.top - r.top) / s)
        } else gt(a) && v(a.x) && v(a.y) ? (r.left -= (h - o) * ((a.x - r.left) / o), r.top -= (c - s) * ((a.y - r.top) / s)) : (r.left -= (h - o) / 2, r.top -= (c - s) / 2);
        r.width = h, r.height = c, this.renderCanvas(!0)
      }
      return this
    },
    rotate: function(t) {
      return this.rotateTo((this.imageData.rotate || 0) + Number(t))
    },
    rotateTo: function(t) {
      return t = Number(t), v(t) && this.ready && !this.disabled && this.options.rotatable && (this.imageData.rotate = t % 360, this.renderCanvas(!0, !0)), this
    },
    scaleX: function(t) {
      var a = this.imageData.scaleY;
      return this.scale(t, v(a) ? a : 1)
    },
    scaleY: function(t) {
      var a = this.imageData.scaleX;
      return this.scale(v(a) ? a : 1, t)
    },
    scale: function(t) {
      var a = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : t,
        e = this.imageData,
        n = !1;
      return t = Number(t), a = Number(a), this.ready && !this.disabled && this.options.scalable && (v(t) && (e.scaleX = t, n = !0), v(a) && (e.scaleY = a, n = !0), n && this.renderCanvas(!0, !0)), this
    },
    getData: function() {
      var t = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : !1,
        a = this.options,
        e = this.imageData,
        n = this.canvasData,
        r = this.cropBoxData,
        o;
      if (this.ready && this.cropped) {
        o = {
          x: r.left - n.left,
          y: r.top - n.top,
          width: r.width,
          height: r.height
        };
        var s = e.width / e.naturalWidth;
        if (O(o, function(h, c) {
            o[c] = h / s
          }), t) {
          var p = Math.round(o.y + o.height),
            l = Math.round(o.x + o.width);
          o.x = Math.round(o.x), o.y = Math.round(o.y), o.width = l - o.x, o.height = p - o.y
        }
      } else o = {
        x: 0,
        y: 0,
        width: 0,
        height: 0
      };
      return a.rotatable && (o.rotate = e.rotate || 0), a.scalable && (o.scaleX = e.scaleX || 1, o.scaleY = e.scaleY || 1), o
    },
    setData: function(t) {
      var a = this.options,
        e = this.imageData,
        n = this.canvasData,
        r = {};
      if (this.ready && !this.disabled && gt(t)) {
        var o = !1;
        a.rotatable && v(t.rotate) && t.rotate !== e.rotate && (e.rotate = t.rotate, o = !0), a.scalable && (v(t.scaleX) && t.scaleX !== e.scaleX && (e.scaleX = t.scaleX, o = !0), v(t.scaleY) && t.scaleY !== e.scaleY && (e.scaleY = t.scaleY, o = !0)), o && this.renderCanvas(!0, !0);
        var s = e.width / e.naturalWidth;
        v(t.x) && (r.left = t.x * s + n.left), v(t.y) && (r.top = t.y * s + n.top), v(t.width) && (r.width = t.width * s), v(t.height) && (r.height = t.height * s), this.setCropBoxData(r)
      }
      return this
    },
    getContainerData: function() {
      return this.ready ? C({}, this.containerData) : {}
    },
    getImageData: function() {
      return this.sized ? C({}, this.imageData) : {}
    },
    getCanvasData: function() {
      var t = this.canvasData,
        a = {};
      return this.ready && O(["left", "top", "width", "height", "naturalWidth", "naturalHeight"], function(e) {
        a[e] = t[e]
      }), a
    },
    setCanvasData: function(t) {
      var a = this.canvasData,
        e = a.aspectRatio;
      return this.ready && !this.disabled && gt(t) && (v(t.left) && (a.left = t.left), v(t.top) && (a.top = t.top), v(t.width) ? (a.width = t.width, a.height = t.width / e) : v(t.height) && (a.height = t.height, a.width = t.height * e), this.renderCanvas(!0)), this
    },
    getCropBoxData: function() {
      var t = this.cropBoxData,
        a;
      return this.ready && this.cropped && (a = {
        left: t.left,
        top: t.top,
        width: t.width,
        height: t.height
      }), a || {}
    },
    setCropBoxData: function(t) {
      var a = this.cropBoxData,
        e = this.options.aspectRatio,
        n, r;
      return this.ready && this.cropped && !this.disabled && gt(t) && (v(t.left) && (a.left = t.left), v(t.top) && (a.top = t.top), v(t.width) && t.width !== a.width && (n = !0, a.width = t.width), v(t.height) && t.height !== a.height && (r = !0, a.height = t.height), e && (n ? a.height = a.width / e : r && (a.width = a.height * e)), this.renderCropBox()), this
    },
    getCroppedCanvas: function() {
      var t = arguments.length > 0 && arguments[0] !== void 0 ? arguments[0] : {};
      if (!this.ready || !window.HTMLCanvasElement) return null;
      var a = this.canvasData,
        e = Ya(this.image, this.imageData, a, t);
      if (!this.cropped) return e;
      var n = this.getData(t.rounded),
        r = n.x,
        o = n.y,
        s = n.width,
        p = n.height,
        l = e.width / Math.floor(a.naturalWidth);
      l !== 1 && (r *= l, o *= l, s *= l, p *= l);
      var h = s / p,
        c = it({
          aspectRatio: h,
          width: t.maxWidth || 1 / 0,
          height: t.maxHeight || 1 / 0
        }),
        u = it({
          aspectRatio: h,
          width: t.minWidth || 0,
          height: t.minHeight || 0
        }, "cover"),
        m = it({
          aspectRatio: h,
          width: t.width || (l !== 1 ? e.width : s),
          height: t.height || (l !== 1 ? e.height : p)
        }),
        g = m.width,
        x = m.height;
      g = Math.min(c.width, Math.max(u.width, g)), x = Math.min(c.height, Math.max(u.height, x));
      var b = document.createElement("canvas"),
        w = b.getContext("2d");
      b.width = vt(g), b.height = vt(x), w.fillStyle = t.fillColor || "transparent", w.fillRect(0, 0, g, x);
      var T = t.imageSmoothingEnabled,
        D = T === void 0 ? !0 : T,
        H = t.imageSmoothingQuality;
      w.imageSmoothingEnabled = D, H && (w.imageSmoothingQuality = H);
      var A = e.width,
        d = e.height,
        y = r,
        E = o,
        R, U, G, J, j, z;
      y <= -s || y > A ? (y = 0, R = 0, G = 0, j = 0) : y <= 0 ? (G = -y, y = 0, R = Math.min(A, s + y), j = R) : y <= A && (G = 0, R = Math.min(s, A - y), j = R), R <= 0 || E <= -p || E > d ? (E = 0, U = 0, J = 0, z = 0) : E <= 0 ? (J = -E, E = 0, U = Math.min(d, p + E), z = U) : E <= d && (J = 0, U = Math.min(p, d - E), z = U);
      var N = [y, E, R, U];
      if (j > 0 && z > 0) {
        var q = g / s;
        N.push(G * q, J * q, j * q, z * q)
      }
      return w.drawImage.apply(w, [e].concat(Oe(N.map(function(f) {
        return Math.floor(vt(f))
      })))), b
    },
    setAspectRatio: function(t) {
      var a = this.options;
      return !this.disabled && !Rt(t) && (a.aspectRatio = Math.max(0, t) || NaN, this.ready && (this.initCropBox(), this.cropped && this.renderCropBox())), this
    },
    setDragMode: function(t) {
      var a = this.options,
        e = this.dragBox,
        n = this.face;
      if (this.ready && !this.disabled) {
        var r = t === Kt,
          o = a.movable && t === Be;
        t = r || o ? t : ke, a.dragMode = t, Et(e, Ct, t), mt(e, Yt, r), mt(e, Ht, o), a.cropBoxMovable || (Et(n, Ct, t), mt(n, Yt, r), mt(n, Ht, o))
      }
      return this
    }
  },
  Ja = Z.Cropper,
  He = function() {
    function i(t) {
      var a = arguments.length > 1 && arguments[1] !== void 0 ? arguments[1] : {};
      if (ua(this, i), !t || !_a.test(t.tagName)) throw new Error("The first argument is required and must be an <img> or <canvas> element.");
      this.element = t, this.options = C({}, be, gt(a) && a), this.cropped = !1, this.disabled = !1, this.pointers = {}, this.ready = !1, this.reloading = !1, this.replaced = !1, this.sized = !1, this.sizing = !1, this.init()
    }
    return da(i, [{
      key: "init",
      value: function() {
        var a = this.element,
          e = a.tagName.toLowerCase(),
          n;
        if (!a[M]) {
          if (a[M] = this, e === "img") {
            if (this.isImg = !0, n = a.getAttribute("src") || "", this.originalUrl = n, !n) return;
            n = a.src
          } else e === "canvas" && window.HTMLCanvasElement && (n = a.toDataURL());
          this.load(n)
        }
      }
    }, {
      key: "load",
      value: function(a) {
        var e = this;
        if (a) {
          this.url = a, this.imageData = {};
          var n = this.element,
            r = this.options;
          if (!r.rotatable && !r.scalable && (r.checkOrientation = !1), !r.checkOrientation || !window.ArrayBuffer) {
            this.clone();
            return
          }
          if (Ca.test(a)) {
            Ea.test(a) ? this.read(Ua(a)) : this.clone();
            return
          }
          var o = new XMLHttpRequest,
            s = this.clone.bind(this);
          this.reloading = !0, this.xhr = o, o.onabort = s, o.onerror = s, o.ontimeout = s, o.onprogress = function() {
            o.getResponseHeader("content-type") !== we && o.abort()
          }, o.onload = function() {
            e.read(o.response)
          }, o.onloadend = function() {
            e.reloading = !1, e.xhr = null
          }, r.checkCrossOrigin && xe(a) && n.crossOrigin && (a = De(a)), o.open("GET", a, !0), o.responseType = "arraybuffer", o.withCredentials = n.crossOrigin === "use-credentials", o.send()
        }
      }
    }, {
      key: "read",
      value: function(a) {
        var e = this.options,
          n = this.imageData,
          r = $a(a),
          o = 0,
          s = 1,
          p = 1;
        if (r > 1) {
          this.url = ja(a, we);
          var l = Va(r);
          o = l.rotate, s = l.scaleX, p = l.scaleY
        }
        e.rotatable && (n.rotate = o), e.scalable && (n.scaleX = s, n.scaleY = p), this.clone()
      }
    }, {
      key: "clone",
      value: function() {
        var a = this.element,
          e = this.url,
          n = a.crossOrigin,
          r = e;
        this.options.checkCrossOrigin && xe(e) && (n || (n = "anonymous"), r = De(e)), this.crossOrigin = n, this.crossOriginUrl = r;
        var o = document.createElement("img");
        n && (o.crossOrigin = n), o.src = r || e, o.alt = a.alt || "The image to crop", this.image = o, o.onload = this.start.bind(this), o.onerror = this.stop.bind(this), I(o, le), a.parentNode.insertBefore(o, a.nextSibling)
      }
    }, {
      key: "start",
      value: function() {
        var a = this,
          e = this.image;
        e.onload = null, e.onerror = null, this.sizing = !0;
        var n = Z.navigator && /(?:iPad|iPhone|iPod).*?AppleWebKit/i.test(Z.navigator.userAgent),
          r = function(l, h) {
            C(a.imageData, {
              naturalWidth: l,
              naturalHeight: h,
              aspectRatio: l / h
            }), a.initialImageData = C({}, a.imageData), a.sizing = !1, a.sized = !0, a.build()
          };
        if (e.naturalWidth && !n) {
          r(e.naturalWidth, e.naturalHeight);
          return
        }
        var o = document.createElement("img"),
          s = document.body || document.documentElement;
        this.sizingImage = o, o.onload = function() {
          r(o.width, o.height), n || s.removeChild(o)
        }, o.src = e.src, n || (o.style.cssText = "left:0;max-height:none!important;max-width:none!important;min-height:0!important;min-width:0!important;opacity:0;position:absolute;top:0;z-index:-1;", s.appendChild(o))
      }
    }, {
      key: "stop",
      value: function() {
        var a = this.image;
        a.onload = null, a.onerror = null, a.parentNode.removeChild(a), this.image = null
      }
    }, {
      key: "build",
      value: function() {
        if (!(!this.sized || this.ready)) {
          var a = this.element,
            e = this.options,
            n = this.image,
            r = a.parentNode,
            o = document.createElement("div");
          o.innerHTML = Ta;
          var s = o.querySelector(".".concat(M, "-container")),
            p = s.querySelector(".".concat(M, "-canvas")),
            l = s.querySelector(".".concat(M, "-drag-box")),
            h = s.querySelector(".".concat(M, "-crop-box")),
            c = h.querySelector(".".concat(M, "-face"));
          this.container = r, this.cropper = s, this.canvas = p, this.dragBox = l, this.cropBox = h, this.viewBox = s.querySelector(".".concat(M, "-view-box")), this.face = c, p.appendChild(n), I(a, W), r.insertBefore(s, a.nextSibling), K(n, le), this.initPreview(), this.bind(), e.initialAspectRatio = Math.max(0, e.initialAspectRatio) || NaN, e.aspectRatio = Math.max(0, e.aspectRatio) || NaN, e.viewMode = Math.max(0, Math.min(3, Math.round(e.viewMode))) || 0, I(h, W), e.guides || I(h.getElementsByClassName("".concat(M, "-dashed")), W), e.center || I(h.getElementsByClassName("".concat(M, "-center")), W), e.background && I(s, "".concat(M, "-bg")), e.highlight || I(c, ba), e.cropBoxMovable && (I(c, Ht), Et(c, Ct, Qt)), e.cropBoxResizable || (I(h.getElementsByClassName("".concat(M, "-line")), W), I(h.getElementsByClassName("".concat(M, "-point")), W)), this.render(), this.ready = !0, this.setDragMode(e.dragMode), e.autoCrop && this.crop(), this.setData(e.data), P(e.ready) && X(a, ge, e.ready, {
            once: !0
          }), wt(a, ge)
        }
      }
    }, {
      key: "unbuild",
      value: function() {
        if (this.ready) {
          this.ready = !1, this.unbind(), this.resetPreview();
          var a = this.cropper.parentNode;
          a && a.removeChild(this.cropper), K(this.element, W)
        }
      }
    }, {
      key: "uncreate",
      value: function() {
        this.ready ? (this.unbuild(), this.ready = !1, this.cropped = !1) : this.sizing ? (this.sizingImage.onload = null, this.sizing = !1, this.sized = !1) : this.reloading ? (this.xhr.onabort = null, this.xhr.abort()) : this.image && this.stop()
      }
    }], [{
      key: "noConflict",
      value: function() {
        return window.Cropper = Ja, i
      }
    }, {
      key: "setDefaults",
      value: function(a) {
        C(be, gt(a) && a)
      }
    }])
  }();
C(He.prototype, Ga, qa, Fa, Qa, Ka, Za);
const ti = {
    class: "bigContent"
  },
  ei = {
    class: "contentMain"
  },
  ai = ["src"],
  ii = {
    class: "action-row"
  },
  ri = {
    __name: "VueImageCropper",
    props: {
      imgBig: {
        type: String,
        default: ""
      }
    },
    emits: ["clipImg", "cancel"],
    setup(i, {
      emit: t
    }) {
      const a = Ce(),
        e = t,
        n = B(null),
        r = Ee({
          afterImg: "",
          myCropper: null
        });
      Ge(() => {
        r.myCropper = new He(n.value, {
          viewMode: 1,
          outputType: "png",
          fixed: !0,
          dragMode: "move",
          guides: !1,
          center: !1,
          aspectRatio: 164 / 90,
          background: !1,
          cropBoxMovable: !1,
          cropBoxResizable: !1,
          autoCrop: !0,
          fixedBox: !0,
          autoCropArea: .9,
          zoomOnWheel: !1,
          fixedNumber: [.8, 1],
          canMoveBox: !1,
          canMove: !0,
          centerBox: !1,
          infoTure: !0
        })
      });
      const o = () => {
          r.afterImg = r.myCropper.getCroppedCanvas({
            imageSmoothingQuality: "high"
          }).toDataURL("image/png"), e("clipImg", r.afterImg)
        },
        s = () => {
          e("cancel")
        };
      return (p, l) => {
        const h = qe;
        return V(), F("div", ti, [k("div", ei, [k("img", {
          ref_key: "imageVal",
          ref: n,
          src: lt(a).headphoneBox.costomFile,
          class: "imgClass"
        }, null, 8, ai)]), k("div", ii, [k("button", {
          onClick: s
        }, [Q(h, {
          name: "cross"
        })]), k("button", {
          onClick: o
        }, [Q(h, {
          name: "success"
        })])])])
      }
    }
  },
  oi = Me(ri, [
    ["__scopeId", "data-v-5d190b3e"]
  ]),
  ni = {
    class: "card"
  },
  si = {
    class: "tab-list"
  },
  hi = ["onClick"],
  ci = {
    class: "wallpaper"
  },
  li = {
    class: "wallpaper-list"
  },
  pi = ["onClick"],
  ui = ["src"],
  di = {
    key: 1,
    class: "wallpaper-custom"
  },
  fi = ["src"],
  gi = {
    class: "text"
  },
  mi = ["src"],
  vi = {
    class: "card"
  },
  wi = {
    class: "title"
  },
  bi = {
    class: "progress"
  },
  yi = {
    __name: "wallpaper-image",
    setup(i) {
      var z, N, q;
      const {
        t
      } = Fe(), a = aa(), e = Ce(), n = Qe(), r = B([]), o = B([]);
      B(null);
      const s = B(!1);
      B("");
      const p = B(!1);
      B(!1);
      const l = B({
          wallpaperID: e.headphoneBox.wallpaperID
        }),
        h = B(0),
        c = B(!1),
        u = B(null),
        m = Pt(() => {
          var _;
          const f = ((_ = e.headphoneBox) == null ? void 0 : _.uplodaProgress) || 0;
          return p.value || f > 0 && f < 100
        }),
        g = () => {
          if (m.value) {
            nt({
              message: t("earphone.magic.wallpaper_uploading"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          a.back()
        },
        x = B("dynamic"),
        b = B(e.headphoneBox.wallpaperID),
        w = B([]),
        T = Ee({
          list: [{
            name: t("earphone.magic.dynamic_wallpaper"),
            id: "dynamic"
          }, {
            name: t("earphone.magic.static_wallpaper"),
            id: "static"
          }, {
            name: t("earphone.magic.custom"),
            id: "custom"
          }]
        }),
        D = B(null),
        H = B(0),
        A = Pt(() => {
          var f, _;
          return {
            "parent-element": !o.value.includes(l.value.wallpaperID + "") || ((f = e.headphoneBox) == null ? void 0 : f.wallpaperID) == ((_ = l.value) == null ? void 0 : _.wallpaperID) && e.headphoneBox.wallpaperID != 29999
          }
        });
      (z = st[29999]) != null && z.img && (w.value = [{
        id: 29999,
        img: (N = st[29999]) != null && N.img ? (q = st[29999]) == null ? void 0 : q.img : null,
        name: "自定义"
      }]), te.on("setmagicImage", f => {
        w.value = ee(e.deviceInfo.boxMac, f), l.value = {
          wallpaperID: w.value[0].id,
          wallpaper: w.value[0]
        }, s.value = !1, u.value = w.value[0]
      });
      const d = () => {
        var f, _;
        if (h.value = 0, p.value = !0, D.value && clearTimeout(D.value), D.value = setTimeout(() => {
            p.value = !1, nt({
              message: t("earphone.magic.replace_fail"),
              className: "particulars-detail-popup",
              duration: 2e3
            })
          }, 3e4), l.value.wallpaperID == 29999) {
          const Y = {
            type: "earphoneCaseChange",
            payload: {
              dataBuffer: "",
              type: "changeWallpaper",
              wallpaper: (f = st[29999]) != null && f.img ? (_ = st[29999]) == null ? void 0 : _.img : null,
              wallpaperID: 29999
            }
          };
          uni.postMessage({
            data: Y
          })
        } else J(ia(l.value.wallpaperID)).then(Y => {
          const S = {
            type: "earphoneCaseChange",
            payload: {
              dataBuffer: "",
              type: "changeWallpaper",
              wallpaper: Y,
              wallpaperID: l.value.wallpaperID
            }
          };
          uni.postMessage({
            data: S
          })
        }).catch(Y => {
          console.error("获取 Base64 失败:", Y)
        })
      };

      function y() {
        return Number(h.value) === 0 ? t("earphone.magic.preparing") : Math.floor(h.value) + "%"
      }
      const E = () => {
          s.value = !1, e.setHeadphoneBox({
            costomFile: null
          })
        },
        R = () => {
          const f = {
            type: "chooseImage"
          };
          uni.postMessage({
            data: f
          })
        },
        U = f => {
          w.value = ee(e.deviceInfo.boxMac, f), l.value = {
            wallpaperID: w.value[0].id,
            wallpaper: w.value[0]
          }, s.value = !1, u.value = w.value[0]
        },
        G = f => {
          b.value = f.id, l.value = {
            wallpaperID: f.id,
            wallpaper: f
          }
        },
        J = f => new Promise((_, Y) => {
          const S = new Image;
          S.crossOrigin = "Anonymous", S.onload = () => {
            const tt = document.createElement("canvas"),
              rt = tt.getContext("2d");
            tt.width = S.width, tt.height = S.height, rt.drawImage(S, 0, 0, S.width, S.height);
            const ot = tt.toDataURL("image/jpg");
            _(ot)
          }, S.onerror = Y, S.src = f
        }),
        j = f => {
          switch (x.value = f, f) {
            case "dynamic":
              r.value = Object.values(ne), o.value = Object.keys(ne);
              break;
            case "static":
              r.value = Object.values(oe), o.value = Object.keys(oe);
              break;
            case "custom":
              r.value = Object.values(st), o.value = Object.keys(st);
              break
          }
        };
      return j(x.value), Ke(() => {
        l.value = {
          wallpaperID: e.headphoneBox.wallpaperID
        }
      }), Ze(() => {
        te.off("permission_listener")
      }), Je((f, _) => {
        if (m.value) return nt({
          message: t("earphone.magic.wallpaper_uploading"),
          className: "particulars-detail-popup",
          duration: 2e3
        }), !1
      }), Bt(() => e.headphoneBox.uplodaProgress, f => {
        f !== H.value && (H.value = f, D.value && clearTimeout(D.value), D.value = setTimeout(() => {
          p.value && (p.value = !1, nt({
            message: t("earphone.magic.replace_fail"),
            className: "particulars-detail-popup",
            duration: 2e3
          }))
        }, 3e4)), f !== 0 && (h.value = f), f == 100 && (p.value = !1, c.value = !0, e.setHeadphoneBox({
          wallpaperID: l.value.wallpaperID,
          wallpaper: l.value.wallpaper
        }), nt({
          message: t("earphone.magic.replace_success"),
          className: "particulars-detail-popup",
          duration: 2e3
        }), setTimeout(() => {
          e.setHeadphoneBox({
            uplodaProgress: 0
          })
        }, 500))
      }), Bt(() => e.headphoneBox.uploadState, f => {
        console.info("newValue", f), f === 0 && (p.value = !1, nt({
          message: t("earphone.magic.replace_fail"),
          className: "particulars-detail-popup",
          duration: 2e3
        }))
      }), Bt(() => e.headphoneBox.connected, () => {
        e.headphoneBox.connected === 0 && (nt({
          message: t("earphone.magic.replace_fail"),
          className: "particulars-detail-popup",
          duration: 2e3
        }), g())
      }), (f, _) => {
        var rt, ot;
        const Y = ra,
          S = oa,
          tt = la;
        return V(), F("div", {
          class: "page",
          style: ea({
            height: "calc(100vh - ".concat(lt(n).statusbar, "px)")
          })
        }, [Q(Y, {
          title: f.$t("earphone.magic.wallpaper_setting"),
          border: !1,
          "left-arrow": "",
          onClickLeft: g
        }, null, 8, ["title"]), Q(na, {
          imgInfo: {
            headphone_box: lt(e).config.is_h6_magic_box ? lt(kt).headphone_box_h6_m : lt(kt).headphone_box
          },
          wallpaperInfo: l.value
        }, null, 8, ["imgInfo", "wallpaperInfo"]), k("div", ni, [k("div", si, [(V(!0), F(ae, null, ie(T.list, L => (V(), F("div", {
          class: _t(["tab", [x.value === L.id ? "activeTab" : ""]]),
          onClick: St => j(L.id)
        }, ut(L.name), 11, hi))), 256))]), k("div", ci, [k("div", li, [x.value !== "custom" ? (V(!0), F(ae, {
          key: 0
        }, ie(r.value, L => (V(), F("div", {
          class: _t(["wallpaper-item", {
            "active-wallpaper": L.id === l.value.wallpaperID
          }]),
          key: L.id,
          onClick: St => G(L)
        }, [k("img", {
          src: L.img,
          alt: "",
          class: "wallpaper-image"
        }, null, 8, ui)], 10, pi))), 128)) : dt("", !0), x.value === "custom" ? (V(), F("div", di, [(rt = w.value) != null && rt.length ? dt("", !0) : (V(), F("div", {
          key: 0,
          class: "clip-img",
          onClick: R
        }, [k("img", {
          src: lt(kt).uploda,
          alt: "",
          class: "uploda"
        }, null, 8, fi), k("div", gi, ut(f.$t("earphone.magic.upload_click")), 1)])), (ot = w.value) != null && ot.length ? (V(), F("div", {
          key: 1,
          class: _t(["custom-img", {
            "custom-img-active": l.value.wallpaperID == "29999"
          }]),
          onClick: _[0] || (_[0] = L => G(w.value[0]))
        }, [k("img", {
          src: w.value[0].img,
          alt: "",
          class: "img"
        }, null, 8, mi)], 2)) : dt("", !0)])) : dt("", !0)])]), x.value === "custom" && w.value.length ? (V(), F("div", {
          key: 0,
          class: "bottom-button bottom-upload",
          onClick: R
        }, ut(f.$t("earphone.magic.upload_again")), 1)) : dt("", !0), k("div", {
          class: _t(["bottom-button bottom-action", A.value]),
          onClick: d
        }, ut(f.$t("earphone.magic.replace_now")), 3), lt(e).headphoneBox.costomFile ? (V(), ta(S, {
          key: 1,
          show: s.value,
          "onUpdate:show": _[1] || (_[1] = L => s.value = L),
          class: "image-clip-popup",
          teleport: "body",
          onClose: E
        }, {
          default: re(() => [Q(oi, {
            onClipImg: U,
            onCancel: E
          })]),
          _: 1
        }, 8, ["show"])) : dt("", !0), Q(S, {
          show: p.value,
          "onUpdate:show": _[2] || (_[2] = L => p.value = L),
          "close-on-click-overlay": !1,
          class: "van-popup-upload"
        }, {
          default: re(() => [k("div", vi, [k("div", wi, ut(f.$t("earphone.magic.wallpaper_uploading")), 1), k("div", bi, ut(y()), 1), Q(tt, {
            percentage: h.value,
            color: "#17B34F",
            "stroke-width": "8",
            style: {
              width: "100%"
            },
            "show-pivot": !1
          }, null, 8, ["percentage"])])]),
          _: 1
        }, 8, ["show"])])], 4)
      }
    }
  },
  Mi = Me(yi, [
    ["__scopeId", "data-v-b1ecdcc3"]
  ]);
export {
  Mi as
  default
};