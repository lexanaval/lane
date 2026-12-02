package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bj6 {

    /* JADX INFO: renamed from: A */
    public long f2729A;

    /* JADX INFO: renamed from: B */
    public long f2730B;

    /* JADX INFO: renamed from: C */
    public long f2731C;

    /* JADX INFO: renamed from: D */
    public long f2732D;

    /* JADX INFO: renamed from: E */
    public xf8 f2733E;

    /* JADX INFO: renamed from: F */
    public xf8 f2734F;

    /* JADX INFO: renamed from: G */
    public xf8 f2735G;

    /* JADX INFO: renamed from: H */
    public boolean f2736H;

    /* JADX INFO: renamed from: a */
    public final d54 f2737a;

    /* JADX INFO: renamed from: b */
    public final v22 f2738b;

    /* JADX INFO: renamed from: c */
    public final d54 f2739c;

    /* JADX INFO: renamed from: d */
    public final ts7 f2740d;

    /* JADX INFO: renamed from: e */
    public final se7 f2741e;

    /* JADX INFO: renamed from: f */
    public final g84 f2742f;

    /* JADX INFO: renamed from: g */
    public final w73 f2743g;

    /* JADX INFO: renamed from: h */
    public final w73 f2744h;

    /* JADX INFO: renamed from: i */
    public final y73 f2745i;

    /* JADX INFO: renamed from: j */
    public final w73 f2746j;

    /* JADX INFO: renamed from: k */
    public final m83 f2747k;

    /* JADX INFO: renamed from: l */
    public final w73 f2748l;

    /* JADX INFO: renamed from: m */
    public final qo1 f2749m;

    /* JADX INFO: renamed from: n */
    public final co8 f2750n;

    /* JADX INFO: renamed from: o */
    public final q41 f2751o;

    /* JADX INFO: renamed from: p */
    public final mg8 f2752p;

    /* JADX INFO: renamed from: q */
    public final se7 f2753q;

    /* JADX INFO: renamed from: r */
    public final mg8 f2754r;

    /* JADX INFO: renamed from: s */
    public final se7 f2755s;

    /* JADX INFO: renamed from: t */
    public final xf5 f2756t;

    /* JADX INFO: renamed from: u */
    public final LinkedHashMap f2757u;

    /* JADX INFO: renamed from: v */
    public final LinkedHashSet f2758v;

    /* JADX INFO: renamed from: w */
    public final LinkedHashMap f2759w;

    /* JADX INFO: renamed from: x */
    public ni6 f2760x;

    /* JADX INFO: renamed from: y */
    public boolean f2761y;

    /* JADX INFO: renamed from: z */
    public boolean f2762z;

    public bj6(d54 d54Var, v22 v22Var, d54 d54Var2, ts7 ts7Var, zo1 zo1Var, se7 se7Var, g84 g84Var, f84 f84Var, w52 w52Var, vi3 vi3Var, u84 u84Var, f84 f84Var2) {
        C0589pv c0589pv = new C0589pv((byte) 3, vb5.m10982b());
        this.f2737a = d54Var;
        this.f2738b = v22Var;
        this.f2739c = d54Var2;
        this.f2740d = ts7Var;
        this.f2741e = se7Var;
        this.f2742f = g84Var;
        this.f2743g = c0589pv;
        this.f2744h = f84Var;
        this.f2745i = w52Var;
        this.f2746j = vi3Var;
        this.f2747k = u84Var;
        this.f2748l = f84Var2;
        qo1 qo1VarMo672f = zo1Var.mo672f();
        ko3 ko3Var = ko3.f18367w;
        this.f2749m = qo1VarMo672f.mo87A(ko3Var);
        co8 co8Var = new co8((p34) zo1Var.mo672f().mo89O(ko3Var));
        this.f2750n = co8Var;
        q41 q41VarM5358e = iz1.m5358e(zo1Var.mo672f().mo88J(co8Var));
        this.f2751o = q41VarM5358e;
        mg8 mg8VarM51e = a25.m51e(new uj6(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262143));
        this.f2752p = mg8VarM51e;
        this.f2753q = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(wn2.f38991i);
        this.f2754r = mg8VarM51e2;
        this.f2755s = ni0.m7572t(mg8VarM51e2);
        this.f2756t = new xf5();
        this.f2757u = new LinkedHashMap();
        this.f2758v = new LinkedHashSet();
        this.f2759w = new LinkedHashMap();
        this.f2760x = m1194c();
        e65.m2776G(q41VarM5358e, null, cp1.f4897l, new w05(this, 0 == true ? 1 : 0, (byte) 8), 1);
    }

    /* JADX INFO: renamed from: g */
    public static LinkedHashSet m1189g(uj6 uj6Var, hj6 hj6Var) {
        List list = uj6Var.f35782c;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(lq4.m6950j((j39) it.next()));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s39 s39Var = (s39) obj;
            if (hj6Var == hj6.f12914i || uj6Var.f35784e.contains(s39Var)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final Object m1190q(bj6 bj6Var, ni6 ni6Var, ck7 ck7Var, long j, j39 j39Var, pn1 pn1Var) {
        wi6 wi6Var;
        bj6 bj6Var2;
        ck7 ck7Var2;
        if (pn1Var instanceof wi6) {
            wi6Var = (wi6) pn1Var;
            int i = wi6Var.f38817q;
            if ((i & Integer.MIN_VALUE) != 0) {
                wi6Var.f38817q = i - Integer.MIN_VALUE;
            } else {
                wi6Var = new wi6(pn1Var);
            }
        } else {
            wi6Var = new wi6(pn1Var);
        }
        Object objM1202l = wi6Var.f38816p;
        int i2 = wi6Var.f38817q;
        if (i2 == 0) {
            yy4.m12769w(objM1202l);
            C0649rg c0649rg = new C0649rg(bj6Var, j39Var, ck7Var, null, (byte) 13);
            wi6Var.f38812l = bj6Var;
            wi6Var.f38813m = ni6Var;
            wi6Var.f38814n = ck7Var;
            wi6Var.f38815o = j;
            wi6Var.f38817q = 1;
            objM1202l = bj6Var.m1202l(ni6Var, c0649rg, wi6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM1202l == ap1Var) {
                return ap1Var;
            }
            bj6Var2 = bj6Var;
            ck7Var2 = ck7Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = wi6Var.f38815o;
            ck7Var2 = wi6Var.f38814n;
            ni6Var = wi6Var.f38813m;
            bj6Var2 = wi6Var.f38812l;
            yy4.m12769w(objM1202l);
        }
        qq7 qq7Var = (qq7) objM1202l;
        ck7Var2.f4584i = "";
        return Boolean.valueOf(qq7Var != null && bj6Var2.m1193b(ni6Var, j));
    }

    /* JADX INFO: renamed from: u */
    public static qq7 m1191u(qq7 qq7Var, jk4 jk4Var) {
        if (qq7Var instanceof pq7) {
            return new pq7(new rj6(jk4Var, (List) ((pq7) qq7Var).f27693a));
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1192a(ni6 ni6Var) {
        m1208s();
        return !this.f2762z && this.f2750n.mo892g() && ni6Var.f23882a != null && z14.m12812k(this.f2760x, ni6Var) && m1194c().equals(ni6Var);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1193b(ni6 ni6Var, long j) {
        return m1192a(ni6Var) && j == this.f2731C && this.f2735G != null;
    }

    /* JADX INFO: renamed from: c */
    public final ni6 m1194c() {
        long jLongValue = ((Number) this.f2742f.mo240b()).longValue();
        t07 t07Var = (t07) this.f2741e.f32186i.getValue();
        if (t07Var == null || t07Var.f33185b != jLongValue) {
            t07Var = null;
        }
        return new ni6(jLongValue, t07Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m1195d() {
        int i = 0;
        this.f2736H = false;
        this.f2729A++;
        this.f2730B++;
        this.f2731C++;
        ArrayList arrayListM9055G = r00.m9055G(new p34[]{this.f2733E, this.f2734F, this.f2735G});
        this.f2733E = null;
        this.f2734F = null;
        this.f2735G = null;
        this.f2761y = false;
        this.f2757u.clear();
        this.f2758v.clear();
        this.f2759w.clear();
        uj6 uj6Var = new uj6(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262143);
        mg8 mg8Var = this.f2752p;
        mg8Var.getClass();
        mg8Var.m7181m(null, uj6Var);
        mg8 mg8Var2 = this.f2754r;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, wn2.f38991i);
        int size = arrayListM9055G.size();
        while (i < size) {
            Object obj = arrayListM9055G.get(i);
            i++;
            ((p34) obj).mo895i(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1196e(s39 s39Var, boolean z) {
        mg8 mg8Var = this.f2752p;
        uj6 uj6Var = (uj6) mg8Var.getValue();
        int i = uj6Var.f35787h + 1;
        Set set = uj6Var.f35784e;
        mg8Var.m7181m(null, uj6.m10725a(uj6Var, false, null, null, null, z ? i15.m4849s(set, s39Var) : i15.m4845o(set, s39Var), false, i, 0, null, 0L, 0L, 0L, null, false, null, null, 258415));
        m1203m();
    }

    /* JADX INFO: renamed from: f */
    public final eb2 m1197f(fj6 fj6Var) {
        jk4 jk4Var = fj6Var.f9515a;
        List list = fj6Var.f9516b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (z14.m12812k(this.f2759w.get(lq4.m6950j((j39) obj)), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return new eb2(jk4Var, list, arrayList, fj6Var.f9517c, fj6Var.f9518d);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:13:0x002e, B:31:0x007e, B:33:0x008e, B:34:0x009a, B:36:0x00a0, B:38:0x00ab, B:40:0x00b9, B:41:0x00bd, B:43:0x00c3, B:44:0x00d7, B:45:0x00da), top: B:54:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0 A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:13:0x002e, B:31:0x007e, B:33:0x008e, B:34:0x009a, B:36:0x00a0, B:38:0x00ab, B:40:0x00b9, B:41:0x00bd, B:43:0x00c3, B:44:0x00d7, B:45:0x00da), top: B:54:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[Catch: all -> 0x00e2, LOOP:1: B:42:0x00c1->B:43:0x00c3, LOOP_END, TryCatch #0 {all -> 0x00e2, blocks: (B:13:0x002e, B:31:0x007e, B:33:0x008e, B:34:0x009a, B:36:0x00a0, B:38:0x00ab, B:40:0x00b9, B:41:0x00bd, B:43:0x00c3, B:44:0x00d7, B:45:0x00da), top: B:54:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: h */
    public final Object m1198h(ni6 ni6Var, pn1 pn1Var) throws Throwable {
        oi6 oi6Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        ni6 ni6Var2;
        List list;
        ArrayList arrayList;
        int size;
        fj6 fj6Var;
        LinkedHashMap linkedHashMap = this.f2757u;
        if (pn1Var instanceof oi6) {
            oi6Var = (oi6) pn1Var;
            int i = oi6Var.f25505p;
            if ((i & Integer.MIN_VALUE) != 0) {
                oi6Var.f25505p = i - Integer.MIN_VALUE;
            } else {
                oi6Var = new oi6(this, pn1Var);
            }
        } else {
            oi6Var = new oi6(this, pn1Var);
        }
        Object obj = oi6Var.f25503n;
        int i2 = oi6Var.f25505p;
        boolean z = false;
        int i3 = 0;
        z = false;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                oi6Var.f25501l = ni6Var;
                xf5Var = this.f2756t;
                oi6Var.f25502m = xf5Var;
                oi6Var.f25505p = 1;
                if (xf5Var.mo11012f(oi6Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = oi6Var.f25502m;
                ni6Var2 = oi6Var.f25501l;
                try {
                    yy4.m12769w(obj);
                    list = (List) obj;
                    qo1 qo1Var = oi6Var.f27540j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (m1192a(ni6Var2)) {
                        linkedHashMap.clear();
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            fj6Var = (fj6) obj2;
                            if (fj6Var.f9517c == null || !this.f2758v.contains(cr4.m2084u(fj6Var.f9515a, null))) {
                                arrayList.add(obj2);
                            }
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj3 = arrayList.get(i3);
                            i3++;
                            fj6 fj6Var2 = (fj6) obj3;
                            linkedHashMap.put(cr4.m2084u(fj6Var2.f9515a, fj6Var2.f9517c), fj6Var2);
                        }
                        this.f2761y = true;
                        z = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    xf5Var2.mo11013g(null);
                    return boolValueOf;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = oi6Var.f25502m;
            ni6 ni6Var3 = oi6Var.f25501l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            ni6Var = ni6Var3;
            if (m1192a(ni6Var)) {
                if (!this.f2761y) {
                    ts7 ts7Var = this.f2740d;
                    t07 t07Var = ni6Var.f23882a;
                    t07Var.getClass();
                    String str = t07Var.f33186c;
                    oi6Var.f25501l = ni6Var;
                    oi6Var.f25502m = xf5Var;
                    oi6Var.f25505p = 2;
                    Serializable serializableM10362b = ts7Var.m10362b(str, oi6Var);
                    if (serializableM10362b != ap1Var) {
                        ni6Var2 = ni6Var;
                        xf5Var2 = xf5Var;
                        obj = serializableM10362b;
                        list = (List) obj;
                        qo1 qo1Var2 = oi6Var.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (m1192a(ni6Var2)) {
                            linkedHashMap.clear();
                            arrayList = new ArrayList();
                            while (r12.hasNext()) {
                                fj6Var = (fj6) obj2;
                                if (fj6Var.f9517c == null) {
                                }
                                arrayList.add(obj2);
                            }
                            size = arrayList.size();
                            while (i3 < size) {
                                Object obj4 = arrayList.get(i3);
                                i3++;
                                fj6 fj6Var3 = (fj6) obj4;
                                linkedHashMap.put(cr4.m2084u(fj6Var3.f9515a, fj6Var3.f9517c), fj6Var3);
                            }
                            this.f2761y = true;
                        }
                    }
                    return ap1Var;
                }
                xf5Var2 = xf5Var;
                z = true;
            } else {
                xf5Var2 = xf5Var;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z);
            xf5Var2.mo11013g(null);
            return boolValueOf2;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1199i(String str) {
        mg8 mg8Var = this.f2752p;
        mg8Var.m7181m(null, uj6.m10725a((uj6) mg8Var.getValue(), false, null, null, null, null, false, 0, 0, null, 0L, 0L, 0L, str, false, null, null, 253951));
    }

    /* JADX INFO: renamed from: j */
    public final void m1200j(ni6 ni6Var, long j, xf8 xf8Var) {
        if (m1193b(ni6Var, j) && this.f2735G == xf8Var) {
            this.f2735G = null;
            mg8 mg8Var = this.f2752p;
            mg8Var.m7181m(null, uj6.m10725a((uj6) mg8Var.getValue(), false, null, null, null, null, false, 0, 0, null, 0L, 0L, 0L, null, false, null, null, 254399));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1201k() {
        e65.m2776G(this.f2751o, null, null, new C0794vd(this, null, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m1202l(ni6 ni6Var, y73 y73Var, pn1 pn1Var) {
        pi6 pi6Var;
        Object nq7Var;
        if (pn1Var instanceof pi6) {
            pi6Var = (pi6) pn1Var;
            int i = pi6Var.f27351o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pi6Var.f27351o = i - Integer.MIN_VALUE;
            } else {
                pi6Var = new pi6(this, pn1Var);
            }
        } else {
            pi6Var = new pi6(this, pn1Var);
        }
        qo1 qo1Var = pi6Var.f27540j;
        Object objMo37c = pi6Var.f27349m;
        int i2 = pi6Var.f27351o;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!m1192a(ni6Var)) {
                    return null;
                }
                pi6Var.f27348l = ni6Var;
                pi6Var.f27351o = 1;
                objMo37c = y73Var.mo37c(pi6Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ni6Var = pi6Var.f27348l;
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
        if (m1192a(ni6Var)) {
            return nq7Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m1203m() {
        Collection collectionValues = this.f2757u.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            fj6 fj6Var = (fj6) obj;
            if (fj6Var.f9517c == null) {
                if (!this.f2758v.contains(cr4.m2084u(fj6Var.f9515a, null))) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            fj6 fj6Var2 = (fj6) obj2;
            fj6Var2.getClass();
            arrayList2.add(m1197f(fj6Var2));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (((eb2) obj3).f7413c.size() > 0) {
                arrayList3.add(obj3);
            }
        }
        mg8 mg8Var = this.f2754r;
        if (arrayList3.equals(mg8Var.getValue())) {
            return;
        }
        mg8Var.m7181m(null, arrayList3);
        this.f2748l.mo240b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m1204n(boolean z, y73 y73Var, pn1 pn1Var) {
        si6 si6Var;
        ni6 ni6Var;
        Object next;
        fj6 fj6Var;
        ni6 ni6Var2;
        eb2 eb2VarM1197f;
        if (pn1Var instanceof si6) {
            si6Var = (si6) pn1Var;
            int i = si6Var.f32378r;
            if ((i & Integer.MIN_VALUE) != 0) {
                si6Var.f32378r = i - Integer.MIN_VALUE;
            } else {
                si6Var = new si6(this, pn1Var);
            }
        } else {
            si6Var = new si6(this, pn1Var);
        }
        Object objM1209t = si6Var.f32376p;
        int i2 = si6Var.f32378r;
        LinkedHashSet linkedHashSet = this.f2758v;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM1209t);
                m1208s();
                ni6 ni6Var3 = this.f2760x;
                if (m1192a(ni6Var3)) {
                    si6Var.f32373m = y73Var;
                    si6Var.f32374n = ni6Var3;
                    si6Var.f32372l = z;
                    si6Var.f32378r = 1;
                    Object objM1198h = m1198h(ni6Var3, si6Var);
                    if (objM1198h != obj) {
                        ni6Var = ni6Var3;
                        objM1209t = objM1198h;
                    }
                    return obj;
                }
                return null;
            }
            if (i2 == 1) {
                z = si6Var.f32372l;
                ni6 ni6Var4 = si6Var.f32374n;
                y73 y73Var2 = si6Var.f32373m;
                yy4.m12769w(objM1209t);
                ni6Var = ni6Var4;
                y73Var = y73Var2;
            } else {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = si6Var.f32372l;
                fj6Var = si6Var.f32375o;
                ni6Var2 = si6Var.f32374n;
                yy4.m12769w(objM1209t);
            }
            if (((Boolean) objM1209t).booleanValue() && m1192a(ni6Var2) && (fj6Var.f9517c != null || !linkedHashSet.contains(cr4.m2084u(fj6Var.f9515a, null)))) {
                m1203m();
                eb2VarM1197f = m1197f(fj6Var);
                if (!z || eb2VarM1197f.f7413c.size() > 0) {
                    return eb2VarM1197f;
                }
            }
            return null;
            if (((Boolean) objM1209t).booleanValue()) {
                Collection collectionValues = this.f2757u.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((Boolean) y73Var.mo37c(next)).booleanValue());
                fj6Var = (fj6) next;
                if (fj6Var != null && (fj6Var.f9517c != null || !linkedHashSet.contains(cr4.m2084u(fj6Var.f9515a, null)))) {
                    List list = fj6Var.f9516b;
                    si6Var.f32373m = null;
                    si6Var.f32374n = ni6Var;
                    si6Var.f32375o = fj6Var;
                    si6Var.f32372l = z;
                    si6Var.f32378r = 2;
                    objM1209t = m1209t(ni6Var, list, new u42((byte) 10), si6Var);
                    if (objM1209t != obj) {
                        ni6Var2 = ni6Var;
                        if (((Boolean) objM1209t).booleanValue()) {
                            m1203m();
                            eb2VarM1197f = m1197f(fj6Var);
                            if (!z) {
                            }
                            return eb2VarM1197f;
                        }
                    }
                    return obj;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: o */
    public final Object m1205o(ni6 ni6Var, w73 w73Var, pn1 pn1Var) {
        ti6 ti6Var;
        w73 w73Var2;
        Object objM1198h;
        ni6 ni6Var2;
        w73 w73Var3;
        ni6 ni6Var3 = ni6Var;
        if (pn1Var instanceof ti6) {
            ti6Var = (ti6) pn1Var;
            int i = ti6Var.f34001p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ti6Var.f34001p = i - Integer.MIN_VALUE;
            } else {
                ti6Var = new ti6(this, pn1Var);
            }
        } else {
            ti6Var = new ti6(this, pn1Var);
        }
        Object obj = ti6Var.f33999n;
        int i2 = ti6Var.f34001p;
        int i3 = 0;
        mg8 mg8Var = this.f2752p;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            ti6Var.f33997l = ni6Var3;
            w73Var2 = w73Var;
            ti6Var.f33998m = w73Var2;
            ti6Var.f34001p = 1;
            objM1198h = m1198h(ni6Var3, ti6Var);
            if (objM1198h != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            w73 w73Var4 = ti6Var.f33998m;
            ni6 ni6Var4 = ti6Var.f33997l;
            yy4.m12769w(obj);
            w73Var2 = w73Var4;
            ni6Var3 = ni6Var4;
            objM1198h = obj;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w73Var3 = ti6Var.f33998m;
            ni6Var2 = ti6Var.f33997l;
            yy4.m12769w(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Boolean.FALSE;
        }
        if (m1192a(ni6Var2) || !((Boolean) w73Var3.mo240b()).booleanValue()) {
            return Boolean.FALSE;
        }
        m1203m();
        uj6 uj6Var = (uj6) mg8Var.getValue();
        List list = uj6Var.f35782c;
        Set setM12063n0 = uj6Var.f35783d;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(lq4.m6950j((j39) it.next()));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            if (z14.m12812k(this.f2759w.get((s39) obj3), Boolean.TRUE)) {
                linkedHashSet.add(obj3);
            }
        }
        if (uj6Var.f35795p == hj6.f12915j && uj6Var.f35797r == null) {
            setM12063n0 = xb1.m12063n0(setM12063n0, linkedHashSet);
        }
        mg8Var.m7181m(null, uj6.m10725a(uj6Var, false, null, null, setM12063n0, linkedHashSet, false, 0, 0, null, 0L, 0L, 0L, null, false, null, null, 262119));
        return Boolean.TRUE;
        if (!((Boolean) objM1198h).booleanValue()) {
            return Boolean.FALSE;
        }
        Collection collectionValues = this.f2757u.values();
        collectionValues.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            xb1.m12045Y(arrayList2, ((fj6) it2.next()).f9516b);
        }
        ArrayList arrayListM12073x0 = xb1.m12073x0(arrayList2, ((uj6) mg8Var.getValue()).f35782c);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayListM12073x0.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayListM12073x0.get(i4);
            i4++;
            if (hashSet.add(lq4.m6950j((j39) obj4))) {
                arrayList3.add(obj4);
            }
        }
        ti6Var.f33997l = ni6Var3;
        ti6Var.f33998m = w73Var2;
        ti6Var.f34001p = 2;
        Object objM1209t = m1209t(ni6Var3, arrayList3, w73Var2, ti6Var);
        if (objM1209t != obj2) {
            ni6Var2 = ni6Var3;
            w73Var3 = w73Var2;
            obj = objM1209t;
            if (!((Boolean) obj).booleanValue()) {
                return Boolean.FALSE;
            }
            if (m1192a(ni6Var2)) {
            }
            return Boolean.FALSE;
        }
        return obj2;
    }

    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0362: MOVE (r55 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:60:0x0357 */
    /* JADX WARN: Not initialized variable reg: 74, insn: 0x0625: MOVE (r5 I:??[OBJECT, ARRAY]) = (r74 I:??[OBJECT, ARRAY]), block:B:110:0x0625 */
    /* JADX WARN: Not initialized variable reg: 74, insn: 0x0645: MOVE (r11 I:??[OBJECT, ARRAY]) = (r74 I:??[OBJECT, ARRAY]), block:B:113:0x0641 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:588:0x14ba -> B:1227:0x1041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:777:0x1bac -> B:1221:0x1bcf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:828:0x1d8f -> B:1311:0x1db8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:843:0x1e26 -> B:1175:0x1e33). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 100681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: p */
    public final java.lang.Object m1206p(p000.ni6 r72, long r73, p000.jk4 r75, java.util.ArrayList r76, p000.hj6 r77, p000.za4 r78, java.util.List r79, java.util.List r80, p000.pn1 r81) {
        /*
            Method dump skipped, instruction units count: 10068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bj6.m1206p(ni6, long, jk4, java.util.ArrayList, hj6, za4, java.util.List, java.util.List, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: r */
    public final void m1207r() {
        if (this.f2762z || this.f2760x.f23882a == null || this.f2735G != null) {
            return;
        }
        xf8 xf8Var = this.f2734F;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = this.f2730B + 1;
        this.f2730B = j;
        this.f2734F = e65.m2776G(this.f2751o, null, null, new C0082c5((Object) this, (Object) this.f2760x, j, (nn1) null, (byte) 19), 3);
    }

    /* JADX INFO: renamed from: s */
    public final void m1208s() {
        ni6 ni6VarM1194c = m1194c();
        if (z14.m12812k(this.f2760x, ni6VarM1194c)) {
            return;
        }
        this.f2760x = ni6VarM1194c;
        m1195d();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0088 -> B:26:0x008d). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: t */
    public final Object m1209t(ni6 ni6Var, List list, w73 w73Var, pn1 pn1Var) {
        aj6 aj6Var;
        aj6 aj6Var2;
        w73 w73Var2;
        ni6 ni6Var2;
        List list2;
        long j;
        Iterator it;
        ni6 ni6Var3;
        j39 j39Var;
        List list3;
        if (pn1Var instanceof aj6) {
            aj6Var = (aj6) pn1Var;
            int i = aj6Var.f905t;
            if ((i & Integer.MIN_VALUE) != 0) {
                aj6Var.f905t = i - Integer.MIN_VALUE;
            } else {
                aj6Var = new aj6(this, pn1Var);
            }
        } else {
            aj6Var = new aj6(this, pn1Var);
        }
        Object obj = aj6Var.f903r;
        int i2 = aj6Var.f905t;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            aj6Var2 = aj6Var;
            w73Var2 = w73Var;
            ni6Var2 = ni6Var;
            list2 = list;
            j = this.f2732D;
            it = list.iterator();
            while (!it.hasNext()) {
                if (j == this.f2732D) {
                    return Boolean.TRUE;
                }
                ni6 ni6Var4 = ni6Var2;
                List list4 = list2;
                w73 w73Var3 = w73Var2;
                aj6 aj6Var3 = aj6Var2;
                aj6Var2 = aj6Var3;
                w73Var2 = w73Var3;
                ni6Var2 = ni6Var4;
                list2 = list4;
                j = this.f2732D;
                it = list4.iterator();
            }
            j39 j39Var2 = (j39) it.next();
            if (m1192a(ni6Var2) || !((Boolean) w73Var2.mo240b()).booleanValue()) {
                return Boolean.FALSE;
            }
            y73 c0007a6 = new C0007a6(this, j39Var2, nn1Var, (byte) 22);
            aj6Var2.f897l = ni6Var2;
            aj6Var2.f898m = list2;
            aj6Var2.f899n = w73Var2;
            aj6Var2.f900o = it;
            aj6Var2.f901p = j39Var2;
            aj6Var2.f902q = j;
            aj6Var2.f905t = 1;
            Object objM1202l = m1202l(ni6Var2, c0007a6, aj6Var2);
            Object obj2 = ap1.f1423i;
            if (objM1202l == obj2) {
                return obj2;
            }
            ni6Var3 = ni6Var2;
            j39Var = j39Var2;
            list3 = list2;
            obj = objM1202l;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = aj6Var.f902q;
            j39Var = aj6Var.f901p;
            Iterator it2 = aj6Var.f900o;
            w73 w73Var4 = aj6Var.f899n;
            list3 = aj6Var.f898m;
            ni6Var3 = aj6Var.f897l;
            yy4.m12769w(obj);
            aj6Var2 = aj6Var;
            w73Var2 = w73Var4;
            it = it2;
        }
        qq7 qq7Var = (qq7) obj;
        if (qq7Var == null) {
            return Boolean.FALSE;
        }
        if (!((Boolean) w73Var2.mo240b()).booleanValue()) {
            return Boolean.FALSE;
        }
        boolean z = qq7Var instanceof pq7;
        LinkedHashMap linkedHashMap = this.f2759w;
        if (!z) {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return null;
            }
            linkedHashMap.remove(lq4.m6950j(j39Var));
            m1203m();
            if (((uj6) this.f2752p.getValue()).f35793n == null) {
                m1199i(cr4.m2086w((uk5) ((nq7) qq7Var).f24238a));
            }
            return Boolean.FALSE;
        }
        linkedHashMap.put(lq4.m6950j(j39Var), ((pq7) qq7Var).f27693a);
        list2 = list3;
        ni6Var2 = ni6Var3;
        while (!it.hasNext()) {
            if (j == this.f2732D) {
                return Boolean.TRUE;
            }
            ni6 ni6Var5 = ni6Var2;
            List list5 = list2;
            w73 w73Var5 = w73Var2;
            aj6 aj6Var4 = aj6Var2;
            aj6Var2 = aj6Var4;
            w73Var2 = w73Var5;
            ni6Var2 = ni6Var5;
            list2 = list5;
            j = this.f2732D;
            it = list5.iterator();
        }
        j39 j39Var3 = (j39) it.next();
        if (m1192a(ni6Var2)) {
        }
        return Boolean.FALSE;
    }
}
