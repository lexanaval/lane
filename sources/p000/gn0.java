package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gn0 {

    /* JADX INFO: renamed from: a */
    public static final long f11500a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f11501b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final oo4 f11502c = new oo4(zl5.m13005E(new bc1(jo7.m5801h(4291352831L)), new bc1(jo7.m5801h(4294099967L))), null, 0, 9187343239835811840L, 0);

    /* JADX INFO: renamed from: d */
    public static final mt7 f11503d = ot7.m8136b(48.0f);

    /* JADX INFO: renamed from: e */
    public static final mt7 f11504e = ot7.m8136b(36.0f);

    /* JADX INFO: renamed from: f */
    public static final long f11505f;

    /* JADX INFO: renamed from: g */
    public static final long f11506g;

    /* JADX INFO: renamed from: h */
    public static final o98 f11507h;

    /* JADX INFO: renamed from: i */
    public static final List f11508i;

    static {
        long j = bc1.f2451e;
        f11505f = bc1.m1005c(0.08f, j);
        f11506g = bc1.m1005c(0.14f, j);
        f11507h = o98.m7829a(p98.f26972a, x11.m11767B(x11.m11780Q(1400, 0, cf2.f4166c, 2), null, 0L, 6), zl5.m13005E(new bc1(bc1.m1005c(0.55f, j)), new bc1(j), new bc1(bc1.m1005c(0.55f, j))), 200.0f, 22);
        f11508i = zl5.m13005E(new pe8(jo7.m5801h(4286740608L), 4539628425423607562L, 1.1f, 0.3f, 0.25f), new pe8(jo7.m5801h(4283713355L), 4489188110470479872L, 0.75f, 0.25f, 0.1f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /* JADX INFO: renamed from: a */
    public static final void m4165a(final rn0 rn0Var, final w73 w73Var, final y73 y73Var, final y73 y73Var2, final y73 y73Var3, final y73 y73Var4, final y73 y73Var5, final w73 w73Var2, final w73 w73Var3, final y73 y73Var6, ob5 ob5Var, final w73 w73Var4, final y73 y73Var7, final boolean z, k93 k93Var, final int i) {
        rn0 rn0Var2;
        final ob5 ob5Var2;
        k93 k93Var2;
        hn0 hn0Var;
        int i2;
        boolean z2;
        f98 f98VarM6961v;
        boolean z3;
        boolean z4;
        List list;
        Object obj;
        yi4 yi4Var;
        boolean z5;
        boolean z6;
        k93 k93Var3;
        dc4 dc4Var;
        boolean z7;
        C0769up c0769up;
        ef5 ef5Var;
        boolean z8;
        k93 k93Var4;
        rn0Var.getClass();
        boolean z9 = rn0Var.f30785i;
        String str = rn0Var.f30782f;
        List list2 = rn0Var.f30781e;
        fu0 fu0Var = rn0Var.f30783g;
        String str2 = rn0Var.f30777a;
        hn0 hn0Var2 = rn0Var.f30784h;
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        y73Var3.getClass();
        y73Var4.getClass();
        y73Var5.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        y73Var6.getClass();
        k93Var.m6067d0(296458527);
        int i3 = i | ((i & 8) == 0 ? k93Var.m6070f(rn0Var) : k93Var.m6074h(rn0Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6074h(y73Var2) ? 2048 : 1024) | (k93Var.m6074h(y73Var3) ? 16384 : 8192) | (k93Var.m6074h(y73Var4) ? 131072 : 65536) | (k93Var.m6074h(y73Var5) ? 1048576 : 524288) | (k93Var.m6074h(w73Var2) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var3) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var6) ? 536870912 : 268435456);
        int i4 = 6 | (k93Var.m6074h(w73Var4) ? 32 : 16) | (k93Var.m6074h(y73Var7) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            boolean z10 = str2 != null;
            k93Var.m6061a0(1428822796, k93Var.m6042H(k93Var.m6042H(str2, fu0Var), hn0Var2));
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            k93Var.m6090p(false);
            boolean zM6070f = k93Var.m6070f(list2) | k93Var.m6070f(str) | k93Var.m6066d(hn0Var2.ordinal());
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up2) {
                String string = nl8.m7639L0(str).toString();
                ?? M12032L0 = list2;
                if (string.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        Object next = it2.next();
                        hn0 hn0Var3 = hn0Var2;
                        ro0 ro0Var = ((lo0) next).f20109d;
                        mu0 mu0Var = ro0Var.f30851e;
                        mu0 mu0Var2 = ro0Var.f30852f;
                        List listM13005E = zl5.m13005E(mu0Var.f22773a, mu0Var.f22774b, mu0Var.f22775c, mu0Var2.f22773a, mu0Var2.f22774b, mu0Var2.f22775c);
                        if (!listM13005E.isEmpty()) {
                            Iterator it3 = listM13005E.iterator();
                            while (it3.hasNext()) {
                                if (nl8.m7641c0((String) it3.next(), string, true)) {
                                    arrayList.add(next);
                                    break;
                                }
                            }
                        }
                        it = it2;
                        hn0Var2 = hn0Var3;
                    }
                    M12032L0 = arrayList;
                }
                hn0Var = hn0Var2;
                int iOrdinal = hn0Var.ordinal();
                if (iOrdinal == 0) {
                    i2 = i3;
                } else if (iOrdinal == 1) {
                    i2 = i3;
                    M12032L0 = xb1.m12032L0(M12032L0, new c03((byte) 17));
                } else if (iOrdinal == 2) {
                    i2 = i3;
                    M12032L0 = xb1.m12032L0(M12032L0, new c03((byte) 14));
                } else if (iOrdinal == 3) {
                    i2 = i3;
                    M12032L0 = xb1.m12032L0(M12032L0, new c03((byte) 18));
                } else if (iOrdinal == 4) {
                    i2 = i3;
                    M12032L0 = xb1.m12032L0(M12032L0, new c03((byte) 15));
                } else {
                    if (iOrdinal != 5) {
                        fr2.m3615n();
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(M12032L0, 10));
                    Iterator it4 = M12032L0.iterator();
                    while (it4.hasNext()) {
                        lo0 lo0Var = (lo0) it4.next();
                        String strM4634g = ho0.m4634g(lo0Var.f20109d.f30851e);
                        StringBuilder sb = new StringBuilder(strM4634g.length());
                        String lowerCase = nl8.m7639L0(strM4634g).toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        int length = lowerCase.length();
                        Iterator it5 = it4;
                        int i5 = 0;
                        while (i5 < length) {
                            int i6 = length;
                            char cCharAt = lowerCase.charAt(i5);
                            int i7 = i5;
                            int i8 = i3;
                            String str3 = lowerCase;
                            int iM7651m0 = nl8.m7651m0("абвгґдеёєжзиіїйклмнопрстуфхцчшщъыьэюя", cCharAt, 0, 6);
                            if (iM7651m0 >= 0) {
                                cCharAt = (char) (iM7651m0 + 1072);
                            }
                            sb.append(cCharAt);
                            i5 = i7 + 1;
                            i3 = i8;
                            length = i6;
                            lowerCase = str3;
                        }
                        arrayList2.add(new ox5(lo0Var, sb.toString()));
                        i3 = i3;
                        it4 = it5;
                    }
                    i2 = i3;
                    List listM12032L0 = xb1.m12032L0(arrayList2, new c03((byte) 16));
                    M12032L0 = new ArrayList(yb1.m12566V(listM12032L0, 10));
                    Iterator it6 = listM12032L0.iterator();
                    while (it6.hasNext()) {
                        M12032L0.add((lo0) ((ox5) it6.next()).f26456i);
                    }
                }
                objM6051Q = xb1.m12049a0(M12032L0, 2);
                k93Var.m6083l0(objM6051Q);
            } else {
                hn0Var = hn0Var2;
                i2 = i3;
            }
            List list3 = (List) objM6051Q;
            boolean z11 = rn0Var.f30787k || rn0Var.f30788l;
            boolean z12 = list3.isEmpty() && (z10 || rn0Var.f30780d.isEmpty());
            boolean z13 = z9 && z12;
            boolean z14 = z9 && z10 && rn0Var.f30779c == null;
            if (z13 || z14 || rn0Var.f30786j) {
                k93Var.m6065c0(1344403560);
                if (((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m) >= 0) {
                    k93Var.m6065c0(1344552019);
                    z2 = false;
                    f98VarM6961v = lq4.m6961v(f11507h, k93Var, 0);
                    k93Var.m6090p(false);
                } else {
                    z2 = false;
                    k93Var.m6065c0(1344634974);
                    k93Var.m6090p(false);
                    f98VarM6961v = null;
                }
                k93Var.m6090p(z2);
            } else {
                k93Var.m6065c0(1344650846);
                k93Var.m6090p(false);
                f98VarM6961v = null;
            }
            boolean zM6070f2 = k93Var.m6070f(list3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up2) {
                int iM9521t = s05.m9521t(yb1.m12566V(list3, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t >= 16 ? iM9521t : 16);
                Iterator it7 = list3.iterator();
                while (it7.hasNext()) {
                    Iterator it8 = it7;
                    Object next2 = it8.next();
                    boolean z15 = z12;
                    linkedHashMap.put("drop:" + ((lo0) xb1.m12058i0((List) next2)).f20106a, next2);
                    it7 = it8;
                    z12 = z15;
                    z13 = z13;
                    list3 = list3;
                }
                z3 = z12;
                z4 = z13;
                list = list3;
                k93Var.m6083l0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                z3 = z12;
                z4 = z13;
                list = list3;
                obj = objM6051Q2;
            }
            Map map = (Map) obj;
            ef5 ef5VarM4851u = i15.m4851u(y73Var6, k93Var);
            boolean zM6070f3 = k93Var.m6070f(str2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up2) {
                objM6051Q3 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var2 = (ef5) objM6051Q3;
            boolean zM6070f4 = k93Var.m6070f(str2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q4 == c0769up2) {
                objM6051Q4 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q4);
            }
            ef5 ef5Var3 = (ef5) objM6051Q4;
            if (z) {
                k93Var.m6065c0(1345022041);
                Object[] objArr = {yi4VarM322a, map, Boolean.valueOf(z9), Long.valueOf(rn0Var.f30778b)};
                boolean zM6070f5 = k93Var.m6070f(yi4VarM322a) | k93Var.m6074h(map) | k93Var.m6070f(ef5VarM4851u);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6070f5 || objM6051Q5 == c0769up2) {
                    objM6051Q5 = new cn0(yi4VarM322a, map, ef5VarM4851u, null, (byte) 0);
                    yi4Var = yi4VarM322a;
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    yi4Var = yi4VarM322a;
                }
                ni0.m7562n(objArr, (m83) objM6051Q5, k93Var);
                if (z10) {
                    z5 = false;
                    k93Var.m6065c0(1345394723);
                } else {
                    k93Var.m6065c0(1428871229);
                    m4166b(yi4Var, rn0Var, y73Var7, k93Var, (rn0.f30776q << 3) | ((i2 << 3) & 112) | (i4 & 896));
                    z5 = false;
                }
                k93Var.m6090p(z5);
                k93Var.m6090p(z5);
            } else {
                yi4Var = yi4VarM322a;
                z5 = false;
                k93Var.m6065c0(1345400675);
                k93Var.m6090p(false);
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(ob8.m7960d(lb5Var, 1.0f), f11500a, f11508i, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, z5);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM5965v);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z16 = k93Var.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z16) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            iw5 iw5VarM7566p = ni0.m7566p(0.0f, 0.0f, 0.0f, z10 ? 132.0f : 40.0f, 7);
            C0964zz c0964zz = new C0964zz(16.0f, true, new fr2((byte) 3));
            int i9 = i2;
            final boolean z17 = z11;
            boolean zM6072g = k93Var.m6072g(z10) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(rn0Var))) | k93Var.m6072g(z14) | k93Var.m6074h(f98VarM6961v) | ((i4 & 112) == 32) | ((i9 & 896) == 256) | k93Var.m6074h(list) | ((i9 & 7168) == 2048) | k93Var.m6072g(z4) | ((234881024 & i9) == 67108864) | k93Var.m6072g(z3) | k93Var.m6072g(z17) | ((i9 & 29360128) == 8388608);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6072g || objM6051Q6 == c0769up2) {
                final boolean z18 = z10;
                final f98 f98Var = f98VarM6961v;
                final boolean z19 = z14;
                final boolean z20 = z3;
                final boolean z21 = z4;
                k93 k93Var5 = k93Var;
                final List list4 = list;
                objM6051Q6 = new y73() { // from class: tm0
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        mi4 mi4Var = (mi4) obj2;
                        mi4Var.getClass();
                        boolean z22 = z18;
                        rn0 rn0Var3 = rn0Var;
                        f98 f98Var2 = f98Var;
                        if (z22) {
                            mi4.m7188S(mi4Var, "collection-header", new bh1(1347384277, true, new la0(rn0Var3, z19, f98Var2, (byte) 2)), 2);
                        } else {
                            mi4.m7188S(mi4Var, "catalog-top", j15.f15507b, 2);
                            mi4.m7188S(mi4Var, "badge-guide", new bh1(824404309, true, new C0756uc(w73Var4, (byte) 8)), 2);
                            List list5 = rn0Var3.f30780d;
                            mi4Var.m7191T(list5.size(), new C0236ga(new x50((byte) 20), list5, (byte) 14), new C0791va(list5, (byte) 10), new bh1(802480018, true, new dn0(list5, rn0Var3, y73Var, (byte) 0)));
                            if (!rn0Var3.f30781e.isEmpty()) {
                                mi4.m7188S(mi4Var, "standalone-title", j15.f15508c, 2);
                            }
                        }
                        x50 x50Var = new x50((byte) 21);
                        List list6 = list4;
                        mi4Var.m7191T(list6.size(), new C0236ga(x50Var, list6, (byte) 15), new C0791va(list6, (byte) 11), new bh1(802480018, true, new dn0(list6, rn0Var3, y73Var2, (byte) 1)));
                        boolean z23 = z21;
                        if (z23 || rn0Var3.f30786j) {
                            mi4.m7188S(mi4Var, "loading", new bh1(2137473996, true, new sm0(z22, z23, f98Var2, (byte) 0)), 2);
                        }
                        String str4 = rn0Var3.f30789m;
                        if (str4 != null) {
                            mi4.m7188S(mi4Var, "error", new bh1(-1733042214, true, new um0(str4, w73Var3, (byte) 0)), 2);
                        }
                        if (!rn0Var3.f30785i && !rn0Var3.f30786j && rn0Var3.f30789m == null) {
                            boolean z24 = z20;
                            boolean z25 = z17;
                            if (z24 && (!z25 || !nl8.m7654p0(rn0Var3.f30782f))) {
                                mi4.m7188S(mi4Var, "empty", new bh1(-1820404056, true, new C0423ld(rn0Var3, z22, (byte) 3)), 2);
                            }
                            if (z25) {
                                mi4.m7188S(mi4Var, "more", new bh1(-356291553, true, new C0756uc(w73Var2, (byte) 9)), 2);
                            }
                        }
                        return dc9.f5870a;
                    }
                };
                z6 = z18;
                rn0Var2 = rn0Var;
                k93Var5.m6083l0(objM6051Q6);
                k93Var3 = k93Var5;
            } else {
                rn0Var2 = rn0Var;
                k93Var3 = k93Var;
                z6 = z10;
            }
            k93 k93Var6 = k93Var3;
            zl5.m13026e(ob5VarM7960d, yi4Var, iw5VarM7566p, c0964zz, null, null, false, null, (y73) objM6051Q6, k93Var6, 24582, 488);
            k93 k93Var7 = k93Var6;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5440H(ob8.m7962f(lb5Var, 1.0f)), 20.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 0.0f, 13);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var7, 48);
            int iHashCode2 = Long.hashCode(k93Var7.f17470T);
            n16 n16VarM6082l2 = k93Var7.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var7, ob5VarM7533T);
            k93Var7.m6071f0();
            if (k93Var7.f17469S) {
                dc4Var = dc4Var2;
                k93Var7.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var7.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var7, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var7, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var7, qh1Var3, k93Var7);
            tt4.m10372G(qh1Var4, k93Var7, ob5VarM11941P2);
            int i10 = i9 >> 3;
            m4167c(w73Var, null, k93Var7, i10 & 14, 2);
            if (z6) {
                z7 = true;
                k93Var7.m6065c0(-398561927);
                k93Var7.m6090p(false);
            } else {
                k93Var7.m6065c0(-399038583);
                if4 if4Var = new if4(1.0f, true);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var7.f17470T);
                n16 n16VarM6082l3 = k93Var7.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var7, if4Var);
                k93Var7.m6071f0();
                if (k93Var7.f17469S) {
                    k93Var7.m6080k(dc4Var);
                } else {
                    k93Var7.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var7, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var7, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var7, qh1Var3, k93Var7);
                tt4.m10372G(qh1Var4, k93Var7, ob5VarM11941P3);
                e72.m2809c(null, ot7.m8135a(50), ob8.m7974r(ob8.m7964h(lb5Var, 46.0f), 108.0f), null, bc1.m1005c(0.015f, bc1.f2451e), j15.f15511f, k93Var7, 221574, 8);
                z7 = true;
                k93Var7.m6090p(true);
                xo4.m12268c(k93Var7, ob8.m7970n(lb5Var, 48.0f));
                k93Var7.m6090p(false);
            }
            k93Var7.m6090p(z7);
            if (z6) {
                k93Var7.m6065c0(1020006921);
                String str4 = rn0Var2.f30782f;
                boolean z22 = (fu0Var == null && hn0Var == hn0.f13047i) ? false : true;
                boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
                boolean zM6070f6 = k93Var7.m6070f(ef5Var2);
                Object objM6051Q7 = k93Var7.m6051Q();
                c0769up = c0769up2;
                if (zM6070f6 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new C0864x9(ef5Var2, (byte) 15);
                    k93Var7.m6083l0(objM6051Q7);
                }
                y73 y73Var8 = (y73) objM6051Q7;
                ef5Var = ef5Var3;
                boolean zM6070f7 = k93Var7.m6070f(ef5Var2) | k93Var7.m6070f(ef5Var);
                Object objM6051Q8 = k93Var7.m6051Q();
                if (zM6070f7 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new p50(ef5Var2, ef5Var, (byte) 2);
                    k93Var7.m6083l0(objM6051Q8);
                }
                m4173i(str4, z22, zBooleanValue, y73Var3, y73Var8, (y73) objM6051Q8, uz0.f36301a.m10834b(lb5Var, fv7.f10112q), k93Var7, i10 & 7168);
                z8 = false;
                k93Var7.m6090p(false);
            } else {
                c0769up = c0769up2;
                ef5Var = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x074d: MOVE (r13v35 'ef5Var' ef5) = (r13v31 ef5) (LINE:1870) in method: gn0.a(rn0, w73, y73, y73, y73, y73, y73, w73, w73, y73, ob5, w73, y73, boolean, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v31 ef5
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2016
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.gn0.m4165a(rn0, w73, y73, y73, y73, y73, y73, w73, w73, y73, ob5, w73, y73, boolean, k93, int):void");
            }

            /* JADX INFO: renamed from: b */
            public static final void m4166b(yi4 yi4Var, rn0 rn0Var, y73 y73Var, k93 k93Var, int i) {
                int i2;
                k93Var.m6067d0(1889748263);
                if ((i & 6) == 0) {
                    i2 = (k93Var.m6070f(yi4Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= (i & 64) == 0 ? k93Var.m6070f(rn0Var) : k93Var.m6074h(rn0Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
                }
                if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                    Object objM217a = ab8.m217a(context);
                    Object objM4851u = i15.m4851u(rn0Var.f30780d, k93Var);
                    Object objM4851u2 = i15.m4851u(rn0Var.f30791o, k93Var);
                    boolean z = true;
                    Object objM4851u3 = i15.m4851u(y73Var, k93Var);
                    Object[] objArr = {yi4Var, context, objM217a, Long.valueOf(rn0Var.f30778b)};
                    if ((i2 & 14) != 4) {
                        z = false;
                    }
                    boolean zM6070f = z | k93Var.m6070f(objM4851u) | k93Var.m6070f(objM4851u2) | k93Var.m6070f(objM4851u3) | k93Var.m6074h(objM217a) | k93Var.m6074h(context);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0879xo(yi4Var, objM4851u, objM4851u2, objM4851u3, objM217a, context, (nn1) null, (byte) 5);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ni0.m7562n(objArr, (m83) objM6051Q, k93Var);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0727tk((byte) 6, i, yi4Var, rn0Var, y73Var);
                }
            }

            /* JADX INFO: renamed from: c */
            public static final void m4167c(w73 w73Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
                int i3;
                ob5 ob5Var2;
                w73Var.getClass();
                k93Var.m6067d0(470381143);
                if ((i & 6) == 0) {
                    i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                int i4 = i2 & 2;
                if (i4 != 0) {
                    i3 |= 48;
                } else if ((i & 48) == 0) {
                    i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
                }
                if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
                    ob5 ob5Var3 = i4 != 0 ? lb5.f19503i : ob5Var;
                    qp4.m8843b(w73Var, ob8.m7970n(ob5Var3, 48.0f), false, null, null, j15.f15515j, k93Var, (i3 & 14) | 196608, 28);
                    ob5Var2 = ob5Var3;
                } else {
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new pm0(w73Var, ob5Var2, i, i2, (byte) 0);
                }
            }

            /* JADX INFO: renamed from: d */
            public static final void m4168d(int i, k93 k93Var) {
                k93Var.m6067d0(-55295262);
                if (k93Var.m6053T(i & 1, i != 0)) {
                    pw8.m8565b("3D", null, bc1.m1005c(0.12f, bc1.f2451e), qu4.m8959o(28), null, null, cp4.m1996C(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24966, 0, 261994);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new hm0(i, (byte) 1);
                }
            }

            /* JADX INFO: renamed from: e */
            public static final void m4169e(kl0 kl0Var, List list, ob5 ob5Var, w73 w73Var, k93 k93Var, int i) {
                kl0 kl0Var2;
                int i2;
                Object objM13108E;
                lb5 lb5Var;
                uz0 uz0Var;
                qh1 qh1Var;
                qh1 qh1Var2;
                qh1 qh1Var3;
                o01 o01Var;
                int i3;
                k93 k93Var2 = k93Var;
                nl0 nl0Var = kl0Var.f18229c;
                Float fValueOf = Float.valueOf(1.0f);
                k93Var2.m6067d0(2044701264);
                int i4 = i | (k93Var2.m6070f(kl0Var) ? 4 : 2) | (k93Var2.m6070f(list) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 2048 : 1024);
                if (k93Var2.m6053T(i4 & 1, (i4 & 1171) != 1170)) {
                    String strM4634g = ho0.m4634g(nl0Var.f24014a);
                    String str = nl0Var.f24016c;
                    boolean zM6072g = k93Var2.m6072g(str == null || nl8.m7654p0(str));
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6072g || objM6051Q == ti1.f33974a) {
                        if (str == null || nl8.m7654p0(str)) {
                            long jM5801h = jo7.m5801h(4279571478L);
                            i2 = 14;
                            objM13108E = C0958zt.m13108E(new ox5[]{new ox5(Float.valueOf(0.62f), new bc1(bc1.f2454h)), new ox5(Float.valueOf(0.82f), new bc1(bc1.m1005c(0.42f, jM5801h))), new ox5(fValueOf, new bc1(jM5801h))}, 0.0f, 14);
                            k93Var2 = k93Var;
                        } else {
                            objM13108E = C0958zt.m13108E(new ox5[]{new ox5(Float.valueOf(0.52f), new bc1(bc1.f2454h)), new ox5(fValueOf, new bc1(bc1.m1005c(0.9f, bc1.f2448b)))}, 0.0f, 14);
                            i2 = 14;
                        }
                        k93Var2.m6083l0(objM13108E);
                    } else {
                        objM13108E = objM6051Q;
                        i2 = 14;
                    }
                    o01 o01Var2 = (o01) objM13108E;
                    ob5 ob5VarM8834C = qp4.m8834C(b04.m771i(ob8.m7962f(ob5Var, 1.0f), 1.78f), 0.0f, false, null, new tr7(0), w73Var, 7);
                    mt7 mt7Var = f11503d;
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5VarM8834C, mt7Var), jo7.m5801h(4280623910L), e65.f7205r);
                    long j = bc1.f2451e;
                    ob5 ob5VarM6292o = kg3.m6292o(ob5VarM11969p, 0.75f, bc1.m1005c(0.1f, j), mt7Var);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM6292o);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var4 = fv7.f10075F;
                    tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
                    qh1 qh1Var5 = fv7.f10074E;
                    tt4.m10372G(qh1Var5, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var6 = fv7.f10076G;
                    tt4.m10372G(qh1Var6, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var7 = fv7.f10073D;
                    tt4.m10372G(qh1Var7, k93Var2, ob5VarM11941P);
                    lb5 lb5Var2 = lb5.f19503i;
                    uz0 uz0Var2 = uz0.f36301a;
                    if (str == null || nl8.m7654p0(str)) {
                        lb5Var = lb5Var2;
                        uz0Var = uz0Var2;
                        qh1Var = qh1Var5;
                        qh1Var2 = qh1Var7;
                        qh1Var3 = qh1Var6;
                        o01Var = o01Var2;
                        i3 = 0;
                        k93Var2.m6065c0(581687679);
                        gl0.m4138c(list, uz0Var.mo10593a(lb5Var), k93Var2, (i4 >> 3) & i2);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(581782756);
                        o01Var = o01Var2;
                        lb5Var = lb5Var2;
                        uz0Var = uz0Var2;
                        qh1Var = qh1Var5;
                        qh1Var2 = qh1Var7;
                        qh1Var3 = qh1Var6;
                        i3 = 0;
                        l14.m6457d(str, null, uz0Var2.mo10593a(lb5Var2), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12582960, 0, 8056);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    }
                    qz0.m9034a(C0863x8.m11968o(uz0Var.mo10593a(lb5Var), o01Var, null, 6), k93Var2, i3);
                    ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(uz0Var.m10834b(lb5Var, fv7.f10112q), 1.0f), 22.0f, 20.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10116u, k93Var2, 54);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var2, k93Var2, ob5VarM11941P2);
                    pw8.m8565b(strM4634g, new if4(1.0f, true), j, qu4.m8959o(21), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var, 24960, 24960, 241512);
                    kl0Var2 = kl0Var;
                    long j2 = kl0Var2.f18230d;
                    k93Var2 = k93Var;
                    m4174j(j2 + " " + jd4.m5642c(j2, mc4.f21807o0, mc4.f21668f0, mc4.f21713i0, new Object[i3]), null, jo7.m5801h(4288716960L), 0, false, 12, k93Var2, 196992, 26);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                } else {
                    kl0Var2 = kl0Var;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new d20((Object) kl0Var2, (Object) list, (Object) ob5Var, w73Var, i, (byte) 3);
                }
            }

            /* JADX INFO: renamed from: f */
            public static final void m4170f(lo0 lo0Var, String str, ob5 ob5Var, w73 w73Var, k93 k93Var, int i) {
                lb5 lb5Var;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(218667342);
                int i2 = i | (k93Var2.m6074h(lo0Var) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024);
                if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    String strM4634g = ho0.m4634g(lo0Var.f20109d.f30851e);
                    ob5 ob5VarM771i = b04.m771i(ob5Var, 1.24f);
                    mt7 mt7Var = f11504e;
                    ob5 ob5VarM5965v = k15.m5965v(e72.m2814h(ob5VarM771i, mt7Var), jo7.m5801h(4280426530L), zl5.m13004D(new pe8(jo7.m5801h(4287924370L), 4525216907492799283L, 1.0f, 1.0f, 0.18f)), null, 12);
                    long j = bc1.f2451e;
                    ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(kg3.m6292o(ob5VarM5965v, 0.75f, bc1.m1005c(0.09f, j), mt7Var), 0.0f, false, null, new tr7(0), w73Var, 7), 14.0f, 12.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    ob5 ob5VarM7962f = ob8.m7962f(new if4(1.0f, true), 1.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    lb5 lb5Var2 = lb5.f19503i;
                    if (str != null) {
                        k93Var2.m6065c0(356914911);
                        lb5Var = lb5Var2;
                        l14.m6457d(str, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var2, ((i2 >> 3) & 14) | 12583344, 0, 8056);
                        k93Var2.m6090p(false);
                    } else {
                        lb5Var = lb5Var2;
                        k93Var2.m6065c0(356918153);
                        m4168d(0, k93Var2);
                        k93Var2.m6090p(false);
                    }
                    ov6.m8170A(k93Var2, true, lb5Var, 6.0f, k93Var2);
                    pw8.m8565b(strM4634g, null, j, qu4.m8959o(13), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new d20(lo0Var, str, ob5Var, w73Var, i);
                }
            }

            /* JADX INFO: renamed from: g */
            public static final void m4171g(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
                k93Var.m6067d0(586987870);
                int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
                if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                    e72.m2809c(null, ot7.m8136b(24.0f), qp4.m8834C(ob8.m7962f(ob5Var, 1.0f), 0.985f, false, null, new tr7(0), w73Var, 6), null, bc1.m1005c(0.012f, bc1.f2451e), j15.f15512g, k93Var, 221190, 8);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new vm0(w73Var, ob5Var, i, (byte) 0);
                }
            }

            /* JADX INFO: renamed from: h */
            public static final void m4172h(boolean z, boolean z2, f98 f98Var, k93 k93Var, int i) {
                String strM2880a;
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                mx0 mx0Var = fv7.f10105j;
                k93Var.m6067d0(-264368885);
                int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6072g(z2) ? 32 : 16) | (k93Var.m6074h(f98Var) ? 256 : 128);
                if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    if (!z2) {
                        k93Var.m6065c0(-655423651);
                        strM2880a = ec4.m2880a((dl8) bk8.f2844T0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else if (z) {
                        k93Var.m6065c0(-655421252);
                        strM2880a = ec4.m2880a((dl8) bk8.f2836P0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-655419143);
                        strM2880a = ec4.m2880a((dl8) bk8.f2834O0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM4176l = m4176l(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 20.0f, 0.0f, 2), f98Var, k93Var);
                    boolean zM6070f = k93Var.m6070f(strM2880a);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0712t5(strM2880a, (byte) 7);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2743a = e38.m2743a(ob5VarM4176l, (y73) objM6051Q);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    boolean z3 = k93Var.f17469S;
                    w73 w73Var = te4.f33812a0;
                    if (z3) {
                        k93Var.m6080k(w73Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
                    long j = f11506g;
                    uz0 uz0Var = uz0.f36301a;
                    long j2 = f11505f;
                    if (!z2 || z) {
                        k93Var.m6065c0(-650501183);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-651001864);
                        ob5 ob5VarM11969p = C0863x8.m11969p(b04.m771i(ob8.m7962f(lb5Var, 1.0f), 1.78f), j2, f11503d);
                        s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                        int iHashCode2 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l2 = k93Var.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM11969p);
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(w73Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                        tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ni0.m7533T(uz0Var.m10834b(lb5Var, fv7.f10111p), 22.0f, 0.0f, 0.0f, 22.0f, 6), 0.36f), 18.0f);
                        mt7 mt7Var = ot7.f26218a;
                        xo4.m12268c(k93Var, C0863x8.m11969p(ob5VarM7964h, j, mt7Var));
                        k93Var.m6090p(true);
                        xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(ni0.m7531R(lb5Var, 0.0f, 12.0f, 1), 140.0f), 16.0f), j, mt7Var));
                        k93Var.m6090p(false);
                    }
                    k93Var.m6065c0(-1960645461);
                    int i3 = (z2 && z) ? 2 : 1;
                    int i4 = 0;
                    while (i4 < i3) {
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        int i5 = i3;
                        int i6 = i4;
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
                        qh1 qh1Var5 = qh1Var;
                        int iHashCode3 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l3 = k93Var.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(w73Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                        tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P3);
                        k93Var.m6065c0(1587679423);
                        int i7 = 0;
                        while (i7 < 2) {
                            qh1 qh1Var6 = qh1Var5;
                            long j3 = j2;
                            ob5 ob5VarM11969p2 = C0863x8.m11969p(b04.m771i(new if4(1.0f, true), 1.24f), j3, f11504e);
                            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                            int iHashCode4 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l4 = k93Var.m6082l();
                            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(w73Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c2);
                            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
                            ml1.m7232t(iHashCode4, k93Var, qh1Var2, k93Var);
                            qh1Var5 = qh1Var6;
                            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P4);
                            xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7958b(ob8.m7962f(ni0.m7533T(uz0Var.m10834b(lb5Var, fv7.f10106k), 0.0f, 16.0f, 0.0f, 0.0f, 13), 0.48f), 0.52f), j, ot7.m8136b(14.0f)));
                            xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(ni0.m7533T(uz0Var.m10834b(lb5Var, fv7.f10112q), 0.0f, 0.0f, 0.0f, 16.0f, 7), 0.48f), 10.0f), j, ot7.f26218a));
                            k93Var.m6090p(true);
                            i7++;
                            j2 = j3;
                        }
                        k93Var.m6090p(false);
                        k93Var.m6090p(true);
                        qh1Var = qh1Var5;
                        i4 = i6 + 1;
                        i3 = i5;
                    }
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new xm0(z, z2, f98Var, i);
                }
            }

            /* JADX INFO: renamed from: i */
            public static final void m4173i(String str, boolean z, boolean z2, y73 y73Var, y73 y73Var2, y73 y73Var3, ob5 ob5Var, k93 k93Var, int i) {
                y73 y73Var4;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(-241344621);
                int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024) | (k93Var2.m6074h(y73Var2) ? 16384 : 8192) | (k93Var2.m6074h(y73Var3) ? 131072 : 65536) | (k93Var2.m6070f(ob5Var) ? 1048576 : 524288);
                if (k93Var2.m6053T(i2 & 1, (599187 & i2) != 599186)) {
                    kz2 kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
                    ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
                    bc1 bc1Var = new bc1(bc1.f2454h);
                    long j = f11500a;
                    ob5 ob5VarM7530Q = ni0.m7530Q(j15.m5463s(j15.m5470z(C0863x8.m11968o(ob5VarM7962f, new oo4(zl5.m13005E(bc1Var, new bc1(j)), null, 0L, 2139095040L, 0), null, 6))), 22.0f, 20.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    boolean z3 = k93Var.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var, numValueOf);
                    tt4.m10369D(k93Var);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                    e72.m2809c(null, ot7.m8135a(50), ob8.m7964h(new if4(1.0f, true), 56.0f), null, bc1.m1005c(0.94f, j), e72.m2831y(-151545099, new zm0((byte) 0, y73Var, str), k93Var), k93Var, 221190, 8);
                    k93Var2 = k93Var;
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    int i3 = 57344 & i2;
                    boolean zM6074h = k93Var2.m6074h(kz2Var) | (i3 == 16384) | ((i2 & 896) == 256);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new an0(kz2Var, y73Var2, z2);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    w73 w73Var = (w73) objM6051Q;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 56.0f);
                    boolean z4 = (i2 & 112) == 32;
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (z4 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new h20((byte) 2, z);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    qp4.m8843b(w73Var, e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q2), false, null, null, e72.m2831y(1680460307, new wm0(z, z2, (byte) 1), k93Var2), k93Var2, 196608, 28);
                    boolean z5 = i3 == 16384;
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (z5 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0313id(y73Var2, (byte) 7);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    y73Var4 = y73Var3;
                    jm0.m5743a(z2, (w73) objM6051Q3, y73Var4, k93Var2, ((i2 >> 6) & 14) | ((i2 >> 9) & 896));
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                } else {
                    y73Var4 = y73Var3;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new qm0(str, z, z2, y73Var, y73Var2, y73Var4, ob5Var, i, (byte) 0);
                }
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0035  */
            /* JADX WARN: Code duplicated, block: B:21:0x003a  */
            /* JADX WARN: Code duplicated, block: B:23:0x003e  */
            /* JADX WARN: Code duplicated, block: B:25:0x0046  */
            /* JADX WARN: Code duplicated, block: B:26:0x0049  */
            /* JADX WARN: Code duplicated, block: B:30:0x0050  */
            /* JADX WARN: Code duplicated, block: B:32:0x0058  */
            /* JADX WARN: Code duplicated, block: B:33:0x005b  */
            /* JADX WARN: Code duplicated, block: B:37:0x0064  */
            /* JADX WARN: Code duplicated, block: B:39:0x0069  */
            /* JADX WARN: Code duplicated, block: B:41:0x006d  */
            /* JADX WARN: Code duplicated, block: B:43:0x0075  */
            /* JADX WARN: Code duplicated, block: B:44:0x0078  */
            /* JADX WARN: Code duplicated, block: B:48:0x0081  */
            /* JADX WARN: Code duplicated, block: B:50:0x0085  */
            /* JADX WARN: Code duplicated, block: B:52:0x0088  */
            /* JADX WARN: Code duplicated, block: B:54:0x0090  */
            /* JADX WARN: Code duplicated, block: B:55:0x0093  */
            /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
            /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
            /* JADX WARN: Code duplicated, block: B:70:0x00c3 A[PHI: r3 r6 r8 r10 r12
  0x00c3: PHI (r3v20 int) = (r3v15 int), (r3v12 int), (r3v22 int) binds: [B:80:0x00de, B:68:0x00bf, B:69:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r6v12 ob5) = (r6v5 ob5), (r6v2 ob5), (r6v2 ob5) binds: [B:80:0x00de, B:68:0x00bf, B:69:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r8v8 long) = (r8v4 long), (r8v2 long), (r8v2 long) binds: [B:80:0x00de, B:68:0x00bf, B:69:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r10v13 int) = (r10v9 int), (r10v7 int), (r10v7 int) binds: [B:80:0x00de, B:68:0x00bf, B:69:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r12v6 boolean) = (r12v3 boolean), (r12v2 boolean), (r12v2 boolean) binds: [B:80:0x00de, B:68:0x00bf, B:69:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:71:0x00cb A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
            /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
            /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
            /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
            /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
            /* JADX WARN: Code duplicated, block: B:89:0x010f  */
            /* JADX WARN: Code duplicated, block: B:91:0x0175  */
            /* JADX WARN: Code duplicated, block: B:94:0x0183  */
            /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
            /* JADX INFO: renamed from: j */
            public static final void m4174j(final String str, ob5 ob5Var, long j, int i, boolean z, int i2, k93 k93Var, final int i3, final int i4) {
                ob5 ob5Var2;
                int i5;
                long j2;
                int i6;
                int i7;
                int i8;
                int i9;
                boolean z2;
                int i10;
                int i11;
                int i12;
                int i13;
                boolean z3;
                final ob5 ob5Var3;
                final long j3;
                final int i14;
                final boolean z4;
                final int i15;
                hj7 hj7VarM6095u;
                int i16;
                ob5 ob5VarM2744b;
                int i17;
                ob5 ob5Var4;
                int i18;
                boolean z5;
                int i19;
                Object objM6051Q;
                k93Var.m6067d0(-454781748);
                int i20 = (k93Var.m6070f(str) ? 4 : 2) | i3;
                int i21 = i4 & 2;
                if (i21 == 0) {
                    if ((i3 & 48) == 0) {
                        ob5Var2 = ob5Var;
                        i20 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
                    }
                    i5 = i4 & 4;
                    if (i5 != 0) {
                        if ((i3 & 384) == 0) {
                            j2 = j;
                            if (k93Var.m6068e(j2)) {
                                i6 = 256;
                            } else {
                                i6 = 128;
                            }
                            i20 |= i6;
                        }
                        if ((i4 & 8) == 0) {
                            i7 = i;
                            int i22 = k93Var.m6066d(i7) ? 2048 : 1024;
                            i8 = i20 | i22;
                            i9 = i4 & 16;
                            if (i9 != 0) {
                                if ((i3 & 24576) == 0) {
                                    z2 = z;
                                    if (k93Var.m6072g(z2)) {
                                        i10 = 16384;
                                    } else {
                                        i10 = 8192;
                                    }
                                    i8 |= i10;
                                }
                                i11 = i4 & 32;
                                if (i11 != 0) {
                                    if ((196608 & i3) == 0) {
                                        i12 = i2;
                                        if (k93Var.m6066d(i12)) {
                                            i13 = 131072;
                                        } else {
                                            i13 = 65536;
                                        }
                                        i8 |= i13;
                                    }
                                    if ((74899 & i8) != 74898) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (k93Var.m6053T(i8 & 1, z3)) {
                                        k93Var.m6058Y();
                                        i16 = i3 & 1;
                                        ob5VarM2744b = lb5.f19503i;
                                        if (i16 != 0 || k93Var.m6036B()) {
                                            if (i21 != 0) {
                                                ob5Var2 = ob5VarM2744b;
                                            }
                                            if (i5 != 0) {
                                                j2 = bc1.f2451e;
                                            }
                                            if ((i4 & 8) != 0) {
                                                i8 &= -7169;
                                                i7 = 5;
                                            }
                                            if (i9 != 0) {
                                                z2 = false;
                                            }
                                            if (i11 != 0) {
                                                ob5 ob5Var5 = ob5Var2;
                                                i17 = i8;
                                                ob5Var4 = ob5Var5;
                                                i18 = i7;
                                                z5 = z2;
                                                i19 = 16;
                                            }
                                            k93Var.m6091q();
                                            if (z5) {
                                                k93Var.m6065c0(1041411683);
                                                objM6051Q = k93Var.m6051Q();
                                                if (objM6051Q == ti1.f33974a) {
                                                    objM6051Q = new x50((byte) 19);
                                                    k93Var.m6083l0(objM6051Q);
                                                }
                                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                            } else {
                                                k93Var.m6065c0(1041412596);
                                            }
                                            k93Var.m6090p(false);
                                            ob5 ob5Var6 = ob5Var4;
                                            long j4 = j2;
                                            int i23 = i19;
                                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j4, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                            j3 = j4;
                                            z4 = z5;
                                            ob5Var3 = ob5Var6;
                                            i14 = i18;
                                            i15 = i23;
                                        } else {
                                            k93Var.m6056W();
                                            if ((i4 & 8) != 0) {
                                                i8 &= -7169;
                                            }
                                        }
                                        ob5 ob5Var7 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var7;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                        k93Var.m6091q();
                                        if (z5) {
                                            k93Var.m6065c0(1041411683);
                                            objM6051Q = k93Var.m6051Q();
                                            if (objM6051Q == ti1.f33974a) {
                                                objM6051Q = new x50((byte) 19);
                                                k93Var.m6083l0(objM6051Q);
                                            }
                                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                        } else {
                                            k93Var.m6065c0(1041412596);
                                        }
                                        k93Var.m6090p(false);
                                        ob5 ob5Var8 = ob5Var4;
                                        long j5 = j2;
                                        int i24 = i19;
                                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j5, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                        j3 = j5;
                                        z4 = z5;
                                        ob5Var3 = ob5Var8;
                                        i14 = i18;
                                        i15 = i24;
                                    } else {
                                        k93Var.m6056W();
                                        ob5Var3 = ob5Var2;
                                        j3 = j2;
                                        i14 = i7;
                                        z4 = z2;
                                        i15 = i12;
                                    }
                                    hj7VarM6095u = k93Var.m6095u();
                                    if (hj7VarM6095u != null) {
                                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                            @Override // p000.m83
                                            /* JADX INFO: renamed from: o */
                                            public final Object mo5o(Object obj, Object obj2) {
                                                ((Integer) obj2).getClass();
                                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                                return dc9.f5870a;
                                            }
                                        };
                                    }
                                }
                                i8 |= 196608;
                                i12 = i2;
                                if ((74899 & i8) != 74898) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (k93Var.m6053T(i8 & 1, z3)) {
                                    k93Var.m6058Y();
                                    i16 = i3 & 1;
                                    ob5VarM2744b = lb5.f19503i;
                                    if (i16 != 0) {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var9 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var9;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var10 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var10;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    } else {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var11 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var11;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var12 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var12;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    }
                                    k93Var.m6091q();
                                    if (z5) {
                                        k93Var.m6065c0(1041411683);
                                        objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == ti1.f33974a) {
                                            objM6051Q = new x50((byte) 19);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                    } else {
                                        k93Var.m6065c0(1041412596);
                                    }
                                    k93Var.m6090p(false);
                                    ob5 ob5Var13 = ob5Var4;
                                    long j6 = j2;
                                    int i25 = i19;
                                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j6, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                    j3 = j6;
                                    z4 = z5;
                                    ob5Var3 = ob5Var13;
                                    i14 = i18;
                                    i15 = i25;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var3 = ob5Var2;
                                    j3 = j2;
                                    i14 = i7;
                                    z4 = z2;
                                    i15 = i12;
                                }
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i8 |= 24576;
                            z2 = z;
                            i11 = i4 & 32;
                            if (i11 != 0) {
                                if ((196608 & i3) == 0) {
                                    i12 = i2;
                                    if (k93Var.m6066d(i12)) {
                                        i13 = 131072;
                                    } else {
                                        i13 = 65536;
                                    }
                                    i8 |= i13;
                                }
                                if ((74899 & i8) != 74898) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (k93Var.m6053T(i8 & 1, z3)) {
                                    k93Var.m6058Y();
                                    i16 = i3 & 1;
                                    ob5VarM2744b = lb5.f19503i;
                                    if (i16 != 0) {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var14 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var14;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var15 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var15;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    } else {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var16 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var16;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var17 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var17;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    }
                                    k93Var.m6091q();
                                    if (z5) {
                                        k93Var.m6065c0(1041411683);
                                        objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == ti1.f33974a) {
                                            objM6051Q = new x50((byte) 19);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                    } else {
                                        k93Var.m6065c0(1041412596);
                                    }
                                    k93Var.m6090p(false);
                                    ob5 ob5Var18 = ob5Var4;
                                    long j7 = j2;
                                    int i26 = i19;
                                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j7, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                    j3 = j7;
                                    z4 = z5;
                                    ob5Var3 = ob5Var18;
                                    i14 = i18;
                                    i15 = i26;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var3 = ob5Var2;
                                    j3 = j2;
                                    i14 = i7;
                                    z4 = z2;
                                    i15 = i12;
                                }
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i8 |= 196608;
                            i12 = i2;
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var19 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var19;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var110 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var110;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var111 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var112 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var112;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var113 = ob5Var4;
                                long j8 = j2;
                                int i27 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j8, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j8;
                                z4 = z5;
                                ob5Var3 = ob5Var113;
                                i14 = i18;
                                i15 = i27;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i7 = i;
                        i8 = i20 | i22;
                        i9 = i4 & 16;
                        if (i9 != 0) {
                            if ((i3 & 24576) == 0) {
                                z2 = z;
                                if (k93Var.m6072g(z2)) {
                                    i10 = 16384;
                                } else {
                                    i10 = 8192;
                                }
                                i8 |= i10;
                            }
                            i11 = i4 & 32;
                            if (i11 != 0) {
                                if ((196608 & i3) == 0) {
                                    i12 = i2;
                                    if (k93Var.m6066d(i12)) {
                                        i13 = 131072;
                                    } else {
                                        i13 = 65536;
                                    }
                                    i8 |= i13;
                                }
                                if ((74899 & i8) != 74898) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (k93Var.m6053T(i8 & 1, z3)) {
                                    k93Var.m6058Y();
                                    i16 = i3 & 1;
                                    ob5VarM2744b = lb5.f19503i;
                                    if (i16 != 0) {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var114 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var114;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var115 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var115;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    } else {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var116 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var116;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var117 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var117;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    }
                                    k93Var.m6091q();
                                    if (z5) {
                                        k93Var.m6065c0(1041411683);
                                        objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == ti1.f33974a) {
                                            objM6051Q = new x50((byte) 19);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                    } else {
                                        k93Var.m6065c0(1041412596);
                                    }
                                    k93Var.m6090p(false);
                                    ob5 ob5Var118 = ob5Var4;
                                    long j9 = j2;
                                    int i28 = i19;
                                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j9, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                    j3 = j9;
                                    z4 = z5;
                                    ob5Var3 = ob5Var118;
                                    i14 = i18;
                                    i15 = i28;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var3 = ob5Var2;
                                    j3 = j2;
                                    i14 = i7;
                                    z4 = z2;
                                    i15 = i12;
                                }
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i8 |= 196608;
                            i12 = i2;
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var119 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var119;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1110 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1110;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1112 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1112;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1113 = ob5Var4;
                                long j10 = j2;
                                int i29 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j10, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j10;
                                z4 = z5;
                                ob5Var3 = ob5Var1113;
                                i14 = i18;
                                i15 = i29;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 24576;
                        z2 = z;
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1118 = ob5Var4;
                                long j11 = j2;
                                int i210 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j11, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j11;
                                z4 = z5;
                                ob5Var3 = ob5Var1118;
                                i14 = i18;
                                i15 = i210;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var1119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11113 = ob5Var4;
                            long j12 = j2;
                            int i211 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j12, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j12;
                            z4 = z5;
                            ob5Var3 = ob5Var11113;
                            i14 = i18;
                            i15 = i211;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i20 |= 384;
                    j2 = j;
                    if ((i4 & 8) == 0) {
                        i7 = i;
                        if (k93Var.m6066d(i7)) {
                        }
                        i8 = i20 | i22;
                        i9 = i4 & 16;
                        if (i9 != 0) {
                            if ((i3 & 24576) == 0) {
                                z2 = z;
                                if (k93Var.m6072g(z2)) {
                                    i10 = 16384;
                                } else {
                                    i10 = 8192;
                                }
                                i8 |= i10;
                            }
                            i11 = i4 & 32;
                            if (i11 != 0) {
                                if ((196608 & i3) == 0) {
                                    i12 = i2;
                                    if (k93Var.m6066d(i12)) {
                                        i13 = 131072;
                                    } else {
                                        i13 = 65536;
                                    }
                                    i8 |= i13;
                                }
                                if ((74899 & i8) != 74898) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (k93Var.m6053T(i8 & 1, z3)) {
                                    k93Var.m6058Y();
                                    i16 = i3 & 1;
                                    ob5VarM2744b = lb5.f19503i;
                                    if (i16 != 0) {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var11114 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var11114;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var11115 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var11115;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    } else {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var11116 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var11116;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var11117 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var11117;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    }
                                    k93Var.m6091q();
                                    if (z5) {
                                        k93Var.m6065c0(1041411683);
                                        objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == ti1.f33974a) {
                                            objM6051Q = new x50((byte) 19);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                    } else {
                                        k93Var.m6065c0(1041412596);
                                    }
                                    k93Var.m6090p(false);
                                    ob5 ob5Var11118 = ob5Var4;
                                    long j13 = j2;
                                    int i212 = i19;
                                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j13, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                    j3 = j13;
                                    z4 = z5;
                                    ob5Var3 = ob5Var11118;
                                    i14 = i18;
                                    i15 = i212;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var3 = ob5Var2;
                                    j3 = j2;
                                    i14 = i7;
                                    z4 = z2;
                                    i15 = i12;
                                }
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i8 |= 196608;
                            i12 = i2;
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var11119 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var11119;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var111110 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111110;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var111111 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111111;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var111112 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111112;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var111113 = ob5Var4;
                                long j14 = j2;
                                int i213 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j14, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j14;
                                z4 = z5;
                                ob5Var3 = ob5Var111113;
                                i14 = i18;
                                i15 = i213;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 24576;
                        z2 = z;
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var111114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var111115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var111116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var111117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var111118 = ob5Var4;
                                long j15 = j2;
                                int i214 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j15, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j15;
                                z4 = z5;
                                ob5Var3 = ob5Var111118;
                                i14 = i18;
                                i15 = i214;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var1111110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var1111111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var1111112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var1111113 = ob5Var4;
                            long j16 = j2;
                            int i215 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j16, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j16;
                            z4 = z5;
                            ob5Var3 = ob5Var1111113;
                            i14 = i18;
                            i15 = i215;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i7 = i;
                    i8 = i20 | i22;
                    i9 = i4 & 16;
                    if (i9 != 0) {
                        if ((i3 & 24576) == 0) {
                            z2 = z;
                            if (k93Var.m6072g(z2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i8 |= i10;
                        }
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1111118 = ob5Var4;
                                long j17 = j2;
                                int i216 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j17, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j17;
                                z4 = z5;
                                ob5Var3 = ob5Var1111118;
                                i14 = i18;
                                i15 = i216;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var1111119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11111113 = ob5Var4;
                            long j18 = j2;
                            int i217 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j18, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j18;
                            z4 = z5;
                            ob5Var3 = ob5Var11111113;
                            i14 = i18;
                            i15 = i217;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 24576;
                    z2 = z;
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        if ((196608 & i3) == 0) {
                            i12 = i2;
                            if (k93Var.m6066d(i12)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i8 |= i13;
                        }
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111114 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111114;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111115 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111115;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111116 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111116;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111117 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111117;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11111118 = ob5Var4;
                            long j19 = j2;
                            int i218 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j19, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j19;
                            z4 = z5;
                            ob5Var3 = ob5Var11111118;
                            i14 = i18;
                            i15 = i218;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 196608;
                    i12 = i2;
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        k93Var.m6058Y();
                        i16 = i3 & 1;
                        ob5VarM2744b = lb5.f19503i;
                        if (i16 != 0) {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var11111119 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var11111119;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var111111110 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111110;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        } else {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var111111111 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var111111112 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111112;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        }
                        k93Var.m6091q();
                        if (z5) {
                            k93Var.m6065c0(1041411683);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new x50((byte) 19);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                        } else {
                            k93Var.m6065c0(1041412596);
                        }
                        k93Var.m6090p(false);
                        ob5 ob5Var111111113 = ob5Var4;
                        long j110 = j2;
                        int i219 = i19;
                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j110, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                        j3 = j110;
                        z4 = z5;
                        ob5Var3 = ob5Var111111113;
                        i14 = i18;
                        i15 = i219;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        j3 = j2;
                        i14 = i7;
                        z4 = z2;
                        i15 = i12;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i20 |= 48;
                ob5Var2 = ob5Var;
                i5 = i4 & 4;
                if (i5 != 0) {
                    if ((i3 & 384) == 0) {
                        j2 = j;
                        if (k93Var.m6068e(j2)) {
                            i6 = 256;
                        } else {
                            i6 = 128;
                        }
                        i20 |= i6;
                    }
                    if ((i4 & 8) == 0) {
                        i7 = i;
                        if (k93Var.m6066d(i7)) {
                        }
                        i8 = i20 | i22;
                        i9 = i4 & 16;
                        if (i9 != 0) {
                            if ((i3 & 24576) == 0) {
                                z2 = z;
                                if (k93Var.m6072g(z2)) {
                                    i10 = 16384;
                                } else {
                                    i10 = 8192;
                                }
                                i8 |= i10;
                            }
                            i11 = i4 & 32;
                            if (i11 != 0) {
                                if ((196608 & i3) == 0) {
                                    i12 = i2;
                                    if (k93Var.m6066d(i12)) {
                                        i13 = 131072;
                                    } else {
                                        i13 = 65536;
                                    }
                                    i8 |= i13;
                                }
                                if ((74899 & i8) != 74898) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (k93Var.m6053T(i8 & 1, z3)) {
                                    k93Var.m6058Y();
                                    i16 = i3 & 1;
                                    ob5VarM2744b = lb5.f19503i;
                                    if (i16 != 0) {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var111111114 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var111111114;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var111111115 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var111111115;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    } else {
                                        if (i21 != 0) {
                                            ob5Var2 = ob5VarM2744b;
                                        }
                                        if (i5 != 0) {
                                            j2 = bc1.f2451e;
                                        }
                                        if ((i4 & 8) != 0) {
                                            i8 &= -7169;
                                            i7 = 5;
                                        }
                                        if (i9 != 0) {
                                            z2 = false;
                                        }
                                        if (i11 != 0) {
                                            ob5 ob5Var111111116 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var111111116;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = 16;
                                        } else {
                                            ob5 ob5Var111111117 = ob5Var2;
                                            i17 = i8;
                                            ob5Var4 = ob5Var111111117;
                                            i18 = i7;
                                            z5 = z2;
                                            i19 = i12;
                                        }
                                    }
                                    k93Var.m6091q();
                                    if (z5) {
                                        k93Var.m6065c0(1041411683);
                                        objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == ti1.f33974a) {
                                            objM6051Q = new x50((byte) 19);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                    } else {
                                        k93Var.m6065c0(1041412596);
                                    }
                                    k93Var.m6090p(false);
                                    ob5 ob5Var111111118 = ob5Var4;
                                    long j111 = j2;
                                    int i2110 = i19;
                                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j111, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                    j3 = j111;
                                    z4 = z5;
                                    ob5Var3 = ob5Var111111118;
                                    i14 = i18;
                                    i15 = i2110;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var3 = ob5Var2;
                                    j3 = j2;
                                    i14 = i7;
                                    z4 = z2;
                                    i15 = i12;
                                }
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i8 |= 196608;
                            i12 = i2;
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var111111119 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var111111119;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111110 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111110;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111111111 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111111;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111112 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111112;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1111111113 = ob5Var4;
                                long j112 = j2;
                                int i2111 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j112, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j112;
                                z4 = z5;
                                ob5Var3 = ob5Var1111111113;
                                i14 = i18;
                                i15 = i2111;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 24576;
                        z2 = z;
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111111114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111111116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1111111118 = ob5Var4;
                                long j113 = j2;
                                int i2112 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j113, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j113;
                                z4 = z5;
                                ob5Var3 = ob5Var1111111118;
                                i14 = i18;
                                i15 = i2112;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var1111111119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111111119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11111111113 = ob5Var4;
                            long j114 = j2;
                            int i2113 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j114, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j114;
                            z4 = z5;
                            ob5Var3 = ob5Var11111111113;
                            i14 = i18;
                            i15 = i2113;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i7 = i;
                    i8 = i20 | i22;
                    i9 = i4 & 16;
                    if (i9 != 0) {
                        if ((i3 & 24576) == 0) {
                            z2 = z;
                            if (k93Var.m6072g(z2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i8 |= i10;
                        }
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var11111111114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var11111111114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var11111111115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var11111111115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var11111111116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var11111111116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var11111111117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var11111111117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var11111111118 = ob5Var4;
                                long j115 = j2;
                                int i2114 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j115, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j115;
                                z4 = z5;
                                ob5Var3 = ob5Var11111111118;
                                i14 = i18;
                                i15 = i2114;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111111111111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var111111111113 = ob5Var4;
                            long j116 = j2;
                            int i2115 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j116, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j116;
                            z4 = z5;
                            ob5Var3 = ob5Var111111111113;
                            i14 = i18;
                            i15 = i2115;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 24576;
                    z2 = z;
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        if ((196608 & i3) == 0) {
                            i12 = i2;
                            if (k93Var.m6066d(i12)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i8 |= i13;
                        }
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111111111114 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111114;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111115 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111115;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111111111116 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111116;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111117 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111117;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var111111111118 = ob5Var4;
                            long j117 = j2;
                            int i2116 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j117, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j117;
                            z4 = z5;
                            ob5Var3 = ob5Var111111111118;
                            i14 = i18;
                            i15 = i2116;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 196608;
                    i12 = i2;
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        k93Var.m6058Y();
                        i16 = i3 & 1;
                        ob5VarM2744b = lb5.f19503i;
                        if (i16 != 0) {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var111111111119 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111119;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111110 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111110;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        } else {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var1111111111111 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111112 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111112;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        }
                        k93Var.m6091q();
                        if (z5) {
                            k93Var.m6065c0(1041411683);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new x50((byte) 19);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                        } else {
                            k93Var.m6065c0(1041412596);
                        }
                        k93Var.m6090p(false);
                        ob5 ob5Var1111111111113 = ob5Var4;
                        long j118 = j2;
                        int i2117 = i19;
                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j118, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                        j3 = j118;
                        z4 = z5;
                        ob5Var3 = ob5Var1111111111113;
                        i14 = i18;
                        i15 = i2117;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        j3 = j2;
                        i14 = i7;
                        z4 = z2;
                        i15 = i12;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i20 |= 384;
                j2 = j;
                if ((i4 & 8) == 0) {
                    i7 = i;
                    if (k93Var.m6066d(i7)) {
                    }
                    i8 = i20 | i22;
                    i9 = i4 & 16;
                    if (i9 != 0) {
                        if ((i3 & 24576) == 0) {
                            z2 = z;
                            if (k93Var.m6072g(z2)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i8 |= i10;
                        }
                        i11 = i4 & 32;
                        if (i11 != 0) {
                            if ((196608 & i3) == 0) {
                                i12 = i2;
                                if (k93Var.m6066d(i12)) {
                                    i13 = 131072;
                                } else {
                                    i13 = 65536;
                                }
                                i8 |= i13;
                            }
                            if ((74899 & i8) != 74898) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (k93Var.m6053T(i8 & 1, z3)) {
                                k93Var.m6058Y();
                                i16 = i3 & 1;
                                ob5VarM2744b = lb5.f19503i;
                                if (i16 != 0) {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111111111114 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111111114;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111111115 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111111115;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                } else {
                                    if (i21 != 0) {
                                        ob5Var2 = ob5VarM2744b;
                                    }
                                    if (i5 != 0) {
                                        j2 = bc1.f2451e;
                                    }
                                    if ((i4 & 8) != 0) {
                                        i8 &= -7169;
                                        i7 = 5;
                                    }
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    if (i11 != 0) {
                                        ob5 ob5Var1111111111116 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111111116;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = 16;
                                    } else {
                                        ob5 ob5Var1111111111117 = ob5Var2;
                                        i17 = i8;
                                        ob5Var4 = ob5Var1111111111117;
                                        i18 = i7;
                                        z5 = z2;
                                        i19 = i12;
                                    }
                                }
                                k93Var.m6091q();
                                if (z5) {
                                    k93Var.m6065c0(1041411683);
                                    objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new x50((byte) 19);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                                } else {
                                    k93Var.m6065c0(1041412596);
                                }
                                k93Var.m6090p(false);
                                ob5 ob5Var1111111111118 = ob5Var4;
                                long j119 = j2;
                                int i2118 = i19;
                                pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j119, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                                j3 = j119;
                                z4 = z5;
                                ob5Var3 = ob5Var1111111111118;
                                i14 = i18;
                                i15 = i2118;
                            } else {
                                k93Var.m6056W();
                                ob5Var3 = ob5Var2;
                                j3 = j2;
                                i14 = i7;
                                z4 = z2;
                                i15 = i12;
                            }
                            hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }
                        i8 |= 196608;
                        i12 = i2;
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var1111111111119 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var1111111111119;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111111110 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111110;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111111111 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111111;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111111112 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111112;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11111111111113 = ob5Var4;
                            long j1110 = j2;
                            int i2119 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1110, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j1110;
                            z4 = z5;
                            ob5Var3 = ob5Var11111111111113;
                            i14 = i18;
                            i15 = i2119;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 24576;
                    z2 = z;
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        if ((196608 & i3) == 0) {
                            i12 = i2;
                            if (k93Var.m6066d(i12)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i8 |= i13;
                        }
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111111114 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111114;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111111115 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111115;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var11111111111116 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111116;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var11111111111117 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var11111111111117;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var11111111111118 = ob5Var4;
                            long j1111 = j2;
                            int i21110 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1111, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j1111;
                            z4 = z5;
                            ob5Var3 = ob5Var11111111111118;
                            i14 = i18;
                            i15 = i21110;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 196608;
                    i12 = i2;
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        k93Var.m6058Y();
                        i16 = i3 & 1;
                        ob5VarM2744b = lb5.f19503i;
                        if (i16 != 0) {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var11111111111119 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var11111111111119;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var111111111111110 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111111110;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        } else {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var111111111111111 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111111111;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var111111111111112 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111111112;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        }
                        k93Var.m6091q();
                        if (z5) {
                            k93Var.m6065c0(1041411683);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new x50((byte) 19);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                        } else {
                            k93Var.m6065c0(1041412596);
                        }
                        k93Var.m6090p(false);
                        ob5 ob5Var111111111111113 = ob5Var4;
                        long j1112 = j2;
                        int i21111 = i19;
                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1112, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                        j3 = j1112;
                        z4 = z5;
                        ob5Var3 = ob5Var111111111111113;
                        i14 = i18;
                        i15 = i21111;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        j3 = j2;
                        i14 = i7;
                        z4 = z2;
                        i15 = i12;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i7 = i;
                i8 = i20 | i22;
                i9 = i4 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        z2 = z;
                        if (k93Var.m6072g(z2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i8 |= i10;
                    }
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        if ((196608 & i3) == 0) {
                            i12 = i2;
                            if (k93Var.m6066d(i12)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i8 |= i13;
                        }
                        if ((74899 & i8) != 74898) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i8 & 1, z3)) {
                            k93Var.m6058Y();
                            i16 = i3 & 1;
                            ob5VarM2744b = lb5.f19503i;
                            if (i16 != 0) {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111111111111114 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111111114;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111111115 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111111115;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            } else {
                                if (i21 != 0) {
                                    ob5Var2 = ob5VarM2744b;
                                }
                                if (i5 != 0) {
                                    j2 = bc1.f2451e;
                                }
                                if ((i4 & 8) != 0) {
                                    i8 &= -7169;
                                    i7 = 5;
                                }
                                if (i9 != 0) {
                                    z2 = false;
                                }
                                if (i11 != 0) {
                                    ob5 ob5Var111111111111116 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111111116;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = 16;
                                } else {
                                    ob5 ob5Var111111111111117 = ob5Var2;
                                    i17 = i8;
                                    ob5Var4 = ob5Var111111111111117;
                                    i18 = i7;
                                    z5 = z2;
                                    i19 = i12;
                                }
                            }
                            k93Var.m6091q();
                            if (z5) {
                                k93Var.m6065c0(1041411683);
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new x50((byte) 19);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                            } else {
                                k93Var.m6065c0(1041412596);
                            }
                            k93Var.m6090p(false);
                            ob5 ob5Var111111111111118 = ob5Var4;
                            long j1113 = j2;
                            int i21112 = i19;
                            pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1113, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                            j3 = j1113;
                            z4 = z5;
                            ob5Var3 = ob5Var111111111111118;
                            i14 = i18;
                            i15 = i21112;
                        } else {
                            k93Var.m6056W();
                            ob5Var3 = ob5Var2;
                            j3 = j2;
                            i14 = i7;
                            z4 = z2;
                            i15 = i12;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: rm0
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i8 |= 196608;
                    i12 = i2;
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        k93Var.m6058Y();
                        i16 = i3 & 1;
                        ob5VarM2744b = lb5.f19503i;
                        if (i16 != 0) {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var111111111111119 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var111111111111119;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111111110 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111110;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        } else {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var1111111111111111 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111111;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111111112 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111112;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        }
                        k93Var.m6091q();
                        if (z5) {
                            k93Var.m6065c0(1041411683);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new x50((byte) 19);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                        } else {
                            k93Var.m6065c0(1041412596);
                        }
                        k93Var.m6090p(false);
                        ob5 ob5Var1111111111111113 = ob5Var4;
                        long j1114 = j2;
                        int i21113 = i19;
                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1114, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                        j3 = j1114;
                        z4 = z5;
                        ob5Var3 = ob5Var1111111111111113;
                        i14 = i18;
                        i15 = i21113;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        j3 = j2;
                        i14 = i7;
                        z4 = z2;
                        i15 = i12;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i8 |= 24576;
                z2 = z;
                i11 = i4 & 32;
                if (i11 != 0) {
                    if ((196608 & i3) == 0) {
                        i12 = i2;
                        if (k93Var.m6066d(i12)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i8 |= i13;
                    }
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        k93Var.m6058Y();
                        i16 = i3 & 1;
                        ob5VarM2744b = lb5.f19503i;
                        if (i16 != 0) {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var1111111111111114 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111114;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111111115 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111115;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        } else {
                            if (i21 != 0) {
                                ob5Var2 = ob5VarM2744b;
                            }
                            if (i5 != 0) {
                                j2 = bc1.f2451e;
                            }
                            if ((i4 & 8) != 0) {
                                i8 &= -7169;
                                i7 = 5;
                            }
                            if (i9 != 0) {
                                z2 = false;
                            }
                            if (i11 != 0) {
                                ob5 ob5Var1111111111111116 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111116;
                                i18 = i7;
                                z5 = z2;
                                i19 = 16;
                            } else {
                                ob5 ob5Var1111111111111117 = ob5Var2;
                                i17 = i8;
                                ob5Var4 = ob5Var1111111111111117;
                                i18 = i7;
                                z5 = z2;
                                i19 = i12;
                            }
                        }
                        k93Var.m6091q();
                        if (z5) {
                            k93Var.m6065c0(1041411683);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new x50((byte) 19);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                        } else {
                            k93Var.m6065c0(1041412596);
                        }
                        k93Var.m6090p(false);
                        ob5 ob5Var1111111111111118 = ob5Var4;
                        long j1115 = j2;
                        int i21114 = i19;
                        pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1115, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                        j3 = j1115;
                        z4 = z5;
                        ob5Var3 = ob5Var1111111111111118;
                        i14 = i18;
                        i15 = i21114;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        j3 = j2;
                        i14 = i7;
                        z4 = z2;
                        i15 = i12;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: rm0
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i8 |= 196608;
                i12 = i2;
                if ((74899 & i8) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i8 & 1, z3)) {
                    k93Var.m6058Y();
                    i16 = i3 & 1;
                    ob5VarM2744b = lb5.f19503i;
                    if (i16 != 0) {
                        if (i21 != 0) {
                            ob5Var2 = ob5VarM2744b;
                        }
                        if (i5 != 0) {
                            j2 = bc1.f2451e;
                        }
                        if ((i4 & 8) != 0) {
                            i8 &= -7169;
                            i7 = 5;
                        }
                        if (i9 != 0) {
                            z2 = false;
                        }
                        if (i11 != 0) {
                            ob5 ob5Var1111111111111119 = ob5Var2;
                            i17 = i8;
                            ob5Var4 = ob5Var1111111111111119;
                            i18 = i7;
                            z5 = z2;
                            i19 = 16;
                        } else {
                            ob5 ob5Var11111111111111110 = ob5Var2;
                            i17 = i8;
                            ob5Var4 = ob5Var11111111111111110;
                            i18 = i7;
                            z5 = z2;
                            i19 = i12;
                        }
                    } else {
                        if (i21 != 0) {
                            ob5Var2 = ob5VarM2744b;
                        }
                        if (i5 != 0) {
                            j2 = bc1.f2451e;
                        }
                        if ((i4 & 8) != 0) {
                            i8 &= -7169;
                            i7 = 5;
                        }
                        if (i9 != 0) {
                            z2 = false;
                        }
                        if (i11 != 0) {
                            ob5 ob5Var11111111111111111 = ob5Var2;
                            i17 = i8;
                            ob5Var4 = ob5Var11111111111111111;
                            i18 = i7;
                            z5 = z2;
                            i19 = 16;
                        } else {
                            ob5 ob5Var11111111111111112 = ob5Var2;
                            i17 = i8;
                            ob5Var4 = ob5Var11111111111111112;
                            i18 = i7;
                            z5 = z2;
                            i19 = i12;
                        }
                    }
                    k93Var.m6091q();
                    if (z5) {
                        k93Var.m6065c0(1041411683);
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new x50((byte) 19);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
                    } else {
                        k93Var.m6065c0(1041412596);
                    }
                    k93Var.m6090p(false);
                    ob5 ob5Var11111111111111113 = ob5Var4;
                    long j1116 = j2;
                    int i21115 = i19;
                    pw8.m8565b(str, ob5Var4.mo6714D(ob5VarM2744b), j1116, qu4.m8959o(i19), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(i18), qu4.m8958n(((double) i19) * 1.5d), 0, false, 0, 0, null, null, k93Var, i17 & 910, (i17 >> 9) & 14, 258920);
                    j3 = j1116;
                    z4 = z5;
                    ob5Var3 = ob5Var11111111111111113;
                    i14 = i18;
                    i15 = i21115;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    j3 = j2;
                    i14 = i7;
                    z4 = z2;
                    i15 = i12;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: rm0
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            gn0.m4174j(str, ob5Var3, j3, i14, z4, i15, (k93) obj, i15.m4828F(i3 | 1), i4);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: k */
            public static final void m4175k(kl0 kl0Var, List list, boolean z, f98 f98Var, k93 k93Var, int i) {
                boolean z2;
                nl0 nl0Var;
                mu0 mu0Var;
                nl0 nl0Var2;
                mu0 mu0Var2;
                nl0 nl0Var3;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(643464621);
                int i2 = i | (k93Var2.m6070f(kl0Var) ? 4 : 2) | (k93Var2.m6070f(list) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6074h(f98Var) ? 2048 : 1024);
                if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z3 = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    String strM4634g = null;
                    gl0.m4139d((kl0Var == null || (nl0Var3 = kl0Var.f18229c) == null) ? null : nl0Var3.f24017d, list, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 270.0f), k93Var2, (i2 & 112) | 384);
                    ob5 ob5VarM7532S = ni0.m7532S(j15.m5440H(ob8.m7962f(lb5Var, 1.0f)), 28.0f, 90.0f, 28.0f, 12.0f);
                    kx0 kx0Var = fv7.f10118w;
                    C0890xz c0890xz = r00.f29642c;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7532S);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    if (z) {
                        k93Var2.m6065c0(1919101739);
                        ob5 ob5VarM4176l = m4176l(ob8.m7962f(lb5Var, 1.0f), f98Var, k93Var2);
                        xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
                        int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l3 = k93Var2.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM4176l);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 0.44f), 24.0f);
                        mt7 mt7Var = ot7.f26218a;
                        long j = f11506g;
                        xo4.m12268c(k93Var2, C0863x8.m11969p(ob5VarM7964h, j, mt7Var));
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
                        xo4.m12268c(k93Var2, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.74f), 12.0f), j, mt7Var));
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f));
                        xo4.m12268c(k93Var2, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.54f), 12.0f), j, mt7Var));
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(false);
                        z2 = true;
                    } else {
                        k93Var2.m6065c0(1919715353);
                        String strM4634g2 = (kl0Var == null || (nl0Var2 = kl0Var.f18229c) == null || (mu0Var2 = nl0Var2.f24014a) == null) ? null : ho0.m4634g(mu0Var2);
                        String str = strM4634g2 == null ? "" : strM4634g2;
                        lx8 lx8Var = new lx8(f11502c, 0L, null, null, 33554430);
                        q03 q03VarM1996C = cp4.m1996C(k93Var2);
                        long jM8959o = qu4.m8959o(26);
                        long jM8959o2 = qu4.m8959o(34);
                        Object objM6051Q = k93Var2.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new x50((byte) 23);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        z2 = true;
                        pw8.m8565b(str, e38.m2744b(lb5Var, false, (y73) objM6051Q), 0L, jM8959o, null, null, q03VarM1996C, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, lx8Var, k93Var, 24576, 12582960, 127852);
                        k93Var2 = k93Var;
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 16.0f));
                        if (kl0Var != null && (nl0Var = kl0Var.f18229c) != null && (mu0Var = nl0Var.f24015b) != null) {
                            strM4634g = ho0.m4634g(mu0Var);
                        }
                        m4174j(strM4634g == null ? "" : strM4634g, null, f11501b, 3, false, 0, k93Var2, 384, 50);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z2);
                    k93Var2.m6090p(z2);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new x30((byte) 1, i, kl0Var, list, f98Var, z);
                }
            }

            /* JADX INFO: renamed from: l */
            public static final ob5 m4176l(ob5 ob5Var, f98 f98Var, k93 k93Var) {
                if (f98Var != null) {
                    k93Var.m6065c0(2012530031);
                    ob5Var = kf2.m6216A(ob5Var, f98Var, k93Var, 70, 0);
                } else {
                    k93Var.m6065c0(2012530723);
                }
                k93Var.m6090p(false);
                return ob5Var;
            }
        }
