package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r39 {

    /* JADX INFO: renamed from: a */
    public final d54 f29923a;

    /* JADX INFO: renamed from: b */
    public final C0404kv f29924b;

    /* JADX INFO: renamed from: c */
    public final d54 f29925c;

    /* JADX INFO: renamed from: d */
    public final se7 f29926d;

    /* JADX INFO: renamed from: e */
    public final g84 f29927e;

    /* JADX INFO: renamed from: f */
    public final f84 f29928f;

    /* JADX INFO: renamed from: g */
    public final is7 f29929g;

    /* JADX INFO: renamed from: h */
    public final w52 f29930h;

    /* JADX INFO: renamed from: i */
    public final vi3 f29931i;

    /* JADX INFO: renamed from: j */
    public final u84 f29932j;

    /* JADX INFO: renamed from: k */
    public final co8 f29933k;

    /* JADX INFO: renamed from: l */
    public final q41 f29934l;

    /* JADX INFO: renamed from: m */
    public final mg8 f29935m;

    /* JADX INFO: renamed from: n */
    public final se7 f29936n;

    /* JADX INFO: renamed from: o */
    public final mg8 f29937o;

    /* JADX INFO: renamed from: p */
    public final se7 f29938p;

    /* JADX INFO: renamed from: q */
    public final LinkedHashMap f29939q;

    /* JADX INFO: renamed from: r */
    public final LinkedHashMap f29940r;

    /* JADX INFO: renamed from: s */
    public final LinkedHashSet f29941s;

    /* JADX INFO: renamed from: t */
    public final g00 f29942t;

    /* JADX INFO: renamed from: u */
    public final LinkedHashMap f29943u;

    /* JADX INFO: renamed from: v */
    public k39 f29944v;

    /* JADX INFO: renamed from: w */
    public boolean f29945w;

    /* JADX INFO: renamed from: x */
    public long f29946x;

    /* JADX INFO: renamed from: y */
    public long f29947y;

    public r39(d54 d54Var, C0404kv c0404kv, d54 d54Var2, zo1 zo1Var, se7 se7Var, g84 g84Var, f84 f84Var, is7 is7Var, w52 w52Var, vi3 vi3Var, u84 u84Var) {
        this.f29923a = d54Var;
        this.f29924b = c0404kv;
        this.f29925c = d54Var2;
        this.f29926d = se7Var;
        this.f29927e = g84Var;
        this.f29928f = f84Var;
        this.f29929g = is7Var;
        this.f29930h = w52Var;
        this.f29931i = vi3Var;
        this.f29932j = u84Var;
        co8 co8Var = new co8((p34) zo1Var.mo672f().mo89O(ko3.f18367w));
        this.f29933k = co8Var;
        q41 q41VarM5358e = iz1.m5358e(zo1Var.mo672f().mo88J(co8Var));
        this.f29934l = q41VarM5358e;
        mg8 mg8VarM51e = a25.m51e(xn2.f40641i);
        this.f29935m = mg8VarM51e;
        this.f29936n = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(null);
        this.f29937o = mg8VarM51e2;
        this.f29938p = ni0.m7572t(mg8VarM51e2);
        this.f29939q = new LinkedHashMap();
        this.f29940r = new LinkedHashMap();
        this.f29941s = new LinkedHashSet();
        this.f29942t = new g00();
        this.f29943u = new LinkedHashMap();
        this.f29944v = m9188b();
        e65.m2776G(q41VarM5358e, null, cp1.f4897l, new ly8(this, null, (byte) 2), 1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9187a(s39 s39Var, k39 k39Var, long j) {
        l39 l39Var;
        m9199m();
        return m9196j(k39Var) && (l39Var = (l39) this.f29940r.get(s39Var)) != null && l39Var.f19097a == j;
    }

    /* JADX INFO: renamed from: b */
    public final k39 m9188b() {
        long jLongValue = ((Number) this.f29927e.mo240b()).longValue();
        t07 t07Var = (t07) this.f29926d.f32186i.getValue();
        if (t07Var == null || t07Var.f33185b != jLongValue) {
            t07Var = null;
        }
        return new k39(jLongValue, t07Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m9189c() {
        LinkedHashMap linkedHashMap = this.f29940r;
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(yb1.m12566V(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((l39) it.next()).f19099c);
        }
        LinkedHashMap linkedHashMap2 = this.f29943u;
        ArrayList arrayListM12073x0 = xb1.m12073x0(arrayList, linkedHashMap2.values());
        linkedHashMap.clear();
        linkedHashMap2.clear();
        this.f29939q.clear();
        this.f29941s.clear();
        this.f29942t.clear();
        mg8 mg8Var = this.f29935m;
        mg8Var.getClass();
        mg8Var.m7181m(null, xn2.f40641i);
        this.f29937o.m7180l(null);
        int size = arrayListM12073x0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12073x0.get(i);
            i++;
            ((p34) obj).mo895i(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9190d(j39 j39Var, String str) {
        if (this.f29945w || !m9196j(this.f29944v)) {
            return;
        }
        long j = this.f29947y + 1;
        this.f29947y = j;
        String strM7221i = ml1.m7221i(j, "track-download-");
        t39 t39Var = new t39(strM7221i, j39Var, str);
        g00 g00Var = this.f29942t;
        if (g00Var.f10289k == 5) {
            m9195i(((t39) g00Var.first()).f33310a);
        }
        g00Var.addLast(t39Var);
        this.f29937o.m7180l(g00Var.m3878h());
        xf8 xf8VarM2776G = e65.m2776G(this.f29934l, null, cp1.f4895j, new j27((Object) this, (Object) this.f29944v, (Object) t39Var, (nn1) null, (byte) 20), 1);
        this.f29943u.put(strM7221i, xf8VarM2776G);
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: e */
    public final void m9191e(j39 j39Var, s39 s39Var, String str, boolean z) {
        m9200n(s39Var, new C0646rd(z, str, (byte) 3));
        m9190d(j39Var, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m9192f(s39 s39Var, k39 k39Var, long j, y73 y73Var, pn1 pn1Var) {
        m39 m39Var;
        Object nq7Var;
        if (pn1Var instanceof m39) {
            m39Var = (m39) pn1Var;
            int i = m39Var.f20792q;
            if ((i & Integer.MIN_VALUE) != 0) {
                m39Var.f20792q = i - Integer.MIN_VALUE;
            } else {
                m39Var = new m39(this, pn1Var);
            }
        } else {
            m39Var = new m39(this, pn1Var);
        }
        qo1 qo1Var = m39Var.f27540j;
        Object objMo37c = m39Var.f20790o;
        int i2 = m39Var.f20792q;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!m9187a(s39Var, k39Var, j)) {
                    return null;
                }
                m39Var.f20787l = s39Var;
                m39Var.f20788m = k39Var;
                m39Var.f20789n = j;
                m39Var.f20792q = 1;
                objMo37c = y73Var.mo37c(m39Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = m39Var.f20789n;
                k39Var = m39Var.f20788m;
                s39Var = m39Var.f20787l;
                yy4.m12769w(objMo37c);
            }
            nq7Var = (qq7) objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            nq7Var = new nq7(new tk5(e2));
        }
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m9187a(s39Var, k39Var, j)) {
            return nq7Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0306  */
    /* JADX WARN: Code duplicated, block: B:102:0x0310  */
    /* JADX WARN: Code duplicated, block: B:104:0x031d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0324  */
    /* JADX WARN: Code duplicated, block: B:109:0x032f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0337  */
    /* JADX WARN: Code duplicated, block: B:113:0x0342  */
    /* JADX WARN: Code duplicated, block: B:114:0x0348  */
    /* JADX WARN: Code duplicated, block: B:117:0x0355  */
    /* JADX WARN: Code duplicated, block: B:118:0x0357  */
    /* JADX WARN: Code duplicated, block: B:122:0x0361  */
    /* JADX WARN: Code duplicated, block: B:124:0x0365  */
    /* JADX WARN: Code duplicated, block: B:126:0x0369  */
    /* JADX WARN: Code duplicated, block: B:128:0x036d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0387 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x038a  */
    /* JADX WARN: Code duplicated, block: B:32:0x012b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0160  */
    /* JADX WARN: Code duplicated, block: B:37:0x017c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0184  */
    /* JADX WARN: Code duplicated, block: B:42:0x0190  */
    /* JADX WARN: Code duplicated, block: B:44:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0205  */
    /* JADX WARN: Code duplicated, block: B:59:0x0209 A[PHI: r0 r1 r2 r3 r7 r8 r9 r16
  0x0209: PHI (r0v8 r39) = (r0v0 r39), (r0v9 r39) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r1v13 s39) = (r1v2 s39), (r1v16 s39) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r2v45 k39) = (r2v17 k39), (r2v51 k39) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r3v23 long) = (r3v10 long), (r3v24 long) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r7v10 ck7) = (r7v2 ck7), (r7v12 ck7) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r8v9 j39) = (r8v2 j39), (r8v12 j39) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r9v9 boolean) = (r9v1 boolean), (r9v11 boolean) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x0209: PHI (r16v6 java.lang.Object) = (r16v1 java.lang.Object), (r16v7 java.lang.Object) binds: [B:34:0x015e, B:51:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0223  */
    /* JADX WARN: Code duplicated, block: B:64:0x022b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0252  */
    /* JADX WARN: Code duplicated, block: B:69:0x025c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0260  */
    /* JADX WARN: Code duplicated, block: B:72:0x0268  */
    /* JADX WARN: Code duplicated, block: B:74:0x026c  */
    /* JADX WARN: Code duplicated, block: B:76:0x026f  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x0303  */
    /* JADX INFO: renamed from: g */
    public final Object m9193g(j39 j39Var, s39 s39Var, k39 k39Var, long j, pn1 pn1Var) {
        n39 n39Var;
        Object obj;
        ck7 ck7VarM7217e;
        j39 j39Var2;
        long j2;
        ck7 ck7Var;
        s39 s39Var2;
        k39 k39Var2;
        k39 k39Var3;
        boolean z;
        Object objM9192f;
        k39 k39Var4;
        qq7 qq7Var;
        qq7 qq7Var2;
        k39 k39Var5;
        Object objM9192f2;
        s39 s39Var3;
        boolean z2;
        j39 j39Var3;
        k39 k39Var6;
        ck7 ck7Var2;
        Object objM9192f3;
        j39 j39Var4;
        s39 s39Var4;
        k39 k39Var7;
        qq7 qq7Var3;
        qq7 qq7Var4;
        k39 k39Var8;
        s39 s39Var5;
        qq7 qq7Var5;
        Object objM9192f4;
        k39 k39Var9;
        qq7 qq7Var6;
        Boolean bool;
        Boolean bool2;
        qq7 qq7Var7;
        qq7 qq7Var8;
        Boolean bool3;
        j39 j39Var5;
        s39 s39Var6;
        boolean z3;
        boolean z4;
        boolean z5;
        uk5 uk5Var;
        pk5 pk5Var;
        String strM5641b;
        String strM5641b2;
        r39 r39Var = this;
        s39 s39Var7 = s39Var;
        if (pn1Var instanceof n39) {
            n39Var = (n39) pn1Var;
            int i = n39Var.f23196w;
            if ((i & Integer.MIN_VALUE) != 0) {
                n39Var.f23196w = i - Integer.MIN_VALUE;
            } else {
                n39Var = new n39(r39Var, pn1Var);
            }
        } else {
            n39Var = new n39(r39Var, pn1Var);
        }
        n39 n39Var2 = n39Var;
        Object objM9192f5 = n39Var2.f23194u;
        int i2 = n39Var2.f23196w;
        byte b = 1;
        byte b2 = 0;
        nn1 nn1Var = null;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (i2) {
            case 0:
                obj = null;
                ck7VarM7217e = ml1.m7217e(objM9192f5);
                u39 u39Var = (u39) ((Map) r39Var.f29935m.getValue()).get(s39Var7);
                if (u39Var == null) {
                    u39Var = new u39();
                }
                ck7VarM7217e.f4584i = u39Var;
                r39Var.m9200n(s39Var7, new nw8((byte) 20));
                u39 u39Var2 = (u39) ck7VarM7217e.f4584i;
                if (!u39Var2.f35067d || u39Var2.f35065b) {
                    r39Var.m9200n(s39Var7, new nw8((byte) 21));
                    o39 o39Var = new o39(r39Var, s39Var7, nn1Var, b2);
                    j39Var2 = j39Var;
                    n39Var2.f23185l = j39Var2;
                    n39Var2.f23186m = s39Var7;
                    n39Var2.f23187n = k39Var;
                    n39Var2.f23188o = ck7VarM7217e;
                    n39Var2.f23192s = j;
                    n39Var2.f23196w = 1;
                    Object objM9192f6 = r39Var.m9192f(s39Var7, k39Var, j, o39Var, n39Var2);
                    if (objM9192f6 != ap1Var) {
                        j2 = j;
                        objM9192f5 = objM9192f6;
                        ck7Var = ck7VarM7217e;
                        s39Var2 = s39Var;
                        k39Var2 = k39Var;
                        qq7Var = (qq7) objM9192f5;
                        if (qq7Var instanceof pq7) {
                            ck7Var.f4584i = u39.m10602a((u39) ck7Var.f4584i, ((Boolean) ((pq7) qq7Var).f27693a).booleanValue(), false, false, true, null, 20);
                            r39Var.m9200n(s39Var2, new C0020aj(ck7Var, (byte) 6));
                            s39 s39Var8 = s39Var2;
                            ck7VarM7217e = ck7Var;
                            s39Var7 = s39Var8;
                            k39Var3 = k39Var2;
                            z = ((u39) ck7VarM7217e.f4584i).f35064a;
                            if (z) {
                                p39 p39Var = new p39(z, r39Var, s39Var7, null);
                                n39Var2.f23185l = j39Var2;
                                n39Var2.f23186m = s39Var7;
                                n39Var2.f23187n = k39Var3;
                                n39Var2.f23188o = ck7VarM7217e;
                                n39Var2.f23192s = j2;
                                n39Var2.f23193t = z;
                                n39Var2.f23196w = 4;
                                objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var, n39Var2);
                                if (objM9192f3 != ap1Var) {
                                    j39Var4 = j39Var2;
                                    s39Var4 = s39Var7;
                                    k39Var7 = k39Var3;
                                    objM9192f5 = objM9192f3;
                                    qq7Var4 = (qq7) objM9192f5;
                                    if (qq7Var4 != null) {
                                        r39Var.f29941s.remove(s39Var4);
                                        o39 o39Var2 = new o39(r39Var, s39Var4, nn1Var, b);
                                        n39Var2.f23185l = j39Var4;
                                        n39Var2.f23186m = s39Var4;
                                        n39Var2.f23187n = k39Var7;
                                        n39Var2.f23188o = ck7VarM7217e;
                                        n39Var2.f23189p = qq7Var4;
                                        n39Var2.f23192s = j2;
                                        n39Var2.f23193t = z;
                                        n39Var2.f23196w = 5;
                                        k39Var8 = k39Var7;
                                        s39Var5 = s39Var4;
                                        qq7Var5 = qq7Var4;
                                        objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var2, n39Var2);
                                        if (objM9192f4 != ap1Var) {
                                            k39Var9 = k39Var8;
                                            objM9192f5 = objM9192f4;
                                            qq7Var6 = (qq7) objM9192f5;
                                            if (qq7Var6 != null) {
                                                if (qq7Var6 instanceof pq7) {
                                                    bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                                } else {
                                                    if (qq7Var6 instanceof nq7) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                    bool = null;
                                                }
                                                if (z) {
                                                }
                                                bool2 = bool;
                                                r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                                if (qq7Var5 instanceof pq7) {
                                                    if (qq7Var6 instanceof nq7) {
                                                        r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                                    } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                        r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                        if (z) {
                                                            strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                        } else {
                                                            strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                        }
                                                        r39Var.m9190d(j39Var4, strM5641b2);
                                                    } else {
                                                        if (z) {
                                                            strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                        } else {
                                                            strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                        }
                                                        r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                                    }
                                                } else {
                                                    if (!(qq7Var5 instanceof nq7)) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                    if (z) {
                                                        z4 = true;
                                                        String strM6956q = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                        if (bool2 != null) {
                                                            z5 = z4;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q, z5);
                                                    } else {
                                                        uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                        if (uk5Var instanceof pk5) {
                                                            pk5Var = (pk5) uk5Var;
                                                            if (pk5Var.f27406i == 403) {
                                                                z4 = true;
                                                                if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                                    r39Var.f29931i.mo240b();
                                                                }
                                                            } else {
                                                                z4 = true;
                                                            }
                                                            String strM6956q2 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                            if (bool2 != null) {
                                                                z5 = z4;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q2, z5);
                                                        } else {
                                                            z4 = true;
                                                            String strM6956q3 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                            if (bool2 != null) {
                                                                z5 = z4;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q3, z5);
                                                        }
                                                    }
                                                }
                                                r39Var.f29928f.mo240b();
                                                return dc9Var;
                                            }
                                        }
                                    }
                                }
                            } else {
                                C0934z5 c0934z5 = new C0934z5(r39Var, nn1Var, (byte) 15);
                                n39Var2.f23185l = j39Var2;
                                n39Var2.f23186m = s39Var7;
                                n39Var2.f23187n = k39Var3;
                                n39Var2.f23188o = ck7VarM7217e;
                                n39Var2.f23192s = j2;
                                n39Var2.f23193t = z;
                                n39Var2.f23196w = 2;
                                objM9192f = r39Var.m9192f(s39Var7, k39Var3, j2, c0934z5, n39Var2);
                                if (objM9192f != ap1Var) {
                                    k39Var4 = k39Var3;
                                    objM9192f5 = objM9192f;
                                    qq7Var2 = (qq7) objM9192f5;
                                    if (qq7Var2 instanceof pq7) {
                                        if (((Boolean) ((pq7) qq7Var2).f27693a).booleanValue()) {
                                            k39Var5 = k39Var4;
                                            C0649rg c0649rg = new C0649rg(this, k39Var5, j39Var2, nn1Var, (byte) 19);
                                            n39Var2.f23185l = j39Var2;
                                            n39Var2.f23186m = s39Var7;
                                            n39Var2.f23187n = k39Var5;
                                            n39Var2.f23188o = ck7VarM7217e;
                                            n39Var2.f23192s = j2;
                                            n39Var2.f23193t = z;
                                            n39Var2.f23196w = 3;
                                            r39Var = this;
                                            objM9192f2 = r39Var.m9192f(s39Var7, k39Var5, j2, c0649rg, n39Var2);
                                            if (objM9192f2 != ap1Var) {
                                                j39 j39Var6 = j39Var2;
                                                s39Var3 = s39Var7;
                                                z2 = z;
                                                j39Var3 = j39Var6;
                                                ck7 ck7Var3 = ck7VarM7217e;
                                                k39Var6 = k39Var5;
                                                objM9192f5 = objM9192f2;
                                                ck7Var2 = ck7Var3;
                                                qq7Var3 = (qq7) objM9192f5;
                                                if (qq7Var3 != null) {
                                                    if (qq7Var3 instanceof nq7) {
                                                        r39Var.m9191e(j39Var3, s39Var3, jd4.m5641b(mc4.f21417O3, new Object[0]), ((u39) ck7Var2.f4584i).f35067d);
                                                        return dc9Var;
                                                    }
                                                    j39 j39Var7 = j39Var3;
                                                    z = z2;
                                                    s39Var7 = s39Var3;
                                                    j39Var2 = j39Var7;
                                                    k39Var3 = k39Var6;
                                                    ck7VarM7217e = ck7Var2;
                                                    p39 p39Var2 = new p39(z, r39Var, s39Var7, null);
                                                    n39Var2.f23185l = j39Var2;
                                                    n39Var2.f23186m = s39Var7;
                                                    n39Var2.f23187n = k39Var3;
                                                    n39Var2.f23188o = ck7VarM7217e;
                                                    n39Var2.f23192s = j2;
                                                    n39Var2.f23193t = z;
                                                    n39Var2.f23196w = 4;
                                                    objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var2, n39Var2);
                                                    if (objM9192f3 != ap1Var) {
                                                        j39Var4 = j39Var2;
                                                        s39Var4 = s39Var7;
                                                        k39Var7 = k39Var3;
                                                        objM9192f5 = objM9192f3;
                                                        qq7Var4 = (qq7) objM9192f5;
                                                        if (qq7Var4 != null) {
                                                            r39Var.f29941s.remove(s39Var4);
                                                            o39 o39Var3 = new o39(r39Var, s39Var4, nn1Var, b);
                                                            n39Var2.f23185l = j39Var4;
                                                            n39Var2.f23186m = s39Var4;
                                                            n39Var2.f23187n = k39Var7;
                                                            n39Var2.f23188o = ck7VarM7217e;
                                                            n39Var2.f23189p = qq7Var4;
                                                            n39Var2.f23192s = j2;
                                                            n39Var2.f23193t = z;
                                                            n39Var2.f23196w = 5;
                                                            k39Var8 = k39Var7;
                                                            s39Var5 = s39Var4;
                                                            qq7Var5 = qq7Var4;
                                                            objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var3, n39Var2);
                                                            if (objM9192f4 != ap1Var) {
                                                                k39Var9 = k39Var8;
                                                                objM9192f5 = objM9192f4;
                                                                qq7Var6 = (qq7) objM9192f5;
                                                                if (qq7Var6 != null) {
                                                                    if (qq7Var6 instanceof pq7) {
                                                                        bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                                                    } else {
                                                                        if (qq7Var6 instanceof nq7) {
                                                                            fr2.m3615n();
                                                                            return obj;
                                                                        }
                                                                        bool = null;
                                                                    }
                                                                    if (z && z14.m12812k(bool, Boolean.TRUE)) {
                                                                        k39 k39Var10 = k39Var9;
                                                                        oh8 oh8Var = new oh8(r39Var, j39Var4, nn1Var, (byte) 5);
                                                                        n39Var2.f23185l = j39Var4;
                                                                        n39Var2.f23186m = s39Var5;
                                                                        n39Var2.f23187n = null;
                                                                        n39Var2.f23188o = ck7VarM7217e;
                                                                        n39Var2.f23189p = qq7Var5;
                                                                        n39Var2.f23190q = qq7Var6;
                                                                        n39Var2.f23191r = bool;
                                                                        n39Var2.f23192s = j2;
                                                                        n39Var2.f23193t = z;
                                                                        n39Var2.f23196w = 6;
                                                                        Boolean bool4 = bool;
                                                                        objM9192f5 = r39Var.m9192f(s39Var5, k39Var10, j2, oh8Var, n39Var2);
                                                                        if (objM9192f5 != ap1Var) {
                                                                            qq7Var7 = qq7Var5;
                                                                            qq7Var8 = qq7Var6;
                                                                            bool3 = bool4;
                                                                            j39Var5 = j39Var4;
                                                                            s39Var6 = s39Var5;
                                                                            z3 = z;
                                                                            if (((qq7) objM9192f5) != null) {
                                                                                z = z3;
                                                                                bool2 = bool3;
                                                                                qq7Var6 = qq7Var8;
                                                                                j39Var4 = j39Var5;
                                                                                s39Var5 = s39Var6;
                                                                                qq7Var5 = qq7Var7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        bool2 = bool;
                                                                    }
                                                                    r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                                                    if (qq7Var5 instanceof pq7) {
                                                                        if (qq7Var6 instanceof nq7) {
                                                                            r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                                                        } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                                            r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                                            if (z) {
                                                                                strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                                            } else {
                                                                                strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                                            }
                                                                            r39Var.m9190d(j39Var4, strM5641b2);
                                                                        } else {
                                                                            if (z) {
                                                                                strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                                            } else {
                                                                                strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                                            }
                                                                            r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                                                        }
                                                                    } else {
                                                                        if (!(qq7Var5 instanceof nq7)) {
                                                                            fr2.m3615n();
                                                                            return obj;
                                                                        }
                                                                        if (z) {
                                                                            uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                                            if (uk5Var instanceof pk5) {
                                                                                pk5Var = (pk5) uk5Var;
                                                                                if (pk5Var.f27406i == 403) {
                                                                                    z4 = true;
                                                                                    if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                                                        r39Var.f29931i.mo240b();
                                                                                    }
                                                                                } else {
                                                                                    z4 = true;
                                                                                }
                                                                                String strM6956q4 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                                if (bool2 != null) {
                                                                                    z5 = z4;
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q4, z5);
                                                                            } else {
                                                                                z4 = true;
                                                                                String strM6956q5 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                                if (bool2 != null) {
                                                                                    z5 = z4;
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q5, z5);
                                                                            }
                                                                        } else {
                                                                            z4 = true;
                                                                            String strM6956q6 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                            if (bool2 != null) {
                                                                                z5 = z4;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q6, z5);
                                                                        }
                                                                    }
                                                                    r39Var.f29928f.mo240b();
                                                                    return dc9Var;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (qq7Var2 instanceof nq7) {
                                            m9191e(j39Var2, s39Var7, lq4.m6956q((uk5) ((nq7) qq7Var2).f24238a, false), ((u39) ck7VarM7217e.f4584i).f35067d);
                                            return dc9Var;
                                        }
                                        if (qq7Var2 != null) {
                                            fr2.m3615n();
                                            return obj;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (qq7Var instanceof nq7) {
                                r39Var.m9191e(j39Var2, s39Var2, lq4.m6956q((uk5) ((nq7) qq7Var).f24238a, ((u39) ck7Var.f4584i).f35064a), ((u39) ck7Var.f4584i).f35067d);
                                return dc9Var;
                            }
                            if (qq7Var != null) {
                                fr2.m3615n();
                                return obj;
                            }
                        }
                        return dc9Var;
                    }
                } else {
                    j39Var2 = j39Var;
                    k39Var3 = k39Var;
                    j2 = j;
                    z = ((u39) ck7VarM7217e.f4584i).f35064a;
                    if (z) {
                        C0934z5 c0934z6 = new C0934z5(r39Var, nn1Var, (byte) 15);
                        n39Var2.f23185l = j39Var2;
                        n39Var2.f23186m = s39Var7;
                        n39Var2.f23187n = k39Var3;
                        n39Var2.f23188o = ck7VarM7217e;
                        n39Var2.f23192s = j2;
                        n39Var2.f23193t = z;
                        n39Var2.f23196w = 2;
                        objM9192f = r39Var.m9192f(s39Var7, k39Var3, j2, c0934z6, n39Var2);
                        if (objM9192f != ap1Var) {
                            k39Var4 = k39Var3;
                            objM9192f5 = objM9192f;
                            qq7Var2 = (qq7) objM9192f5;
                            if (qq7Var2 instanceof pq7) {
                                if (((Boolean) ((pq7) qq7Var2).f27693a).booleanValue()) {
                                    k39Var5 = k39Var4;
                                    C0649rg c0649rg2 = new C0649rg(this, k39Var5, j39Var2, nn1Var, (byte) 19);
                                    n39Var2.f23185l = j39Var2;
                                    n39Var2.f23186m = s39Var7;
                                    n39Var2.f23187n = k39Var5;
                                    n39Var2.f23188o = ck7VarM7217e;
                                    n39Var2.f23192s = j2;
                                    n39Var2.f23193t = z;
                                    n39Var2.f23196w = 3;
                                    r39Var = this;
                                    objM9192f2 = r39Var.m9192f(s39Var7, k39Var5, j2, c0649rg2, n39Var2);
                                    if (objM9192f2 != ap1Var) {
                                        j39 j39Var8 = j39Var2;
                                        s39Var3 = s39Var7;
                                        z2 = z;
                                        j39Var3 = j39Var8;
                                        ck7 ck7Var4 = ck7VarM7217e;
                                        k39Var6 = k39Var5;
                                        objM9192f5 = objM9192f2;
                                        ck7Var2 = ck7Var4;
                                        qq7Var3 = (qq7) objM9192f5;
                                        if (qq7Var3 != null) {
                                            if (qq7Var3 instanceof nq7) {
                                                r39Var.m9191e(j39Var3, s39Var3, jd4.m5641b(mc4.f21417O3, new Object[0]), ((u39) ck7Var2.f4584i).f35067d);
                                                return dc9Var;
                                            }
                                            j39 j39Var9 = j39Var3;
                                            z = z2;
                                            s39Var7 = s39Var3;
                                            j39Var2 = j39Var9;
                                            k39Var3 = k39Var6;
                                            ck7VarM7217e = ck7Var2;
                                            p39 p39Var3 = new p39(z, r39Var, s39Var7, null);
                                            n39Var2.f23185l = j39Var2;
                                            n39Var2.f23186m = s39Var7;
                                            n39Var2.f23187n = k39Var3;
                                            n39Var2.f23188o = ck7VarM7217e;
                                            n39Var2.f23192s = j2;
                                            n39Var2.f23193t = z;
                                            n39Var2.f23196w = 4;
                                            objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var3, n39Var2);
                                            if (objM9192f3 != ap1Var) {
                                                j39Var4 = j39Var2;
                                                s39Var4 = s39Var7;
                                                k39Var7 = k39Var3;
                                                objM9192f5 = objM9192f3;
                                                qq7Var4 = (qq7) objM9192f5;
                                                if (qq7Var4 != null) {
                                                    r39Var.f29941s.remove(s39Var4);
                                                    o39 o39Var4 = new o39(r39Var, s39Var4, nn1Var, b);
                                                    n39Var2.f23185l = j39Var4;
                                                    n39Var2.f23186m = s39Var4;
                                                    n39Var2.f23187n = k39Var7;
                                                    n39Var2.f23188o = ck7VarM7217e;
                                                    n39Var2.f23189p = qq7Var4;
                                                    n39Var2.f23192s = j2;
                                                    n39Var2.f23193t = z;
                                                    n39Var2.f23196w = 5;
                                                    k39Var8 = k39Var7;
                                                    s39Var5 = s39Var4;
                                                    qq7Var5 = qq7Var4;
                                                    objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var4, n39Var2);
                                                    if (objM9192f4 != ap1Var) {
                                                        k39Var9 = k39Var8;
                                                        objM9192f5 = objM9192f4;
                                                        qq7Var6 = (qq7) objM9192f5;
                                                        if (qq7Var6 != null) {
                                                            if (qq7Var6 instanceof pq7) {
                                                                bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                                            } else {
                                                                if (qq7Var6 instanceof nq7) {
                                                                    fr2.m3615n();
                                                                    return obj;
                                                                }
                                                                bool = null;
                                                            }
                                                            if (z) {
                                                            }
                                                            bool2 = bool;
                                                            r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                                            if (qq7Var5 instanceof pq7) {
                                                                if (qq7Var6 instanceof nq7) {
                                                                    r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                                                } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                                    r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                                    if (z) {
                                                                        strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                                    } else {
                                                                        strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                                    }
                                                                    r39Var.m9190d(j39Var4, strM5641b2);
                                                                } else {
                                                                    if (z) {
                                                                        strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                                    } else {
                                                                        strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                                    }
                                                                    r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                                                }
                                                            } else {
                                                                if (!(qq7Var5 instanceof nq7)) {
                                                                    fr2.m3615n();
                                                                    return obj;
                                                                }
                                                                if (z) {
                                                                    uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                                    if (uk5Var instanceof pk5) {
                                                                        pk5Var = (pk5) uk5Var;
                                                                        if (pk5Var.f27406i == 403) {
                                                                            z4 = true;
                                                                            if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                                                r39Var.f29931i.mo240b();
                                                                            }
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        String strM6956q7 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                        if (bool2 != null) {
                                                                            z5 = z4;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q7, z5);
                                                                    } else {
                                                                        z4 = true;
                                                                        String strM6956q8 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                        if (bool2 != null) {
                                                                            z5 = z4;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q8, z5);
                                                                    }
                                                                } else {
                                                                    z4 = true;
                                                                    String strM6956q9 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                    if (bool2 != null) {
                                                                        z5 = z4;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q9, z5);
                                                                }
                                                            }
                                                            r39Var.f29928f.mo240b();
                                                            return dc9Var;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    m9191e(j39Var2, s39Var7, lq4.m6956q((uk5) ((nq7) qq7Var2).f24238a, false), ((u39) ck7VarM7217e.f4584i).f35067d);
                                    return dc9Var;
                                }
                                if (qq7Var2 != null) {
                                    fr2.m3615n();
                                    return obj;
                                }
                            }
                            return dc9Var;
                        }
                    } else {
                        p39 p39Var4 = new p39(z, r39Var, s39Var7, null);
                        n39Var2.f23185l = j39Var2;
                        n39Var2.f23186m = s39Var7;
                        n39Var2.f23187n = k39Var3;
                        n39Var2.f23188o = ck7VarM7217e;
                        n39Var2.f23192s = j2;
                        n39Var2.f23193t = z;
                        n39Var2.f23196w = 4;
                        objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var4, n39Var2);
                        if (objM9192f3 != ap1Var) {
                            j39Var4 = j39Var2;
                            s39Var4 = s39Var7;
                            k39Var7 = k39Var3;
                            objM9192f5 = objM9192f3;
                            qq7Var4 = (qq7) objM9192f5;
                            if (qq7Var4 != null) {
                                r39Var.f29941s.remove(s39Var4);
                                o39 o39Var5 = new o39(r39Var, s39Var4, nn1Var, b);
                                n39Var2.f23185l = j39Var4;
                                n39Var2.f23186m = s39Var4;
                                n39Var2.f23187n = k39Var7;
                                n39Var2.f23188o = ck7VarM7217e;
                                n39Var2.f23189p = qq7Var4;
                                n39Var2.f23192s = j2;
                                n39Var2.f23193t = z;
                                n39Var2.f23196w = 5;
                                k39Var8 = k39Var7;
                                s39Var5 = s39Var4;
                                qq7Var5 = qq7Var4;
                                objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var5, n39Var2);
                                if (objM9192f4 != ap1Var) {
                                    k39Var9 = k39Var8;
                                    objM9192f5 = objM9192f4;
                                    qq7Var6 = (qq7) objM9192f5;
                                    if (qq7Var6 != null) {
                                        if (qq7Var6 instanceof pq7) {
                                            bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                        } else {
                                            if (qq7Var6 instanceof nq7) {
                                                fr2.m3615n();
                                                return obj;
                                            }
                                            bool = null;
                                        }
                                        if (z) {
                                        }
                                        bool2 = bool;
                                        r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                        if (qq7Var5 instanceof pq7) {
                                            if (qq7Var6 instanceof nq7) {
                                                r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                            } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                if (z) {
                                                    strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                } else {
                                                    strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                }
                                                r39Var.m9190d(j39Var4, strM5641b2);
                                            } else {
                                                if (z) {
                                                    strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                } else {
                                                    strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                            }
                                        } else {
                                            if (!(qq7Var5 instanceof nq7)) {
                                                fr2.m3615n();
                                                return obj;
                                            }
                                            if (z) {
                                                uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                if (uk5Var instanceof pk5) {
                                                    pk5Var = (pk5) uk5Var;
                                                    if (pk5Var.f27406i == 403) {
                                                        z4 = true;
                                                        if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                            r39Var.f29931i.mo240b();
                                                        }
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    String strM6956q10 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                    if (bool2 != null) {
                                                        z5 = z4;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q10, z5);
                                                } else {
                                                    z4 = true;
                                                    String strM6956q11 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                    if (bool2 != null) {
                                                        z5 = z4;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q11, z5);
                                                }
                                            } else {
                                                z4 = true;
                                                String strM6956q12 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                if (bool2 != null) {
                                                    z5 = z4;
                                                } else {
                                                    z5 = false;
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q12, z5);
                                            }
                                        }
                                        r39Var.f29928f.mo240b();
                                        return dc9Var;
                                    }
                                }
                            }
                            return dc9Var;
                        }
                    }
                }
                return ap1Var;
            case 1:
                obj = null;
                j2 = n39Var2.f23192s;
                ck7Var = n39Var2.f23188o;
                k39Var2 = n39Var2.f23187n;
                s39Var2 = n39Var2.f23186m;
                j39Var2 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                qq7Var = (qq7) objM9192f5;
                if (qq7Var instanceof pq7) {
                    ck7Var.f4584i = u39.m10602a((u39) ck7Var.f4584i, ((Boolean) ((pq7) qq7Var).f27693a).booleanValue(), false, false, true, null, 20);
                    r39Var.m9200n(s39Var2, new C0020aj(ck7Var, (byte) 6));
                    s39 s39Var9 = s39Var2;
                    ck7VarM7217e = ck7Var;
                    s39Var7 = s39Var9;
                    k39Var3 = k39Var2;
                    z = ((u39) ck7VarM7217e.f4584i).f35064a;
                    if (z) {
                        C0934z5 c0934z7 = new C0934z5(r39Var, nn1Var, (byte) 15);
                        n39Var2.f23185l = j39Var2;
                        n39Var2.f23186m = s39Var7;
                        n39Var2.f23187n = k39Var3;
                        n39Var2.f23188o = ck7VarM7217e;
                        n39Var2.f23192s = j2;
                        n39Var2.f23193t = z;
                        n39Var2.f23196w = 2;
                        objM9192f = r39Var.m9192f(s39Var7, k39Var3, j2, c0934z7, n39Var2);
                        if (objM9192f != ap1Var) {
                            k39Var4 = k39Var3;
                            objM9192f5 = objM9192f;
                            qq7Var2 = (qq7) objM9192f5;
                            if (qq7Var2 instanceof pq7) {
                                if (((Boolean) ((pq7) qq7Var2).f27693a).booleanValue()) {
                                    k39Var5 = k39Var4;
                                    C0649rg c0649rg3 = new C0649rg(this, k39Var5, j39Var2, nn1Var, (byte) 19);
                                    n39Var2.f23185l = j39Var2;
                                    n39Var2.f23186m = s39Var7;
                                    n39Var2.f23187n = k39Var5;
                                    n39Var2.f23188o = ck7VarM7217e;
                                    n39Var2.f23192s = j2;
                                    n39Var2.f23193t = z;
                                    n39Var2.f23196w = 3;
                                    r39Var = this;
                                    objM9192f2 = r39Var.m9192f(s39Var7, k39Var5, j2, c0649rg3, n39Var2);
                                    if (objM9192f2 != ap1Var) {
                                        j39 j39Var10 = j39Var2;
                                        s39Var3 = s39Var7;
                                        z2 = z;
                                        j39Var3 = j39Var10;
                                        ck7 ck7Var5 = ck7VarM7217e;
                                        k39Var6 = k39Var5;
                                        objM9192f5 = objM9192f2;
                                        ck7Var2 = ck7Var5;
                                        qq7Var3 = (qq7) objM9192f5;
                                        if (qq7Var3 != null) {
                                            if (qq7Var3 instanceof nq7) {
                                                r39Var.m9191e(j39Var3, s39Var3, jd4.m5641b(mc4.f21417O3, new Object[0]), ((u39) ck7Var2.f4584i).f35067d);
                                                return dc9Var;
                                            }
                                            j39 j39Var11 = j39Var3;
                                            z = z2;
                                            s39Var7 = s39Var3;
                                            j39Var2 = j39Var11;
                                            k39Var3 = k39Var6;
                                            ck7VarM7217e = ck7Var2;
                                            p39 p39Var5 = new p39(z, r39Var, s39Var7, null);
                                            n39Var2.f23185l = j39Var2;
                                            n39Var2.f23186m = s39Var7;
                                            n39Var2.f23187n = k39Var3;
                                            n39Var2.f23188o = ck7VarM7217e;
                                            n39Var2.f23192s = j2;
                                            n39Var2.f23193t = z;
                                            n39Var2.f23196w = 4;
                                            objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var5, n39Var2);
                                            if (objM9192f3 != ap1Var) {
                                                j39Var4 = j39Var2;
                                                s39Var4 = s39Var7;
                                                k39Var7 = k39Var3;
                                                objM9192f5 = objM9192f3;
                                                qq7Var4 = (qq7) objM9192f5;
                                                if (qq7Var4 != null) {
                                                    r39Var.f29941s.remove(s39Var4);
                                                    o39 o39Var6 = new o39(r39Var, s39Var4, nn1Var, b);
                                                    n39Var2.f23185l = j39Var4;
                                                    n39Var2.f23186m = s39Var4;
                                                    n39Var2.f23187n = k39Var7;
                                                    n39Var2.f23188o = ck7VarM7217e;
                                                    n39Var2.f23189p = qq7Var4;
                                                    n39Var2.f23192s = j2;
                                                    n39Var2.f23193t = z;
                                                    n39Var2.f23196w = 5;
                                                    k39Var8 = k39Var7;
                                                    s39Var5 = s39Var4;
                                                    qq7Var5 = qq7Var4;
                                                    objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var6, n39Var2);
                                                    if (objM9192f4 != ap1Var) {
                                                        k39Var9 = k39Var8;
                                                        objM9192f5 = objM9192f4;
                                                        qq7Var6 = (qq7) objM9192f5;
                                                        if (qq7Var6 != null) {
                                                            if (qq7Var6 instanceof pq7) {
                                                                bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                                            } else {
                                                                if (qq7Var6 instanceof nq7) {
                                                                    fr2.m3615n();
                                                                    return obj;
                                                                }
                                                                bool = null;
                                                            }
                                                            if (z) {
                                                                break;
                                                            }
                                                            bool2 = bool;
                                                            r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                                            if (qq7Var5 instanceof pq7) {
                                                                if (qq7Var6 instanceof nq7) {
                                                                    r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                                                } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                                    r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                                    if (z) {
                                                                        strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                                    } else {
                                                                        strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                                    }
                                                                    r39Var.m9190d(j39Var4, strM5641b2);
                                                                } else {
                                                                    if (z) {
                                                                        strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                                    } else {
                                                                        strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                                    }
                                                                    r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                                                }
                                                            } else {
                                                                if (!(qq7Var5 instanceof nq7)) {
                                                                    fr2.m3615n();
                                                                    return obj;
                                                                }
                                                                if (z) {
                                                                    uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                                    if (uk5Var instanceof pk5) {
                                                                        pk5Var = (pk5) uk5Var;
                                                                        if (pk5Var.f27406i == 403) {
                                                                            z4 = true;
                                                                            if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                                                r39Var.f29931i.mo240b();
                                                                            }
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        String strM6956q13 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                        if (bool2 != null) {
                                                                            z5 = z4;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q13, z5);
                                                                    } else {
                                                                        z4 = true;
                                                                        String strM6956q14 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                        if (bool2 != null) {
                                                                            z5 = z4;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q14, z5);
                                                                    }
                                                                } else {
                                                                    z4 = true;
                                                                    String strM6956q15 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                                    if (bool2 != null) {
                                                                        z5 = z4;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q15, z5);
                                                                }
                                                            }
                                                            r39Var.f29928f.mo240b();
                                                            return dc9Var;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (qq7Var2 instanceof nq7) {
                                    m9191e(j39Var2, s39Var7, lq4.m6956q((uk5) ((nq7) qq7Var2).f24238a, false), ((u39) ck7VarM7217e.f4584i).f35067d);
                                    return dc9Var;
                                }
                                if (qq7Var2 != null) {
                                    fr2.m3615n();
                                    return obj;
                                }
                            }
                        }
                    } else {
                        p39 p39Var6 = new p39(z, r39Var, s39Var7, null);
                        n39Var2.f23185l = j39Var2;
                        n39Var2.f23186m = s39Var7;
                        n39Var2.f23187n = k39Var3;
                        n39Var2.f23188o = ck7VarM7217e;
                        n39Var2.f23192s = j2;
                        n39Var2.f23193t = z;
                        n39Var2.f23196w = 4;
                        objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var6, n39Var2);
                        if (objM9192f3 != ap1Var) {
                            j39Var4 = j39Var2;
                            s39Var4 = s39Var7;
                            k39Var7 = k39Var3;
                            objM9192f5 = objM9192f3;
                            qq7Var4 = (qq7) objM9192f5;
                            if (qq7Var4 != null) {
                                r39Var.f29941s.remove(s39Var4);
                                o39 o39Var7 = new o39(r39Var, s39Var4, nn1Var, b);
                                n39Var2.f23185l = j39Var4;
                                n39Var2.f23186m = s39Var4;
                                n39Var2.f23187n = k39Var7;
                                n39Var2.f23188o = ck7VarM7217e;
                                n39Var2.f23189p = qq7Var4;
                                n39Var2.f23192s = j2;
                                n39Var2.f23193t = z;
                                n39Var2.f23196w = 5;
                                k39Var8 = k39Var7;
                                s39Var5 = s39Var4;
                                qq7Var5 = qq7Var4;
                                objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var7, n39Var2);
                                if (objM9192f4 != ap1Var) {
                                    k39Var9 = k39Var8;
                                    objM9192f5 = objM9192f4;
                                    qq7Var6 = (qq7) objM9192f5;
                                    if (qq7Var6 != null) {
                                        if (qq7Var6 instanceof pq7) {
                                            bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                        } else {
                                            if (qq7Var6 instanceof nq7) {
                                                fr2.m3615n();
                                                return obj;
                                            }
                                            bool = null;
                                        }
                                        if (z) {
                                            break;
                                        }
                                        bool2 = bool;
                                        r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                        if (qq7Var5 instanceof pq7) {
                                            if (qq7Var6 instanceof nq7) {
                                                r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                            } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                if (z) {
                                                    strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                } else {
                                                    strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                }
                                                r39Var.m9190d(j39Var4, strM5641b2);
                                            } else {
                                                if (z) {
                                                    strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                } else {
                                                    strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                            }
                                        } else {
                                            if (!(qq7Var5 instanceof nq7)) {
                                                fr2.m3615n();
                                                return obj;
                                            }
                                            if (z) {
                                                uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                if (uk5Var instanceof pk5) {
                                                    pk5Var = (pk5) uk5Var;
                                                    if (pk5Var.f27406i == 403) {
                                                        z4 = true;
                                                        if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                            r39Var.f29931i.mo240b();
                                                        }
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    String strM6956q16 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                    if (bool2 != null) {
                                                        z5 = z4;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q16, z5);
                                                } else {
                                                    z4 = true;
                                                    String strM6956q17 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                    if (bool2 != null) {
                                                        z5 = z4;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q17, z5);
                                                }
                                            } else {
                                                z4 = true;
                                                String strM6956q18 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                if (bool2 != null) {
                                                    z5 = z4;
                                                } else {
                                                    z5 = false;
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q18, z5);
                                            }
                                        }
                                        r39Var.f29928f.mo240b();
                                        return dc9Var;
                                    }
                                }
                            }
                        }
                    }
                    return ap1Var;
                }
                if (qq7Var instanceof nq7) {
                    r39Var.m9191e(j39Var2, s39Var2, lq4.m6956q((uk5) ((nq7) qq7Var).f24238a, ((u39) ck7Var.f4584i).f35064a), ((u39) ck7Var.f4584i).f35067d);
                    return dc9Var;
                }
                if (qq7Var != null) {
                    fr2.m3615n();
                    return obj;
                }
                return dc9Var;
            case 2:
                obj = null;
                boolean z6 = n39Var2.f23193t;
                j2 = n39Var2.f23192s;
                ck7 ck7Var6 = n39Var2.f23188o;
                k39 k39Var11 = n39Var2.f23187n;
                s39 s39Var10 = n39Var2.f23186m;
                j39 j39Var12 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                z = z6;
                s39Var7 = s39Var10;
                j39Var2 = j39Var12;
                k39Var4 = k39Var11;
                ck7VarM7217e = ck7Var6;
                qq7Var2 = (qq7) objM9192f5;
                if (qq7Var2 instanceof pq7) {
                    if (((Boolean) ((pq7) qq7Var2).f27693a).booleanValue()) {
                        k39Var5 = k39Var4;
                        C0649rg c0649rg4 = new C0649rg(this, k39Var5, j39Var2, nn1Var, (byte) 19);
                        n39Var2.f23185l = j39Var2;
                        n39Var2.f23186m = s39Var7;
                        n39Var2.f23187n = k39Var5;
                        n39Var2.f23188o = ck7VarM7217e;
                        n39Var2.f23192s = j2;
                        n39Var2.f23193t = z;
                        n39Var2.f23196w = 3;
                        r39Var = this;
                        objM9192f2 = r39Var.m9192f(s39Var7, k39Var5, j2, c0649rg4, n39Var2);
                        if (objM9192f2 != ap1Var) {
                            j39 j39Var13 = j39Var2;
                            s39Var3 = s39Var7;
                            z2 = z;
                            j39Var3 = j39Var13;
                            ck7 ck7Var7 = ck7VarM7217e;
                            k39Var6 = k39Var5;
                            objM9192f5 = objM9192f2;
                            ck7Var2 = ck7Var7;
                            qq7Var3 = (qq7) objM9192f5;
                            if (qq7Var3 != null) {
                                if (qq7Var3 instanceof nq7) {
                                    r39Var.m9191e(j39Var3, s39Var3, jd4.m5641b(mc4.f21417O3, new Object[0]), ((u39) ck7Var2.f4584i).f35067d);
                                    return dc9Var;
                                }
                                j39 j39Var14 = j39Var3;
                                z = z2;
                                s39Var7 = s39Var3;
                                j39Var2 = j39Var14;
                                k39Var3 = k39Var6;
                                ck7VarM7217e = ck7Var2;
                                p39 p39Var7 = new p39(z, r39Var, s39Var7, null);
                                n39Var2.f23185l = j39Var2;
                                n39Var2.f23186m = s39Var7;
                                n39Var2.f23187n = k39Var3;
                                n39Var2.f23188o = ck7VarM7217e;
                                n39Var2.f23192s = j2;
                                n39Var2.f23193t = z;
                                n39Var2.f23196w = 4;
                                objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var7, n39Var2);
                                if (objM9192f3 != ap1Var) {
                                    j39Var4 = j39Var2;
                                    s39Var4 = s39Var7;
                                    k39Var7 = k39Var3;
                                    objM9192f5 = objM9192f3;
                                    qq7Var4 = (qq7) objM9192f5;
                                    if (qq7Var4 != null) {
                                        r39Var.f29941s.remove(s39Var4);
                                        o39 o39Var8 = new o39(r39Var, s39Var4, nn1Var, b);
                                        n39Var2.f23185l = j39Var4;
                                        n39Var2.f23186m = s39Var4;
                                        n39Var2.f23187n = k39Var7;
                                        n39Var2.f23188o = ck7VarM7217e;
                                        n39Var2.f23189p = qq7Var4;
                                        n39Var2.f23192s = j2;
                                        n39Var2.f23193t = z;
                                        n39Var2.f23196w = 5;
                                        k39Var8 = k39Var7;
                                        s39Var5 = s39Var4;
                                        qq7Var5 = qq7Var4;
                                        objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var8, n39Var2);
                                        if (objM9192f4 != ap1Var) {
                                            k39Var9 = k39Var8;
                                            objM9192f5 = objM9192f4;
                                            qq7Var6 = (qq7) objM9192f5;
                                            if (qq7Var6 != null) {
                                                if (qq7Var6 instanceof pq7) {
                                                    bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                                } else {
                                                    if (qq7Var6 instanceof nq7) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                    bool = null;
                                                }
                                                if (z) {
                                                    break;
                                                }
                                                bool2 = bool;
                                                r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                                if (qq7Var5 instanceof pq7) {
                                                    if (qq7Var6 instanceof nq7) {
                                                        r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                                    } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                                        r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                                        if (z) {
                                                            strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                                        } else {
                                                            strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                                        }
                                                        r39Var.m9190d(j39Var4, strM5641b2);
                                                    } else {
                                                        if (z) {
                                                            strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                                        } else {
                                                            strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                                        }
                                                        r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                                    }
                                                } else {
                                                    if (!(qq7Var5 instanceof nq7)) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                    if (z) {
                                                        uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                                        if (uk5Var instanceof pk5) {
                                                            pk5Var = (pk5) uk5Var;
                                                            if (pk5Var.f27406i == 403) {
                                                                z4 = true;
                                                                if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                                    r39Var.f29931i.mo240b();
                                                                }
                                                            } else {
                                                                z4 = true;
                                                            }
                                                            String strM6956q19 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                            if (bool2 != null) {
                                                                z5 = z4;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q19, z5);
                                                        } else {
                                                            z4 = true;
                                                            String strM6956q110 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                            if (bool2 != null) {
                                                                z5 = z4;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q110, z5);
                                                        }
                                                    } else {
                                                        z4 = true;
                                                        String strM6956q111 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                        if (bool2 != null) {
                                                            z5 = z4;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q111, z5);
                                                    }
                                                }
                                                r39Var.f29928f.mo240b();
                                                return dc9Var;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return ap1Var;
                    }
                } else {
                    if (qq7Var2 instanceof nq7) {
                        m9191e(j39Var2, s39Var7, lq4.m6956q((uk5) ((nq7) qq7Var2).f24238a, false), ((u39) ck7VarM7217e.f4584i).f35067d);
                        return dc9Var;
                    }
                    if (qq7Var2 != null) {
                        fr2.m3615n();
                        return obj;
                    }
                }
                return dc9Var;
            case 3:
                obj = null;
                z2 = n39Var2.f23193t;
                j2 = n39Var2.f23192s;
                ck7Var2 = n39Var2.f23188o;
                k39Var6 = n39Var2.f23187n;
                s39Var3 = n39Var2.f23186m;
                j39Var3 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                qq7Var3 = (qq7) objM9192f5;
                if (qq7Var3 != null) {
                    if (qq7Var3 instanceof nq7) {
                        r39Var.m9191e(j39Var3, s39Var3, jd4.m5641b(mc4.f21417O3, new Object[0]), ((u39) ck7Var2.f4584i).f35067d);
                        return dc9Var;
                    }
                    j39 j39Var15 = j39Var3;
                    z = z2;
                    s39Var7 = s39Var3;
                    j39Var2 = j39Var15;
                    k39Var3 = k39Var6;
                    ck7VarM7217e = ck7Var2;
                    p39 p39Var8 = new p39(z, r39Var, s39Var7, null);
                    n39Var2.f23185l = j39Var2;
                    n39Var2.f23186m = s39Var7;
                    n39Var2.f23187n = k39Var3;
                    n39Var2.f23188o = ck7VarM7217e;
                    n39Var2.f23192s = j2;
                    n39Var2.f23193t = z;
                    n39Var2.f23196w = 4;
                    objM9192f3 = r39Var.m9192f(s39Var7, k39Var3, j2, p39Var8, n39Var2);
                    if (objM9192f3 != ap1Var) {
                        j39Var4 = j39Var2;
                        s39Var4 = s39Var7;
                        k39Var7 = k39Var3;
                        objM9192f5 = objM9192f3;
                        qq7Var4 = (qq7) objM9192f5;
                        if (qq7Var4 != null) {
                            r39Var.f29941s.remove(s39Var4);
                            o39 o39Var9 = new o39(r39Var, s39Var4, nn1Var, b);
                            n39Var2.f23185l = j39Var4;
                            n39Var2.f23186m = s39Var4;
                            n39Var2.f23187n = k39Var7;
                            n39Var2.f23188o = ck7VarM7217e;
                            n39Var2.f23189p = qq7Var4;
                            n39Var2.f23192s = j2;
                            n39Var2.f23193t = z;
                            n39Var2.f23196w = 5;
                            k39Var8 = k39Var7;
                            s39Var5 = s39Var4;
                            qq7Var5 = qq7Var4;
                            objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var9, n39Var2);
                            if (objM9192f4 != ap1Var) {
                                k39Var9 = k39Var8;
                                objM9192f5 = objM9192f4;
                                qq7Var6 = (qq7) objM9192f5;
                                if (qq7Var6 != null) {
                                    if (qq7Var6 instanceof pq7) {
                                        bool = (Boolean) ((pq7) qq7Var6).f27693a;
                                    } else {
                                        if (qq7Var6 instanceof nq7) {
                                            fr2.m3615n();
                                            return obj;
                                        }
                                        bool = null;
                                    }
                                    if (z) {
                                        break;
                                    }
                                    bool2 = bool;
                                    r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                                    if (qq7Var5 instanceof pq7) {
                                        if (qq7Var6 instanceof nq7) {
                                            r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                        } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                            r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                            if (z) {
                                                strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                            } else {
                                                strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                            }
                                            r39Var.m9190d(j39Var4, strM5641b2);
                                        } else {
                                            if (z) {
                                                strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                            } else {
                                                strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                            }
                                            r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                        }
                                    } else {
                                        if (!(qq7Var5 instanceof nq7)) {
                                            fr2.m3615n();
                                            return obj;
                                        }
                                        if (z) {
                                            uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                            if (uk5Var instanceof pk5) {
                                                pk5Var = (pk5) uk5Var;
                                                if (pk5Var.f27406i == 403) {
                                                    z4 = true;
                                                    if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                        r39Var.f29931i.mo240b();
                                                    }
                                                } else {
                                                    z4 = true;
                                                }
                                                String strM6956q112 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                if (bool2 != null) {
                                                    z5 = z4;
                                                } else {
                                                    z5 = false;
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q112, z5);
                                            } else {
                                                z4 = true;
                                                String strM6956q113 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                                if (bool2 != null) {
                                                    z5 = z4;
                                                } else {
                                                    z5 = false;
                                                }
                                                r39Var.m9191e(j39Var4, s39Var5, strM6956q113, z5);
                                            }
                                        } else {
                                            z4 = true;
                                            String strM6956q114 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                            if (bool2 != null) {
                                                z5 = z4;
                                            } else {
                                                z5 = false;
                                            }
                                            r39Var.m9191e(j39Var4, s39Var5, strM6956q114, z5);
                                        }
                                    }
                                    r39Var.f29928f.mo240b();
                                    return dc9Var;
                                }
                            }
                        }
                    }
                    return ap1Var;
                }
                return dc9Var;
            case 4:
                obj = null;
                boolean z7 = n39Var2.f23193t;
                j2 = n39Var2.f23192s;
                ck7 ck7Var8 = n39Var2.f23188o;
                k39 k39Var12 = n39Var2.f23187n;
                s39Var4 = n39Var2.f23186m;
                j39 j39Var16 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                j39Var4 = j39Var16;
                z = z7;
                k39Var7 = k39Var12;
                ck7VarM7217e = ck7Var8;
                qq7Var4 = (qq7) objM9192f5;
                if (qq7Var4 != null) {
                    r39Var.f29941s.remove(s39Var4);
                    o39 o39Var10 = new o39(r39Var, s39Var4, nn1Var, b);
                    n39Var2.f23185l = j39Var4;
                    n39Var2.f23186m = s39Var4;
                    n39Var2.f23187n = k39Var7;
                    n39Var2.f23188o = ck7VarM7217e;
                    n39Var2.f23189p = qq7Var4;
                    n39Var2.f23192s = j2;
                    n39Var2.f23193t = z;
                    n39Var2.f23196w = 5;
                    k39Var8 = k39Var7;
                    s39Var5 = s39Var4;
                    qq7Var5 = qq7Var4;
                    objM9192f4 = r39Var.m9192f(s39Var5, k39Var8, j2, o39Var10, n39Var2);
                    if (objM9192f4 != ap1Var) {
                        k39Var9 = k39Var8;
                        objM9192f5 = objM9192f4;
                        qq7Var6 = (qq7) objM9192f5;
                        if (qq7Var6 != null) {
                            if (qq7Var6 instanceof pq7) {
                                bool = (Boolean) ((pq7) qq7Var6).f27693a;
                            } else {
                                if (qq7Var6 instanceof nq7) {
                                    fr2.m3615n();
                                    return obj;
                                }
                                bool = null;
                            }
                            if (z) {
                                break;
                            }
                            bool2 = bool;
                            r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                            if (qq7Var5 instanceof pq7) {
                                if (qq7Var6 instanceof nq7) {
                                    r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                                } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                                    r39Var.m9200n(s39Var5, new nw8((byte) 22));
                                    if (z) {
                                        strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                                    } else {
                                        strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                                    }
                                    r39Var.m9190d(j39Var4, strM5641b2);
                                } else {
                                    if (z) {
                                        strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                                    } else {
                                        strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                                    }
                                    r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                                }
                            } else {
                                if (!(qq7Var5 instanceof nq7)) {
                                    fr2.m3615n();
                                    return obj;
                                }
                                if (z) {
                                    uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                                    if (uk5Var instanceof pk5) {
                                        pk5Var = (pk5) uk5Var;
                                        if (pk5Var.f27406i == 403) {
                                            z4 = true;
                                            if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                                r39Var.f29931i.mo240b();
                                            }
                                        } else {
                                            z4 = true;
                                        }
                                        String strM6956q115 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                        if (bool2 != null) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q115, z5);
                                    } else {
                                        z4 = true;
                                        String strM6956q116 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                        if (bool2 != null) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        r39Var.m9191e(j39Var4, s39Var5, strM6956q116, z5);
                                    }
                                } else {
                                    z4 = true;
                                    String strM6956q117 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                    if (bool2 != null) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    r39Var.m9191e(j39Var4, s39Var5, strM6956q117, z5);
                                }
                            }
                            r39Var.f29928f.mo240b();
                            return dc9Var;
                        }
                    }
                    return ap1Var;
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z8 = n39Var2.f23193t;
                j2 = n39Var2.f23192s;
                qq7 qq7Var9 = n39Var2.f23189p;
                ck7 ck7Var9 = n39Var2.f23188o;
                obj = null;
                k39 k39Var13 = n39Var2.f23187n;
                s39 s39Var11 = n39Var2.f23186m;
                j39 j39Var17 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                z = z8;
                s39Var5 = s39Var11;
                ck7VarM7217e = ck7Var9;
                j39Var4 = j39Var17;
                qq7Var5 = qq7Var9;
                k39Var9 = k39Var13;
                qq7Var6 = (qq7) objM9192f5;
                if (qq7Var6 != null) {
                    if (qq7Var6 instanceof pq7) {
                        bool = (Boolean) ((pq7) qq7Var6).f27693a;
                    } else {
                        if (qq7Var6 instanceof nq7) {
                            fr2.m3615n();
                            return obj;
                        }
                        bool = null;
                    }
                    if (z) {
                        break;
                    }
                    bool2 = bool;
                    r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                    if (qq7Var5 instanceof pq7) {
                        if (qq7Var6 instanceof nq7) {
                            r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                        } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                            r39Var.m9200n(s39Var5, new nw8((byte) 22));
                            if (z) {
                                strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                            } else {
                                strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                            }
                            r39Var.m9190d(j39Var4, strM5641b2);
                        } else {
                            if (z) {
                                strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                            } else {
                                strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                            }
                            r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                        }
                    } else {
                        if (!(qq7Var5 instanceof nq7)) {
                            fr2.m3615n();
                            return obj;
                        }
                        if (z) {
                            uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                            if (uk5Var instanceof pk5) {
                                pk5Var = (pk5) uk5Var;
                                if (pk5Var.f27406i == 403) {
                                    z4 = true;
                                    if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                        r39Var.f29931i.mo240b();
                                    }
                                } else {
                                    z4 = true;
                                }
                                String strM6956q118 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                if (bool2 != null) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                r39Var.m9191e(j39Var4, s39Var5, strM6956q118, z5);
                            } else {
                                z4 = true;
                                String strM6956q119 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                if (bool2 != null) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                r39Var.m9191e(j39Var4, s39Var5, strM6956q119, z5);
                            }
                        } else {
                            z4 = true;
                            String strM6956q1110 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                            if (bool2 != null) {
                                z5 = z4;
                            } else {
                                z5 = false;
                            }
                            r39Var.m9191e(j39Var4, s39Var5, strM6956q1110, z5);
                        }
                    }
                    r39Var.f29928f.mo240b();
                    return dc9Var;
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                z3 = n39Var2.f23193t;
                bool3 = n39Var2.f23191r;
                qq7Var8 = n39Var2.f23190q;
                qq7Var7 = n39Var2.f23189p;
                ck7VarM7217e = n39Var2.f23188o;
                s39Var6 = n39Var2.f23186m;
                j39Var5 = n39Var2.f23185l;
                yy4.m12769w(objM9192f5);
                obj = null;
                if (((qq7) objM9192f5) != null) {
                    z = z3;
                    bool2 = bool3;
                    qq7Var6 = qq7Var8;
                    j39Var4 = j39Var5;
                    s39Var5 = s39Var6;
                    qq7Var5 = qq7Var7;
                    r39Var.m9200n(s39Var5, new xw7((Object) bool2, (Object) ck7VarM7217e, (byte) 16));
                    if (qq7Var5 instanceof pq7) {
                        if (qq7Var6 instanceof nq7) {
                            r39Var.m9191e(j39Var4, s39Var5, lq4.m6956q((uk5) ((nq7) qq7Var6).f24238a, z), false);
                        } else if (z14.m12812k(bool2, Boolean.valueOf(!z))) {
                            r39Var.m9200n(s39Var5, new nw8((byte) 22));
                            if (z) {
                                strM5641b2 = jd4.m5641b(mc4.f21881sa, new Object[0]);
                            } else {
                                strM5641b2 = jd4.m5641b(mc4.f21523V4, new Object[0]);
                            }
                            r39Var.m9190d(j39Var4, strM5641b2);
                        } else {
                            if (z) {
                                strM5641b = jd4.m5641b(mc4.f21874s3, new Object[0]);
                            } else {
                                strM5641b = jd4.m5641b(mc4.f21437P8, new Object[0]);
                            }
                            r39Var.m9191e(j39Var4, s39Var5, strM5641b, true);
                        }
                    } else {
                        if (!(qq7Var5 instanceof nq7)) {
                            fr2.m3615n();
                            return obj;
                        }
                        if (z) {
                            uk5Var = (uk5) ((nq7) qq7Var5).f24238a;
                            if (uk5Var instanceof pk5) {
                                pk5Var = (pk5) uk5Var;
                                if (pk5Var.f27406i == 403) {
                                    z4 = true;
                                    if (ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) {
                                        r39Var.f29931i.mo240b();
                                    }
                                } else {
                                    z4 = true;
                                }
                                String strM6956q1111 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                if (bool2 != null) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                r39Var.m9191e(j39Var4, s39Var5, strM6956q1111, z5);
                            } else {
                                z4 = true;
                                String strM6956q1112 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                                if (bool2 != null) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                r39Var.m9191e(j39Var4, s39Var5, strM6956q1112, z5);
                            }
                        } else {
                            z4 = true;
                            String strM6956q1113 = lq4.m6956q((uk5) ((nq7) qq7Var5).f24238a, z);
                            if (bool2 != null) {
                                z5 = z4;
                            } else {
                                z5 = false;
                            }
                            r39Var.m9191e(j39Var4, s39Var5, strM6956q1113, z5);
                        }
                    }
                    r39Var.f29928f.mo240b();
                    return dc9Var;
                }
                return dc9Var;
            default:
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final s39 m9194h(j39 j39Var) {
        m9199m();
        if (!this.f29945w) {
            t07 t07Var = this.f29944v.f17238a;
            String str = t07Var != null ? t07Var.f33184a : null;
            if (str != null && !nl8.m7654p0(str)) {
                s39 s39VarM6950j = lq4.m6950j(j39Var);
                if (!nl8.m7654p0(s39VarM6950j.f31527b)) {
                    this.f29939q.put(s39VarM6950j, j39Var);
                    return s39VarM6950j;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m9195i(String str) {
        s87 s87Var = new s87(str, (byte) 10);
        g00 g00Var = this.f29942t;
        xb1.m12022B0(g00Var, s87Var);
        p34 p34Var = (p34) this.f29943u.remove(str);
        if (p34Var != null) {
            p34Var.mo895i(null);
        }
        this.f29937o.m7180l(g00Var.m3878h());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9196j(k39 k39Var) {
        return !this.f29945w && this.f29933k.mo892g() && k39Var.f17238a != null && z14.m12812k(this.f29944v, k39Var) && m9188b().equals(k39Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m9197k(s39 s39Var) {
        if (this.f29945w || this.f29940r.containsKey(s39Var)) {
            return;
        }
        m9198l(s39Var, false, new qv8(this, s39Var, null, (byte) 1));
    }

    /* JADX INFO: renamed from: l */
    public final void m9198l(s39 s39Var, boolean z, n83 n83Var) {
        k39 k39Var = this.f29944v;
        long j = 1 + this.f29946x;
        this.f29946x = j;
        xf8 xf8VarM2776G = e65.m2776G(this.f29934l, null, cp1.f4895j, new C0455m8((Object) this, (Object) s39Var, (Object) k39Var, j, (Object) n83Var, (nn1) null, (byte) 10), 1);
        this.f29940r.put(s39Var, new l39(j, z, xf8VarM2776G));
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: m */
    public final void m9199m() {
        k39 k39VarM9188b = m9188b();
        if (z14.m12812k(this.f29944v, k39VarM9188b)) {
            return;
        }
        this.f29944v = k39VarM9188b;
        m9189c();
    }

    /* JADX INFO: renamed from: n */
    public final void m9200n(s39 s39Var, y73 y73Var) {
        Map mapSingletonMap;
        mg8 mg8Var = this.f29935m;
        Map map = (Map) mg8Var.getValue();
        u39 u39Var = (u39) ((Map) mg8Var.getValue()).get(s39Var);
        if (u39Var == null) {
            u39Var = new u39();
        }
        Object objMo37c = y73Var.mo37c(u39Var);
        map.getClass();
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(s39Var, objMo37c);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(s39Var, objMo37c);
            mapSingletonMap = linkedHashMap;
        }
        mg8Var.m7181m(null, mapSingletonMap);
    }
}
