package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c39 implements q19 {

    /* JADX INFO: renamed from: A */
    public xf8 f3631A;

    /* JADX INFO: renamed from: B */
    public xf8 f3632B;

    /* JADX INFO: renamed from: C */
    public xf8 f3633C;

    /* JADX INFO: renamed from: D */
    public long f3634D;

    /* JADX INFO: renamed from: E */
    public x29 f3635E;

    /* JADX INFO: renamed from: F */
    public final LinkedHashMap f3636F;

    /* JADX INFO: renamed from: G */
    public final LinkedHashMap f3637G;

    /* JADX INFO: renamed from: H */
    public final LinkedHashSet f3638H;

    /* JADX INFO: renamed from: I */
    public final LinkedHashSet f3639I;

    /* JADX INFO: renamed from: J */
    public final LinkedHashMap f3640J;

    /* JADX INFO: renamed from: K */
    public final LinkedHashMap f3641K;

    /* JADX INFO: renamed from: L */
    public final LinkedHashMap f3642L;

    /* JADX INFO: renamed from: M */
    public final LinkedHashMap f3643M;

    /* JADX INFO: renamed from: N */
    public final LinkedHashMap f3644N;

    /* JADX INFO: renamed from: O */
    public final LinkedHashMap f3645O;

    /* JADX INFO: renamed from: P */
    public final LinkedHashMap f3646P;

    /* JADX INFO: renamed from: Q */
    public final LinkedHashMap f3647Q;

    /* JADX INFO: renamed from: R */
    public final LinkedHashMap f3648R;

    /* JADX INFO: renamed from: a */
    public final db1 f3649a;

    /* JADX INFO: renamed from: b */
    public final t29 f3650b;

    /* JADX INFO: renamed from: c */
    public final C0887xw f3651c;

    /* JADX INFO: renamed from: d */
    public final k77 f3652d;

    /* JADX INFO: renamed from: e */
    public final k77 f3653e;

    /* JADX INFO: renamed from: f */
    public final f39 f3654f;

    /* JADX INFO: renamed from: g */
    public final w73 f3655g;

    /* JADX INFO: renamed from: h */
    public final y73 f3656h;

    /* JADX INFO: renamed from: i */
    public final gz4 f3657i;

    /* JADX INFO: renamed from: j */
    public final mg8 f3658j;

    /* JADX INFO: renamed from: k */
    public v29 f3659k;

    /* JADX INFO: renamed from: l */
    public long f3660l;

    /* JADX INFO: renamed from: m */
    public long f3661m;

    /* JADX INFO: renamed from: n */
    public long f3662n;

    /* JADX INFO: renamed from: o */
    public long f3663o;

    /* JADX INFO: renamed from: p */
    public int f3664p;

    /* JADX INFO: renamed from: q */
    public boolean f3665q;

    /* JADX INFO: renamed from: r */
    public String f3666r;

    /* JADX INFO: renamed from: s */
    public boolean f3667s;

    /* JADX INFO: renamed from: t */
    public boolean f3668t;

    /* JADX INFO: renamed from: u */
    public xf8 f3669u;

    /* JADX INFO: renamed from: v */
    public xf8 f3670v;

    /* JADX INFO: renamed from: w */
    public xf8 f3671w;

    /* JADX INFO: renamed from: x */
    public C0561p3 f3672x;

    /* JADX INFO: renamed from: y */
    public u29 f3673y;

    /* JADX INFO: renamed from: z */
    public xf8 f3674z;

    public c39(db1 db1Var, t29 t29Var, C0887xw c0887xw, k77 k77Var, k77 k77Var2, f39 f39Var, es8 es8Var, gz4 gz4Var) {
        sk8 sk8Var = new sk8((byte) 28);
        this.f3649a = db1Var;
        this.f3650b = t29Var;
        this.f3651c = c0887xw;
        this.f3652d = k77Var;
        this.f3653e = k77Var2;
        this.f3654f = f39Var;
        this.f3655g = sk8Var;
        this.f3656h = es8Var;
        this.f3657i = gz4Var;
        this.f3658j = a25.m51e(new d39(null, null, 0L, ((Number) k77Var2.mo240b()).longValue(), false, -268435457));
        this.f3659k = m1544v();
        this.f3636F = new LinkedHashMap();
        this.f3637G = new LinkedHashMap();
        this.f3638H = new LinkedHashSet();
        this.f3639I = new LinkedHashSet();
        this.f3640J = new LinkedHashMap();
        this.f3641K = new LinkedHashMap();
        this.f3642L = new LinkedHashMap();
        this.f3643M = new LinkedHashMap();
        this.f3644N = new LinkedHashMap();
        this.f3645O = new LinkedHashMap();
        this.f3646P = new LinkedHashMap();
        this.f3647Q = new LinkedHashMap();
        this.f3648R = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: A */
    public final void m1519A(String str, boolean z) {
        int iIntValue;
        mg8 mg8Var = this.f3658j;
        List list = ((d39) mg8Var.getValue()).f5448b;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (z14.m12812k(((pd4) it.next()).f27138a, str)) {
                    LinkedHashMap linkedHashMap = this.f3640J;
                    p34 p34Var = (p34) linkedHashMap.remove(str);
                    if (p34Var != null) {
                        p34Var.mo895i(null);
                    }
                    LinkedHashMap linkedHashMap2 = this.f3642L;
                    Long l = (Long) linkedHashMap2.get(str);
                    long jLongValue = 1 + (l != null ? l.longValue() : 0L);
                    linkedHashMap2.put(str, Long.valueOf(jLongValue));
                    if (z) {
                        iIntValue = 1;
                    } else {
                        Integer num = (Integer) this.f3641K.get(str);
                        iIntValue = (num != null ? num.intValue() : 0) + 1;
                    }
                    long j = this.f3660l;
                    l19 l19Var = (l19) ((d39) mg8Var.getValue()).f5457k.get(str);
                    if (l19Var == null) {
                        l19Var = new l19(62);
                    }
                    l19 l19Var2 = l19Var;
                    List list2 = l19Var2.f18945b;
                    m1521C(str, l19.m6488a(l19Var2, true, null, z && list2.isEmpty(), (z && list2.isEmpty()) ? false : true, null, false, 34));
                    xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new y29(this, str, iIntValue, j, jLongValue, z, null), 1);
                    linkedHashMap.put(str, xf8VarM2776G);
                    xf8VarM2776G.start();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public final Object m1520B(y73 y73Var, pn1 pn1Var) {
        z29 z29Var;
        if (pn1Var instanceof z29) {
            z29Var = (z29) pn1Var;
            int i = z29Var.f42771n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z29Var.f42771n = i - Integer.MIN_VALUE;
            } else {
                z29Var = new z29(this, pn1Var);
            }
        } else {
            z29Var = new z29(this, pn1Var);
        }
        Object objMo37c = z29Var.f42769l;
        int i2 = z29Var.f42771n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                z29Var.f42771n = 1;
                objMo37c = y73Var.mo37c(z29Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo37c);
            }
            return (qq7) objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new nq7(new tk5(e2));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1521C(String str, l19 l19Var) {
        Map map;
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        Map map2 = ((d39) mg8Var.getValue()).f5457k;
        map2.getClass();
        if (map2.isEmpty()) {
            Map mapSingletonMap = Collections.singletonMap(str, l19Var);
            mapSingletonMap.getClass();
            map = mapSingletonMap;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, l19Var);
            map = linkedHashMap;
        }
        mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, map, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1025, 15));
    }

    /* JADX INFO: renamed from: D */
    public final void m1522D(uk5 uk5Var, String str, LinkedHashMap linkedHashMap) {
        Long l;
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        if (pk5Var != null) {
            if (pk5Var.f27406i != 429) {
                pk5Var = null;
            }
            if (pk5Var == null || (l = pk5Var.f27408k) == null) {
                return;
            }
            Long l2 = l.longValue() > 0 ? l : null;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                long jLongValue2 = ((Number) this.f3655g.mo240b()).longValue();
                long j = jLongValue2 <= Long.MAX_VALUE - jLongValue ? jLongValue2 + jLongValue : Long.MAX_VALUE;
                Long l3 = (Long) linkedHashMap.get(str);
                linkedHashMap.put(str, Long.valueOf(Math.max(l3 != null ? l3.longValue() : Long.MIN_VALUE, j)));
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m1523E(boolean z) {
        mg8 mg8Var = this.f3658j;
        String str = ((d39) mg8Var.getValue()).f5447a;
        if (str == null) {
            return;
        }
        xf8 xf8Var = this.f3632B;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = 1 + this.f3663o;
        this.f3663o = j;
        xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new a39(this.f3654f, str, z, this, this.f3660l, j, ((d39) mg8Var.getValue()).f5437A, null), 1);
        this.f3632B = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m1524F(long j, pn1 pn1Var) {
        b39 b39Var;
        if (pn1Var instanceof b39) {
            b39Var = (b39) pn1Var;
            int i = b39Var.f2044o;
            if ((i & Integer.MIN_VALUE) != 0) {
                b39Var.f2044o = i - Integer.MIN_VALUE;
            } else {
                b39Var = new b39(this, pn1Var);
            }
        } else {
            b39Var = new b39(this, pn1Var);
        }
        Object objMo906t = b39Var.f2042m;
        int i2 = b39Var.f2044o;
        if (i2 == 0) {
            yy4.m12769w(objMo906t);
            if (this.f3672x == null) {
                m1547y();
                xf8 xf8Var = this.f3670v;
                if (xf8Var != null) {
                    b39Var.f2041l = j;
                    b39Var.f2044o = 1;
                    objMo906t = xf8Var.mo906t(b39Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo906t == ap1Var) {
                        return ap1Var;
                    }
                }
            }
            qo1 qo1Var = b39Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (m1545w(j)) {
                return this.f3672x;
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = b39Var.f2041l;
        yy4.m12769w(objMo906t);
        qo1 qo1Var2 = b39Var.f27540j;
        qo1Var2.getClass();
        b04.m782t(qo1Var2);
        if (m1545w(j)) {
            return this.f3672x;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final void m1525G() {
        b45 b45Var;
        String str;
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        u29 u29Var = this.f3673y;
        if (u29Var != null) {
            b45 b45Var2 = u29Var.f35028a;
            str = u29Var.f35029b;
            b45Var = b45Var2;
        } else {
            b45Var = null;
            str = null;
        }
        mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, b45Var, str, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -770049, 15));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX INFO: renamed from: H */
    public final String m1526H(String str, LinkedHashMap linkedHashMap) {
        long j;
        Long l = (Long) linkedHashMap.get(str);
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        long jLongValue2 = ((Number) this.f3655g.mo240b()).longValue();
        if (jLongValue2 >= jLongValue) {
            linkedHashMap.remove(str);
            return null;
        }
        if (jLongValue2 < 0) {
            j = jLongValue <= jLongValue2 + Long.MAX_VALUE ? jLongValue - jLongValue2 : Long.MAX_VALUE;
        }
        return jd4.m5641b(mc4.f21804nd, Long.valueOf(((j - 1) / 1000) + 1));
    }

    /* JADX INFO: renamed from: I */
    public final long m1527I(int i, long j, List list) {
        if (j < 0) {
            j = 0;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((pd4) obj).f27138a)) {
                arrayList.add(obj);
            }
        }
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (this.f3639I.contains(((pd4) obj2).f27138a) && (i2 = i2 + 1) < 0) {
                    zl5.m13017Q();
                    throw null;
                }
            }
        }
        long j2 = j - ((long) i2);
        long j3 = i;
        return j2 < j3 ? j3 : j2;
    }

    /* JADX INFO: renamed from: J */
    public final void m1528J(uk5 uk5Var, String str, b45 b45Var) {
        if (b45Var == null || !C0823w5.m11386y(uk5Var)) {
            m1529K(qp4.m8865x(uk5Var, str));
            return;
        }
        this.f3672x = null;
        this.f3631A = null;
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -786433, 15));
        m1532N(b45Var);
    }

    /* JADX INFO: renamed from: K */
    public final void m1529K(String str) {
        this.f3631A = null;
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, str, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -786433, 15));
    }

    /* JADX INFO: renamed from: L */
    public final void m1530L(String str) {
        this.f3631A = null;
        this.f3673y = null;
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, "", ((d39) mg8Var.getValue()).f5459m + 1, null, null, null, false, null, false, null, null, null, null, null, null, null, ((d39) mg8Var.getValue()).f5437A + 1, str, null, null, false, null, null, null, -1276049409, 15));
        m1523E(true);
    }

    /* JADX INFO: renamed from: M */
    public final void m1531M(String str) {
        str.getClass();
        if (m1538p()) {
            mg8 mg8Var = this.f3658j;
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, str, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -131073, 15));
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m1532N(b45 b45Var) {
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        String str = d39Var.f5470x;
        if (str == null) {
            str = "";
        }
        mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, new ua3(ab3.f455i, b45Var, null, str, d39Var.f5468v, null, 36), null, false, null, null, null, -1074266113, 15));
    }

    /* JADX INFO: renamed from: O */
    public final void m1533O() {
        v29 v29VarM1544v = m1544v();
        if (z14.m12812k(this.f3659k, v29VarM1544v)) {
            return;
        }
        mg8 mg8Var = this.f3658j;
        String str = ((d39) mg8Var.getValue()).f5447a;
        m1540r();
        this.f3659k = v29VarM1544v;
        this.f3665q = false;
        this.f3666r = null;
        this.f3667s = false;
        this.f3668t = false;
        mg8Var.m7181m(null, m1542t(str));
        if (str == null || this.f3659k.f36466a == null) {
            return;
        }
        m1548z();
        m1547y();
        m1523E(false);
    }

    /* JADX INFO: renamed from: P */
    public final void m1534P(String str) {
        str.getClass();
        m1533O();
        if (this.f3659k.f36466a != null) {
            mg8 mg8Var = this.f3658j;
            List list = ((d39) mg8Var.getValue()).f5448b;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (z14.m12812k(((pd4) it.next()).f27138a, str)) {
                        l19 l19Var = (l19) ((d39) mg8Var.getValue()).f5457k.get(str);
                        if (l19Var == null) {
                            l19Var = new l19(63);
                        }
                        l19 l19Var2 = l19Var;
                        if (!l19Var2.f18944a) {
                            m1521C(str, l19.m6488a(l19Var2, true, null, false, false, null, false, 62));
                            if (this.f3641K.containsKey(str)) {
                                return;
                            }
                            m1519A(str, true);
                            return;
                        }
                        p34 p34Var = (p34) this.f3640J.remove(str);
                        if (p34Var != null) {
                            p34Var.mo895i(null);
                        }
                        LinkedHashMap linkedHashMap = this.f3642L;
                        Long l = (Long) linkedHashMap.get(str);
                        linkedHashMap.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
                        m1521C(str, l19.m6488a(l19Var2, false, null, false, false, null, false, 50));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m1535Q(String str, y73 y73Var) {
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        List<pd4> list = ((d39) mg8Var.getValue()).f5448b;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (pd4 pd4Var : list) {
            pd4Var.getClass();
            if (z14.m12812k(pd4Var.f27138a, str)) {
                pd4Var = (pd4) y73Var.mo37c(pd4Var);
            }
            arrayList.add(pd4Var);
        }
        Map map = ((d39) mg8Var.getValue()).f5457k;
        LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            l19 l19Var = (l19) entry.getValue();
            List<pd4> list2 = l19Var.f18945b;
            ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
            for (pd4 pd4Var2 : list2) {
                pd4Var2.getClass();
                if (z14.m12812k(pd4Var2.f27138a, str)) {
                    pd4Var2 = (pd4) y73Var.mo37c(pd4Var2);
                }
                arrayList2.add(pd4Var2);
            }
            linkedHashMap.put(key, l19.m6488a(l19Var, false, arrayList2, false, false, null, false, 61));
        }
        mg8Var.m7181m(null, d39.m2214b(d39Var, arrayList, 0L, 0L, false, false, false, null, null, false, linkedHashMap, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1027, 15));
        LinkedHashMap linkedHashMap2 = this.f3647Q;
        Object obj = (pd4) linkedHashMap2.get(str);
        if (obj != null) {
            linkedHashMap2.put(str, y73Var.mo37c(obj));
        }
        for (LinkedHashMap linkedHashMap3 : this.f3648R.values()) {
            Object obj2 = (pd4) linkedHashMap3.get(str);
            if (obj2 != null) {
                linkedHashMap3.put(str, y73Var.mo37c(obj2));
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m1536R(b45 b45Var) {
        C0561p3 c0561p3;
        xf8 xf8Var = this.f3674z;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f3674z = null;
        long j = this.f3662n + 1;
        this.f3662n = j;
        long j2 = this.f3660l;
        if (C0823w5.m11384u(b45Var) && (c0561p3 = this.f3672x) != null && c0561p3.f26715j <= ((Number) this.f3655g.mo240b()).longValue()) {
            m1525G();
            m1532N(b45Var);
            return;
        }
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, b45Var, null, true, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1074511873, 15));
        xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new C0111cw(b45Var, this, j2, j, (nn1) null), 1);
        this.f3674z = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: S */
    public final pd4 m1537S(pd4 pd4Var) {
        boolean zBooleanValue;
        String str = pd4Var.f27138a;
        w29 w29Var = (w29) this.f3645O.get(str);
        LinkedHashMap linkedHashMap = this.f3646P;
        if (w29Var == null) {
            Boolean bool = (Boolean) linkedHashMap.get(str);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            return pd4Var;
        }
        zBooleanValue = w29Var.f38057c;
        boolean z = zBooleanValue;
        if (pd4Var.f27145h != z) {
            long j = pd4Var.f27143f + (z ? 1L : -1L);
            return pd4.m8383a(pd4Var, j < 0 ? 0L : j, 0L, z, 65375);
        }
        if (w29Var == null) {
            linkedHashMap.remove(str);
            return pd4Var;
        }
        return pd4Var;
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: a */
    public final void mo1500a() {
        m1533O();
        if (this.f3659k.f36466a != null) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).f5447a == null || ((d39) mg8Var.getValue()).f5451e || ((d39) mg8Var.getValue()).f5452f) {
                return;
            }
            m1548z();
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: b */
    public final void mo1501b(String str) {
        if (m1539q()) {
            mg8 mg8Var = this.f3658j;
            n19 n19Var = ((d39) mg8Var.getValue()).f5445I;
            if (n19Var != null) {
                n19 n19Var2 = n19Var.m7404b() ? n19Var : null;
                if (n19Var2 != null) {
                    String strM7637J0 = nl8.m7637J0(1000, str);
                    Character chValueOf = strM7637J0.length() == 0 ? null : Character.valueOf(strM7637J0.charAt(strM7637J0.length() - 1));
                    if (chValueOf != null && Character.isHighSurrogate(chValueOf.charValue())) {
                        int length = strM7637J0.length() - 1;
                        if (length < 0) {
                            length = 0;
                        }
                        strM7637J0 = nl8.m7637J0(length, strM7637J0);
                    }
                    mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, n19.m7403a(n19Var2, null, strM7637J0, false, null, false, 43), null, -1, 11));
                }
            }
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: c */
    public final void mo1502c() {
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1, 7));
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: d */
    public final void mo1503d(yd1 yd1Var) {
        if (m1539q()) {
            mg8 mg8Var = this.f3658j;
            n19 n19Var = ((d39) mg8Var.getValue()).f5445I;
            if (n19Var != null) {
                n19 n19Var2 = n19Var.m7404b() ? n19Var : null;
                if (n19Var2 != null) {
                    mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, n19.m7403a(n19Var2, yd1Var, null, false, null, false, 45), null, -1, 11));
                }
            }
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: e */
    public final void mo1504e() {
        if (m1538p()) {
            this.f3662n++;
            xf8 xf8Var = this.f3674z;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f3674z = null;
            this.f3673y = null;
            mg8 mg8Var = this.f3658j;
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1074511873, 15));
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: f */
    public final void mo1505f() {
        mg8 mg8Var = this.f3658j;
        if (((d39) mg8Var.getValue()).f5443G) {
            return;
        }
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, Integer.MAX_VALUE, 13));
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: g */
    public final void mo1506g() {
        b45 b45Var;
        if (m1538p()) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).f5463q || (b45Var = ((d39) mg8Var.getValue()).f5461o) == null) {
                return;
            }
            m1536R(b45Var);
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: h */
    public final void mo1507h() {
        n19 n19Var;
        x29 x29Var;
        if (m1539q()) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).f5443G || (n19Var = ((d39) mg8Var.getValue()).f5445I) == null) {
                return;
            }
            n19 n19Var2 = n19Var.m7405c() ? n19Var : null;
            if (n19Var2 != null) {
                pd4 pd4Var = n19Var2.f23125a;
                String str = pd4Var.f27138a;
                if (((d39) mg8Var.getValue()).m2217d(pd4Var) || m1546x(pd4Var)) {
                    return;
                }
                String strM1526H = m1526H(str, this.f3637G);
                if (strM1526H != null) {
                    mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, n19.m7403a(n19Var2, null, null, false, strM1526H, false, 47), null, -1, 11));
                    return;
                }
                x29 x29Var2 = this.f3635E;
                if (x29Var2 == null) {
                    yd1 yd1Var = n19Var2.f23126b;
                    if (yd1Var == null) {
                        return;
                    }
                    String string = nl8.m7639L0(n19Var2.f23127c).toString();
                    if (string.length() <= 0) {
                        string = null;
                    }
                    x29Var = new x29(str, yd1Var, string);
                } else {
                    x29Var = x29Var2;
                }
                long j = this.f3660l;
                long j2 = this.f3634D + 1;
                this.f3634D = j2;
                mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, n19.m7403a(n19Var2, null, null, true, null, false, 39), null, -1, 11));
                xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new C0081c4(this, j, j2, (Object) x29Var, (nn1) null, (byte) 8), 1);
                this.f3633C = xf8VarM2776G;
                xf8VarM2776G.start();
            }
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: i */
    public final void mo1508i() {
        pd4 pd4Var;
        pd4 pd4VarM1543u;
        if (m1539q()) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).f5443G || ((d39) mg8Var.getValue()).f5445I != null || (pd4Var = ((d39) mg8Var.getValue()).f5442F) == null || (pd4VarM1543u = m1543u(pd4Var.f27138a)) == null) {
                return;
            }
            pd4 pd4Var2 = !m1546x(pd4VarM1543u) ? pd4VarM1543u : null;
            if (pd4Var2 == null || !((d39) mg8Var.getValue()).m2217d(pd4Var2)) {
                return;
            }
            String strM1526H = m1526H(pd4Var2.f27138a, this.f3636F);
            if (strM1526H != null) {
                mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, strM1526H, null, null, -1, 13));
                return;
            }
            long j = this.f3660l;
            long j2 = this.f3634D + 1;
            this.f3634D = j2;
            pd4 pd4Var3 = pd4Var2;
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, pd4Var3, true, null, null, null, Integer.MAX_VALUE, 12));
            xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new C0081c4(this, j, j2, (Object) pd4Var3, (nn1) null, (byte) 6), 1);
            this.f3633C = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: j */
    public final void mo1509j() {
        if (m1538p()) {
            mg8 mg8Var = this.f3658j;
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -532481, 15));
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: k */
    public final void mo1510k() {
        pd4 pd4Var;
        pd4 pd4VarM1543u;
        if (m1539q()) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).f5443G || ((d39) mg8Var.getValue()).f5445I != null || (pd4Var = ((d39) mg8Var.getValue()).f5442F) == null || (pd4VarM1543u = m1543u(pd4Var.f27138a)) == null) {
                return;
            }
            pd4 pd4Var2 = !m1546x(pd4VarM1543u) ? pd4VarM1543u : null;
            if (pd4Var2 == null || ((d39) mg8Var.getValue()).m2217d(pd4Var2)) {
                return;
            }
            this.f3634D++;
            this.f3635E = null;
            mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, new n19(pd4Var2, null, "", false, null, false), null, Integer.MAX_VALUE, 1));
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: l */
    public final void mo1511l() {
        C0561p3 c0561p3;
        if (m1538p()) {
            mg8 mg8Var = this.f3658j;
            if (((d39) mg8Var.getValue()).m2216c()) {
                d39 d39Var = (d39) mg8Var.getValue();
                b45 b45Var = d39Var.f5461o;
                if (b45Var == null || !C0823w5.m11384u(b45Var)) {
                    b45Var = null;
                }
                if (b45Var != null && (c0561p3 = this.f3672x) != null && c0561p3.f26715j <= ((Number) this.f3655g.mo240b()).longValue()) {
                    m1532N(b45Var);
                    return;
                }
                String str = d39Var.f5447a;
                if (str != null) {
                    m19 m19Var = d39Var.f5460n;
                    long j = this.f3660l;
                    mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, true, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1074528257, 15));
                    xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new zm4(b45Var, this, j, m19Var, str, d39Var, (nn1) null), 1);
                    this.f3631A = xf8VarM2776G;
                    xf8VarM2776G.start();
                }
            }
        }
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: m */
    public final void mo1512m() {
        mg8 mg8Var = this.f3658j;
        if (((d39) mg8Var.getValue()).f5445I == null) {
            return;
        }
        this.f3634D++;
        xf8 xf8Var = this.f3633C;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f3633C = null;
        this.f3635E = null;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1, 11));
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: n */
    public final boolean mo1513n(String str, String str2, long j, long j2) {
        str.getClass();
        if (!m1538p()) {
            return false;
        }
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        if (!z14.m12812k(d39Var.f5447a, str2) || d39Var.f5439C != j || d39Var.f5459m != j2) {
            return false;
        }
        mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, str, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -526337, 15));
        return true;
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: o */
    public final void mo1514o() {
        String str;
        m1533O();
        mg8 mg8Var = this.f3658j;
        d39 d39Var = (d39) mg8Var.getValue();
        if (this.f3659k.f36466a == null || !d39Var.f5456j || d39Var.f5451e || d39Var.f5452f || d39Var.f5453g || (str = d39Var.f5447a) == null) {
            return;
        }
        int i = this.f3664p + 1;
        long j = this.f3660l;
        long j2 = this.f3661m;
        mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, true, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -321, 15));
        xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new w10(this, str, i, j, j2, null, (byte) 2), 1);
        this.f3669u = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1538p() {
        m1533O();
        if (this.f3659k.f36466a == null) {
            return false;
        }
        mg8 mg8Var = this.f3658j;
        return (((d39) mg8Var.getValue()).f5447a == null || ((d39) mg8Var.getValue()).f5465s) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m1539q() {
        m1533O();
        return (this.f3659k.f36466a == null || ((d39) this.f3658j.getValue()).f5447a == null) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public final void m1540r() {
        this.f3660l++;
        this.f3661m++;
        this.f3662n++;
        this.f3663o++;
        this.f3634D++;
        for (p34 p34Var : zl5.m13005E(this.f3669u, this.f3670v, this.f3671w, this.f3674z, this.f3631A, this.f3632B, this.f3633C)) {
            if (p34Var != null) {
                p34Var.mo895i(null);
            }
        }
        LinkedHashMap linkedHashMap = this.f3640J;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        LinkedHashMap linkedHashMap2 = this.f3644N;
        Iterator it2 = linkedHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((p34) it2.next()).mo895i(null);
        }
        this.f3669u = null;
        this.f3670v = null;
        this.f3674z = null;
        this.f3631A = null;
        this.f3632B = null;
        this.f3633C = null;
        this.f3671w = null;
        linkedHashMap.clear();
        this.f3641K.clear();
        this.f3642L.clear();
        this.f3643M.clear();
        linkedHashMap2.clear();
        this.f3645O.clear();
        this.f3646P.clear();
        this.f3647Q.clear();
        this.f3648R.clear();
        this.f3664p = 0;
        this.f3638H.clear();
        this.f3639I.clear();
        this.f3635E = null;
        this.f3636F.clear();
        this.f3637G.clear();
        this.f3672x = null;
        this.f3673y = null;
    }

    /* JADX INFO: renamed from: s */
    public final void m1541s() {
        this.f3631A = null;
        this.f3673y = null;
        mg8 mg8Var = this.f3658j;
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, "", ((d39) mg8Var.getValue()).f5459m + 1, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1074722817, 15));
    }

    /* JADX INFO: renamed from: t */
    public final d39 m1542t(String str) {
        long j = this.f3659k.f36467b;
        long j2 = ((d39) this.f3658j.getValue()).f5459m + 1;
        String str2 = this.f3659k.f36466a;
        return new d39(str, (str == null || str2 != null) ? null : jd4.m5641b(mc4.f21974yb, new Object[0]), j2, j, str2 != null, -805310594);
    }

    /* JADX INFO: renamed from: u */
    public final pd4 m1543u(String str) {
        Object next;
        Object next2;
        mg8 mg8Var = this.f3658j;
        Iterator it = ((d39) mg8Var.getValue()).f5448b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!z14.m12812k(((pd4) next).f27138a, str));
        pd4 pd4Var = (pd4) next;
        if (pd4Var != null) {
            return pd4Var;
        }
        Iterator it2 = ((d39) mg8Var.getValue()).f5457k.values().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((l19) it2.next()).f18945b.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!z14.m12812k(((pd4) next2).f27138a, str));
            pd4 pd4Var2 = (pd4) next2;
            if (pd4Var2 != null) {
                return pd4Var2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final v29 m1544v() {
        return new v29(((Number) this.f3653e.mo240b()).longValue(), this.f3652d.f17399j.m5004m());
    }

    /* JADX INFO: renamed from: w */
    public final boolean m1545w(long j) {
        return this.f3660l == j && z14.m12812k(this.f3659k, m1544v()) && ((d39) this.f3658j.getValue()).f5447a != null;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m1546x(pd4 pd4Var) {
        return this.f3638H.contains(pd4Var.f27138a) || xb1.m12051b0(this.f3639I, pd4Var.f27148k);
    }

    /* JADX INFO: renamed from: y */
    public final void m1547y() {
        if (this.f3670v != null) {
            return;
        }
        xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new C0121d5(this, this.f3660l, null, (byte) 10), 1);
        this.f3670v = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: z */
    public final void m1548z() {
        mg8 mg8Var = this.f3658j;
        String str = ((d39) mg8Var.getValue()).f5447a;
        if (str == null) {
            return;
        }
        xf8 xf8Var = this.f3669u;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = 1 + this.f3661m;
        this.f3661m = j;
        long j2 = this.f3660l;
        boolean zIsEmpty = ((d39) mg8Var.getValue()).f5448b.isEmpty();
        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, zIsEmpty, !zIsEmpty, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -497, 15));
        xf8 xf8VarM2776G = e65.m2776G(this.f3649a, null, cp1.f4895j, new C0081c4((Object) this, (Object) str, j2, j, (nn1) null, (byte) 7), 1);
        this.f3669u = xf8VarM2776G;
        xf8VarM2776G.start();
    }
}
