package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 extends gk9 {

    /* JADX INFO: renamed from: A */
    public long f1743A;

    /* JADX INFO: renamed from: B */
    public long f1744B;

    /* JADX INFO: renamed from: C */
    public Long f1745C;

    /* JADX INFO: renamed from: b */
    public final b46 f1746b;

    /* JADX INFO: renamed from: c */
    public final ww1 f1747c;

    /* JADX INFO: renamed from: d */
    public final se7 f1748d;

    /* JADX INFO: renamed from: e */
    public final qe7 f1749e;

    /* JADX INFO: renamed from: f */
    public final se7 f1750f;

    /* JADX INFO: renamed from: g */
    public final se7 f1751g;

    /* JADX INFO: renamed from: h */
    public final u11 f1752h;

    /* JADX INFO: renamed from: i */
    public final w73 f1753i;

    /* JADX INFO: renamed from: j */
    public final w73 f1754j;

    /* JADX INFO: renamed from: k */
    public final mg8 f1755k;

    /* JADX INFO: renamed from: l */
    public final se7 f1756l;

    /* JADX INFO: renamed from: m */
    public final mg8 f1757m;

    /* JADX INFO: renamed from: n */
    public final mg8 f1758n;

    /* JADX INFO: renamed from: o */
    public final xf5 f1759o;

    /* JADX INFO: renamed from: p */
    public final LinkedHashSet f1760p;

    /* JADX INFO: renamed from: q */
    public xf8 f1761q;

    /* JADX INFO: renamed from: r */
    public t07 f1762r;

    /* JADX INFO: renamed from: s */
    public long f1763s;

    /* JADX INFO: renamed from: t */
    public qp1 f1764t;

    /* JADX INFO: renamed from: u */
    public hi8 f1765u;

    /* JADX INFO: renamed from: v */
    public xf8 f1766v;

    /* JADX INFO: renamed from: w */
    public xf8 f1767w;

    /* JADX INFO: renamed from: x */
    public xf8 f1768x;

    /* JADX INFO: renamed from: y */
    public xf8 f1769y;

    /* JADX INFO: renamed from: z */
    public xf8 f1770z;

    public aw3(b46 b46Var, ww1 ww1Var, id0 id0Var, t17 t17Var, wo6 wo6Var) {
        se7 se7Var = id0Var.f14322p;
        qe7 qe7Var = t17Var.f33239l;
        se7 se7Var2 = t17Var.f33241n;
        se7 se7Var3 = t17Var.f33243p;
        byte b = 0;
        u11 u11Var = new u11(wo6Var, null, true ? 1 : 0);
        zh3 zh3Var = new zh3((byte) 20);
        zh3 zh3Var2 = new zh3((byte) 21);
        this.f1746b = b46Var;
        this.f1747c = ww1Var;
        this.f1748d = se7Var;
        this.f1749e = qe7Var;
        this.f1750f = se7Var2;
        this.f1751g = se7Var3;
        this.f1752h = u11Var;
        this.f1753i = zh3Var;
        this.f1754j = zh3Var2;
        Object value = se7Var.f32186i.getValue();
        boolean z = false;
        mg8 mg8VarM51e = a25.m51e(new pv3(b == true ? 1 : 0, value != null, z, 16777199));
        this.f1755k = mg8VarM51e;
        this.f1756l = ni0.m7572t(mg8VarM51e);
        this.f1757m = a25.m51e(Boolean.FALSE);
        this.f1758n = a25.m51e(Boolean.TRUE);
        this.f1759o = new xf5();
        this.f1760p = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    /* JADX INFO: renamed from: A */
    public final void m653A() {
        int iIntValue;
        mg8 mg8Var = this.f1756l.f32186i;
        if (((pv3) mg8Var.getValue()).f27934p) {
            int i = ((pv3) mg8Var.getValue()).f27928j;
            Integer numValueOf = Integer.valueOf(i);
            if (i <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = 1;
        }
        m654B(iIntValue, true);
    }

    /* JADX INFO: renamed from: B */
    public final void m654B(int i, boolean z) {
        String str;
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f1756l.f32186i;
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || (str = ((pv3) mg8Var2.getValue()).f27919a) == null || !((pv3) mg8Var2.getValue()).m8514c() || ((pv3) mg8Var2.getValue()).f27924f || i < 1 || ((pv3) mg8Var2.getValue()).f27931m) {
            return;
        }
        xf8 xf8Var = this.f1768x;
        if ((xf8Var == null || !xf8Var.mo892g()) && ((Number) this.f1754j.mo240b()).longValue() >= this.f1744B) {
            long j = this.f1743A;
            boolean z2 = ((pv3) mg8Var2.getValue()).f27934p;
            do {
                mg8Var = this.f1755k;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, true, null, false, false, null, false, null, false, null, null, null, false, 16764927)));
            this.f1768x = m668z(t07Var, new tv3(this, str, i, t07Var, j, z2, z, null));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m655C() {
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f1756l.f32186i;
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || !((pv3) mg8Var2.getValue()).m8514c() || ((pv3) mg8Var2.getValue()).f27924f) {
            return;
        }
        xf8 xf8Var = this.f1769y;
        if (xf8Var == null || !xf8Var.mo892g()) {
            do {
                mg8Var = this.f1755k;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, false, false, null, true, null, false, null, null, null, false, 16383999)));
            this.f1769y = m668z(t07Var, new uv3(this, t07Var, null, (byte) 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public final Object m656D(t07 t07Var, long j, pn1 pn1Var) {
        vv3 vv3Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        hi8 hi8Var;
        t07 t07Var2;
        long j2;
        if (pn1Var instanceof vv3) {
            vv3Var = (vv3) pn1Var;
            int i = vv3Var.f37613q;
            if ((i & Integer.MIN_VALUE) != 0) {
                vv3Var.f37613q = i - Integer.MIN_VALUE;
            } else {
                vv3Var = new vv3(this, pn1Var);
            }
        } else {
            vv3Var = new vv3(this, pn1Var);
        }
        Object obj = vv3Var.f37611o;
        int i2 = vv3Var.f37613q;
        boolean zM666x = false;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                vv3Var.f37608l = t07Var;
                xf5Var = this.f1759o;
                vv3Var.f37609m = xf5Var;
                vv3Var.f37610n = j;
                vv3Var.f37613q = 1;
                if (xf5Var.mo11012f(vv3Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = vv3Var.f37610n;
                xf5Var2 = vv3Var.f37609m;
                t07Var2 = vv3Var.f37608l;
                try {
                    try {
                        yy4.m12769w(obj);
                        zM666x = m666x(j2, t07Var2);
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (IOException unused) {
                }
                Boolean boolValueOf = Boolean.valueOf(zM666x);
                xf5Var2.mo11013g(null);
                return boolValueOf;
            }
            j = vv3Var.f37610n;
            xf5 xf5Var3 = vv3Var.f37609m;
            t07 t07Var3 = vv3Var.f37608l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            t07Var = t07Var3;
            if (m666x(j, t07Var) && (hi8Var = this.f1765u) != null) {
                String str = t07Var.f33184a;
                String strM12561a = ya6.m12561a(str, AbstractC0454m7.m7106a(str));
                if (strM12561a != null) {
                    try {
                        ww1 ww1Var = this.f1747c;
                        vv3Var.f37608l = t07Var;
                        vv3Var.f37609m = xf5Var;
                        vv3Var.f37610n = j;
                        vv3Var.f37613q = 2;
                        if (ww1Var.m11697d(strM12561a, hi8Var, vv3Var) != ap1Var) {
                            t07Var2 = t07Var;
                            j2 = j;
                            xf5Var2 = xf5Var;
                            zM666x = m666x(j2, t07Var2);
                            Boolean boolValueOf2 = Boolean.valueOf(zM666x);
                            xf5Var2.mo11013g(null);
                            return boolValueOf2;
                        }
                        return ap1Var;
                    } catch (IOException unused2) {
                        xf5Var2 = xf5Var;
                    }
                }
            }
            xf5Var2 = xf5Var;
            Boolean boolValueOf3 = Boolean.valueOf(zM666x);
            xf5Var2.mo11013g(null);
            return boolValueOf3;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m657E(jv3 jv3Var) {
        xf8 xf8Var;
        mg8 mg8Var = this.f1756l.f32186i;
        jv3Var.getClass();
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        boolean z = false;
        if (t07Var == null || ((pv3) mg8Var.getValue()).f27923e || ((pv3) mg8Var.getValue()).f27924f || ((pv3) mg8Var.getValue()).m8513b() || ((pv3) mg8Var.getValue()).f27938t || ((xf8Var = this.f1766v) != null && xf8Var.mo892g())) {
            return false;
        }
        LinkedHashSet linkedHashSet = this.f1760p;
        Iterator it = xb1.m12040T0(linkedHashSet).iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashSet.clear();
        this.f1764t = null;
        this.f1765u = null;
        this.f1743A++;
        this.f1768x = null;
        this.f1767w = null;
        this.f1769y = null;
        this.f1770z = null;
        this.f1744B = 0L;
        this.f1745C = null;
        this.f1755k.m7181m(null, new pv3(jv3Var, z, ((t48) this.f1750f.f32186i.getValue()).f33359b, 8388605));
        m668z(t07Var, new wv3(this, t07Var, null));
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final void m658F() {
        String str;
        mg8 mg8Var = this.f1756l.f32186i;
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || (str = ((pv3) mg8Var.getValue()).f27919a) == null || ((pv3) mg8Var.getValue()).f27924f) {
            return;
        }
        xf8 xf8Var = this.f1767w;
        if ((xf8Var == null || !xf8Var.mo892g()) && ((Number) this.f1754j.mo240b()).longValue() >= this.f1744B && !((t48) this.f1750f.f32186i.getValue()).f33360c) {
            this.f1767w = m668z(t07Var, new C0631r(this, t07Var, (Object) str, (nn1) null, (byte) 5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:73:0x0104  */
    /* JADX WARN: Code duplicated, block: B:74:0x0107  */
    /* JADX WARN: Code duplicated, block: B:76:0x010a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0115  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x014e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0171 A[LOOP:1: B:99:0x0171->B:120:?, LOOP_START] */
    /* JADX INFO: renamed from: G */
    public final Object m659G(t07 t07Var, long j, pn1 pn1Var) throws Throwable {
        xv3 xv3Var;
        String strM12561a;
        long j2;
        xf5 xf5Var;
        t07 t07Var2;
        xf5 xf5Var2;
        t07 t07Var3;
        Object value;
        hi8 hi8Var;
        Object value2;
        pv3 pv3Var;
        String str;
        jv3 jv3Var;
        boolean z;
        x36 x36Var;
        String str2;
        C0556oz c0556oz;
        String strM5641b;
        x36 x36Var2;
        C0556oz c0556oz2;
        String str3;
        jv3 jv3Var2;
        t07 t07Var4 = t07Var;
        if (pn1Var instanceof xv3) {
            xv3Var = (xv3) pn1Var;
            int i = xv3Var.f40958r;
            if ((i & Integer.MIN_VALUE) != 0) {
                xv3Var.f40958r = i - Integer.MIN_VALUE;
            } else {
                xv3Var = new xv3(this, pn1Var);
            }
        } else {
            xv3Var = new xv3(this, pn1Var);
        }
        Object obj = xv3Var.f40956p;
        int i2 = xv3Var.f40958r;
        mg8 mg8Var = this.f1755k;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                String str4 = t07Var4.f33184a;
                strM12561a = ya6.m12561a(str4, AbstractC0454m7.m7106a(str4));
                if (strM12561a != null) {
                    try {
                        xf5Var = this.f1759o;
                        xv3Var.f40952l = t07Var4;
                        xv3Var.f40953m = strM12561a;
                        xv3Var.f40954n = xf5Var;
                        j2 = j;
                        try {
                            xv3Var.f40955o = j2;
                            xv3Var.f40958r = 1;
                            if (xf5Var.mo11012f(xv3Var) != ap1Var) {
                                t07Var2 = t07Var4;
                            }
                            return ap1Var;
                        } catch (IOException unused) {
                            if (m666x(j2, t07Var4)) {
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, jd4.m5641b(mc4.f21921v3, new Object[0]), false, false, null, false, null, false, null, null, null, false, 16769007)));
                            }
                            return dc9Var;
                        }
                    } catch (IOException unused2) {
                        j2 = j;
                    }
                }
                return dc9Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j3 = xv3Var.f40955o;
                xf5Var2 = xv3Var.f40954n;
                t07Var3 = xv3Var.f40952l;
                try {
                    yy4.m12769w(obj);
                    j2 = j3;
                    try {
                        hi8Var = (hi8) obj;
                        try {
                            xf5Var2.mo11013g(null);
                            if (m666x(j2, t07Var3)) {
                                this.f1765u = hi8Var;
                                do {
                                    value2 = mg8Var.getValue();
                                    pv3Var = (pv3) value2;
                                    if (hi8Var != null) {
                                        str = hi8Var.f12857a;
                                    } else {
                                        str = null;
                                    }
                                    if (hi8Var != null || (str3 = hi8Var.f12858b) == null) {
                                        jv3Var = null;
                                    } else {
                                        int iHashCode = str3.hashCode();
                                        if (iHashCode != -1998723398) {
                                            if (iHashCode != -737882127) {
                                                if (iHashCode == -338991482 && str3.equals("soundcloud")) {
                                                    jv3Var2 = jv3.SOUNDCLOUD;
                                                } else {
                                                    jv3Var2 = null;
                                                }
                                            } else if (str3.equals("yandex")) {
                                                jv3Var2 = jv3.YANDEX_MUSIC;
                                            } else {
                                                jv3Var2 = null;
                                            }
                                        } else if (str3.equals("spotify")) {
                                            jv3Var2 = jv3.SPOTIFY;
                                        } else {
                                            jv3Var2 = null;
                                        }
                                        jv3Var = jv3Var2;
                                    }
                                    if (hi8Var != null) {
                                        x36Var = hi8Var.f12861e;
                                        z = hi8Var.f12862f;
                                    } else {
                                        z = false;
                                        x36Var = null;
                                    }
                                    if (hi8Var != null || (c0556oz2 = hi8Var.f12864h) == null) {
                                        str2 = null;
                                    } else {
                                        str2 = c0556oz2.f26496a;
                                    }
                                    if (hi8Var != null) {
                                        c0556oz = hi8Var.f12864h;
                                    } else {
                                        c0556oz = null;
                                    }
                                    if (c0556oz != null) {
                                        strM5641b = jd4.m5641b(mc4.f21654e1, new Object[0]);
                                    } else {
                                        strM5641b = null;
                                    }
                                } while (!mg8Var.m7179k(value2, pv3.m8512a(pv3Var, str, jv3Var, x36Var, false, false, null, null, 0L, 0, null, 0, false, null, false, z, null, false, null, false, str2, strM5641b, null, false, 13598696)));
                                if (hi8Var != null) {
                                    m658F();
                                    x36Var2 = hi8Var.f12861e;
                                    if (z14.m12812k(x36Var2 != null ? x36Var2.f39674c : null, "COMPLETED")) {
                                        m653A();
                                        return dc9Var;
                                    }
                                }
                            }
                        } catch (IOException unused3) {
                            t07Var4 = t07Var3;
                            if (m666x(j2, t07Var4)) {
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, jd4.m5641b(mc4.f21921v3, new Object[0]), false, false, null, false, null, false, null, null, null, false, 16769007)));
                            }
                        }
                        return dc9Var;
                    } catch (Throwable th) {
                        th = th;
                        t07Var2 = t07Var3;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j2 = j3;
                    t07Var2 = t07Var3;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            j2 = xv3Var.f40955o;
            xf5 xf5Var3 = xv3Var.f40954n;
            strM12561a = xv3Var.f40953m;
            t07Var2 = xv3Var.f40952l;
            try {
                yy4.m12769w(obj);
                xf5Var = xf5Var3;
            } catch (IOException unused4) {
                t07Var4 = t07Var2;
                if (m666x(j2, t07Var4)) {
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, jd4.m5641b(mc4.f21921v3, new Object[0]), false, false, null, false, null, false, null, null, null, false, 16769007)));
                }
                return dc9Var;
            }
            ww1 ww1Var = this.f1747c;
            xv3Var.f40952l = t07Var2;
            xv3Var.f40953m = null;
            xv3Var.f40954n = xf5Var;
            xv3Var.f40955o = j2;
            xv3Var.f40958r = 2;
            Object objM11696c = ww1Var.m11696c(strM12561a, xv3Var);
            if (objM11696c != ap1Var) {
                xf5Var2 = xf5Var;
                t07Var3 = t07Var2;
                obj = objM11696c;
                hi8Var = (hi8) obj;
                xf5Var2.mo11013g(null);
                if (m666x(j2, t07Var3)) {
                    this.f1765u = hi8Var;
                    do {
                        value2 = mg8Var.getValue();
                        pv3Var = (pv3) value2;
                        if (hi8Var != null) {
                            str = hi8Var.f12857a;
                        } else {
                            str = null;
                        }
                        if (hi8Var != null) {
                            jv3Var = null;
                        } else {
                            jv3Var = null;
                        }
                        if (hi8Var != null) {
                            x36Var = hi8Var.f12861e;
                            z = hi8Var.f12862f;
                        } else {
                            z = false;
                            x36Var = null;
                        }
                        if (hi8Var != null) {
                            str2 = null;
                        } else {
                            str2 = null;
                        }
                        if (hi8Var != null) {
                            c0556oz = hi8Var.f12864h;
                        } else {
                            c0556oz = null;
                        }
                        if (c0556oz != null) {
                            strM5641b = jd4.m5641b(mc4.f21654e1, new Object[0]);
                        } else {
                            strM5641b = null;
                        }
                    } while (!mg8Var.m7179k(value2, pv3.m8512a(pv3Var, str, jv3Var, x36Var, false, false, null, null, 0L, 0, null, 0, false, null, false, z, null, false, null, false, str2, strM5641b, null, false, 13598696)));
                    if (hi8Var != null) {
                        m658F();
                        x36Var2 = hi8Var.f12861e;
                        if (z14.m12812k(x36Var2 != null ? x36Var2.f39674c : null, "COMPLETED")) {
                            m653A();
                            return dc9Var;
                        }
                    }
                }
                return dc9Var;
            }
            return ap1Var;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m660H() {
        qp1 qp1Var;
        mg8 mg8Var;
        Object value;
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || (qp1Var = this.f1764t) == null) {
            return;
        }
        xf8 xf8Var = this.f1766v;
        if ((xf8Var == null || !xf8Var.mo892g()) && ((Number) this.f1754j.mo240b()).longValue() >= this.f1744B) {
            do {
                mg8Var = this.f1755k;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, null, null, null, true, false, null, null, 0L, 0, null, 0, false, null, false, false, null, false, null, false, null, null, null, false, 16769015)));
            this.f1766v = m668z(t07Var, new C0631r(this, t07Var, (Object) qp1Var, (nn1) null, (byte) 6));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m661a() {
        se7 se7Var = this.f1756l;
        mg8 mg8Var = se7Var.f32186i;
        if (((pv3) mg8Var.getValue()).f27924f || ((Number) this.f1754j.mo240b()).longValue() < this.f1744B) {
            return;
        }
        hi8 hi8Var = this.f1765u;
        C0556oz c0556oz = hi8Var != null ? hi8Var.f12864h : null;
        if (c0556oz != null && ((pv3) mg8Var.getValue()).f27940v != null) {
            m663u(null, c0556oz.f26496a);
            return;
        }
        if (this.f1764t != null && ((pv3) mg8Var.getValue()).f27932n != null) {
            m660H();
            return;
        }
        if (!((pv3) mg8Var.getValue()).m8514c()) {
            if (((pv3) mg8Var.getValue()).f27919a != null) {
                m658F();
            }
        } else {
            if (((pv3) mg8Var.getValue()).f27926h.isEmpty()) {
                m653A();
                return;
            }
            Integer num = ((pv3) se7Var.f32186i.getValue()).f27929k;
            if (num != null) {
                m654B(num.intValue(), false);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX INFO: renamed from: t */
    public final void m662t(x36 x36Var, t07 t07Var, long j) {
        String str;
        String strM5641b;
        aw3 aw3Var = this;
        x36 x36Var2 = x36Var;
        mg8 mg8Var = aw3Var.f1756l.f32186i;
        try {
            r00.m9114t0(x36Var2);
            String str2 = x36Var2.f39674c;
            if (((pv3) mg8Var.getValue()).f27924f || !aw3Var.m666x(j, t07Var) || !z14.m12812k(x36Var2.f39672a, ((pv3) mg8Var.getValue()).f27919a)) {
                return;
            }
            String str3 = x36Var2.f39673b;
            hi8 hi8Var = aw3Var.f1765u;
            String str4 = null;
            if (!z14.m12812k(str3, hi8Var != null ? hi8Var.f12858b : null)) {
                return;
            }
            long j2 = x36Var2.f39681j;
            x36 x36Var3 = ((pv3) mg8Var.getValue()).f27921c;
            if (j2 <= (x36Var3 != null ? x36Var3.f39681j : -1L)) {
                return;
            }
            aw3Var.f1764t = null;
            hi8 hi8Var2 = aw3Var.f1765u;
            aw3Var.f1765u = hi8Var2 != null ? hi8.m4539a(hi8Var2, x36Var2, false, null, null, 239) : null;
            while (true) {
                mg8 mg8Var2 = aw3Var.f1755k;
                Object value = mg8Var2.getValue();
                pv3 pv3Var = (pv3) value;
                if (z14.m12812k(str2, "FAILED")) {
                    String str5 = x36Var2.f39684m;
                    if (str5 != null) {
                        switch (str5) {
                            case "IMPORT_SOURCE_NOT_FOUND":
                                strM5641b = jd4.m5641b(mc4.f21305Gb, new Object[0]);
                                break;
                            case "IMPORT_TIMEOUT":
                                strM5641b = jd4.m5641b(mc4.f21620bc, new Object[0]);
                                break;
                            case "IMPORT_INTERRUPTED":
                                strM5641b = jd4.m5641b(mc4.f21635cc, new Object[0]);
                                break;
                            case "IMPORT_TOO_LARGE":
                                strM5641b = jd4.m5641b(mc4.f21276Ec, new Object[0]);
                                break;
                            case "IMPORT_TRACKS_UNAVAILABLE":
                                strM5641b = jd4.m5641b(mc4.f21670f2, new Object[0]);
                                break;
                            default:
                                strM5641b = jd4.m5641b(mc4.f21715i2, new Object[0]);
                                break;
                        }
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21715i2, new Object[0]);
                    }
                    str = strM5641b;
                } else {
                    str = str4;
                }
                mg8 mg8Var3 = mg8Var;
                String str6 = str2;
                if (mg8Var2.m7179k(value, pv3.m8512a(pv3Var, null, null, x36Var, false, false, null, null, 0L, 0, null, 0, false, str, z14.m12812k(str2, "FAILED"), false, null, false, null, false, null, null, null, false, 16752627))) {
                    t07 t07Var2 = (t07) this.f1748d.f32186i.getValue();
                    if (t07Var2 != null) {
                        m668z(t07Var2, new uv3(this, t07Var2, null, (byte) 1));
                    }
                    if (z14.m12812k(str6, "COMPLETED") && ((pv3) mg8Var3.getValue()).f27930l == 0) {
                        m653A();
                        return;
                    }
                    return;
                }
                aw3Var = this;
                x36Var2 = x36Var;
                mg8Var = mg8Var3;
                str2 = str6;
                str4 = null;
            }
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m663u(Integer num, String str) {
        String str2;
        hi8 hi8Var;
        Object next;
        Object value;
        Object value2;
        mg8 mg8Var = this.f1756l.f32186i;
        str.getClass();
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || (str2 = ((pv3) mg8Var.getValue()).f27919a) == null || (hi8Var = this.f1765u) == null) {
            return;
        }
        C0556oz c0556oz = hi8Var.f12864h;
        List list = hi8Var.f12863g;
        if (!((pv3) mg8Var.getValue()).m8514c() || ((pv3) mg8Var.getValue()).f27924f || nl8.m7654p0(str)) {
            return;
        }
        xf8 xf8Var = this.f1770z;
        if ((xf8Var == null || !xf8Var.mo892g()) && ((Number) this.f1754j.mo240b()).longValue() >= this.f1744B) {
            C0556oz c0556oz2 = new C0556oz(str, ((pv3) mg8Var.getValue()).f27934p, num);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!z14.m12812k(((C0556oz) next).f26496a, str));
            C0556oz c0556oz3 = (C0556oz) next;
            mg8 mg8Var2 = this.f1755k;
            if (c0556oz == null && c0556oz3 != null && !c0556oz3.equals(c0556oz2)) {
                do {
                    value2 = mg8Var2.getValue();
                } while (!mg8Var2.m7179k(value2, pv3.m8512a((pv3) value2, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, true, false, null, false, null, false, null, jd4.m5641b(mc4.f21396Mc, new Object[0]), null, false, 10469375)));
                return;
            }
            if (c0556oz != null) {
                c0556oz3 = c0556oz;
            } else if (c0556oz3 == null) {
                c0556oz3 = c0556oz2;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!z14.m12812k(((C0556oz) obj).f26496a, c0556oz3.f26496a)) {
                    arrayList.add(obj);
                }
            }
            this.f1765u = hi8.m4539a(hi8Var, null, false, xb1.m12074y0(arrayList, c0556oz3), c0556oz3, 63);
            do {
                value = mg8Var2.getValue();
            } while (!mg8Var2.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, false, false, null, false, null, true, c0556oz3.f26496a, null, null, false, 8912895)));
            this.f1770z = m668z(t07Var, new jn0(this, t07Var, str2, c0556oz3, (nn1) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: v */
    public final Object m664v(pn1 pn1Var) {
        qv3 qv3Var;
        mg8 mg8Var = this.f1750f.f32186i;
        if (pn1Var instanceof qv3) {
            qv3Var = (qv3) pn1Var;
            int i = qv3Var.f29389n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qv3Var.f29389n = i - Integer.MIN_VALUE;
            } else {
                qv3Var = new qv3(this, pn1Var);
            }
        } else {
            qv3Var = new qv3(this, pn1Var);
        }
        Object obj = qv3Var.f29387l;
        int i2 = qv3Var.f29389n;
        nn1 nn1Var = null;
        dc9 dc9Var = dc9.f5870a;
        if (i2 != 0) {
            if (i2 == 1) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (!((t48) mg8Var.getValue()).f33359b && !((t48) mg8Var.getValue()).f33360c) {
            rv3 rv3Var = new rv3(this, nn1Var, (byte) 0);
            qv3Var.f29389n = 1;
            Object objM9501P = s05.m9501P(1500L, rv3Var, qv3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9501P == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m665w(jv3 jv3Var, d46 d46Var) {
        String str;
        mg8 mg8Var;
        Object value;
        mg8 mg8Var2 = this.f1756l.f32186i;
        t07 t07Var = (t07) this.f1748d.f32186i.getValue();
        if (t07Var == null || !z14.m12812k(this.f1762r, t07Var) || ((pv3) mg8Var2.getValue()).f27923e || ((pv3) mg8Var2.getValue()).f27924f || this.f1764t != null || ((pv3) mg8Var2.getValue()).f27919a != null) {
            return false;
        }
        String str2 = (String) this.f1753i.mo240b();
        int iOrdinal = jv3Var.ordinal();
        if (iOrdinal == 0) {
            str = "spotify";
        } else if (iOrdinal == 1) {
            str = "soundcloud";
        } else if (iOrdinal == 2) {
            str = "yandex";
        } else {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return false;
            }
            str = "telegram";
        }
        String str3 = str;
        qp1 qp1Var = new qp1(str2, str3, d46Var);
        this.f1764t = qp1Var;
        String str4 = d46Var.f5503a;
        String str5 = d46Var.f5504b;
        if (str5 == null) {
            str5 = d46Var.f5507e;
        }
        this.f1765u = new hi8(str2, str3, str4, str5, null, false, wn2.f38991i, null);
        do {
            mg8Var = this.f1755k;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, pv3.m8512a((pv3) value, qp1Var.f29177a, jv3Var, null, true, false, null, null, 0L, 0, null, 0, false, null, false, false, null, false, null, false, null, null, null, false, 16752628)));
        m660H();
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m666x(long j, t07 t07Var) {
        return j == this.f1763s && z14.m12812k(this.f1762r, t07Var) && z14.m12812k(this.f1748d.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: y */
    public final void m667y(kt3 kt3Var) {
        Long l = kt3Var.f18570l;
        if (l != null) {
            long jLongValue = l.longValue();
            long j = this.f1744B;
            long jLongValue2 = ((Number) this.f1754j.mo240b()).longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            this.f1744B = Math.max(j, jLongValue2 + jLongValue);
        }
    }

    /* JADX INFO: renamed from: z */
    public final xf8 m668z(t07 t07Var, m83 m83Var) {
        long j = this.f1763s;
        xf8 xf8VarM2776G = e65.m2776G(r00.m9066R(this), null, cp1.f4895j, new C0572pe((Object) this, (Object) t07Var, j, (Object) m83Var, (nn1) null, (byte) 4), 1);
        this.f1760p.add(xf8VarM2776G);
        xf8VarM2776G.mo878S(new sa3(this, xf8VarM2776G, (byte) 10));
        xf8VarM2776G.start();
        return xf8VarM2776G;
    }
}
