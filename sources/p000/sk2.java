package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sk2 {

    /* JADX INFO: renamed from: a */
    public static final long f32486a = jo7.m5801h(4293572428L);

    /* JADX INFO: renamed from: b */
    public static final long f32487b = jo7.m5801h(4294951258L);

    /* JADX INFO: renamed from: c */
    public static final long f32488c = jo7.m5801h(4284895529L);

    /* JADX INFO: renamed from: d */
    public static final long f32489d = jo7.m5801h(4288059030L);

    /* JADX INFO: renamed from: e */
    public static final long f32490e = jo7.m5801h(4280887593L);

    /* JADX INFO: renamed from: a */
    public static final void m9875a(final String str, final long j, k93 k93Var, final int i) {
        int i2;
        k93Var.m6067d0(-181205552);
        if ((i & 6) == 0) {
            i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6068e(j) ? 32 : 16;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            AbstractC0021ak.m333b(str, null, new lx8(j, 0L, p13.f26605q, null, lk2.m6869g(k93Var), 0L, null, null, 0, 0, 0L, null, 16777178), null, 0, false, 1, 0, null, new bf0(qu4.m8959o(14), qu4.m8959o(32), qu4.m8959o(1)), k93Var, (i3 & 14) | 1769472, 410);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ok2
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM4828F = i15.m4828F(i | 1);
                    sk2.m9875a(str, j, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX INFO: renamed from: b */
    public static final void m9876b(fh2 fh2Var, ob5 ob5Var, k93 k93Var, int i) {
        fh2 fh2Var2;
        byte b;
        k93 k93Var2;
        ak2 ak2Var;
        ?? r2;
        int iIntValue;
        k93 k93Var3 = k93Var;
        fh2Var.getClass();
        k93Var3.m6067d0(-1989250730);
        int i2 = i | (k93Var3.m6070f(fh2Var) ? 4 : 2);
        if (k93Var3.m6053T(i2 & 1, (i2 & 19) != 18)) {
            sh2 sh2Var = fh2Var.f9421a;
            ak2 ak2Var2 = fh2Var.f9422b;
            if (sh2Var.f32288r.contains("Minutes")) {
                hj7 hj7VarM6095u = k93Var3.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new qk2(fh2Var, ob5Var, i, (byte) 0);
                    return;
                }
                return;
            }
            Long l = sh2Var.f32277g;
            Long l2 = l == null ? ak2Var2.f959a : l;
            boolean z = l == null && ak2Var2.f959a != null;
            Integer num = null;
            Long lValueOf = l2 != null ? Long.valueOf(l2.longValue() / 60) : null;
            Integer num2 = ak2Var2.f961c;
            if (num2 != null && 1 <= (iIntValue = num2.intValue()) && iIntValue < 13) {
                num = num2;
            }
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(te4.f33812a0);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var3, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var3);
            tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) xj8.f40459g.getValue(), new Object[0], k93Var3);
            Object objM6051Q = k93Var3.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 19);
                k93Var3.m6083l0(objM6051Q);
            }
            lb5 lb5Var = lb5.f19503i;
            Integer num3 = num;
            boolean z2 = z;
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(17), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            k93 k93Var4 = k93Var;
            C0863x8.m11953b(ov6.m8180h(lb5Var, 11.0f, k93Var4, lb5Var, 1.0f), null, e72.m2831y(192530698, new la0(num3, lValueOf, z2), k93Var4), k93Var4, 3078, 6);
            xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 9.0f));
            fh2Var2 = fh2Var;
            m9883i(fh2Var2, num3, k93Var4, i2 & 14);
            if (z2) {
                k93Var4.m6065c0(1136959851);
                ak2Var = ak2Var2;
                r2 = 0;
                m9882h(ec4.m2880a((dl8) xj8.f40457f.getValue(), new Object[]{fv7.m3686o(ak2Var.f960b)}, k93Var4), k93Var4, 0);
                k93Var4.m6090p(false);
            } else {
                ak2Var = ak2Var2;
                r2 = 0;
                k93Var4.m6065c0(1137104962);
                k93Var4.m6090p(false);
            }
            if (sh2Var.f32276f.f33884c) {
                k93Var4.m6065c0(1137201186);
                k93Var4.m6090p(r2);
            } else {
                k93Var4.m6065c0(1137152175);
                zj2 zj2Var = ak2.Companion;
                m9877c(ak2Var, k93Var4, r2);
                k93Var4.m6090p(r2);
            }
            b = 1;
            k93Var4.m6090p(true);
            k93Var2 = k93Var4;
        } else {
            fh2Var2 = fh2Var;
            b = 1;
            k93Var3.m6056W();
            k93Var2 = k93Var3;
        }
        hj7 hj7VarM6095u2 = k93Var2.m6095u();
        if (hj7VarM6095u2 != null) {
            hj7VarM6095u2.f12920d = new qk2(fh2Var2, ob5Var, i, b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9877c(ak2 ak2Var, k93 k93Var, int i) {
        ak2Var.getClass();
        long j = ak2Var.f966h;
        long j2 = ak2Var.f965g;
        k93Var.m6067d0(531868842);
        int i2 = (k93Var.m6070f(ak2Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            boolean zM6068e = k93Var.m6068e(j2) | k93Var.m6068e(j);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6068e || objM6051Q == ti1.f33974a) {
                a04 a04Var = a04.f11k;
                a04 a04VarM13112r = C0958zt.m13112r(j2);
                dz8.Companion.getClass();
                hw2 hw2Var = dz8.f6955b;
                objM6051Q = vz4.m11174M(a04VarM13112r, hw2Var).m5841a() + " — " + vz4.m11174M(C0958zt.m13112r(j - 1), hw2Var).m5841a();
                k93Var.m6083l0(objM6051Q);
            }
            m9882h(ec4.m2880a((dl8) xj8.f40469l.getValue(), new Object[]{(String) objM6051Q}, k93Var), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(ak2Var, i, (byte) 21);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9878d(int i, int i2, k93 k93Var, ob5 ob5Var) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1994784118);
        int i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2);
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            String strValueOf = String.valueOf(i + 1);
            String strM2880a = ec4.m2880a((dl8) tj8.f34104O0.getValue(), new Object[]{strValueOf}, k93Var2);
            int iM7652n0 = nl8.m7652n0(strM2880a, strValueOf, 0, false, 6);
            k03 k03VarM6869g = lk2.m6869g(k93Var2);
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(ec4.m2880a((dl8) tj8.f34106P0.getValue(), new Object[0], k93Var2), null, f32489d, qu4.m8959o(17), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 260970);
            xo4.m12268c(k93Var, ob8.m7964h(lb5.f19503i, 8.0f));
            StringBuilder sb = new StringBuilder(16);
            ArrayList arrayList = new ArrayList();
            sb.append(strM2880a);
            if (iM7652n0 >= 0) {
                arrayList.add(new C0587pt(new ff8(0L, 0L, p13.f26605q, null, null, k03VarM6869g, null, 0L, null, null, null, 0L, null, null, 65499), iM7652n0, strValueOf.length() + iM7652n0, 8));
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList2.add(((C0587pt) arrayList.get(i4)).m8495a(sb.length()));
            }
            pw8.m8566c(new C0699st(string, arrayList2), null, bc1.f2451e, qu4.m8959o(17), null, cp4.m1997D(k93Var), 0L, new ir8(3), 0L, 0, false, 0, 0, null, null, null, k93Var, 24960, 0, 523114);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pk2(i, ob5Var, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9879e(fh2 fh2Var, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        hj7 hj7VarM6095u;
        qk2 qk2Var;
        int iIntValue;
        k93 k93Var2 = k93Var;
        fh2Var.getClass();
        sh2 sh2Var = fh2Var.f9421a;
        k93Var2.m6067d0(-233557186);
        int i2 = (k93Var2.m6070f(fh2Var) ? 4 : 2) | i | 48;
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Long l = sh2Var.f32279i;
            Long l2 = sh2Var.f32278h;
            Integer num = fh2Var.f9422b.f961c;
            Integer num2 = (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 13 || sh2Var.f32288r.contains("Minutes")) ? null : num;
            ob5Var2 = lb5.f19503i;
            if (l == null && l2 == null && num2 == null) {
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    qk2Var = new qk2(fh2Var, ob5Var2, i, (byte) 2);
                }
            } else {
                ob5 ob5VarM7962f = ob8.m7962f(ob5Var2, 1.0f);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                lk2.m6865c(ec4.m2880a((dl8) tj8.f34100M0.getValue(), new Object[0], k93Var2), null, false, k93Var, 0, 6);
                k93Var2 = k93Var;
                if (l != null) {
                    k93Var2.m6065c0(2058145633);
                    int iLongValue = l.longValue() <= 2147483647L ? (int) l.longValue() : ((int) (l.longValue() % 100)) + 100;
                    k93Var2.m6061a0(-1596172035, k93Var2.m6078j(ec4.f7506a));
                    String strM6123L = ka5.m6123L((zs6) dt6.f6679c.getValue(), iLongValue, k93Var2);
                    k93Var2.m6090p(false);
                    m9880f(fv7.m3686o(l.longValue()), jo7.m5801h(4289186789L), strM6123L, false, k93Var2, 48, 8);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(2058496398);
                    k93Var2.m6090p(false);
                }
                if (l2 != null) {
                    k93Var2.m6065c0(2058531428);
                    if (l != null) {
                        k93Var2.m6065c0(-1596162877);
                        m9881g(0, k93Var2);
                    } else {
                        k93Var2.m6065c0(2058572782);
                    }
                    k93Var2.m6090p(false);
                    m9880f(fv7.m3686o(l2.longValue()), jo7.m5801h(4292585666L), jd4.m5642c(l2.longValue(), mc4.f21243C9, mc4.f21213A9, mc4.f21228B9, new Object[0]), false, k93Var2, 48, 8);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(2058756302);
                    k93Var2.m6090p(false);
                }
                if (num2 != null) {
                    k93Var2.m6065c0(2058790650);
                    if (l == null && l2 == null) {
                        k93Var2.m6065c0(2058848558);
                    } else {
                        k93Var2.m6065c0(-1596153981);
                        m9881g(0, k93Var2);
                    }
                    k93Var2.m6090p(false);
                    String strM3706a = fw8.m3706a(num2.intValue());
                    if (strM3706a.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(strM3706a.charAt(0));
                        strValueOf.getClass();
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        sb.append((Object) upperCase);
                        sb.append(strM3706a.substring(1));
                        strM3706a = sb.toString();
                    }
                    m9880f(strM3706a, f32486a, ec4.m2880a((dl8) tj8.f34108Q0.getValue(), new Object[0], k93Var2), false, k93Var2, 3120, 0);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(2059025134);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            }
            hj7VarM6095u.f12920d = qk2Var;
        }
        k93Var2.m6056W();
        ob5Var2 = ob5Var;
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            qk2Var = new qk2(fh2Var, ob5Var2, i, (byte) 3);
            hj7VarM6095u.f12920d = qk2Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x0165  */
    /* JADX WARN: Code duplicated, block: B:45:0x016f  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final void m9880f(final String str, final long j, final String str2, boolean z, k93 k93Var, final int i, final int i2) {
        boolean z2;
        boolean z3;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        Object objM6051Q;
        lb5 lb5Var;
        lb5 lb5Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1808514008);
        int i3 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6070f(str2) ? 256 : 128);
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= k93Var2.m6072g(z2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var2.m6053T(i3 & 1, z3)) {
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new yf2((byte) 20);
                    k93Var2.m6083l0(objM6051Q);
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM2744b = e38.m2744b(lb5Var, true, (y73) objM6051Q);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                if (z5) {
                    k93Var2.m6065c0(305644701);
                    m9875a(str, j, k93Var2, i3 & 126);
                    k93Var2.m6090p(false);
                    lb5Var2 = lb5Var;
                } else {
                    k93Var2.m6065c0(885094200);
                    lb5Var2 = lb5Var;
                    pw8.m8565b(str, null, j, qu4.m8959o(30), null, p13.f26604p, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 1597824, 0, 261930);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                }
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 6.0f));
                pw8.m8565b(str2, null, bc1.f2451e, qu4.m8959o(17), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i3 >> 6) & 14) | 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                z4 = z5;
            } else {
                k93Var2.m6056W();
                z4 = z2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: rk2
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sk2.m9880f(str, j, str2, z4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var2.m6053T(i3 & 1, z3)) {
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 20);
                k93Var2.m6083l0(objM6051Q);
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM2744b2 = e38.m2744b(lb5Var, true, (y73) objM6051Q);
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM2744b2);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a2);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
            if (z5) {
                k93Var2.m6065c0(305644701);
                m9875a(str, j, k93Var2, i3 & 126);
                k93Var2.m6090p(false);
                lb5Var2 = lb5Var;
            } else {
                k93Var2.m6065c0(885094200);
                lb5Var2 = lb5Var;
                pw8.m8565b(str, null, j, qu4.m8959o(30), null, p13.f26604p, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 1597824, 0, 261930);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 6.0f));
            pw8.m8565b(str2, null, bc1.f2451e, qu4.m8959o(17), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i3 >> 6) & 14) | 24960, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            z4 = z5;
        } else {
            k93Var2.m6056W();
            z4 = z2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: rk2
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sk2.m9880f(str, j, str2, z4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m9881g(int i, k93 k93Var) {
        k93 k93Var2;
        k93Var.m6067d0(-1616593762);
        if (k93Var.m6053T(i & 1, i != 0)) {
            k93Var2 = k93Var;
            fy5.m3815d(ni0.m7531R(lb5.f19503i, 0.0f, 17.0f, 1), 1.0f, f32490e, k93Var2, 438, 0);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qh1(i, (byte) 19);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m9882h(String str, k93 k93Var, int i) {
        k93Var.m6067d0(-908048440);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            pw8.m8565b(str, ni0.m7533T(lb5.f19503i, 0.0f, 6.0f, 0.0f, 0.0f, 13), f32489d, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 25008, 48, 259944);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m9883i(fh2 fh2Var, Integer num, k93 k93Var, int i) {
        int i2;
        Long lValueOf;
        k93Var.m6067d0(1364486530);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(fh2Var) : k93Var.m6074h(fh2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(num) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            List list = fh2Var.f9422b.f962d;
            boolean zM6070f = k93Var.m6070f(list);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            nn1 nn1Var = null;
            if (zM6070f || objM6051Q == obj) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    Long l = ((xg2) it.next()).f40272c;
                    lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                    while (it.hasNext()) {
                        Long l2 = ((xg2) it.next()).f40272c;
                        Long lValueOf2 = Long.valueOf(l2 != null ? l2.longValue() : 0L);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                objM6051Q = Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L);
                k93Var.m6083l0(objM6051Q);
            }
            long jLongValue = ((Number) objM6051Q).longValue();
            k93Var.m6061a0(1306536731, k93Var.m6078j(ec4.f7506a));
            vk8 vk8Var = (vk8) c00.f3494a.getValue();
            vk8Var.getClass();
            Object objM3746d0 = fy4.m3746d0(tp7.f34510a, k93Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new sk8((byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var = (w73) objM6051Q2;
            boolean zM6070f2 = k93Var.m6070f(vk8Var) | k93Var.m6074h(objM3746d0);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new j27((Object) vk8Var, objM3746d0, nn1Var, (byte) 14);
                k93Var.m6083l0(objM6051Q3);
            }
            List list2 = (List) sd5.m9722H(vk8Var, w73Var, (m83) objM6051Q3, k93Var).getValue();
            k93Var.m6090p(false);
            C0863x8.m11953b(ob8.m7962f(lb5.f19503i, 1.0f), null, e72.m2831y(-1529913256, new mk2(list, num, list2, jLongValue), k93Var), k93Var, 3078, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(fh2Var, num, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m9884j(int i, kx0 kx0Var, k93 k93Var, int i2) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-524674733);
        int i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2);
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 17);
                k93Var2.m6083l0(objM6051Q);
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2744b = e38.m2744b(lb5Var, true, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, kx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(ec4.m2880a((dl8) tj8.f34102N0.getValue(), new Object[0], k93Var2), null, f32489d, qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 7.0f));
            String strM3706a = fw8.m3706a(i);
            if (strM3706a.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strM3706a.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(strM3706a.substring(1));
                strM3706a = sb.toString();
            }
            String str = strM3706a;
            pw8.m8565b(str, null, f32487b, qu4.m8959o(16), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261930);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new nk2(i, kx0Var, i2);
        }
    }
}
