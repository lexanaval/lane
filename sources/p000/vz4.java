package p000;

import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz4 {
    /* JADX INFO: renamed from: A */
    public static final a74 m11164A(p91 p91Var) {
        p91Var.getClass();
        a74 a74VarM11166C = m11166C(p91Var);
        if (a74VarM11166C != null) {
            return a74VarM11166C;
        }
        iz1.m5342L(p91Var);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: B */
    public static final a74 m11165B(de7 de7Var, b74 b74Var, boolean z) {
        a74 a74VarMo2254g;
        a74 a74VarM11207u;
        p91 p91VarM5337E = iz1.m5337E(b74Var);
        boolean zMo926a = b74Var.mo926a();
        List<d74> listMo927b = b74Var.mo927b();
        ArrayList arrayList = new ArrayList(yb1.m12566V(listMo927b, 10));
        for (d74 d74Var : listMo927b) {
            d74Var.getClass();
            r99 r99Var = d74Var.f5631b;
            if (r99Var == null) {
                px7.m8573j(r99Var, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(r99Var);
        }
        if (arrayList.isEmpty()) {
            a25.m59m(p91VarM5337E).isInterface();
            n48 n48Var = o48.f24828a;
            if (zMo926a) {
                a74VarMo2254g = o48.f24829b.mo2254g(p91VarM5337E);
            } else {
                a74VarMo2254g = o48.f24828a.mo2254g(p91VarM5337E);
                if (a74VarMo2254g == null) {
                    a74VarMo2254g = null;
                }
            }
        } else {
            n48 n48Var2 = o48.f24828a;
            Object objMo2251d = !zMo926a ? o48.f24830c.mo2251d(p91VarM5337E, arrayList) : o48.f24831d.mo2251d(p91VarM5337E, arrayList);
            if (objMo2251d instanceof oq7) {
                objMo2251d = null;
            }
            a74VarMo2254g = (a74) objMo2251d;
        }
        if (a74VarMo2254g != null) {
            return a74VarMo2254g;
        }
        if (arrayList.isEmpty()) {
            a74VarM11207u = m11166C(p91VarM5337E);
            if (a74VarM11207u == null) {
                if (a25.m59m(p91VarM5337E).isInterface()) {
                    a74VarM11207u = new yt6(p91VarM5337E);
                } else {
                    a74VarM11207u = null;
                }
            }
            if (a74VarM11207u != null) {
                if (zMo926a) {
                    return fy5.m3837z(a74VarM11207u);
                }
                return a74VarM11207u;
            }
        } else {
            ArrayList arrayListM11168E = m11168E(de7Var, arrayList, z);
            if (arrayListM11168E != null) {
                a74VarM11207u = m11207u(p91VarM5337E, arrayListM11168E, new p48(arrayList, (byte) 0));
                if (a74VarM11207u == null) {
                    if (a25.m59m(p91VarM5337E).isInterface()) {
                        a74VarM11207u = new yt6(p91VarM5337E);
                    } else {
                        a74VarM11207u = null;
                    }
                }
                if (a74VarM11207u != null) {
                    if (zMo926a) {
                        return fy5.m3837z(a74VarM11207u);
                    }
                    return a74VarM11207u;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final a74 m11166C(p91 p91Var) {
        p91Var.getClass();
        a74 a74VarM4242k = gp4.m4242k(p91Var, new a74[0]);
        return a74VarM4242k == null ? (a74) s37.f31517a.get(p91Var) : a74VarM4242k;
    }

    /* JADX INFO: renamed from: D */
    public static final a74 m11167D(de7 de7Var, b74 b74Var) {
        de7Var.getClass();
        b74Var.getClass();
        return m11165B(de7Var, b74Var, false);
    }

    /* JADX INFO: renamed from: E */
    public static final ArrayList m11168E(de7 de7Var, List list, boolean z) {
        de7Var.getClass();
        if (!z) {
            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a74 a74VarM11167D = m11167D(de7Var, (b74) it.next());
                if (a74VarM11167D == null) {
                    return null;
                }
                arrayList.add(a74VarM11167D);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            b74 b74Var = (b74) it2.next();
            b74Var.getClass();
            a74 a74VarM11165B = m11165B(de7Var, b74Var, true);
            if (a74VarM11165B == null) {
                iz1.m5342L(iz1.m5337E(b74Var));
                throw null;
            }
            arrayList2.add(a74VarM11165B);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: H */
    public static final Long m11169H(String str) {
        String string = nl8.m7639L0(str).toString();
        Long lM10764b0 = ul8.m10764b0(string);
        if (lM10764b0 == null) {
            lM10764b0 = m11176O(string);
        }
        if (lM10764b0 == null || lM10764b0.longValue() < 0) {
            return null;
        }
        return lM10764b0;
    }

    /* JADX INFO: renamed from: I */
    public static final String m11170I(String str) {
        String string = nl8.m7639L0(str).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    /* JADX INFO: renamed from: J */
    public static final List m11171J(ArrayList arrayList, es6 es6Var) {
        if (es6Var == es6.f8336k) {
            return arrayList;
        }
        List listM12032L0 = xb1.m12032L0(xb1.m12048Z0(arrayList), new b30(new eq5(es6Var, (byte) 2), (byte) 4));
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12032L0, 10));
        Iterator it = listM12032L0.iterator();
        while (it.hasNext()) {
            arrayList2.add((j39) ((ix3) it.next()).f15338b);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: K */
    public static final s97 m11172K(C0561p3 c0561p3) {
        String str = c0561p3.f26709d;
        String str2 = !nl8.m7654p0(str) ? str : null;
        String str3 = c0561p3.f26706a;
        String str4 = c0561p3.f26707b;
        String str5 = c0561p3.f26716k;
        return new s97(c0561p3.f26715j, str2, str3, str4, (str5 == null || nl8.m7654p0(str5)) ? null : str5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L */
    public static final ho3 m11173L(cl5 cl5Var, nn1 nn1Var) {
        lh9 lh9Var;
        if (nn1Var instanceof lh9) {
            lh9Var = (lh9) nn1Var;
            int i = lh9Var.f19777m;
            if ((i & Integer.MIN_VALUE) != 0) {
                lh9Var.f19777m = i - Integer.MIN_VALUE;
            } else {
                lh9Var = new lh9(nn1Var);
            }
        } else {
            lh9Var = new lh9(nn1Var);
        }
        Object obj = lh9Var.f19776l;
        int i2 = lh9Var.f19777m;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            byte[] bArr = (byte[]) obj;
            if (bArr == null) {
                return null;
            }
            if (bArr instanceof gv5) {
                throw null;
            }
            throw null;
        }
        yy4.m12769w(obj);
        ho3 ho3Var = new ho3();
        db9.m2295b(ho3Var.f13108a, cl5Var.f4613a);
        rn3 rn3Var = rn3.f30808b;
        ho3Var.f13109b = iz1.m5339G(cl5Var.f4614b);
        for (Map.Entry entry : cl5Var.f4615c.f2916a.entrySet()) {
            ho3Var.f13110c.mo5297j0((String) entry.getKey(), (List) entry.getValue());
        }
        return ho3Var;
    }

    /* JADX INFO: renamed from: M */
    public static final js4 m11174M(a04 a04Var, dz8 dz8Var) {
        a04Var.getClass();
        dz8Var.getClass();
        try {
            Instant instantOfEpochSecond = Instant.ofEpochSecond(a04Var.f13i, a04Var.f14j);
            instantOfEpochSecond.getClass();
            return new js4(LocalDateTime.ofInstant(instantOfEpochSecond, dz8Var.f6956a));
        } catch (DateTimeException e) {
            throw new sf1(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: N */
    public static final Object m11175N(v02 v02Var, pn1 pn1Var) {
        mh9 mh9Var;
        long j;
        v02 v02Var2;
        int i;
        bl5 bl5Var;
        long j2;
        if (pn1Var instanceof mh9) {
            mh9Var = (mh9) pn1Var;
            int i2 = mh9Var.f22252r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mh9Var.f22252r = i2 - Integer.MIN_VALUE;
            } else {
                mh9Var = new mh9(pn1Var);
            }
        } else {
            mh9Var = new mh9(pn1Var);
        }
        Object obj = mh9Var.f22251q;
        int i3 = mh9Var.f22252r;
        if (i3 == 0) {
            yy4.m12769w(obj);
            int i4 = v02Var.m10861e().f9762i;
            j = v02Var.m10859c().f5706q;
            long j3 = v02Var.m10860d().f5706q;
            bf3 bf3VarMo671a = v02Var.mo671a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : bf3VarMo671a.mo5729a()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                linkedHashMap.put(lowerCase, xb1.m12042V0(list));
            }
            bl5 bl5Var2 = new bl5(s05.m9497L(linkedHashMap));
            mh9Var.f22246l = v02Var;
            mh9Var.f22247m = bl5Var2;
            mh9Var.f22248n = i4;
            mh9Var.f22249o = j;
            mh9Var.f22250p = j3;
            mh9Var.f22252r = 1;
            Object objM6229i = kf2.m6229i(v02Var, mh9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6229i == ap1Var) {
                return ap1Var;
            }
            v02Var2 = v02Var;
            i = i4;
            obj = objM6229i;
            bl5Var = bl5Var2;
            j2 = j3;
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = mh9Var.f22250p;
            j = mh9Var.f22249o;
            int i5 = mh9Var.f22248n;
            bl5 bl5Var3 = mh9Var.f22247m;
            v02 v02Var3 = mh9Var.f22246l;
            yy4.m12769w(obj);
            i = i5;
            v02Var2 = v02Var3;
            j2 = j4;
            bl5Var = bl5Var3;
        }
        return new dl5(i, j, j2, bl5Var, new ha4((n31) obj), v02Var2);
    }

    /* JADX INFO: renamed from: O */
    public static final Long m11176O(String str) {
        Long lM10763a0;
        int iM7651m0 = nl8.m7651m0(str, ':', 0, 6);
        if (iM7651m0 <= 0 || iM7651m0 != nl8.m7657s0(str, ':', 0, 6) || (lM10763a0 = ul8.m10763a0(10, str.substring(0, iM7651m0))) == null) {
            return null;
        }
        long jLongValue = lM10763a0.longValue();
        Long lM10763a1 = ul8.m10763a0(10, str.substring(iM7651m0 + 1));
        if (lM10763a1 == null) {
            return null;
        }
        long jLongValue2 = lM10763a1.longValue();
        if (jLongValue < 0 || 0 > jLongValue2 || jLongValue2 >= 60) {
            return null;
        }
        return Long.valueOf((jLongValue * 60) + jLongValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: P */
    public static final void m11177P(j32 j32Var, Object obj, y73 y73Var) {
        C0288hp c0288hp;
        if (!((nb5) j32Var).f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var = ((nb5) j32Var).f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(j32Var);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 262144) != 0) {
                while (nb5Var != null) {
                    if ((nb5Var.f23503k & 262144) != 0) {
                        ?? M11348K = nb5Var;
                        ?? kf5Var = 0;
                        while (M11348K != 0) {
                            if (M11348K instanceof m89) {
                                m89 m89Var = (m89) M11348K;
                                if (!(obj.equals(m89Var.mo3226s()) ? ((Boolean) y73Var.mo37c(m89Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((M11348K.f23503k & 262144) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                int i = 0;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                                while (nb5Var2 != null) {
                                    if ((nb5Var2.f23503k & 262144) != 0) {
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
                    nb5Var = nb5Var.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [j32, java.lang.Object, m89] */
    /* JADX WARN: Type inference failed for: r12v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [nb5] */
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
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: Q */
    public static final void m11178Q(m89 m89Var, y73 y73Var) {
        C0288hp c0288hp;
        nb5 nb5Var = (nb5) m89Var;
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var2 = nb5Var.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(m89Var);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 262144) != 0) {
                while (nb5Var2 != null) {
                    if ((nb5Var2.f23503k & 262144) != 0) {
                        ?? M11348K = nb5Var2;
                        ?? kf5Var = 0;
                        while (M11348K != 0) {
                            boolean zBooleanValue = true;
                            if (M11348K instanceof m89) {
                                m89 m89Var2 = (m89) M11348K;
                                if (z14.m12812k(m89Var.mo3226s(), m89Var2.mo3226s()) && m89Var.getClass() == m89Var2.getClass()) {
                                    zBooleanValue = ((Boolean) y73Var.mo37c(m89Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((M11348K.f23503k & 262144) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var3 = ((k32) M11348K).f17225x;
                                int i = 0;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                                while (nb5Var3 != null) {
                                    if ((nb5Var3.f23503k & 262144) != 0) {
                                        i++;
                                        kf5Var = kf5Var;
                                        if (i == 1) {
                                            M11348K = nb5Var3;
                                        } else {
                                            if (kf5Var == 0) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K != 0) {
                                                kf5Var.m6248b(M11348K);
                                                M11348K = 0;
                                            }
                                            kf5Var.m6248b(nb5Var3);
                                        }
                                    }
                                    nb5Var3 = nb5Var3.f23506n;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                }
                                if (i != 1) {
                                }
                            }
                            M11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var2 = nb5Var2.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX INFO: renamed from: R */
    public static final void m11179R(nb5 nb5Var, String str, y73 y73Var) {
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitSubtreeIf called on an unattached node");
        }
        kf5 kf5Var = new kf5(0, new nb5[16]);
        nb5 nb5Var2 = nb5Var.f23501i;
        nb5 nb5Var3 = nb5Var2.f23506n;
        if (nb5Var3 == null) {
            C0823w5.m11371f(kf5Var, nb5Var2);
        } else {
            kf5Var.m6248b(nb5Var3);
        }
        while (true) {
            int i = kf5Var.f17778k;
            if (i == 0) {
                return;
            }
            nb5 nb5Var4 = (nb5) kf5Var.m6257k(i - 1);
            if ((nb5Var4.f23504l & 262144) != 0) {
                nb5 nb5Var5 = nb5Var4;
                while (true) {
                    if (nb5Var5 != null && nb5Var5.f23514v) {
                        if ((nb5Var5.f23503k & 262144) != 0) {
                            ?? M11348K = nb5Var5;
                            ?? kf5Var2 = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof m89) {
                                    m89 m89Var = (m89) M11348K;
                                    l89 l89Var = str.equals(m89Var.mo3226s()) ? (l89) y73Var.mo37c(m89Var) : l89.f19405i;
                                    if (l89Var == l89.f19407k) {
                                        return;
                                    }
                                    if (l89Var == l89.f19406j) {
                                        break;
                                    }
                                } else if ((M11348K.f23503k & 262144) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var6 = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var2 = kf5Var2;
                                    while (nb5Var6 != null) {
                                        if ((nb5Var6.f23503k & 262144) != 0) {
                                            i2++;
                                            kf5Var2 = kf5Var2;
                                            if (i2 == 1) {
                                                M11348K = nb5Var6;
                                            } else {
                                                if (kf5Var2 == 0) {
                                                    kf5Var2 = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var2.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var2.m6248b(nb5Var6);
                                            }
                                        }
                                        nb5Var6 = nb5Var6.f23506n;
                                        M11348K = M11348K;
                                        kf5Var2 = kf5Var2;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var2);
                            }
                        }
                        nb5Var5 = nb5Var5.f23506n;
                    }
                }
            }
            C0823w5.m11371f(kf5Var, nb5Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, m89] */
    /* JADX WARN: Type inference failed for: r14v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: S */
    public static final void m11180S(m89 m89Var, y73 y73Var) {
        nb5 nb5Var = (nb5) m89Var;
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitSubtreeIf called on an unattached node");
        }
        kf5 kf5Var = new kf5(0, new nb5[16]);
        nb5 nb5Var2 = nb5Var.f23501i;
        nb5 nb5Var3 = nb5Var2.f23506n;
        if (nb5Var3 == null) {
            C0823w5.m11371f(kf5Var, nb5Var2);
        } else {
            kf5Var.m6248b(nb5Var3);
        }
        while (true) {
            int i = kf5Var.f17778k;
            if (i == 0) {
                return;
            }
            nb5 nb5Var4 = (nb5) kf5Var.m6257k(i - 1);
            if ((nb5Var4.f23504l & 262144) != 0) {
                nb5 nb5Var5 = nb5Var4;
                while (true) {
                    if (nb5Var5 != null && nb5Var5.f23514v) {
                        if ((nb5Var5.f23503k & 262144) != 0) {
                            ?? M11348K = nb5Var5;
                            ?? kf5Var2 = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof m89) {
                                    m89 m89Var2 = (m89) M11348K;
                                    l89 l89Var = (z14.m12812k(m89Var.mo3226s(), m89Var2.mo3226s()) && m89Var.getClass() == m89Var2.getClass()) ? (l89) y73Var.mo37c(m89Var2) : l89.f19405i;
                                    if (l89Var == l89.f19407k) {
                                        return;
                                    }
                                    if (l89Var == l89.f19406j) {
                                        break;
                                    }
                                } else if ((M11348K.f23503k & 262144) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var6 = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var2 = kf5Var2;
                                    while (nb5Var6 != null) {
                                        if ((nb5Var6.f23503k & 262144) != 0) {
                                            i2++;
                                            kf5Var2 = kf5Var2;
                                            if (i2 == 1) {
                                                M11348K = nb5Var6;
                                            } else {
                                                if (kf5Var2 == 0) {
                                                    kf5Var2 = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var2.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var2.m6248b(nb5Var6);
                                            }
                                        }
                                        nb5Var6 = nb5Var6.f23506n;
                                        M11348K = M11348K;
                                        kf5Var2 = kf5Var2;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var2);
                            }
                        }
                        nb5Var5 = nb5Var5.f23506n;
                    }
                }
            }
            C0823w5.m11371f(kf5Var, nb5Var4);
        }
    }

    /* JADX INFO: renamed from: T */
    public static final j39 m11181T(j39 j39Var, j39 j39Var2) {
        String str;
        String str2 = j39Var.f15655e;
        String str3 = j39Var.f15663m;
        String str4 = ((!nl8.m7654p0(str2) || nl8.m7654p0(j39Var2.f15655e)) ? j39Var : j39Var2).f15655e;
        if ((str3 != null && !nl8.m7654p0(str3)) || (str = j39Var2.f15663m) == null || nl8.m7654p0(str)) {
            j39Var2 = j39Var;
        }
        String str5 = j39Var2.f15663m;
        return (z14.m12812k(str4, str2) && z14.m12812k(str5, str3)) ? j39Var : j39.m5501a(j39Var, str4, str5, 4079);
    }

    /* JADX INFO: renamed from: U */
    public static final j39 m11182U(j39 j39Var) {
        String str = j39Var.f15655e;
        String str2 = j39Var.f15663m;
        return (!nl8.m7654p0(str) || str2 == null || nl8.m7654p0(str2)) ? j39Var : j39.m5501a(j39Var, str2, null, 8175);
    }

    /* JADX INFO: renamed from: V */
    public static final jk4 m11183V(jk4 jk4Var, String str, String str2, String str3) {
        return jk4.m5723a(jk4Var, str3, str, str2, null, null, null, 0, 0L, null, null, null, null, false, 131057);
    }

    /* JADX INFO: renamed from: W */
    public static final jk4 m11184W(jk4 jk4Var, String str, boolean z) {
        ArrayList arrayListM12074y0;
        List list;
        if (m11199m(jk4Var, str) == z) {
            return jk4Var;
        }
        List list2 = jk4Var.f16355e;
        if (z) {
            arrayListM12074y0 = xb1.m12074y0(list2, str);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!z14.m12812k((String) obj, str)) {
                    arrayList.add(obj);
                }
            }
            arrayListM12074y0 = arrayList;
        }
        List list3 = jk4Var.f16356f;
        if (z) {
            list = list3;
        } else if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!z14.m12812k(((j39) obj2).f15651a, str)) {
                    arrayList2.add(obj2);
                }
            }
            list = arrayList2;
        } else {
            list3 = null;
            list = list3;
        }
        int i = jk4Var.f16359i + (z ? 1 : -1);
        if (i < 0) {
            i = 0;
        }
        return jk4.m5723a(jk4Var, null, null, null, arrayListM12074y0, list, null, i, 0L, null, null, null, null, false, 130767);
    }

    /* JADX INFO: renamed from: X */
    public static String m11185X(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length << 4));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m11186Y(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m11186Y(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Y */
    public static String m11186Y(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strM10173p = tc5.m10173p(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM10173p), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(strM10173p.length() + 8 + name2.length() + 1);
            ml1.m7235w(sb, "<", strM10173p, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:199:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:240:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:243:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x03be  */
    /* JADX WARN: Code duplicated, block: B:247:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:253:0x03e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x03fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:261:0x0421  */
    /* JADX WARN: Code duplicated, block: B:265:0x042d  */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0283, code lost:
    
        if (r4 == 2) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02c6, code lost:
    
        if (r4 != 2) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x039f, code lost:
    
        if (r5 == 2) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03e1, code lost:
    
        if (r1 != 2) goto L251;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m11187a(java.lang.CharSequence r38, p000.m83 r39, p000.cu8 r40, p000.bh1 r41, final p000.bh1 r42, p000.bh1 r43, boolean r44, boolean r45, p000.ee5 r46, p000.iw5 r47, p000.ws8 r48, p000.bh1 r49, p000.k93 r50, int r51, int r52) {
        /*
            Method dump skipped, instruction units count: 1691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.vz4.m11187a(java.lang.CharSequence, m83, cu8, bh1, bh1, bh1, boolean, boolean, ee5, iw5, ws8, bh1, k93, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221  */
    /* JADX WARN: Code duplicated, block: B:127:0x0225  */
    /* JADX WARN: Code duplicated, block: B:139:0x024d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0362  */
    /* JADX WARN: Code duplicated, block: B:195:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:198:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:199:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:206:0x0403  */
    /* JADX WARN: Code duplicated, block: B:207:0x0409  */
    /* JADX WARN: Code duplicated, block: B:209:0x040d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0425  */
    /* JADX WARN: Code duplicated, block: B:213:0x0429  */
    /* JADX WARN: Code duplicated, block: B:215:0x0435  */
    /* JADX WARN: Code duplicated, block: B:216:0x043c  */
    /* JADX WARN: Code duplicated, block: B:218:0x0440  */
    /* JADX WARN: Code duplicated, block: B:220:0x044a  */
    /* JADX WARN: Code duplicated, block: B:222:0x044e  */
    /* JADX WARN: Code duplicated, block: B:225:0x046e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0474  */
    /* JADX WARN: Code duplicated, block: B:231:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:232:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:235:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:236:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:239:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:242:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:245:0x0515 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x0517  */
    /* JADX WARN: Code duplicated, block: B:247:0x051a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0535  */
    /* JADX WARN: Code duplicated, block: B:251:0x0538  */
    /* JADX WARN: Code duplicated, block: B:252:0x0550  */
    /* JADX WARN: Code duplicated, block: B:255:0x055b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x055d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0560  */
    /* JADX WARN: Code duplicated, block: B:258:0x0562 A[PHI: r1
  0x0562: PHI (r1v13 c56) = (r1v12 c56), (r1v25 c56) binds: [B:254:0x0559, B:257:0x0560] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:261:0x05be  */
    /* JADX WARN: Code duplicated, block: B:264:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:267:0x05e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:270:0x05ef A[PHI: r4
  0x05ef: PHI (r4v21 t46) = (r4v20 t46), (r4v35 t46) binds: [B:266:0x05e7, B:269:0x05ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:272:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:275:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:276:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:279:0x0680  */
    /* JADX WARN: Code duplicated, block: B:280:0x06a8  */
    /* JADX INFO: renamed from: b */
    public static final void m11188b(y79 y79Var, ws8 ws8Var, boolean z, boolean z2, boolean z3, b89 b89Var, lx8 lx8Var, lx8 lx8Var2, bh1 bh1Var, k93 k93Var, int i) {
        long j;
        C0660rr c0660rr;
        xt8 xt8Var;
        boolean z4;
        y79 y79VarM6468p;
        Object objM7218f;
        bc1 bc1Var;
        boolean z5;
        Object objM6051Q;
        boolean z6;
        Object objM6051Q2;
        float fFloatValue;
        lx8 lx8Var3;
        dw8 dw8Var;
        dw8 dw8Var2;
        boolean z7;
        dw8 q01Var;
        o01 o01Var;
        float fM4843m;
        long jM3770p0;
        p13 p13Var;
        p13 p13Var2;
        kv0 kv0Var;
        float f;
        kv0 kv0Var2;
        float f2;
        ew8 ew8Var;
        ew8 ew8Var2;
        ew8 ew8Var3;
        g78 g78Var;
        g78 g78Var2;
        g78 g78VarM9678y;
        g78 g78Var3;
        c56 c56Var;
        c56 c56Var2;
        c56 c56Var3;
        hw8 hw8Var;
        hw8 hw8Var2;
        t46 t46Var;
        t46 t46Var2;
        t46 t46Var3;
        boolean z8;
        boolean z9;
        t46 t46Var4;
        lx8 lx8VarM7011a;
        long jM5779B;
        int i2;
        boolean z10;
        Object objM7218f2;
        int i3;
        boolean z11;
        Object objM6051Q3;
        iz3 iz3Var;
        long j2;
        boolean z12;
        Object objM6051Q4;
        b89 b89Var2 = b89Var;
        bh1 bh1Var2 = bh1Var;
        iv0 iv0Var = b89Var2.f2274a;
        ky5 ky5Var = b89Var2.f2277d;
        C0660rr c0660rr2 = C0660rr.f31034q;
        k93Var.m6067d0(376119213);
        int i4 = i | (k93Var.m6070f(y79Var) ? 4 : 2) | (k93Var.m6070f(ws8Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6072g(false) ? 2048 : 1024) | (k93Var.m6072g(z2) ? 16384 : 8192) | (k93Var.m6072g(z3) ? 131072 : 65536) | (k93Var.m6070f(b89Var2) ? 1048576 : 524288) | (k93Var.m6070f(lx8Var) ? 8388608 : 4194304) | (k93Var.m6070f(lx8Var2) ? 67108864 : 33554432) | (k93Var.m6074h(bh1Var2) ? 536870912 : 268435456);
        if (k93Var.m6053T(i4 & 1, (i4 & 306783379) != 306783378)) {
            Object objM6051Q5 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = new xt8();
                k93Var.m6083l0(objM6051Q5);
            }
            xt8 xt8Var2 = (xt8) objM6051Q5;
            if (z) {
                j = z2 ? ws8Var.f39244x : ws8Var.f39245y;
            } else {
                j = ws8Var.f39246z;
            }
            pc5 pc5Var = pc5.f27112l;
            if (z3) {
                k93Var.m6065c0(-601510006);
                long jM7014c = lx8Var.m7014c();
                if (z3 && jM7014c == 16) {
                    jM7014c = j;
                }
                long jM7014c2 = lx8Var2.m7014c();
                if (z3 && jM7014c2 == 16) {
                    jM7014c2 = j;
                }
                tf8 tf8VarM8970z = qu4.m8970z(pc5Var, k93Var);
                int i5 = ((i4 >> 18) & 14) | 384;
                iz3 iz3Var2 = (iz3) ky5Var.getValue();
                k93Var.m6065c0(-759924327);
                int[] iArr = yt8.f42337a;
                long j3 = iArr[iz3Var2.ordinal()] == 1 ? jM7014c : jM7014c2;
                k93Var.m6090p(false);
                qc1 qc1VarM1008f = bc1.m1008f(j3);
                boolean zM6070f = k93Var.m6070f(qc1VarM1008f);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f || objM6051Q6 == c0769up) {
                    l99 l99Var = new l99(c0660rr2, new C0808vr(qc1VarM1008f, (byte) 2));
                    k93Var.m6083l0(l99Var);
                    objM6051Q6 = l99Var;
                }
                l99 l99Var2 = (l99) objM6051Q6;
                int i6 = (i5 & 14) | 3072;
                if (b89Var2.m963h()) {
                    i2 = i6;
                    l99Var2 = l99Var2;
                    ky5Var = ky5Var;
                    z10 = false;
                    objM7218f2 = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
                } else {
                    k93Var.m6065c0(1666573488);
                    i2 = i6;
                    boolean z13 = (((i6 & 14) ^ 6) > 4 && k93Var.m6070f(b89Var2)) || (i2 & 6) == 4;
                    objM7218f2 = k93Var.m6051Q();
                    if (z13 || objM7218f2 == c0769up) {
                        nd8 nd8VarM4155c = gm7.m4155c();
                        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                        try {
                            Object objMo5295h1 = iv0Var.mo5295h1();
                            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                            k93Var.m6083l0(objMo5295h1);
                            objM7218f2 = objMo5295h1;
                        } catch (Throwable th) {
                            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                            throw th;
                        }
                    }
                    z10 = false;
                    k93Var.m6090p(false);
                }
                k93Var.m6065c0(-759924327);
                long j4 = iArr[((iz3) objM7218f2).ordinal()] == 1 ? jM7014c : jM7014c2;
                k93Var.m6090p(z10);
                bc1 bc1Var2 = new bc1(j4);
                int i7 = i2 & 14;
                int i8 = i7 ^ 6;
                if (i8 <= 4 || !k93Var.m6070f(b89Var2)) {
                    i3 = i7;
                    if ((i2 & 6) != 4) {
                        z11 = false;
                    }
                    objM6051Q3 = k93Var.m6051Q();
                    if (z11 || objM6051Q3 == c0769up) {
                        objM6051Q3 = ae8.m271b(new v87(b89Var2, (byte) 6));
                        k93Var.m6083l0(objM6051Q3);
                    }
                    iz3Var = (iz3) ((jg8) objM6051Q3).getValue();
                    k93Var.m6065c0(-759924327);
                    if (iArr[iz3Var.ordinal()] == 1) {
                        j2 = jM7014c;
                    } else {
                        j2 = jM7014c2;
                    }
                    k93Var.m6090p(false);
                    bc1 bc1Var3 = new bc1(j2);
                    b89Var2 = b89Var;
                    z12 = (i8 <= 4 && k93Var.m6070f(b89Var2)) || (i2 & 6) == 4;
                    objM6051Q4 = k93Var.m6051Q();
                    if (z12 || objM6051Q4 == c0769up) {
                        objM6051Q4 = ae8.m271b(new v87(b89Var2, (byte) 7));
                        k93Var.m6083l0(objM6051Q4);
                    }
                    k93Var.m6065c0(1730286052);
                    k93Var.m6090p(false);
                    c0660rr = c0660rr2;
                    z4 = false;
                    xt8Var = xt8Var2;
                    y79VarM6468p = l14.m6468p(b89Var2, bc1Var2, bc1Var3, tf8VarM8970z, l99Var2, k93Var, i3 | 196608);
                    k93Var.m6090p(false);
                } else {
                    i3 = i7;
                }
                z11 = true;
                objM6051Q3 = k93Var.m6051Q();
                if (z11) {
                    objM6051Q3 = ae8.m271b(new v87(b89Var2, (byte) 6));
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = ae8.m271b(new v87(b89Var2, (byte) 6));
                    k93Var.m6083l0(objM6051Q3);
                }
                iz3Var = (iz3) ((jg8) objM6051Q3).getValue();
                k93Var.m6065c0(-759924327);
                if (iArr[iz3Var.ordinal()] == 1) {
                    j2 = jM7014c;
                } else {
                    j2 = jM7014c2;
                }
                k93Var.m6090p(false);
                bc1 bc1Var4 = new bc1(j2);
                b89Var2 = b89Var;
                if (i8 <= 4) {
                }
                objM6051Q4 = k93Var.m6051Q();
                if (z12) {
                    objM6051Q4 = ae8.m271b(new v87(b89Var2, (byte) 7));
                    k93Var.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = ae8.m271b(new v87(b89Var2, (byte) 7));
                    k93Var.m6083l0(objM6051Q4);
                }
                k93Var.m6065c0(1730286052);
                k93Var.m6090p(false);
                c0660rr = c0660rr2;
                z4 = false;
                xt8Var = xt8Var2;
                y79VarM6468p = l14.m6468p(b89Var2, bc1Var2, bc1Var4, tf8VarM8970z, l99Var2, k93Var, i3 | 196608);
                k93Var.m6090p(false);
            } else {
                ky5Var = ky5Var;
                c0660rr = c0660rr2;
                xt8Var = xt8Var2;
                z4 = false;
                k93Var.m6065c0(-601031335);
                k93Var.m6090p(false);
                y79VarM6468p = null;
            }
            tf8 tf8VarM8970z2 = qu4.m8970z(pc5Var, k93Var);
            int i9 = ((i4 >> 18) & 14) | 384;
            k93Var.m6065c0(1139343725);
            k93Var.m6090p(z4);
            qc1 qc1VarM1008f2 = bc1.m1008f(j);
            boolean zM6070f2 = k93Var.m6070f(qc1VarM1008f2);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q7 == c0769up) {
                l99 l99Var3 = new l99(c0660rr, new C0808vr(qc1VarM1008f2, (byte) 2));
                k93Var.m6083l0(l99Var3);
                objM6051Q7 = l99Var3;
            }
            l99 l99Var4 = (l99) objM6051Q7;
            int i10 = (i9 & 14) | 3072;
            if (b89Var2.m963h()) {
                objM7218f = ml1.m7218f(k93Var, 1666827533, z4, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean z14 = ((((i10 & 14) ^ 6) <= 4 || !k93Var.m6070f(b89Var2)) && (i10 & 6) != 4) ? z4 : true;
                objM7218f = k93Var.m6051Q();
                if (z14 || objM7218f == c0769up) {
                    nd8 nd8VarM4155c2 = gm7.m4155c();
                    y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
                    nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                    try {
                        Object objMo5295h2 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        k93Var.m6083l0(objMo5295h2);
                        objM7218f = objMo5295h2;
                    } catch (Throwable th2) {
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        throw th2;
                    }
                }
                k93Var.m6090p(z4);
            }
            k93Var.m6065c0(1139343725);
            k93Var.m6090p(z4);
            y79 y79Var2 = y79VarM6468p;
            long j5 = j;
            bc1 bc1Var5 = new bc1(j5);
            int i11 = i10 & 14;
            int i12 = i11 ^ 6;
            if (i12 <= 4 || !k93Var.m6070f(b89Var2)) {
                bc1Var = bc1Var5;
                if ((i10 & 6) != 4) {
                    z5 = false;
                }
                objM6051Q = k93Var.m6051Q();
                if (z5 || objM6051Q == c0769up) {
                    objM6051Q = ae8.m271b(new v87(b89Var2, (byte) 2));
                    k93Var.m6083l0(objM6051Q);
                }
                k93Var.m6065c0(1139343725);
                k93Var.m6090p(false);
                bc1 bc1Var6 = new bc1(j5);
                z6 = (i12 <= 4 && k93Var.m6070f(b89Var2)) || (i10 & 6) == 4;
                objM6051Q2 = k93Var.m6051Q();
                if (z6 || objM6051Q2 == c0769up) {
                    objM6051Q2 = ae8.m271b(new v87(b89Var2, (byte) 3));
                    k93Var.m6083l0(objM6051Q2);
                }
                k93Var.m6065c0(-1207102280);
                k93Var.m6090p(false);
                y79 y79VarM6468p2 = l14.m6468p(b89Var2, bc1Var, bc1Var6, tf8VarM8970z2, l99Var4, k93Var, i11 | 196608);
                if (y79Var != null) {
                    fFloatValue = ((Number) y79Var.f41490r.getValue()).floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                ff8 ff8Var = lx8Var2.f20533a;
                ff8 ff8Var2 = lx8Var.f20533a;
                dw8 dw8Var3 = gf8.f11032d;
                dw8Var = ff8Var.f9316a;
                dw8Var2 = ff8Var2.f9316a;
                z7 = dw8Var instanceof q01;
                q01Var = cw8.f5219a;
                if (z7) {
                    if (dw8Var2 instanceof q01) {
                        q01 q01Var2 = (q01) dw8Var;
                        q01 q01Var3 = (q01) dw8Var2;
                        o01Var = (o01) gf8.m4087b(q01Var2.f28180a, q01Var3.f28180a, fFloatValue);
                        fM4843m = i15.m4843m(q01Var2.f28181b, q01Var3.f28181b, fFloatValue);
                        if (o01Var != null) {
                            if (o01Var instanceof te8) {
                                jM3770p0 = fy4.m3770p0(fM4843m, ((te8) o01Var).f33868a);
                                if (jM3770p0 != 16) {
                                    q01Var = new uc1(jM3770p0);
                                }
                            } else {
                                if (o01Var instanceof d78) {
                                    fr2.m3615n();
                                    return;
                                }
                                q01Var = new q01((d78) o01Var, fM4843m);
                            }
                        }
                    } else {
                        q01Var = (dw8) gf8.m4087b(dw8Var, dw8Var2, fFloatValue);
                    }
                } else if (dw8Var2 instanceof q01) {
                    q01Var = (dw8) gf8.m4087b(dw8Var, dw8Var2, fFloatValue);
                } else {
                    jM5779B = jo7.m5779B(dw8Var.mo2154b(), dw8Var2.mo2154b(), fFloatValue);
                    if (jM5779B != 16) {
                        q01Var = new uc1(jM5779B);
                    }
                }
                dw8 dw8Var4 = q01Var;
                k03 k03Var = (k03) gf8.m4087b(ff8Var.f9321f, ff8Var2.f9321f, fFloatValue);
                long jM4088c = gf8.m4088c(ff8Var.f9317b, ff8Var2.f9317b, fFloatValue);
                p13Var = ff8Var.f9318c;
                if (p13Var == null) {
                    p13Var = p13.f26601m;
                }
                p13Var2 = ff8Var2.f9318c;
                if (p13Var2 == null) {
                    p13Var2 = p13.f26601m;
                }
                p13 p13Var3 = new p13(nv4.m7752k(i15.m4844n(fFloatValue, p13Var.f26607i, p13Var2.f26607i), 1, 1000));
                j13 j13Var = (j13) gf8.m4087b(ff8Var.f9319d, ff8Var2.f9319d, fFloatValue);
                k13 k13Var = (k13) gf8.m4087b(ff8Var.f9320e, ff8Var2.f9320e, fFloatValue);
                String str = (String) gf8.m4087b(ff8Var.f9322g, ff8Var2.f9322g, fFloatValue);
                long jM4088c2 = gf8.m4088c(ff8Var.f9323h, ff8Var2.f9323h, fFloatValue);
                kv0Var = ff8Var.f9324i;
                if (kv0Var != null) {
                    f = kv0Var.f18612a;
                } else {
                    f = 0.0f;
                }
                kv0Var2 = ff8Var2.f9324i;
                if (kv0Var2 != null) {
                    f2 = kv0Var2.f18612a;
                } else {
                    f2 = 0.0f;
                }
                float fM4843m2 = i15.m4843m(f, f2, fFloatValue);
                ew8Var = ff8Var.f9325j;
                ew8Var2 = ew8.f8505c;
                if (ew8Var == null) {
                    ew8Var = ew8Var2;
                }
                ew8Var3 = ff8Var2.f9325j;
                if (ew8Var3 != null) {
                    ew8Var2 = ew8Var3;
                }
                ew8 ew8Var4 = new ew8(i15.m4843m(ew8Var.f8506a, ew8Var2.f8506a, fFloatValue), i15.m4843m(ew8Var.f8507b, ew8Var2.f8507b, fFloatValue));
                bt4 bt4Var = (bt4) gf8.m4087b(ff8Var.f9326k, ff8Var2.f9326k, fFloatValue);
                long jM5779B2 = jo7.m5779B(ff8Var.f9327l, ff8Var2.f9327l, fFloatValue);
                ms8 ms8Var = (ms8) gf8.m4087b(ff8Var.f9328m, ff8Var2.f9328m, fFloatValue);
                g78Var = ff8Var.f9329n;
                g78Var2 = ff8Var2.f9329n;
                if (g78Var == null) {
                    if (g78Var2 == null) {
                        g78Var3 = null;
                    } else {
                        g78VarM9678y = s85.m9678y(new g78(bc1.m1005c(0.0f, g78Var2.f10682a), g78Var2.f10683b, g78Var2.f10684c), g78Var2, fFloatValue);
                    }
                    c56Var = ff8Var.f9330o;
                    c56Var2 = ff8Var2.f9330o;
                    if (c56Var != null) {
                        c56Var3 = c56Var;
                    } else if (c56Var2 == null) {
                        c56Var3 = null;
                    } else {
                        c56Var = c56.f3736a;
                        c56Var3 = c56Var;
                    }
                    ff8 ff8Var3 = new ff8(dw8Var4, jM4088c, p13Var3, j13Var, k13Var, k03Var, str, jM4088c2, new kv0(fM4843m2), ew8Var4, bt4Var, jM5779B2, ms8Var, g78Var3, c56Var3, (nd2) gf8.m4087b(ff8Var.f9331p, ff8Var2.f9331p, fFloatValue));
                    xx5 xx5Var = lx8Var2.f20534b;
                    xx5 xx5Var2 = lx8Var.f20534b;
                    int i13 = yx5.f42496b;
                    int i14 = ((ir8) gf8.m4087b(new ir8(xx5Var.f41016a), new ir8(xx5Var2.f41016a), fFloatValue)).f15078a;
                    int i15 = ((qs8) gf8.m4087b(new qs8(xx5Var.f41017b), new qs8(xx5Var2.f41017b), fFloatValue)).f29304a;
                    long jM4088c3 = gf8.m4088c(xx5Var.f41018c, xx5Var2.f41018c, fFloatValue);
                    hw8Var = xx5Var.f41019d;
                    if (hw8Var == null) {
                        hw8Var = hw8.f13418c;
                    }
                    hw8Var2 = xx5Var2.f41019d;
                    if (hw8Var2 == null) {
                        hw8Var2 = hw8.f13418c;
                    }
                    xt8 xt8Var3 = xt8Var;
                    hw8 hw8Var3 = new hw8(gf8.m4088c(hw8Var.f13419a, hw8Var2.f13419a, fFloatValue), gf8.m4088c(hw8Var.f13420b, hw8Var2.f13420b, fFloatValue));
                    t46Var = xx5Var.f41020e;
                    t46Var2 = xx5Var2.f41020e;
                    t46Var3 = t46.f33350c;
                    if (t46Var != null) {
                        z8 = t46Var.f33351a;
                        if (t46Var2 == null) {
                            t46Var2 = t46Var3;
                        }
                        z9 = t46Var2.f33351a;
                        if (z8 == z9) {
                            t46Var4 = t46Var;
                        } else {
                            t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                        }
                    } else if (t46Var2 == null) {
                        t46Var4 = null;
                    } else {
                        t46Var = t46Var3;
                        z8 = t46Var.f33351a;
                        if (t46Var2 == null) {
                            t46Var2 = t46Var3;
                        }
                        z9 = t46Var2.f33351a;
                        if (z8 == z9) {
                            t46Var4 = t46Var;
                        } else {
                            t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                        }
                    }
                    lx8Var3 = new lx8(ff8Var3, new xx5(i14, i15, jM4088c3, hw8Var3, t46Var4, (lo4) gf8.m4087b(xx5Var.f41021f, xx5Var2.f41021f, fFloatValue), ((fo4) gf8.m4087b(new fo4(xx5Var.f41022g), new fo4(xx5Var2.f41022g), fFloatValue)).f9708a, ((qp3) gf8.m4087b(new qp3(xx5Var.f41023h), new qp3(xx5Var2.f41023h), fFloatValue)).f29183a, (bx8) gf8.m4087b(xx5Var.f41024i, xx5Var2.f41024i, fFloatValue)));
                    if (z3) {
                        y79Var2.getClass();
                        lx8VarM7011a = lx8.m7011a(lx8Var3, ((bc1) y79Var2.f41490r.getValue()).f2457a, 0L, null, null, 0L, 0L, null, 16777214);
                    } else {
                        lx8VarM7011a = lx8Var3;
                    }
                    bh1Var2 = bh1Var;
                    m11189c(((bc1) y79VarM6468p2.f41490r.getValue()).f2457a, lx8VarM7011a, e72.m2831y(57043598, new iw3(bh1Var2, xt8Var3, (byte) 28), k93Var), k93Var, 384);
                } else if (g78Var2 == null) {
                    g78VarM9678y = s85.m9678y(g78Var, new g78(bc1.m1005c(0.0f, g78Var.f10682a), g78Var.f10683b, g78Var.f10684c), fFloatValue);
                } else {
                    g78VarM9678y = s85.m9678y(g78Var, g78Var2, fFloatValue);
                }
                g78Var3 = g78VarM9678y;
                c56Var = ff8Var.f9330o;
                c56Var2 = ff8Var2.f9330o;
                if (c56Var != null) {
                    c56Var3 = c56Var;
                } else if (c56Var2 == null) {
                    c56Var3 = null;
                } else {
                    c56Var = c56.f3736a;
                    c56Var3 = c56Var;
                }
                ff8 ff8Var4 = new ff8(dw8Var4, jM4088c, p13Var3, j13Var, k13Var, k03Var, str, jM4088c2, new kv0(fM4843m2), ew8Var4, bt4Var, jM5779B2, ms8Var, g78Var3, c56Var3, (nd2) gf8.m4087b(ff8Var.f9331p, ff8Var2.f9331p, fFloatValue));
                xx5 xx5Var3 = lx8Var2.f20534b;
                xx5 xx5Var4 = lx8Var.f20534b;
                int i16 = yx5.f42496b;
                int i17 = ((ir8) gf8.m4087b(new ir8(xx5Var3.f41016a), new ir8(xx5Var4.f41016a), fFloatValue)).f15078a;
                int i18 = ((qs8) gf8.m4087b(new qs8(xx5Var3.f41017b), new qs8(xx5Var4.f41017b), fFloatValue)).f29304a;
                long jM4088c4 = gf8.m4088c(xx5Var3.f41018c, xx5Var4.f41018c, fFloatValue);
                hw8Var = xx5Var3.f41019d;
                if (hw8Var == null) {
                    hw8Var = hw8.f13418c;
                }
                hw8Var2 = xx5Var4.f41019d;
                if (hw8Var2 == null) {
                    hw8Var2 = hw8.f13418c;
                }
                xt8 xt8Var4 = xt8Var;
                hw8 hw8Var4 = new hw8(gf8.m4088c(hw8Var.f13419a, hw8Var2.f13419a, fFloatValue), gf8.m4088c(hw8Var.f13420b, hw8Var2.f13420b, fFloatValue));
                t46Var = xx5Var3.f41020e;
                t46Var2 = xx5Var4.f41020e;
                t46Var3 = t46.f33350c;
                if (t46Var != null) {
                    z8 = t46Var.f33351a;
                    if (t46Var2 == null) {
                        t46Var2 = t46Var3;
                    }
                    z9 = t46Var2.f33351a;
                    if (z8 == z9) {
                        t46Var4 = t46Var;
                    } else {
                        t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                    }
                } else if (t46Var2 == null) {
                    t46Var4 = null;
                } else {
                    t46Var = t46Var3;
                    z8 = t46Var.f33351a;
                    if (t46Var2 == null) {
                        t46Var2 = t46Var3;
                    }
                    z9 = t46Var2.f33351a;
                    if (z8 == z9) {
                        t46Var4 = t46Var;
                    } else {
                        t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                    }
                }
                lx8Var3 = new lx8(ff8Var4, new xx5(i17, i18, jM4088c4, hw8Var4, t46Var4, (lo4) gf8.m4087b(xx5Var3.f41021f, xx5Var4.f41021f, fFloatValue), ((fo4) gf8.m4087b(new fo4(xx5Var3.f41022g), new fo4(xx5Var4.f41022g), fFloatValue)).f9708a, ((qp3) gf8.m4087b(new qp3(xx5Var3.f41023h), new qp3(xx5Var4.f41023h), fFloatValue)).f29183a, (bx8) gf8.m4087b(xx5Var3.f41024i, xx5Var4.f41024i, fFloatValue)));
                if (z3) {
                    y79Var2.getClass();
                    lx8VarM7011a = lx8.m7011a(lx8Var3, ((bc1) y79Var2.f41490r.getValue()).f2457a, 0L, null, null, 0L, 0L, null, 16777214);
                } else {
                    lx8VarM7011a = lx8Var3;
                }
                bh1Var2 = bh1Var;
                m11189c(((bc1) y79VarM6468p2.f41490r.getValue()).f2457a, lx8VarM7011a, e72.m2831y(57043598, new iw3(bh1Var2, xt8Var4, (byte) 28), k93Var), k93Var, 384);
            } else {
                bc1Var = bc1Var5;
            }
            z5 = true;
            objM6051Q = k93Var.m6051Q();
            if (z5) {
                objM6051Q = ae8.m271b(new v87(b89Var2, (byte) 2));
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = ae8.m271b(new v87(b89Var2, (byte) 2));
                k93Var.m6083l0(objM6051Q);
            }
            k93Var.m6065c0(1139343725);
            k93Var.m6090p(false);
            bc1 bc1Var7 = new bc1(j5);
            if (i12 <= 4) {
            }
            objM6051Q2 = k93Var.m6051Q();
            if (z6) {
                objM6051Q2 = ae8.m271b(new v87(b89Var2, (byte) 3));
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = ae8.m271b(new v87(b89Var2, (byte) 3));
                k93Var.m6083l0(objM6051Q2);
            }
            k93Var.m6065c0(-1207102280);
            k93Var.m6090p(false);
            y79 y79VarM6468p3 = l14.m6468p(b89Var2, bc1Var, bc1Var7, tf8VarM8970z2, l99Var4, k93Var, i11 | 196608);
            if (y79Var != null) {
                fFloatValue = ((Number) y79Var.f41490r.getValue()).floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            ff8 ff8Var5 = lx8Var2.f20533a;
            ff8 ff8Var6 = lx8Var.f20533a;
            dw8 dw8Var5 = gf8.f11032d;
            dw8Var = ff8Var5.f9316a;
            dw8Var2 = ff8Var6.f9316a;
            z7 = dw8Var instanceof q01;
            q01Var = cw8.f5219a;
            if (z7) {
                if (dw8Var2 instanceof q01) {
                    jM5779B = jo7.m5779B(dw8Var.mo2154b(), dw8Var2.mo2154b(), fFloatValue);
                    if (jM5779B != 16) {
                        q01Var = new uc1(jM5779B);
                    }
                } else {
                    q01Var = (dw8) gf8.m4087b(dw8Var, dw8Var2, fFloatValue);
                }
            } else if (dw8Var2 instanceof q01) {
                q01 q01Var4 = (q01) dw8Var;
                q01 q01Var5 = (q01) dw8Var2;
                o01Var = (o01) gf8.m4087b(q01Var4.f28180a, q01Var5.f28180a, fFloatValue);
                fM4843m = i15.m4843m(q01Var4.f28181b, q01Var5.f28181b, fFloatValue);
                if (o01Var != null) {
                    if (o01Var instanceof te8) {
                        jM3770p0 = fy4.m3770p0(fM4843m, ((te8) o01Var).f33868a);
                        if (jM3770p0 != 16) {
                            q01Var = new uc1(jM3770p0);
                        }
                    } else {
                        if (o01Var instanceof d78) {
                            fr2.m3615n();
                            return;
                        }
                        q01Var = new q01((d78) o01Var, fM4843m);
                    }
                }
            } else {
                q01Var = (dw8) gf8.m4087b(dw8Var, dw8Var2, fFloatValue);
            }
            dw8 dw8Var6 = q01Var;
            k03 k03Var2 = (k03) gf8.m4087b(ff8Var5.f9321f, ff8Var6.f9321f, fFloatValue);
            long jM4088c5 = gf8.m4088c(ff8Var5.f9317b, ff8Var6.f9317b, fFloatValue);
            p13Var = ff8Var5.f9318c;
            if (p13Var == null) {
                p13Var = p13.f26601m;
            }
            p13Var2 = ff8Var6.f9318c;
            if (p13Var2 == null) {
                p13Var2 = p13.f26601m;
            }
            p13 p13Var4 = new p13(nv4.m7752k(i15.m4844n(fFloatValue, p13Var.f26607i, p13Var2.f26607i), 1, 1000));
            j13 j13Var2 = (j13) gf8.m4087b(ff8Var5.f9319d, ff8Var6.f9319d, fFloatValue);
            k13 k13Var2 = (k13) gf8.m4087b(ff8Var5.f9320e, ff8Var6.f9320e, fFloatValue);
            String str2 = (String) gf8.m4087b(ff8Var5.f9322g, ff8Var6.f9322g, fFloatValue);
            long jM4088c6 = gf8.m4088c(ff8Var5.f9323h, ff8Var6.f9323h, fFloatValue);
            kv0Var = ff8Var5.f9324i;
            if (kv0Var != null) {
                f = kv0Var.f18612a;
            } else {
                f = 0.0f;
            }
            kv0Var2 = ff8Var6.f9324i;
            if (kv0Var2 != null) {
                f2 = kv0Var2.f18612a;
            } else {
                f2 = 0.0f;
            }
            float fM4843m3 = i15.m4843m(f, f2, fFloatValue);
            ew8Var = ff8Var5.f9325j;
            ew8Var2 = ew8.f8505c;
            if (ew8Var == null) {
                ew8Var = ew8Var2;
            }
            ew8Var3 = ff8Var6.f9325j;
            if (ew8Var3 != null) {
                ew8Var2 = ew8Var3;
            }
            ew8 ew8Var5 = new ew8(i15.m4843m(ew8Var.f8506a, ew8Var2.f8506a, fFloatValue), i15.m4843m(ew8Var.f8507b, ew8Var2.f8507b, fFloatValue));
            bt4 bt4Var2 = (bt4) gf8.m4087b(ff8Var5.f9326k, ff8Var6.f9326k, fFloatValue);
            long jM5779B3 = jo7.m5779B(ff8Var5.f9327l, ff8Var6.f9327l, fFloatValue);
            ms8 ms8Var2 = (ms8) gf8.m4087b(ff8Var5.f9328m, ff8Var6.f9328m, fFloatValue);
            g78Var = ff8Var5.f9329n;
            g78Var2 = ff8Var6.f9329n;
            if (g78Var == null) {
                if (g78Var2 == null) {
                    g78Var3 = null;
                } else {
                    g78VarM9678y = s85.m9678y(new g78(bc1.m1005c(0.0f, g78Var2.f10682a), g78Var2.f10683b, g78Var2.f10684c), g78Var2, fFloatValue);
                }
                c56Var = ff8Var5.f9330o;
                c56Var2 = ff8Var6.f9330o;
                if (c56Var != null) {
                    c56Var3 = c56Var;
                } else if (c56Var2 == null) {
                    c56Var3 = null;
                } else {
                    c56Var = c56.f3736a;
                    c56Var3 = c56Var;
                }
                ff8 ff8Var7 = new ff8(dw8Var6, jM4088c5, p13Var4, j13Var2, k13Var2, k03Var2, str2, jM4088c6, new kv0(fM4843m3), ew8Var5, bt4Var2, jM5779B3, ms8Var2, g78Var3, c56Var3, (nd2) gf8.m4087b(ff8Var5.f9331p, ff8Var6.f9331p, fFloatValue));
                xx5 xx5Var5 = lx8Var2.f20534b;
                xx5 xx5Var6 = lx8Var.f20534b;
                int i19 = yx5.f42496b;
                int i110 = ((ir8) gf8.m4087b(new ir8(xx5Var5.f41016a), new ir8(xx5Var6.f41016a), fFloatValue)).f15078a;
                int i111 = ((qs8) gf8.m4087b(new qs8(xx5Var5.f41017b), new qs8(xx5Var6.f41017b), fFloatValue)).f29304a;
                long jM4088c7 = gf8.m4088c(xx5Var5.f41018c, xx5Var6.f41018c, fFloatValue);
                hw8Var = xx5Var5.f41019d;
                if (hw8Var == null) {
                    hw8Var = hw8.f13418c;
                }
                hw8Var2 = xx5Var6.f41019d;
                if (hw8Var2 == null) {
                    hw8Var2 = hw8.f13418c;
                }
                xt8 xt8Var5 = xt8Var;
                hw8 hw8Var5 = new hw8(gf8.m4088c(hw8Var.f13419a, hw8Var2.f13419a, fFloatValue), gf8.m4088c(hw8Var.f13420b, hw8Var2.f13420b, fFloatValue));
                t46Var = xx5Var5.f41020e;
                t46Var2 = xx5Var6.f41020e;
                t46Var3 = t46.f33350c;
                if (t46Var != null) {
                    z8 = t46Var.f33351a;
                    if (t46Var2 == null) {
                        t46Var2 = t46Var3;
                    }
                    z9 = t46Var2.f33351a;
                    if (z8 == z9) {
                        t46Var4 = t46Var;
                    } else {
                        t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                    }
                } else if (t46Var2 == null) {
                    t46Var4 = null;
                } else {
                    t46Var = t46Var3;
                    z8 = t46Var.f33351a;
                    if (t46Var2 == null) {
                        t46Var2 = t46Var3;
                    }
                    z9 = t46Var2.f33351a;
                    if (z8 == z9) {
                        t46Var4 = t46Var;
                    } else {
                        t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                    }
                }
                lx8Var3 = new lx8(ff8Var7, new xx5(i110, i111, jM4088c7, hw8Var5, t46Var4, (lo4) gf8.m4087b(xx5Var5.f41021f, xx5Var6.f41021f, fFloatValue), ((fo4) gf8.m4087b(new fo4(xx5Var5.f41022g), new fo4(xx5Var6.f41022g), fFloatValue)).f9708a, ((qp3) gf8.m4087b(new qp3(xx5Var5.f41023h), new qp3(xx5Var6.f41023h), fFloatValue)).f29183a, (bx8) gf8.m4087b(xx5Var5.f41024i, xx5Var6.f41024i, fFloatValue)));
                if (z3) {
                    y79Var2.getClass();
                    lx8VarM7011a = lx8.m7011a(lx8Var3, ((bc1) y79Var2.f41490r.getValue()).f2457a, 0L, null, null, 0L, 0L, null, 16777214);
                } else {
                    lx8VarM7011a = lx8Var3;
                }
                bh1Var2 = bh1Var;
                m11189c(((bc1) y79VarM6468p3.f41490r.getValue()).f2457a, lx8VarM7011a, e72.m2831y(57043598, new iw3(bh1Var2, xt8Var5, (byte) 28), k93Var), k93Var, 384);
            } else if (g78Var2 == null) {
                g78VarM9678y = s85.m9678y(g78Var, new g78(bc1.m1005c(0.0f, g78Var.f10682a), g78Var.f10683b, g78Var.f10684c), fFloatValue);
            } else {
                g78VarM9678y = s85.m9678y(g78Var, g78Var2, fFloatValue);
            }
            g78Var3 = g78VarM9678y;
            c56Var = ff8Var5.f9330o;
            c56Var2 = ff8Var6.f9330o;
            if (c56Var != null) {
                c56Var3 = c56Var;
            } else if (c56Var2 == null) {
                c56Var3 = null;
            } else {
                c56Var = c56.f3736a;
                c56Var3 = c56Var;
            }
            ff8 ff8Var8 = new ff8(dw8Var6, jM4088c5, p13Var4, j13Var2, k13Var2, k03Var2, str2, jM4088c6, new kv0(fM4843m3), ew8Var5, bt4Var2, jM5779B3, ms8Var2, g78Var3, c56Var3, (nd2) gf8.m4087b(ff8Var5.f9331p, ff8Var6.f9331p, fFloatValue));
            xx5 xx5Var7 = lx8Var2.f20534b;
            xx5 xx5Var8 = lx8Var.f20534b;
            int i112 = yx5.f42496b;
            int i113 = ((ir8) gf8.m4087b(new ir8(xx5Var7.f41016a), new ir8(xx5Var8.f41016a), fFloatValue)).f15078a;
            int i114 = ((qs8) gf8.m4087b(new qs8(xx5Var7.f41017b), new qs8(xx5Var8.f41017b), fFloatValue)).f29304a;
            long jM4088c8 = gf8.m4088c(xx5Var7.f41018c, xx5Var8.f41018c, fFloatValue);
            hw8Var = xx5Var7.f41019d;
            if (hw8Var == null) {
                hw8Var = hw8.f13418c;
            }
            hw8Var2 = xx5Var8.f41019d;
            if (hw8Var2 == null) {
                hw8Var2 = hw8.f13418c;
            }
            xt8 xt8Var6 = xt8Var;
            hw8 hw8Var6 = new hw8(gf8.m4088c(hw8Var.f13419a, hw8Var2.f13419a, fFloatValue), gf8.m4088c(hw8Var.f13420b, hw8Var2.f13420b, fFloatValue));
            t46Var = xx5Var7.f41020e;
            t46Var2 = xx5Var8.f41020e;
            t46Var3 = t46.f33350c;
            if (t46Var != null) {
                z8 = t46Var.f33351a;
                if (t46Var2 == null) {
                    t46Var2 = t46Var3;
                }
                z9 = t46Var2.f33351a;
                if (z8 == z9) {
                    t46Var4 = t46Var;
                } else {
                    t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                }
            } else if (t46Var2 == null) {
                t46Var4 = null;
            } else {
                t46Var = t46Var3;
                z8 = t46Var.f33351a;
                if (t46Var2 == null) {
                    t46Var2 = t46Var3;
                }
                z9 = t46Var2.f33351a;
                if (z8 == z9) {
                    t46Var4 = t46Var;
                } else {
                    t46Var4 = new t46(((jn2) gf8.m4087b(new jn2(t46Var.f33352b), new jn2(t46Var2.f33352b), fFloatValue)).f16470a, ((Boolean) gf8.m4087b(Boolean.valueOf(z8), Boolean.valueOf(z9), fFloatValue)).booleanValue());
                }
            }
            lx8Var3 = new lx8(ff8Var8, new xx5(i113, i114, jM4088c8, hw8Var6, t46Var4, (lo4) gf8.m4087b(xx5Var7.f41021f, xx5Var8.f41021f, fFloatValue), ((fo4) gf8.m4087b(new fo4(xx5Var7.f41022g), new fo4(xx5Var8.f41022g), fFloatValue)).f9708a, ((qp3) gf8.m4087b(new qp3(xx5Var7.f41023h), new qp3(xx5Var8.f41023h), fFloatValue)).f29183a, (bx8) gf8.m4087b(xx5Var7.f41024i, xx5Var8.f41024i, fFloatValue)));
            if (z3) {
                y79Var2.getClass();
                lx8VarM7011a = lx8.m7011a(lx8Var3, ((bc1) y79Var2.f41490r.getValue()).f2457a, 0L, null, null, 0L, 0L, null, 16777214);
            } else {
                lx8VarM7011a = lx8Var3;
            }
            bh1Var2 = bh1Var;
            m11189c(((bc1) y79VarM6468p3.f41490r.getValue()).f2457a, lx8VarM7011a, e72.m2831y(57043598, new iw3(bh1Var2, xt8Var6, (byte) 28), k93Var), k93Var, 384);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tt8(y79Var, ws8Var, z, z2, z3, b89Var, lx8Var, lx8Var2, bh1Var2, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11189c(long j, lx8 lx8Var, bh1 bh1Var, k93 k93Var, int i) {
        long j2;
        lx8 lx8Var2;
        bh1 bh1Var2;
        k93 k93Var2;
        k93Var.m6067d0(396611577);
        int i2 = (k93Var.m6068e(j) ? 4 : 2) | i | (k93Var.m6070f(lx8Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var2 = k93Var;
            cp4.m2024g(j, lx8Var, bh1Var, k93Var2, i2 & 1022);
            j2 = j;
            lx8Var2 = lx8Var;
            bh1Var2 = bh1Var;
        } else {
            j2 = j;
            lx8Var2 = lx8Var;
            bh1Var2 = bh1Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new eb7(j2, lx8Var2, bh1Var2, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11190d(fj0 fj0Var, sq0 sq0Var, boolean z, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1375110801);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(fj0Var) : k93Var.m6074h(fj0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(sq0Var) : k93Var.m6074h(sq0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        boolean z2 = false;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z3 = ((i2 & 896) == 256) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(fj0Var)));
            if ((i2 & 112) == 32 || ((i2 & 64) != 0 && k93Var.m6074h(sq0Var))) {
                z2 = true;
            }
            boolean z4 = z3 | z2;
            Object objM6051Q = k93Var.m6051Q();
            if (z4 || objM6051Q == ti1.f33974a) {
                objM6051Q = new w60(z, fj0Var, sq0Var, null);
                k93Var.m6083l0(objM6051Q);
            }
            ej0 ej0Var = fj0.Companion;
            ni0.m7560m(fj0Var, sq0Var, boolValueOf, (m83) objM6051Q, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(fj0Var, sq0Var, z, i, (byte) 5);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 k93, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX INFO: renamed from: e */
    public static final void m11191e(fj0 fj0Var, jf5 jf5Var, boolean z, boolean z2, ff6 ff6Var, bh1 bh1Var, k93 k93Var, int i) {
        ff6 ff6Var2;
        ff6 ff6Var3;
        int i2;
        jf5Var.getClass();
        k93Var.m6067d0(-1283289414);
        int i3 = i | (k93Var.m6070f(fj0Var) ? 4 : 2) | (k93Var.m6070f(jf5Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024) | 8192;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                ff6Var3 = new ff6((byte) 11);
                i2 = i3 & (-57345);
            } else {
                k93Var.m6056W();
                i2 = i3 & (-57345);
                ff6Var3 = ff6Var;
            }
            k93Var.m6091q();
            boolean z3 = z && z2 && ((Boolean) jf5Var.f16159j.getValue()).booleanValue() && ((Boolean) jf5Var.f16160k.getValue()).booleanValue() && jf5Var.m5686G1();
            boolean z4 = z3 && fj0Var != null;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zM6072g = k93Var.m6072g(z4);
            Object objM6051Q2 = k93Var.m6051Q();
            sq0 sq0Var = null;
            if (zM6072g || objM6051Q2 == obj) {
                objM6051Q2 = new d53(z4, ef5Var, (nn1) null, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, boolValueOf);
            if (((Boolean) ef5Var.getValue()).booleanValue()) {
                k93Var.m6065c0(-585485299);
                sq0Var = (sq0) ff6Var3.mo5o(k93Var, 0);
            } else {
                k93Var.m6065c0(-970150749);
            }
            k93Var.m6090p(r16);
            boolean z5 = z3 && sq0Var != null;
            ej0 ej0Var = fj0.Companion;
            m11190d(fj0Var, sq0Var, z5, k93Var, i2 & 14);
            bh1Var.mo272m(sq0Var, Boolean.valueOf(z5), k93Var, 384);
            ff6Var2 = ff6Var3;
        } else {
            k93Var.m6056W();
            ff6Var2 = ff6Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new la6(fj0Var, jf5Var, z, z2, ff6Var2, bh1Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m11192f(int i, w73 w73Var, k93 k93Var) {
        w73Var.getClass();
        k93Var.m6067d0(1329232174);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            b04.m763a((i2 << 3) & 112, 1, w73Var, k93Var, false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0202fd((byte) 10, i, w73Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:21:0x0050->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public static final java.lang.Object m11193g(p000.ep8 r6, p000.ev0 r7) {
        /*
            boolean r0 = r7 instanceof p000.jr7
            if (r0 == 0) goto L13
            r0 = r7
            jr7 r0 = (p000.jr7) r0
            int r1 = r0.f16711n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16711n = r1
            goto L18
        L13:
            jr7 r0 = new jr7
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f16710m
            int r1 = r0.f16711n
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ep8 r6 = r0.f16709l
            p000.yy4.m12769w(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            r6 = 0
            return r6
        L2e:
            p000.yy4.m12769w(r7)
        L31:
            r0.f16709l = r6
            r0.f16711n = r2
            gt6 r7 = p000.gt6.f11791j
            java.lang.Object r7 = r6.m3135c(r7, r0)
            ap1 r1 = p000.ap1.f1423i
            if (r7 != r1) goto L40
            return r1
        L40:
            ft6 r7 = (p000.ft6) r7
            int r1 = r7.f9986d
            java.util.List r7 = r7.f9983a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            int r1 = r7.size()
            r3 = 0
            r4 = r3
        L50:
            if (r4 >= r1) goto L61
            java.lang.Object r5 = r7.get(r4)
            nt6 r5 = (p000.nt6) r5
            boolean r5 = p000.cp4.m2036s(r5)
            if (r5 == 0) goto L31
            int r4 = r4 + 1
            goto L50
        L61:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.vz4.m11193g(ep8, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public static final int m11194h(Comparable comparable, Comparable comparable2, boolean z) {
        if (comparable == null) {
            return comparable2 == null ? 0 : 1;
        }
        if (comparable2 == null) {
            return -1;
        }
        return z ? comparable2.compareTo(comparable) : comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: i */
    public static final Long m11195i(jk4 jk4Var) {
        List list = jk4Var.f16356f;
        if (list != null) {
            int size = list.size();
            int i = jk4Var.f16359i;
            if (size != i || i <= 0) {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m11176O(((j39) it.next()).f15656f));
                }
                int i2 = 0;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (((Long) obj) == null) {
                            return null;
                        }
                    }
                }
                int size3 = arrayList.size();
                long jLongValue = 0;
                while (i2 < size3) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    Long l = (Long) obj2;
                    l.getClass();
                    jLongValue += l.longValue();
                }
                return Long.valueOf(jLongValue);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final vy5 m11196j(List list) {
        wn2 wn2Var = wn2.f38991i;
        vy5 vy5Var = new vy5(wn2Var, wn2Var);
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                vy5Var = m11197k((vy5) listIterator.previous(), vy5Var);
            }
        }
        return m11198l(vy5Var, wn2Var);
    }

    /* JADX INFO: renamed from: k */
    public static final vy5 m11197k(vy5 vy5Var, vy5 vy5Var2) {
        boolean zIsEmpty = vy5Var.f37826b.isEmpty();
        List list = vy5Var.f37825a;
        if (zIsEmpty) {
            return new vy5(xb1.m12073x0(list, vy5Var2.f37825a), vy5Var2.f37826b);
        }
        List list2 = vy5Var.f37826b;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m11197k((vy5) it.next(), vy5Var2));
        }
        return new vy5(list, arrayList);
    }

    /* JADX INFO: renamed from: l */
    public static final vy5 m11198l(vy5 vy5Var, List list) {
        List listM13004D;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        ArrayList arrayList3 = null;
        for (uy5 uy5Var : vy5Var.f37825a) {
            if (uy5Var instanceof wo5) {
                if (arrayList3 != null) {
                    arrayList3.addAll(((wo5) uy5Var).f39050a);
                } else {
                    arrayList3 = new ArrayList(((wo5) uy5Var).f39050a);
                }
            } else if (uy5Var instanceof sb9) {
                arrayList2.add(uy5Var);
            } else {
                if (arrayList3 != null) {
                    arrayList.add(new wo5(arrayList3));
                    arrayList3 = null;
                }
                arrayList.add(uy5Var);
            }
        }
        List list2 = vy5Var.f37826b;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            vy5 vy5VarM11198l = m11198l((vy5) it.next(), arrayList2);
            if (vy5VarM11198l.f37825a.isEmpty()) {
                listM13004D = vy5VarM11198l.f37826b;
                if (listM13004D.isEmpty()) {
                    listM13004D = zl5.m13004D(vy5VarM11198l);
                }
            } else {
                listM13004D = zl5.m13004D(vy5VarM11198l);
            }
            xb1.m12045Y(arrayList4, listM13004D);
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        List<vy5> listM13004D2 = arrayList4;
        if (zIsEmpty) {
            listM13004D2 = zl5.m13004D(new vy5(arrayList2, wn2.f38991i));
        }
        if (arrayList3 == null) {
            return new vy5(arrayList, listM13004D2);
        }
        if (!listM13004D2.isEmpty()) {
            Iterator it2 = listM13004D2.iterator();
            while (it2.hasNext()) {
                uy5 uy5Var2 = (uy5) xb1.m12060k0(((vy5) it2.next()).f37825a);
                if (uy5Var2 != null && (uy5Var2 instanceof wo5)) {
                    ArrayList arrayList5 = new ArrayList(yb1.m12566V(listM13004D2, 10));
                    for (vy5 vy5Var2 : listM13004D2) {
                        List list3 = vy5Var2.f37825a;
                        List list4 = vy5Var2.f37826b;
                        uy5 uy5Var3 = (uy5) xb1.m12060k0(list3);
                        arrayList5.add(uy5Var3 instanceof wo5 ? new vy5(xb1.m12073x0(zl5.m13004D(new wo5(xb1.m12073x0(arrayList3, ((wo5) uy5Var3).f39050a))), xb1.m12053d0(list3, 1)), list4) : uy5Var3 == null ? new vy5(zl5.m13004D(new wo5(arrayList3)), list4) : new vy5(xb1.m12073x0(zl5.m13004D(new wo5(arrayList3)), list3), list4));
                    }
                    return new vy5(arrayList, arrayList5);
                }
            }
        }
        arrayList.add(new wo5(arrayList3));
        return new vy5(arrayList, listM13004D2);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m11199m(jk4 jk4Var, String str) {
        if (jk4Var.f16355e.contains(str)) {
            return true;
        }
        List list = jk4Var.f16356f;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (z14.m12812k(((j39) it.next()).f15651a, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final m89 m11200n(nb5 nb5Var, Object obj) {
        C0288hp c0288hp;
        if (!nb5Var.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var2 = nb5Var.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(nb5Var);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 262144) != 0) {
                while (nb5Var2 != null) {
                    if ((nb5Var2.f23503k & 262144) != 0) {
                        nb5 nb5VarM11348K = nb5Var2;
                        kf5 kf5Var = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof m89) {
                                m89 m89Var = (m89) nb5VarM11348K;
                                if (obj.equals(m89Var.mo3226s())) {
                                    return m89Var;
                                }
                            }
                            if ((nb5VarM11348K.f23503k & 262144) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i = 0;
                                for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if ((nb5Var3.f23503k & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nb5VarM11348K = nb5Var3;
                                        } else {
                                            if (kf5Var == null) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var.m6248b(nb5Var3);
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var2 = nb5Var2.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC0610qf m11201o(cu8 cu8Var) {
        if (cu8Var instanceof cu8) {
            return fv7.f10117v;
        }
        bf2.m1140k(cu8Var, "Unknown position: ");
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final ArrayList m11202p(List... listArr) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List<j39> list : listArr) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (j39 j39Var : list) {
                if (!nl8.m7654p0(j39Var.f15651a)) {
                    s39 s39VarM6950j = lq4.m6950j(j39Var);
                    Integer num = (Integer) linkedHashMap2.get(s39VarM6950j);
                    int iIntValue = (num != null ? num.intValue() : 0) + 1;
                    linkedHashMap2.put(s39VarM6950j, Integer.valueOf(iIntValue));
                    Integer num2 = (Integer) linkedHashMap.get(s39VarM6950j);
                    if (iIntValue > (num2 != null ? num2.intValue() : 0)) {
                        arrayList.add(j39Var);
                        linkedHashMap.put(s39VarM6950j, Integer.valueOf(iIntValue));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static String m11203q(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            fr2.m3618q("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    public static final Long m11204r(String str) {
        Long lM10764b0 = ul8.m10764b0(nl8.m7639L0(str).toString());
        if (lM10764b0 == null || lM10764b0.longValue() < 0) {
            return null;
        }
        return lM10764b0;
    }

    /* JADX INFO: renamed from: s */
    public static final uk5 m11205s(dh5 dh5Var) {
        switch (-dh5Var.f6161a) {
            case 1:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return sk5.f32500i;
            case 2:
            case 3:
                return qk5.f28926i;
            case 4:
                return new rk5(jd4.m5641b(mc4.f21952x4, new Object[0]));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new rk5(jd4.m5641b(mc4.f21907u4, new Object[0]));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int i = dh5Var.f6162b;
                String str = dh5Var.f6164d;
                if (nl8.m7654p0(str)) {
                    str = null;
                }
                return new pk5(i, "Audio request failed", null, str, 4);
            case 9:
                return new rk5(jd4.m5641b(mc4.f21981z3, new Object[0]));
            default:
                return new rk5(jd4.m5641b(mc4.f21593a0, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: t */
    public static final String m11206t(String str) {
        String string;
        if (str != null && (string = nl8.m7639L0(str).toString()) != null) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!nl8.m7654p0(lowerCase)) {
                return lowerCase;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final a74 m11207u(p91 p91Var, ArrayList arrayList, w73 w73Var) {
        a74 h00Var;
        a74 ek7Var;
        a74 e99Var;
        if (p91Var.equals(fk7.m3566a(Collection.class)) || p91Var.equals(fk7.m3566a(List.class)) || p91Var.equals(fk7.m3566a(List.class)) || p91Var.equals(fk7.m3566a(ArrayList.class))) {
            h00Var = new h00((a74) arrayList.get(0), (byte) 0);
        } else if (p91Var.equals(fk7.m3566a(HashSet.class))) {
            h00Var = new h00((a74) arrayList.get(0), (byte) 1);
        } else if (p91Var.equals(fk7.m3566a(Set.class)) || p91Var.equals(fk7.m3566a(Set.class)) || p91Var.equals(fk7.m3566a(LinkedHashSet.class))) {
            h00Var = new h00((a74) arrayList.get(0), (byte) 2);
        } else if (p91Var.equals(fk7.m3566a(HashMap.class))) {
            h00Var = new se3((a74) arrayList.get(0), (a74) arrayList.get(1), (byte) 0);
        } else if (p91Var.equals(fk7.m3566a(Map.class)) || p91Var.equals(fk7.m3566a(Map.class)) || p91Var.equals(fk7.m3566a(LinkedHashMap.class))) {
            h00Var = new se3((a74) arrayList.get(0), (a74) arrayList.get(1), (byte) 1);
        } else {
            if (p91Var.equals(fk7.m3566a(Map.Entry.class))) {
                a74 a74Var = (a74) arrayList.get(0);
                a74 a74Var2 = (a74) arrayList.get(1);
                a74Var.getClass();
                a74Var2.getClass();
                ek7Var = new m05(a74Var, a74Var2, (byte) 0);
            } else {
                if (p91Var.equals(fk7.m3566a(ox5.class))) {
                    a74 a74Var3 = (a74) arrayList.get(0);
                    a74 a74Var4 = (a74) arrayList.get(1);
                    a74Var3.getClass();
                    a74Var4.getClass();
                    e99Var = new m05(a74Var3, a74Var4, (byte) 1);
                } else if (p91Var.equals(fk7.m3566a(d99.class))) {
                    a74 a74Var5 = (a74) arrayList.get(0);
                    a74 a74Var6 = (a74) arrayList.get(1);
                    a74 a74Var7 = (a74) arrayList.get(2);
                    a74Var5.getClass();
                    a74Var6.getClass();
                    a74Var7.getClass();
                    e99Var = new e99(a74Var5, a74Var6, a74Var7);
                } else if (a25.m59m(p91Var).isArray()) {
                    Object objMo240b = w73Var.mo240b();
                    objMo240b.getClass();
                    a74 a74Var8 = (a74) arrayList.get(0);
                    a74Var8.getClass();
                    ek7Var = new ek7((p91) objMo240b, a74Var8);
                } else {
                    h00Var = null;
                }
                h00Var = e99Var;
            }
            h00Var = ek7Var;
        }
        if (h00Var != null) {
            return h00Var;
        }
        a74[] a74VarArr = (a74[]) arrayList.toArray(new a74[0]);
        return gp4.m4242k(p91Var, (a74[]) Arrays.copyOf(a74VarArr, a74VarArr.length));
    }

    /* JADX INFO: renamed from: v */
    public static final ef5 m11208v(m83 m83Var, k93 k93Var, Object obj) {
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = i15.m4847q(obj);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        boolean zM6074h = k93Var.m6074h(m83Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new be8(m83Var, ef5Var, null, (byte) 0);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7556k((m83) objM6051Q2, k93Var, dc9.f5870a);
        return ef5Var;
    }

    /* JADX INFO: renamed from: w */
    public static final ef5 m11209w(Object obj, Object obj2, Object obj3, m83 m83Var, k93 k93Var, int i) {
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = i15.m4847q(obj);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        boolean zM6074h = k93Var.m6074h(m83Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new be8(m83Var, ef5Var, null, (byte) 1);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7558l(obj2, obj3, (m83) objM6051Q2, k93Var);
        return ef5Var;
    }

    /* JADX INFO: renamed from: x */
    public static final ef5 m11210x(Object obj, Object[] objArr, m83 m83Var, k93 k93Var) {
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = i15.m4847q(obj);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zM6074h = k93Var.m6074h(m83Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new be8(m83Var, ef5Var, null, (byte) 2);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7562n(objArrCopyOf, (m83) objM6051Q2, k93Var);
        return ef5Var;
    }

    /* JADX INFO: renamed from: y */
    public static final String m11211y(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21227B8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21410Nb, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            return ((pk5) uk5Var).f27406i == 401 ? jd4.m5641b(mc4.f21898tb, new Object[0]) : jd4.m5641b(mc4.f21672f4, str);
        }
        if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
            return jd4.m5641b(mc4.f21672f4, str);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final void m11212z(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6) {
        fArr.getClass();
        float fCos = (float) Math.cos(0.0d);
        float fSin = (float) Math.sin(0.0d);
        double d = (f4 * 3.1415927f) / 180.0f;
        float fCos2 = (float) Math.cos(d);
        float fSin2 = (float) Math.sin(d);
        double d2 = (f5 * 3.1415927f) / 180.0f;
        float fCos3 = (float) Math.cos(d2);
        float fSin3 = (float) Math.sin(d2);
        float f7 = fCos3 * fCos2;
        float f8 = fSin3 * fCos2;
        float f9 = -fSin2;
        float f10 = fCos2 * fSin;
        fArr[0] = ((f7 * 850.0f) - (f9 * 200.0f)) * f6 * f;
        fArr[4] = (((((fCos3 * fSin2) * fSin) - (fSin3 * fCos)) * 850.0f) - (200.0f * f10)) * f6 * f;
        fArr[12] = ((f2 * 850.0f) - 0.0f) * f;
        fArr[1] = ((f8 * 850.0f) - (427.13297f * f9)) * f6 * f;
        fArr[5] = ((((fCos3 * fCos) + ((fSin3 * fSin2) * fSin)) * 850.0f) - (427.13297f * f10)) * f6 * f;
        fArr[13] = ((f3 * 850.0f) - 0.0f) * f;
        fArr[3] = (-f9) * f6;
        fArr[7] = (-f10) * f6;
        fArr[15] = 850.0f;
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo6356F(boolean z);

    /* JADX INFO: renamed from: G */
    public abstract void mo6357G(boolean z);
}
