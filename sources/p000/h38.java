package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h38 {

    /* JADX INFO: renamed from: a */
    public final nb5 f12121a;

    /* JADX INFO: renamed from: b */
    public final boolean f12122b;

    /* JADX INFO: renamed from: c */
    public final te4 f12123c;

    /* JADX INFO: renamed from: d */
    public final c38 f12124d;

    /* JADX INFO: renamed from: e */
    public h38 f12125e;

    /* JADX INFO: renamed from: f */
    public final int f12126f;

    public h38(nb5 nb5Var, boolean z, te4 te4Var, c38 c38Var) {
        this.f12121a = nb5Var;
        this.f12122b = z;
        this.f12123c = te4Var;
        this.f12124d = c38Var;
        this.f12126f = te4Var.f33841j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: a */
    public final uj7 m4363a(im5 im5Var) {
        ?? M11348K;
        h38 h38VarM4373l = m4373l();
        if (h38VarM4373l == null) {
            return uj7.f35798e;
        }
        nb5 nb5Var = (nb5) h38VarM4373l.f12123c.f33828N.f13144g;
        if ((nb5Var.f23504l & 8) == 0) {
            M11348K = 0;
            break;
        }
        loop0: while (true) {
            if (nb5Var != null) {
                if ((nb5Var.f23503k & 8) != 0) {
                    M11348K = nb5Var;
                    ?? kf5Var = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof f38) {
                            if (((f38) M11348K).mo1370l()) {
                                break loop0;
                            }
                        } else if ((M11348K.f23503k & 8) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var2 = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 8) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if ((nb5Var.f23504l & 8) != 0) {
                    nb5Var = nb5Var.f23506n;
                }
            }
            M11348K = 0;
            break;
        }
        f38 f38Var = (f38) M11348K;
        im5 im5VarM11352O = f38Var != null ? C0823w5.m11352O(f38Var, 8) : null;
        return im5VarM11352O == null ? h38VarM4373l.m4363a(im5Var) : im5VarM11352O.mo635N(im5Var, true);
    }

    /* JADX INFO: renamed from: b */
    public final h38 m4364b(tr7 tr7Var, y73 y73Var) {
        c38 c38Var = new c38();
        c38Var.f3629k = false;
        c38Var.f3630l = false;
        y73Var.mo37c(c38Var);
        h38 h38Var = new h38(new g38(y73Var), false, new te4(this.f12126f + (tr7Var != null ? 1000000000 : 2000000000), true), c38Var);
        h38Var.f12125e = this;
        return h38Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m4365c(te4 te4Var, ArrayList arrayList) {
        kf5 kf5VarM10256y = te4Var.m10256y();
        Object[] objArr = kf5VarM10256y.f17776i;
        int i = kf5VarM10256y.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            if (te4Var2.m10213K() && !te4Var2.f33839Y) {
                if (te4Var2.f33828N.m4646g(8)) {
                    arrayList.add(du4.m2545e(te4Var2, this.f12122b));
                } else {
                    m4365c(te4Var2, arrayList);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final im5 m4366d() {
        if (!m4375n()) {
            f38 f38VarM4368f = m4368f();
            return f38VarM4368f != null ? C0823w5.m11352O(f38VarM4368f, 8) : (yy3) this.f12123c.f33828N.f13141d;
        }
        h38 h38VarM4373l = m4373l();
        if (h38VarM4373l != null) {
            return h38VarM4373l.m4366d();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m4367e(ArrayList arrayList, ArrayList arrayList2) {
        m4378q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            h38 h38Var = (h38) arrayList.get(size2);
            if (h38Var.m4376o()) {
                arrayList2.add(h38Var);
            } else if (!h38Var.f12124d.f3630l) {
                h38Var.m4367e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [nb5] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: f */
    public final f38 m4368f() {
        ?? M11348K;
        boolean z;
        boolean z2 = this.f12124d.f3629k;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        te4 te4Var = this.f12123c;
        if (!z2) {
            nb5 nb5Var = (nb5) te4Var.f33828N.f13144g;
            if ((nb5Var.f23504l & 8) != 0) {
                loop3: while (nb5Var != null) {
                    if ((nb5Var.f23503k & 8) != 0) {
                        M11348K = nb5Var;
                        ?? kf5Var = 0;
                        while (true) {
                            if (M11348K != 0) {
                                if (M11348K instanceof f38) {
                                    if (((f38) M11348K).mo1370l()) {
                                        r4 = M11348K;
                                    }
                                } else if ((M11348K.f23503k & 8) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                    int i = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var2 != null) {
                                        if ((nb5Var2.f23503k & 8) != 0) {
                                            i++;
                                            kf5Var = kf5Var;
                                            if (i == 1) {
                                                M11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == 0) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                        nb5Var2 = nb5Var2.f23506n;
                                        M11348K = M11348K;
                                        kf5Var = kf5Var;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                    }
                    if ((nb5Var.f23504l & 8) == 0) {
                        break;
                    }
                    nb5Var = nb5Var.f23506n;
                }
            }
        } else {
            nb5 nb5Var3 = (nb5) te4Var.f33828N.f13144g;
            if ((nb5Var3.f23504l & 8) != 0) {
                M11348K = 0;
                while (nb5Var3 != null) {
                    if ((nb5Var3.f23503k & 8) != 0) {
                        nb5 nb5VarM11348K = nb5Var3;
                        kf5 kf5Var2 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof f38) {
                                f38 f38Var = (f38) nb5VarM11348K;
                                ?? r0 = M11348K;
                                if (f38Var.mo1370l()) {
                                    r0 = M11348K;
                                    if (f38Var.mo3301U0()) {
                                        return f38Var;
                                    }
                                    if (M11348K == 0) {
                                        r0 = f38Var;
                                    }
                                }
                                z = false;
                                M11348K = r0;
                            } else {
                                z = true;
                                M11348K = M11348K;
                            }
                            if (z && (nb5VarM11348K.f23503k & 8) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i2 = 0;
                                for (nb5 nb5Var4 = ((k32) nb5VarM11348K).f17225x; nb5Var4 != null; nb5Var4 = nb5Var4.f23506n) {
                                    if ((nb5Var4.f23503k & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nb5VarM11348K = nb5Var4;
                                        } else {
                                            if (kf5Var2 == null) {
                                                kf5Var2 = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var2.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var2.m6248b(nb5Var4);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var2);
                        }
                    }
                    if ((nb5Var3.f23504l & 8) == 0) {
                        break;
                    }
                    nb5Var3 = nb5Var3.f23506n;
                    M11348K = M11348K;
                }
                r4 = M11348K;
            }
        }
        return (f38) r4;
    }

    /* JADX INFO: renamed from: g */
    public final uj7 m4369g() {
        im5 im5VarM4366d = m4366d();
        if (im5VarM4366d != null) {
            if (!im5VarM4366d.mo5175j1().f23514v) {
                im5VarM4366d = null;
            }
            if (im5VarM4366d != null) {
                return C0863x8.m11930E(im5VarM4366d).mo635N(im5VarM4366d, true);
            }
        }
        return uj7.f35798e;
    }

    /* JADX INFO: renamed from: h */
    public final uj7 m4370h() {
        im5 im5VarM4366d = m4366d();
        if (im5VarM4366d != null) {
            if (!im5VarM4366d.mo5175j1().f23514v) {
                im5VarM4366d = null;
            }
            if (im5VarM4366d != null) {
                return C0863x8.m11972s(im5VarM4366d, true);
            }
        }
        return uj7.f35798e;
    }

    /* JADX INFO: renamed from: i */
    public final List m4371i(boolean z, boolean z2) {
        if (!z && this.f12124d.f3630l) {
            return wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList();
        if (!m4376o()) {
            return m4378q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        m4367e(arrayList, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: k */
    public final c38 m4372k() {
        boolean zM4376o = m4376o();
        c38 c38Var = this.f12124d;
        if (!zM4376o) {
            return c38Var;
        }
        c38 c38VarM1516c = c38Var.m1516c();
        m4377p(new ArrayList(), c38VarM1516c);
        return c38VarM1516c;
    }

    /* JADX INFO: renamed from: l */
    public final h38 m4373l() {
        te4 te4VarM10252u;
        h38 h38Var = this.f12125e;
        if (h38Var != null) {
            return h38Var;
        }
        te4 te4Var = this.f12123c;
        boolean z = this.f12122b;
        if (!z) {
            te4VarM10252u = null;
            break;
        }
        te4VarM10252u = te4Var.m10252u();
        while (true) {
            if (te4VarM10252u == null) {
                te4VarM10252u = null;
                break;
            }
            c38 c38VarM10254w = te4VarM10252u.m10254w();
            if (c38VarM10254w != null && c38VarM10254w.f3629k) {
                break;
            }
            te4VarM10252u = te4VarM10252u.m10252u();
        }
        if (te4VarM10252u == null) {
            for (te4 te4VarM10252u2 = te4Var.m10252u(); te4VarM10252u2 != null; te4VarM10252u2 = te4VarM10252u2.m10252u()) {
                if (te4VarM10252u2.f33828N.m4646g(8)) {
                    te4VarM10252u = te4VarM10252u2;
                }
            }
            te4VarM10252u = null;
        }
        if (te4VarM10252u == null) {
            return null;
        }
        return du4.m2545e(te4VarM10252u, z);
    }

    /* JADX INFO: renamed from: m */
    public final uj7 m4374m() {
        j32 j32VarM4368f = m4368f();
        if (j32VarM4368f == null) {
            return ((yy3) this.f12123c.f33828N.f13141d).m5157G1();
        }
        nb5 nb5Var = ((nb5) j32VarM4368f).f23501i;
        Object objM12116g = this.f12124d.f3627i.m12116g(b38.f2016b);
        if (objM12116g == null) {
            objM12116g = null;
        }
        return tt4.m10394t(nb5Var, objM12116g != null, true);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4375n() {
        return this.f12125e != null;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4376o() {
        return this.f12122b && this.f12124d.f3629k;
    }

    /* JADX INFO: renamed from: p */
    public final void m4377p(ArrayList arrayList, c38 c38Var) {
        if (this.f12124d.f3630l) {
            return;
        }
        m4378q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            h38 h38Var = (h38) arrayList.get(size2);
            if (!h38Var.m4376o()) {
                c38Var.m1518g(h38Var.f12124d);
                h38Var.m4377p(arrayList, c38Var);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final List m4378q(ArrayList arrayList, boolean z) {
        if (m4375n()) {
            return wn2.f38991i;
        }
        m4365c(this.f12123c, arrayList);
        if (z) {
            c38 c38Var = this.f12124d;
            xe5 xe5Var = c38Var.f3627i;
            Object objM12116g = xe5Var.m12116g(l38.f19096z);
            if (objM12116g == null) {
                objM12116g = null;
            }
            tr7 tr7Var = (tr7) objM12116g;
            if (tr7Var != null && c38Var.f3629k && !arrayList.isEmpty()) {
                arrayList.add(m4364b(tr7Var, new j17(tr7Var, (byte) 18)));
            }
            n38 n38Var = l38.f19071a;
            if (xe5Var.m12112c(n38Var) && !arrayList.isEmpty() && c38Var.f3629k) {
                Object objM12116g2 = xe5Var.m12116g(n38Var);
                if (objM12116g2 == null) {
                    objM12116g2 = null;
                }
                List list = (List) objM12116g2;
                String str = list != null ? (String) xb1.m12060k0(list) : null;
                if (str != null) {
                    arrayList.add(0, m4364b(null, new s87(str, (byte) 4)));
                }
            }
        }
        return arrayList;
    }
}
