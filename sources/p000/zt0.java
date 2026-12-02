package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zt0 {

    /* JADX INFO: renamed from: x */
    public static final xk7 f43874x = new xk7("award_[a-f0-9]{32}");

    /* JADX INFO: renamed from: a */
    public final tx9 f43875a;

    /* JADX INFO: renamed from: b */
    public final se7 f43876b;

    /* JADX INFO: renamed from: c */
    public final w73 f43877c;

    /* JADX INFO: renamed from: d */
    public final C0850ww f43878d;

    /* JADX INFO: renamed from: e */
    public final l54 f43879e;

    /* JADX INFO: renamed from: f */
    public final xf5 f43880f;

    /* JADX INFO: renamed from: g */
    public final xf5 f43881g;

    /* JADX INFO: renamed from: h */
    public final xf5 f43882h;

    /* JADX INFO: renamed from: i */
    public final LinkedHashMap f43883i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f43884j;

    /* JADX INFO: renamed from: k */
    public long f43885k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f43886l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap f43887m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f43888n;

    /* JADX INFO: renamed from: o */
    public final LinkedHashMap f43889o;

    /* JADX INFO: renamed from: p */
    public final LinkedHashMap f43890p;

    /* JADX INFO: renamed from: q */
    public final LinkedHashMap f43891q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f43892r;

    /* JADX INFO: renamed from: s */
    public final ArrayList f43893s;

    /* JADX INFO: renamed from: t */
    public t07 f43894t;

    /* JADX INFO: renamed from: u */
    public vo0 f43895u;

    /* JADX INFO: renamed from: v */
    public xf8 f43896v;

    /* JADX INFO: renamed from: w */
    public xf8 f43897w;

    public zt0(tx9 tx9Var, id0 id0Var) {
        e60 e60Var = new e60(0, vn0.f37322a, vn0.class, "nowMs", "nowMs()J", 0, (byte) 9);
        se7 se7Var = id0Var.f14322p;
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 5);
        this.f43875a = tx9Var;
        this.f43876b = se7Var;
        this.f43877c = e60Var;
        this.f43878d = c0850ww;
        this.f43879e = yb4.m12578h(new op0((byte) 11));
        this.f43880f = new xf5();
        this.f43881g = new xf5();
        this.f43882h = new xf5();
        e65.m2786j();
        this.f43883i = new LinkedHashMap();
        this.f43884j = new LinkedHashMap();
        this.f43886l = new LinkedHashMap();
        this.f43887m = new LinkedHashMap();
        this.f43888n = new LinkedHashMap();
        this.f43889o = new LinkedHashMap();
        this.f43890p = new LinkedHashMap();
        this.f43891q = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(new xf5());
        }
        this.f43892r = arrayList;
        ArrayList arrayList2 = new ArrayList(16);
        for (int i2 = 0; i2 < 16; i2++) {
            arrayList2.add(new xf5());
        }
        this.f43893s = arrayList2;
    }

    /* JADX INFO: renamed from: d */
    public static Object m13121d(zt0 zt0Var, String str, Boolean bool, fu0 fu0Var, String str2, int i, zo8 zo8Var, int i2) {
        String str3 = (i2 & 1) != 0 ? null : str;
        Boolean bool2 = (i2 & 2) != 0 ? null : bool;
        fu0 fu0Var2 = (i2 & 4) != 0 ? null : fu0Var;
        String str4 = (i2 & 8) != 0 ? null : str2;
        if ((i2 & 16) != 0) {
            i = 20;
        }
        return zt0Var.m13139s(new dt0(str3, bool2, fu0Var2, zt0Var, str4, i, null), zo8Var);
    }

    /* JADX INFO: renamed from: f */
    public static Object m13122f(zt0 zt0Var, String str, String str2, zo8 zo8Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return zt0Var.m13139s(new gt0(zt0Var, str, str2, null), zo8Var);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m13123i(String str) {
        Object oq7Var;
        String str2;
        String str3;
        try {
            vd9 vd9VarM8844c = qp4.m8844c(str);
            oq7Var = Boolean.valueOf(z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) && !nl8.m7654p0(vd9VarM8844c.f36919i) && ((str2 = vd9VarM8844c.f36923m) == null || str2.length() == 0) && ((str3 = vd9VarM8844c.f36924n) == null || str3.length() == 0));
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        Object obj = Boolean.FALSE;
        if (oq7Var instanceof oq7) {
            oq7Var = obj;
        }
        return ((Boolean) oq7Var).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    public static Object m13124k(zt0 zt0Var, String str, String str2, String str3, zo8 zo8Var, int i) {
        return zt0Var.m13139s(new pt0(str, (i & 8) != 0 ? 20 : 3, (i & 2) != 0 ? null : str2, zt0Var, (i & 4) != 0 ? null : str3, (nn1) null), zo8Var);
    }

    /* JADX INFO: renamed from: o */
    public static Object m13125o(zt0 zt0Var, t07 t07Var, y73 y73Var, m83 m83Var, zo8 zo8Var) {
        zt0Var.getClass();
        return zt0Var.m13131g(t07Var, new st0(y73Var, false, m83Var, zt0Var, t07Var, (nn1) null), zo8Var);
    }

    /* JADX INFO: renamed from: r */
    public static void m13126r(kl0 kl0Var) {
        String str = kl0Var.f18227a;
        nl0 nl0Var = kl0Var.f18229c;
        if (nl8.m7654p0(str) || kl0Var.f18230d < 0) {
            fr2.m3618q("Invalid badge catalog collection");
            return;
        }
        String str2 = nl0Var.f24016c;
        if (str2 != null && !nl8.m7654p0(str2) && !m13123i(str2)) {
            fr2.m3618q("Badge catalog cover must use a public HTTPS URL");
            return;
        }
        String str3 = nl0Var.f24017d;
        if (str3 == null || nl8.m7654p0(str3) || m13123i(str3)) {
            return;
        }
        fr2.m3618q("Badge catalog header must use a public HTTPS URL");
    }

    /* JADX INFO: renamed from: a */
    public final String m13127a(t07 t07Var) {
        String str = (String) this.f43878d.mo240b();
        if (str == null) {
            throw new du0();
        }
        if (z14.m12812k(this.f43876b.f32186i.getValue(), t07Var)) {
            return "Bearer ".concat(str);
        }
        throw new du0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Serializable m13128b(String str, nn1 nn1Var) {
        ys0 ys0Var;
        xf5 xf5Var;
        if (nn1Var instanceof ys0) {
            ys0Var = (ys0) nn1Var;
            int i = ys0Var.f42292p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ys0Var.f42292p = i - Integer.MIN_VALUE;
            } else {
                ys0Var = new ys0(this, nn1Var);
            }
        } else {
            ys0Var = new ys0(this, nn1Var);
        }
        Object obj = ys0Var.f42290n;
        int i2 = ys0Var.f42292p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            ys0Var.f42288l = str;
            xf5Var = this.f43880f;
            ys0Var.f42289m = xf5Var;
            ys0Var.f42292p = 1;
            Object objMo11012f = xf5Var.mo11012f(ys0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = ys0Var.f42289m;
            String str2 = ys0Var.f42288l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            m13138q();
            Object objM13129c = m13129c(this.f43889o, str, 300000L);
            Object obj2 = (Map) m13129c(this.f43891q, str, 300000L);
            if (obj2 == null) {
                obj2 = xn2.f40641i;
            }
            return new ox5(objM13129c, obj2);
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m13129c(LinkedHashMap linkedHashMap, Object obj, long j) {
        ss0 ss0Var = (ss0) linkedHashMap.remove(obj);
        if (ss0Var == null) {
            return null;
        }
        long jLongValue = ((Number) this.f43877c.mo240b()).longValue();
        long j2 = ss0Var.f32786b;
        if (jLongValue < j2 || jLongValue - j2 >= j) {
            return null;
        }
        linkedHashMap.put(obj, ss0Var);
        return ss0Var.f32785a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m13130e(ps0 ps0Var, String str, int i, pn1 pn1Var) {
        et0 et0Var;
        xf5 xf5Var;
        Set set;
        if (pn1Var instanceof et0) {
            et0Var = (et0) pn1Var;
            int i2 = et0Var.f8357q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                et0Var.f8357q = i2 - Integer.MIN_VALUE;
            } else {
                et0Var = new et0(this, pn1Var);
            }
        } else {
            et0Var = new et0(this, pn1Var);
        }
        Object obj = et0Var.f8355o;
        int i3 = et0Var.f8357q;
        int i4 = 400;
        if (i3 == 0) {
            yy4.m12769w(obj);
            if (1 > i || i >= 51) {
                return new vo0(i4, "INVALID_BADGE_PAGE_LIMIT");
            }
            et0Var.f8352l = ps0Var;
            et0Var.f8353m = str;
            xf5Var = this.f43880f;
            et0Var.f8354n = xf5Var;
            et0Var.f8357q = 1;
            Object objMo11012f = xf5Var.mo11012f(et0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = et0Var.f8354n;
            str = et0Var.f8353m;
            ps0 ps0Var2 = et0Var.f8352l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            ps0Var = ps0Var2;
        }
        try {
            m13138q();
            return (str == null || ((set = (Set) this.f43888n.get(ps0Var)) != null && set.contains(str))) ? null : new vo0(i4, "INVALID_BADGE_CURSOR");
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
    
        if (r0 == r11) goto L66;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m13131g(p000.t07 r19, p000.st0 r20, p000.pn1 r21) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zt0.m13131g(t07, st0, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m13132h(nn1 nn1Var) {
        jt0 jt0Var;
        xf5 xf5Var;
        if (nn1Var instanceof jt0) {
            jt0Var = (jt0) nn1Var;
            int i = jt0Var.f16758o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jt0Var.f16758o = i - Integer.MIN_VALUE;
            } else {
                jt0Var = new jt0(this, nn1Var);
            }
        } else {
            jt0Var = new jt0(this, nn1Var);
        }
        Object obj = jt0Var.f16756m;
        int i2 = jt0Var.f16758o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = this.f43880f;
            jt0Var.f16755l = xf5Var2;
            jt0Var.f16758o = 1;
            Object objMo11012f = xf5Var2.mo11012f(jt0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = jt0Var.f16755l;
            yy4.m12769w(obj);
        }
        try {
            m13138q();
            this.f43885k++;
            this.f43883i.clear();
            this.f43884j.clear();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m13133j(ij0 ij0Var, nn1 nn1Var) throws Throwable {
        kt0 kt0Var;
        ij0 ij0Var2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (nn1Var instanceof kt0) {
            kt0Var = (kt0) nn1Var;
            int i = kt0Var.f18560p;
            if ((i & Integer.MIN_VALUE) != 0) {
                kt0Var.f18560p = i - Integer.MIN_VALUE;
            } else {
                kt0Var = new kt0(this, nn1Var);
            }
        } else {
            kt0Var = new kt0(this, nn1Var);
        }
        Object objM13139s = kt0Var.f18558n;
        int i2 = kt0Var.f18560p;
        byte b = 2;
        nn1 nn1Var2 = null;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM13139s);
                kt0Var.f18556l = ij0Var;
                xf5 xf5Var3 = this.f43881g;
                kt0Var.f18557m = xf5Var3;
                kt0Var.f18560p = 1;
                if (xf5Var3.mo11012f(kt0Var) != obj) {
                    ij0Var2 = ij0Var;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = kt0Var.f18557m;
                try {
                    yy4.m12769w(objM13139s);
                    qq7 qq7Var = (qq7) objM13139s;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = kt0Var.f18557m;
            ij0Var2 = kt0Var.f18556l;
            yy4.m12769w(objM13139s);
            m83 c0349je = new C0349je(this, ij0Var2, nn1Var2, b);
            kt0Var.f18556l = null;
            kt0Var.f18557m = xf5Var;
            kt0Var.f18560p = 2;
            objM13139s = m13139s(c0349je, kt0Var);
            if (objM13139s != obj) {
                xf5Var2 = xf5Var;
                qq7 qq7Var2 = (qq7) objM13139s;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return obj;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: l */
    public final Object m13134l(t07 t07Var, List list, pn1 pn1Var) {
        qt0 qt0Var;
        xf5 xf5Var;
        LinkedHashMap linkedHashMap = this.f43889o;
        if (pn1Var instanceof qt0) {
            qt0Var = (qt0) pn1Var;
            int i = qt0Var.f29316q;
            if ((i & Integer.MIN_VALUE) != 0) {
                qt0Var.f29316q = i - Integer.MIN_VALUE;
            } else {
                qt0Var = new qt0(this, pn1Var);
            }
        } else {
            qt0Var = new qt0(this, pn1Var);
        }
        Object obj = qt0Var.f29314o;
        int i2 = qt0Var.f29316q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qt0Var.f29311l = t07Var;
            qt0Var.f29312m = list;
            xf5Var = this.f43880f;
            qt0Var.f29313n = xf5Var;
            qt0Var.f29316q = 1;
            Object objMo11012f = xf5Var.mo11012f(qt0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = qt0Var.f29313n;
            list = qt0Var.f29312m;
            t07 t07Var2 = qt0Var.f29311l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            t07Var = t07Var2;
        }
        try {
            m13138q();
            if (z14.m12812k(this.f43894t, t07Var)) {
                for (kl0 kl0Var : list) {
                    Object obj2 = kl0Var.f18227a;
                    ss0 ss0Var = (ss0) linkedHashMap.get(obj2);
                    kl0 kl0Var2 = ss0Var != null ? (kl0) ss0Var.f32785a : null;
                    if (kl0Var2 != null) {
                        long j = kl0Var2.f18228b;
                        long j2 = kl0Var.f18228b;
                        if (j <= j2) {
                            if (j != j2 || kl0Var2.f18230d != kl0Var.f18230d) {
                                this.f43890p.remove(obj2);
                                this.f43891q.remove(obj2);
                            }
                        }
                    }
                    m13136n(linkedHashMap, obj2, kl0Var, 64);
                }
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: m */
    public final Object m13135m(t07 t07Var, ps0 ps0Var, String str, String str2, pn1 pn1Var) {
        rt0 rt0Var;
        xf5 xf5Var;
        Object next;
        LinkedHashMap linkedHashMap = this.f43888n;
        if (pn1Var instanceof rt0) {
            rt0Var = (rt0) pn1Var;
            int i = rt0Var.f31111s;
            if ((i & Integer.MIN_VALUE) != 0) {
                rt0Var.f31111s = i - Integer.MIN_VALUE;
            } else {
                rt0Var = new rt0(this, pn1Var);
            }
        } else {
            rt0Var = new rt0(this, pn1Var);
        }
        Object obj = rt0Var.f31109q;
        int i2 = rt0Var.f31111s;
        if (i2 == 0) {
            yy4.m12769w(obj);
            rt0Var.f31104l = t07Var;
            rt0Var.f31105m = ps0Var;
            rt0Var.f31106n = str;
            rt0Var.f31107o = str2;
            xf5Var = this.f43880f;
            rt0Var.f31108p = xf5Var;
            rt0Var.f31111s = 1;
            Object objMo11012f = xf5Var.mo11012f(rt0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = rt0Var.f31108p;
            str2 = rt0Var.f31107o;
            str = rt0Var.f31106n;
            ps0Var = rt0Var.f31105m;
            t07 t07Var2 = rt0Var.f31104l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            t07Var = t07Var2;
        }
        try {
            m13138q();
            if (z14.m12812k(this.f43894t, t07Var)) {
                Set linkedHashSet = (Set) linkedHashMap.remove(ps0Var);
                if (str == null || linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                if (str2 != null) {
                    linkedHashSet.remove(str2);
                    linkedHashSet.add(str2);
                }
                while (linkedHashSet.size() > 256) {
                    linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                }
                if (!linkedHashSet.isEmpty()) {
                    linkedHashMap.put(ps0Var, linkedHashSet);
                }
                while (linkedHashMap.size() > 32) {
                    Set setKeySet = linkedHashMap.keySet();
                    setKeySet.getClass();
                    Iterator it = setKeySet.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((ps0) next).f27756b == null);
                    ps0 ps0Var2 = (ps0) next;
                    if (ps0Var2 == null) {
                        Set setKeySet2 = linkedHashMap.keySet();
                        setKeySet2.getClass();
                        ps0Var2 = (ps0) xb1.m12057h0(setKeySet2);
                    }
                    linkedHashMap.remove(ps0Var2);
                }
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m13136n(LinkedHashMap linkedHashMap, Object obj, Object obj2, int i) {
        linkedHashMap.remove(obj);
        linkedHashMap.put(obj, new ss0(((Number) this.f43877c.mo240b()).longValue(), obj2));
        while (linkedHashMap.size() > i) {
            linkedHashMap.remove(xb1.m12057h0(linkedHashMap.keySet()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (r6 != r8) goto L26;
     */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m13137p(p000.t07 r21, p000.v02 r22, p000.pn1 r23) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zt0.m13137p(t07, v02, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: q */
    public final void m13138q() {
        t07 t07Var = (t07) this.f43876b.f32186i.getValue();
        if (z14.m12812k(this.f43894t, t07Var)) {
            return;
        }
        this.f43894t = t07Var;
        this.f43886l.clear();
        this.f43885k++;
        this.f43883i.clear();
        this.f43884j.clear();
        this.f43887m.clear();
        this.f43888n.clear();
        this.f43889o.clear();
        this.f43890p.clear();
        this.f43891q.clear();
        this.f43895u = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public final Object m13139s(m83 m83Var, nn1 nn1Var) {
        wt0 wt0Var;
        m83 m83Var2;
        xf5 xf5Var;
        nn1 nn1Var2;
        if (nn1Var instanceof wt0) {
            wt0Var = (wt0) nn1Var;
            int i = wt0Var.f39262p;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt0Var.f39262p = i - Integer.MIN_VALUE;
            } else {
                wt0Var = new wt0(this, nn1Var);
            }
        } else {
            wt0Var = new wt0(this, nn1Var);
        }
        Object obj = wt0Var.f39260n;
        int i2 = wt0Var.f39262p;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                wt0Var.f39258l = (zo8) m83Var;
                xf5 xf5Var2 = this.f43880f;
                wt0Var.f39259m = xf5Var2;
                wt0Var.f39262p = 1;
                if (xf5Var2.mo11012f(wt0Var) != ap1Var) {
                    m83Var2 = m83Var;
                    xf5Var = xf5Var2;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                return obj;
            }
            xf5Var = wt0Var.f39259m;
            m83 m83Var3 = (m83) wt0Var.f39258l;
            yy4.m12769w(obj);
            m83Var2 = m83Var3;
            m13138q();
            t07 t07Var = (t07) this.f43876b.f32186i.getValue();
            xf5Var.mo11013g(null);
            if (t07Var == null) {
                return new nq7(yo0.f42122i);
            }
            on0 on0Var = new on0((Object) this, t07Var, m83Var2, nn1Var2, (byte) 1);
            wt0Var.f39258l = null;
            wt0Var.f39259m = null;
            wt0Var.f39262p = 2;
            Object objM5370t = iz1.m5370t(on0Var, wt0Var);
            return objM5370t == ap1Var ? ap1Var : objM5370t;
        } catch (Throwable th) {
            xf5Var.mo11013g(null);
            throw th;
        }
        nn1Var2 = null;
    }
}
