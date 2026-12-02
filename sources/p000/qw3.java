package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qw3 {

    /* JADX INFO: renamed from: a */
    public final db1 f29440a;

    /* JADX INFO: renamed from: b */
    public final mg8 f29441b;

    /* JADX INFO: renamed from: c */
    public boolean f29442c;

    /* JADX INFO: renamed from: d */
    public boolean f29443d;

    /* JADX INFO: renamed from: e */
    public boolean f29444e;

    /* JADX INFO: renamed from: f */
    public long f29445f;

    /* JADX INFO: renamed from: g */
    public long f29446g;

    /* JADX INFO: renamed from: h */
    public xf8 f29447h;

    /* JADX INFO: renamed from: i */
    public xf8 f29448i;

    /* JADX INFO: renamed from: j */
    public xf8 f29449j;

    /* JADX INFO: renamed from: k */
    public long f29450k;

    /* JADX INFO: renamed from: l */
    public xf8 f29451l;

    /* JADX INFO: renamed from: m */
    public long f29452m;

    /* JADX INFO: renamed from: n */
    public final Object f29453n;

    /* JADX INFO: renamed from: o */
    public final zo8 f29454o;

    /* JADX INFO: renamed from: p */
    public final x83 f29455p;

    /* JADX INFO: renamed from: q */
    public final i83 f29456q;

    /* JADX INFO: renamed from: r */
    public final Object f29457r;

    /* JADX INFO: renamed from: s */
    public final i83 f29458s;

    /* JADX INFO: renamed from: t */
    public final Object f29459t;

    /* JADX INFO: renamed from: u */
    public Object f29460u;

    /* JADX INFO: renamed from: v */
    public Object f29461v;

    /* JADX INFO: renamed from: w */
    public Object f29462w;

    /* JADX INFO: renamed from: x */
    public Serializable f29463x;

    /* JADX INFO: renamed from: y */
    public final Object f29464y;

    public qw3(db1 db1Var, C0868xd c0868xd, uw3 uw3Var, C0308i8 c0308i8, C0850ww c0850ww, C0850ww c0850ww2) {
        zh3 zh3Var = new zh3((byte) 22);
        this.f29440a = db1Var;
        this.f29453n = c0868xd;
        this.f29454o = uw3Var;
        this.f29455p = c0308i8;
        this.f29456q = c0850ww;
        this.f29457r = c0850ww2;
        this.f29458s = zh3Var;
        mg8 mg8VarM51e = a25.m51e(new rw3(null));
        this.f29441b = mg8VarM51e;
        this.f29459t = ni0.m7572t(mg8VarM51e);
        this.f29460u = m8975d();
        this.f29462w = new g00();
        this.f29463x = new LinkedHashSet();
        this.f29464y = new LinkedHashSet();
        this.f29450k = 5000L;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8972a(nw3 nw3Var, long j) {
        return !this.f29443d && this.f29442c && z14.m12812k((nw3) this.f29460u, nw3Var) && m8975d().equals(nw3Var) && this.f29445f == j;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8973b(String str, nw3 nw3Var, long j, long j2) {
        if (!m8972a(nw3Var, j) || this.f29446g != j2) {
            return false;
        }
        AbstractC0704sy abstractC0704sy = (AbstractC0704sy) this.f29461v;
        return z14.m12812k(abstractC0704sy != null ? abstractC0704sy.mo4145a() : null, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m8974c() {
        this.f29452m++;
        xf8 xf8Var = this.f29451l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29451l = null;
    }

    /* JADX INFO: renamed from: d */
    public final nw3 m8975d() {
        return new nw3(((Number) ((C0850ww) this.f29457r).mo240b()).longValue(), ((C0850ww) this.f29456q).f39354j.m5004m());
    }

    /* JADX INFO: renamed from: e */
    public final void m8976e() {
        this.f29446g++;
        xf8 xf8Var = this.f29447h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29447h = null;
        xf8 xf8Var2 = this.f29449j;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f29449j = null;
        xf8 xf8Var3 = this.f29451l;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f29451l = null;
        this.f29461v = null;
        this.f29444e = false;
        rw3 rw3Var = new rw3(null);
        mg8 mg8Var = this.f29441b;
        mg8Var.getClass();
        mg8Var.m7181m(null, rw3Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m8977f() {
        this.f29445f++;
        xf8 xf8Var = this.f29448i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29448i = null;
        ((g00) this.f29462w).clear();
        m8976e();
    }

    /* JADX INFO: renamed from: g */
    public final void m8978g(String str) {
        str.getClass();
        if (m8980i(str)) {
            m8976e();
            xf8 xf8VarM2776G = e65.m2776G(this.f29440a, null, cp1.f4895j, new C0082c5((Object) this, this.f29460u, this.f29445f, (nn1) null, (byte) 13), 1);
            this.f29448i = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8979h() {
        this.f29462w = null;
        this.f29442c = false;
        mg8 mg8Var = this.f29441b;
        mg8Var.getClass();
        mg8Var.m7181m(null, t97.f33587a);
        m8991t();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8980i(String str) {
        m8992u();
        if (this.f29443d || !this.f29442c || ((nw3) this.f29460u).f24481a == null) {
            return false;
        }
        AbstractC0704sy abstractC0704sy = (AbstractC0704sy) this.f29461v;
        return z14.m12812k(abstractC0704sy != null ? abstractC0704sy.mo4145a() : null, str);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8981j(long j, String str, long j2) {
        m77 m77Var;
        if (this.f29445f != j || this.f29450k != j2) {
            return false;
        }
        Object value = this.f29441b.getValue();
        String str2 = null;
        r97 r97Var = value instanceof r97 ? (r97) value : null;
        if (r97Var != null && (m77Var = r97Var.f30182a) != null) {
            str2 = m77Var.f20972a;
        }
        return z14.m12812k(str2, str);
    }

    /* JADX INFO: renamed from: k */
    public final void m8982k(String str) {
        m8974c();
        long j = this.f29445f + 1;
        this.f29445f = j;
        this.f29460u = str;
        mg8 mg8Var = this.f29441b;
        mg8Var.getClass();
        mg8Var.m7181m(null, p97.f26971a);
        xf8 xf8Var = this.f29447h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29450k++;
        xf8 xf8Var2 = this.f29449j;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        m8991t();
        this.f29462w = null;
        this.f29442c = false;
        this.f29463x = null;
        this.f29443d = false;
        this.f29461v = str;
        if (this.f29444e && str != null) {
            m8994w(str);
        }
        this.f29447h = e65.m2776G(this.f29440a, null, null, new jn0(str, this, j, null), 3);
    }

    /* JADX INFO: renamed from: l */
    public final void m8983l(gl5 gl5Var) {
        xf8 xf8Var = this.f29449j;
        if (xf8Var == null || !xf8Var.mo892g()) {
            nw3 nw3Var = (nw3) this.f29460u;
            long j = this.f29445f;
            long j2 = this.f29446g;
            mg8 mg8Var = this.f29441b;
            mw3 mw3Var = ((rw3) mg8Var.getValue()).f31240a;
            if (mw3Var != null) {
                mg8Var.m7181m(null, new rw3(mw3.m7342a(mw3Var, lw3.f20477i, null, 15)));
            }
            xf8 xf8VarM2776G = e65.m2776G(this.f29440a, null, cp1.f4895j, new pw3(this, gl5Var, nw3Var, j, j2, null, (byte) 0), 1);
            this.f29449j = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8984m(String str, nw3 nw3Var, long j) {
        xf8 xf8VarM2776G = e65.m2776G(this.f29440a, null, cp1.f4895j, new C0572pe((Object) this, (Object) nw3Var, j, str, (nn1) null, (byte) 6), 1);
        ((LinkedHashSet) this.f29464y).add(xf8VarM2776G);
        xf8VarM2776G.mo878S(new sa3(this, xf8VarM2776G, (byte) 13));
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: n */
    public final void m8985n() {
        if (this.f29447h != null) {
            this.f29450k = nv4.m7754m(this.f29452m - ((Number) ((w73) this.f29458s).mo240b()).longValue(), 0L, 5000L);
        }
        xf8 xf8Var = this.f29447h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29447h = null;
    }

    /* JADX INFO: renamed from: o */
    public final void m8986o() {
        r97 r97Var = (r97) this.f29462w;
        if (r97Var != null && this.f29442c && this.f29444e) {
            v27 v27Var = (v27) ((Map) ((t17) this.f29457r).f33233f.f32186i.getValue()).get(r97Var.f30182a.f20972a);
            boolean z = this.f29443d;
            Boolean bool = (Boolean) this.f29463x;
            mg8 mg8Var = this.f29441b;
            if (z) {
                if (!z14.m12812k(bool, Boolean.TRUE)) {
                    return;
                }
            } else {
                if (bool == null) {
                    return;
                }
                if (!bool.equals(Boolean.TRUE) || v27Var == null) {
                    mg8Var.getClass();
                    mg8Var.m7181m(null, t97.f33587a);
                    return;
                }
            }
            this.f29443d = true;
            r97 r97VarM9215a = r97.m9215a(r97Var, null, false, v27Var, false, null, 27);
            mg8Var.getClass();
            mg8Var.m7181m(null, r97VarM9215a);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m8987p() {
        Object value = this.f29441b.getValue();
        r97 r97Var = value instanceof r97 ? (r97) value : null;
        if (r97Var == null || !this.f29444e || r97Var.f30185d) {
            return;
        }
        xf8 xf8Var = this.f29451l;
        if (xf8Var == null || !xf8Var.mo892g()) {
            String str = r97Var.f30182a.f20972a;
            long j = this.f29445f;
            long j2 = this.f29452m + 1;
            this.f29452m = j2;
            this.f29451l = e65.m2776G(this.f29440a, null, null, new l97(this, str, j, j2, this.f29450k, r97Var, null), 3);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m8988q() {
        if (((AbstractC0704sy) this.f29461v) == null || this.f29444e) {
            return;
        }
        mw3 mw3Var = ((rw3) this.f29441b.getValue()).f31240a;
        if ((mw3Var != null ? mw3Var.f22863e : null) != lw3.f20479k) {
            xf8 xf8Var = this.f29447h;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            AbstractC0704sy abstractC0704sy = (AbstractC0704sy) this.f29461v;
            abstractC0704sy.getClass();
            String strMo4145a = abstractC0704sy.mo4145a();
            nw3 nw3Var = (nw3) this.f29460u;
            long j = this.f29445f;
            long j2 = this.f29446g;
            this.f29452m = ((Number) ((w73) this.f29458s).mo240b()).longValue() + this.f29450k;
            xf8 xf8VarM2776G = e65.m2776G(this.f29440a, null, cp1.f4895j, new C0758ue((Object) this, strMo4145a, (Object) nw3Var, j, j2, (nn1) null, (byte) 5), 1);
            this.f29447h = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX INFO: renamed from: r */
    public final void m8989r(AbstractC0704sy abstractC0704sy) {
        C0419l9 c0419l9;
        ol5 ol5Var;
        String strM5641b;
        l10 l10Var;
        String str;
        l10 l10Var2;
        String strM5641b2;
        this.f29461v = abstractC0704sy;
        this.f29446g++;
        this.f29450k = 5000L;
        this.f29444e = false;
        if (abstractC0704sy instanceof sd1) {
            c0419l9 = ((sd1) abstractC0704sy).f32132e;
        } else if (abstractC0704sy instanceof wd1) {
            c0419l9 = ((wd1) abstractC0704sy).f38579e;
        } else if (abstractC0704sy instanceof gl5) {
            c0419l9 = ((gl5) abstractC0704sy).f11451e;
        } else if (abstractC0704sy instanceof ik6) {
            c0419l9 = ((ik6) abstractC0704sy).f14706e;
        } else {
            if (!(abstractC0704sy instanceof ol5)) {
                fr2.m3615n();
                return;
            }
            c0419l9 = null;
        }
        String strMo4145a = abstractC0704sy.mo4145a();
        if (c0419l9 == null || (strM5641b = c0419l9.f19410b) == null) {
            if (abstractC0704sy instanceof ol5) {
                ol5Var = (ol5) abstractC0704sy;
            } else {
                ol5Var = null;
            }
            if (ol5Var != null || (l10Var = ol5Var.f25841e) == null || (strM5641b = l10Var.f18898b) == null || nl8.m7654p0(strM5641b)) {
                strM5641b = null;
            }
            if (strM5641b == null) {
                strM5641b = jd4.m5641b(mc4.f21991zd, new Object[0]);
            }
        } else {
            if (nl8.m7654p0(strM5641b)) {
                strM5641b = null;
            }
            if (strM5641b == null) {
                if (abstractC0704sy instanceof ol5) {
                    ol5Var = (ol5) abstractC0704sy;
                } else {
                    ol5Var = null;
                }
                if (ol5Var != null) {
                    strM5641b = null;
                } else {
                    strM5641b = null;
                }
                if (strM5641b == null) {
                    strM5641b = jd4.m5641b(mc4.f21991zd, new Object[0]);
                }
            }
        }
        String str2 = strM5641b;
        if (c0419l9 == null || (str = c0419l9.f19411c) == null) {
            ol5 ol5Var2 = abstractC0704sy instanceof ol5 ? (ol5) abstractC0704sy : null;
            str = (ol5Var2 == null || (l10Var2 = ol5Var2.f25841e) == null) ? null : l10Var2.f18899c;
        }
        String str3 = (str == null || nl8.m7654p0(str)) ? null : str;
        boolean z = abstractC0704sy instanceof gl5;
        if (z) {
            strM5641b2 = jd4.m5641b(mc4.f21539W5, new Object[0]);
        } else if (abstractC0704sy instanceof sd1) {
            strM5641b2 = jd4.m5641b(mc4.f21940w7, new Object[0]);
        } else if (abstractC0704sy instanceof wd1) {
            strM5641b2 = jd4.m5641b(mc4.f21943wa, new Object[0]);
        } else if (abstractC0704sy instanceof ik6) {
            strM5641b2 = jd4.m5641b(mc4.f21495T6, ((ik6) abstractC0704sy).f14708g);
        } else {
            if (!(abstractC0704sy instanceof ol5)) {
                fr2.m3615n();
                return;
            }
            strM5641b2 = jd4.m5641b(mc4.f21941w8, ((ol5) abstractC0704sy).f25842f);
        }
        rw3 rw3Var = new rw3(new mw3(strMo4145a, str2, str3, strM5641b2, (!z || nl8.m7654p0(((gl5) abstractC0704sy).f11451e.f19409a)) ? null : lw3.f20477i, null));
        mg8 mg8Var = this.f29441b;
        mg8Var.getClass();
        mg8Var.m7181m(null, rw3Var);
        m8988q();
        if (z) {
            gl5 gl5Var = (gl5) abstractC0704sy;
            if (nl8.m7654p0(gl5Var.f11451e.f19409a)) {
                return;
            }
            m8983l(gl5Var);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m8990s(m77 m77Var, boolean z) {
        this.f29462w = new r97(m77Var, z, null, false, null);
        String str = (String) this.f29461v;
        String str2 = m77Var.f20972a;
        if (z14.m12812k(str, str2)) {
            return;
        }
        this.f29461v = str2;
        if (this.f29444e) {
            m8994w(str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m8991t() {
        this.f29446g++;
        xf8 xf8Var = this.f29448i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29448i = null;
        this.f29463x = null;
        t17 t17Var = (t17) this.f29457r;
        String str = (String) this.f29459t;
        str.getClass();
        t17Var.m10015n(str, null);
        t17Var.f33245r.remove(str);
        t17Var.m10012k();
    }

    /* JADX INFO: renamed from: u */
    public final void m8992u() {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.f29464y;
        nw3 nw3VarM8975d = m8975d();
        if (z14.m12812k((nw3) this.f29460u, nw3VarM8975d)) {
            return;
        }
        m8977f();
        Iterator it = xb1.m12040T0(linkedHashSet).iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashSet.clear();
        ((LinkedHashSet) this.f29463x).clear();
        this.f29460u = nw3VarM8975d;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    public final Object m8993v(df9 df9Var, m77 m77Var, pn1 pn1Var) {
        m97 m97Var;
        Long l;
        m77 m77Var2;
        Long l2;
        String str;
        String str2;
        String str3;
        j39 j39Var;
        o97 o97Var;
        ArrayList arrayList;
        int i;
        HashSet hashSet;
        ArrayList arrayList2;
        int size;
        Object obj;
        w87 w87Var;
        String str4;
        String str5;
        w87 w87Var2;
        String string;
        String str6;
        String string2;
        df9 df9Var2 = df9Var;
        if (pn1Var instanceof m97) {
            m97Var = (m97) pn1Var;
            int i2 = m97Var.f21077p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m97Var.f21077p = i2 - Integer.MIN_VALUE;
            } else {
                m97Var = new m97(this, pn1Var);
            }
        } else {
            m97Var = new m97(this, pn1Var);
        }
        Object obj2 = m97Var.f21075n;
        int i3 = m97Var.f21077p;
        String str7 = null;
        if (i3 == 0) {
            yy4.m12769w(obj2);
            l = df9Var2.f6085q;
            if (l != null) {
                l2 = l;
            } else if (df9Var2.f6079k) {
                tz6 tz6Var = (tz6) this.f29453n;
                m97Var.f21073l = df9Var2;
                m97Var.f21074m = m77Var;
                m97Var.f21077p = 1;
                Object objMo37c = tz6Var.mo37c(m97Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                obj2 = objMo37c;
                m77Var2 = m77Var;
            } else {
                l2 = null;
            }
            str = df9Var2.f6072d;
            str2 = df9Var2.f6069a;
            str3 = df9Var2.f6070b;
            String str8 = df9Var2.f6071c;
            String str9 = df9Var2.f6073e;
            String str10 = df9Var2.f6082n;
            Long lValueOf = Long.valueOf(df9Var2.f6076h);
            Long lValueOf2 = Long.valueOf(df9Var2.f6077i);
            j39Var = df9Var2.f6074f;
            if (j39Var != null) {
                o97Var = new o97(j39Var, j39Var.f15653c, j39Var.f15654d, j39Var.f15655e);
            } else {
                o97Var = null;
            }
            boolean z = df9Var2.f6079k;
            boolean z2 = df9Var2.f6078j;
            boolean z3 = df9Var2.f6080l;
            boolean z4 = df9Var2.f6084p;
            List<r87> list = df9Var2.f6075g;
            arrayList = new ArrayList();
            for (r87 r87Var : list) {
                str4 = r87Var.f30134a;
                if (str4 != null || (string = nl8.m7639L0(str4).toString()) == null) {
                    str5 = str;
                    w87Var2 = null;
                } else {
                    if (string.length() <= 0) {
                        string = str7;
                    }
                    if (string == null || string.equals("lane_likes")) {
                        str5 = str;
                    } else {
                        Set setM9108q0 = r00.m9108q0(new String[]{"PLAYLIST", "EXTERNAL_PLAYLIST"});
                        String str11 = r87Var.f30138e;
                        str5 = str;
                        Locale locale = Locale.ROOT;
                        String upperCase = str11.toUpperCase(locale);
                        upperCase.getClass();
                        if (setM9108q0.contains(upperCase)) {
                            String strM5641b = r87Var.f30136c;
                            if (nl8.m7654p0(strM5641b)) {
                                strM5641b = null;
                            }
                            if (strM5641b == null) {
                                strM5641b = jd4.m5641b(mc4.f21303G9, new Object[0]);
                            }
                            String str12 = strM5641b;
                            String str13 = r87Var.f30135b;
                            String str14 = r87Var.f30137d;
                            String str15 = r87Var.f30139f;
                            if (str15 == null || (string2 = nl8.m7639L0(str15).toString()) == null) {
                                str6 = null;
                            } else {
                                String lowerCase = string2.toLowerCase(locale);
                                lowerCase.getClass();
                                if (lowerCase.length() > 0) {
                                    str6 = lowerCase;
                                } else {
                                    str6 = null;
                                }
                            }
                            w87Var2 = new w87(string, str12, str13, str14, str6);
                        }
                    }
                    w87Var2 = null;
                }
                if (w87Var2 != null) {
                    arrayList.add(w87Var2);
                }
                str = str5;
                str7 = null;
            }
            String str16 = str;
            i = 0;
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i < size) {
                obj = arrayList.get(i);
                i++;
                w87Var = (w87) obj;
                String str17 = str2;
                String str18 = str3;
                if (hashSet.add(new ox5(w87Var.f38368e, w87Var.f38364a))) {
                    arrayList2.add(obj);
                }
                str2 = str17;
                str3 = str18;
            }
            return m77.m7114a(new m77(str16, str2, str3, str8, str9, str10, lValueOf, lValueOf2, o97Var, z, z2, z3, z4, arrayList2, null, 16384), null, null, null, null, null, null, null, false, false, l2, 16383);
        }
        if (i3 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        m77Var2 = m97Var.f21074m;
        df9Var2 = m97Var.f21073l;
        yy4.m12769w(obj2);
        C0561p3 c0561p3 = (C0561p3) obj2;
        if (c0561p3 != null) {
            if (!z14.m12812k(c0561p3.f26708c, df9Var2.f6072d)) {
                c0561p3 = null;
            }
            if (c0561p3 != null) {
                l2 = new Long(c0561p3.f26715j);
            }
            str = df9Var2.f6072d;
            str2 = df9Var2.f6069a;
            str3 = df9Var2.f6070b;
            String str19 = df9Var2.f6071c;
            String str20 = df9Var2.f6073e;
            String str110 = df9Var2.f6082n;
            Long lValueOf3 = Long.valueOf(df9Var2.f6076h);
            Long lValueOf4 = Long.valueOf(df9Var2.f6077i);
            j39Var = df9Var2.f6074f;
            if (j39Var != null) {
                o97Var = new o97(j39Var, j39Var.f15653c, j39Var.f15654d, j39Var.f15655e);
            } else {
                o97Var = null;
            }
            boolean z5 = df9Var2.f6079k;
            boolean z6 = df9Var2.f6078j;
            boolean z7 = df9Var2.f6080l;
            boolean z8 = df9Var2.f6084p;
            List<r87> list2 = df9Var2.f6075g;
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                str4 = r87Var.f30134a;
                if (str4 != null) {
                    str5 = str;
                    w87Var2 = null;
                } else {
                    str5 = str;
                    w87Var2 = null;
                }
                if (w87Var2 != null) {
                    arrayList.add(w87Var2);
                }
                str = str5;
                str7 = null;
            }
            String str111 = str;
            i = 0;
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i < size) {
                obj = arrayList.get(i);
                i++;
                w87Var = (w87) obj;
                String str112 = str2;
                String str113 = str3;
                if (hashSet.add(new ox5(w87Var.f38368e, w87Var.f38364a))) {
                    arrayList2.add(obj);
                }
                str2 = str112;
                str3 = str113;
            }
            return m77.m7114a(new m77(str111, str2, str3, str19, str20, str110, lValueOf3, lValueOf4, o97Var, z5, z6, z7, z8, arrayList2, null, 16384), null, null, null, null, null, null, null, false, false, l2, 16383);
        }
        if (m77Var2 != null) {
            if (!m77Var2.f20981j || !z14.m12812k(m77Var2.f20972a, df9Var2.f6072d)) {
                m77Var2 = null;
            }
            if (m77Var2 != null) {
                l = m77Var2.f20986o;
                l2 = l;
            }
            str = df9Var2.f6072d;
            str2 = df9Var2.f6069a;
            str3 = df9Var2.f6070b;
            String str114 = df9Var2.f6071c;
            String str21 = df9Var2.f6073e;
            String str115 = df9Var2.f6082n;
            Long lValueOf5 = Long.valueOf(df9Var2.f6076h);
            Long lValueOf6 = Long.valueOf(df9Var2.f6077i);
            j39Var = df9Var2.f6074f;
            if (j39Var != null) {
                o97Var = new o97(j39Var, j39Var.f15653c, j39Var.f15654d, j39Var.f15655e);
            } else {
                o97Var = null;
            }
            boolean z9 = df9Var2.f6079k;
            boolean z10 = df9Var2.f6078j;
            boolean z11 = df9Var2.f6080l;
            boolean z12 = df9Var2.f6084p;
            List<r87> list3 = df9Var2.f6075g;
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                str4 = r87Var.f30134a;
                if (str4 != null) {
                    str5 = str;
                    w87Var2 = null;
                } else {
                    str5 = str;
                    w87Var2 = null;
                }
                if (w87Var2 != null) {
                    arrayList.add(w87Var2);
                }
                str = str5;
                str7 = null;
            }
            String str116 = str;
            i = 0;
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i < size) {
                obj = arrayList.get(i);
                i++;
                w87Var = (w87) obj;
                String str117 = str2;
                String str118 = str3;
                if (hashSet.add(new ox5(w87Var.f38368e, w87Var.f38364a))) {
                    arrayList2.add(obj);
                }
                str2 = str117;
                str3 = str118;
            }
            return m77.m7114a(new m77(str116, str2, str3, str114, str21, str115, lValueOf5, lValueOf6, o97Var, z9, z10, z11, z12, arrayList2, null, 16384), null, null, null, null, null, null, null, false, false, l2, 16383);
        }
        l2 = null;
        str = df9Var2.f6072d;
        str2 = df9Var2.f6069a;
        str3 = df9Var2.f6070b;
        String str119 = df9Var2.f6071c;
        String str22 = df9Var2.f6073e;
        String str1110 = df9Var2.f6082n;
        Long lValueOf7 = Long.valueOf(df9Var2.f6076h);
        Long lValueOf8 = Long.valueOf(df9Var2.f6077i);
        j39Var = df9Var2.f6074f;
        if (j39Var != null) {
            o97Var = new o97(j39Var, j39Var.f15653c, j39Var.f15654d, j39Var.f15655e);
        } else {
            o97Var = null;
        }
        boolean z13 = df9Var2.f6079k;
        boolean z14 = df9Var2.f6078j;
        boolean z15 = df9Var2.f6080l;
        boolean z16 = df9Var2.f6084p;
        List<r87> list4 = df9Var2.f6075g;
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            str4 = r87Var.f30134a;
            if (str4 != null) {
                str5 = str;
                w87Var2 = null;
            } else {
                str5 = str;
                w87Var2 = null;
            }
            if (w87Var2 != null) {
                arrayList.add(w87Var2);
            }
            str = str5;
            str7 = null;
        }
        String str1111 = str;
        i = 0;
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        size = arrayList.size();
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            w87Var = (w87) obj;
            String str1112 = str2;
            String str1113 = str3;
            if (hashSet.add(new ox5(w87Var.f38368e, w87Var.f38364a))) {
                arrayList2.add(obj);
            }
            str2 = str1112;
            str3 = str1113;
        }
        return m77.m7114a(new m77(str1111, str2, str3, str119, str22, str1110, lValueOf7, lValueOf8, o97Var, z13, z14, z15, z16, arrayList2, null, 16384), null, null, null, null, null, null, null, false, false, l2, 16383);
    }

    /* JADX INFO: renamed from: w */
    public final void m8994w(String str) {
        long j = this.f29445f;
        long j2 = 1 + this.f29446g;
        this.f29446g = j2;
        xf8 xf8Var = this.f29448i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f29463x = null;
        ((t17) this.f29457r).m10015n((String) this.f29459t, str);
        this.f29448i = e65.m2776G(this.f29440a, null, null, new C0081c4((Object) this, (Object) str, j, j2, (nn1) null, (byte) 5), 3);
    }

    public qw3(db1 db1Var, tz6 tz6Var, C0887xw c0887xw, zh6 zh6Var, C0868xd c0868xd, t17 t17Var, C0056bf c0056bf) {
        this.f29440a = db1Var;
        this.f29453n = tz6Var;
        this.f29454o = c0887xw;
        this.f29455p = zh6Var;
        this.f29456q = c0868xd;
        this.f29457r = t17Var;
        this.f29458s = c0056bf;
        this.f29441b = a25.m51e(p97.f26971a);
        this.f29459t = "profile:" + f95.m3330B();
        this.f29464y = e65.m2776G(db1Var, null, null, new w05(this, null, (byte) 17), 3);
    }
}
