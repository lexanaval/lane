package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qn0 {

    /* JADX INFO: renamed from: A */
    public String f29020A;

    /* JADX INFO: renamed from: B */
    public xf8 f29021B;

    /* JADX INFO: renamed from: C */
    public xf8 f29022C;

    /* JADX INFO: renamed from: D */
    public xf8 f29023D;

    /* JADX INFO: renamed from: E */
    public boolean f29024E;

    /* JADX INFO: renamed from: F */
    public xf8 f29025F;

    /* JADX INFO: renamed from: G */
    public final LinkedHashMap f29026G;

    /* JADX INFO: renamed from: H */
    public final LinkedHashMap f29027H;

    /* JADX INFO: renamed from: I */
    public final LinkedHashMap f29028I;

    /* JADX INFO: renamed from: J */
    public final t38 f29029J;

    /* JADX INFO: renamed from: K */
    public Set f29030K;

    /* JADX INFO: renamed from: L */
    public final LinkedHashMap f29031L;

    /* JADX INFO: renamed from: M */
    public final t38 f29032M;

    /* JADX INFO: renamed from: N */
    public final xf8 f29033N;

    /* JADX INFO: renamed from: a */
    public final db1 f29034a;

    /* JADX INFO: renamed from: b */
    public final se7 f29035b;

    /* JADX INFO: renamed from: c */
    public final sn0 f29036c;

    /* JADX INFO: renamed from: d */
    public final C0308i8 f29037d;

    /* JADX INFO: renamed from: e */
    public final tn0 f29038e;

    /* JADX INFO: renamed from: f */
    public final C0308i8 f29039f;

    /* JADX INFO: renamed from: g */
    public final C0308i8 f29040g;

    /* JADX INFO: renamed from: h */
    public final C0308i8 f29041h;

    /* JADX INFO: renamed from: i */
    public final C0594q f29042i;

    /* JADX INFO: renamed from: j */
    public final sn0 f29043j;

    /* JADX INFO: renamed from: k */
    public final e60 f29044k;

    /* JADX INFO: renamed from: l */
    public final mg8 f29045l;

    /* JADX INFO: renamed from: m */
    public final se7 f29046m;

    /* JADX INFO: renamed from: n */
    public t07 f29047n;

    /* JADX INFO: renamed from: o */
    public boolean f29048o;

    /* JADX INFO: renamed from: p */
    public boolean f29049p;

    /* JADX INFO: renamed from: q */
    public long f29050q;

    /* JADX INFO: renamed from: r */
    public long f29051r;

    /* JADX INFO: renamed from: s */
    public long f29052s;

    /* JADX INFO: renamed from: t */
    public String f29053t;

    /* JADX INFO: renamed from: u */
    public String f29054u;

    /* JADX INFO: renamed from: v */
    public in0 f29055v;

    /* JADX INFO: renamed from: w */
    public in0 f29056w;

    /* JADX INFO: renamed from: x */
    public String f29057x;

    /* JADX INFO: renamed from: y */
    public String f29058y;

    /* JADX INFO: renamed from: z */
    public String f29059z;

    public qn0(db1 db1Var, se7 se7Var, sn0 sn0Var, C0308i8 c0308i8, tn0 tn0Var, C0308i8 c0308i9, C0308i8 c0308i10, C0308i8 c0308i11, C0594q c0594q, sn0 sn0Var2, e60 e60Var) {
        this.f29034a = db1Var;
        this.f29035b = se7Var;
        this.f29036c = sn0Var;
        this.f29037d = c0308i8;
        this.f29038e = tn0Var;
        this.f29039f = c0308i9;
        this.f29040g = c0308i10;
        this.f29041h = c0308i11;
        this.f29042i = c0594q;
        this.f29043j = sn0Var2;
        this.f29044k = e60Var;
        mg8 mg8VarM51e = a25.m51e(new rn0(0L, 65535, null));
        this.f29045l = mg8VarM51e;
        this.f29046m = ni0.m7572t(mg8VarM51e);
        this.f29047n = (t07) se7Var.f32186i.getValue();
        in0 in0Var = in0.f14877i;
        this.f29055v = in0Var;
        this.f29056w = in0Var;
        this.f29026G = new LinkedHashMap();
        this.f29027H = new LinkedHashMap();
        this.f29028I = new LinkedHashMap();
        int i = u38.f35058a;
        this.f29029J = new t38(4);
        this.f29030K = co2.f4694i;
        this.f29031L = new LinkedHashMap();
        this.f29032M = new t38(3);
        this.f29033N = e65.m2776G(db1Var, null, null, new C0045b4(this, 0 == true ? 1 : 0, (byte) 7), 3);
    }

    /* JADX INFO: renamed from: a */
    public final void m8784a() {
        LinkedHashMap linkedHashMap = this.f29031L;
        List listM12040T0 = xb1.m12040T0(linkedHashMap.values());
        linkedHashMap.clear();
        Iterator it = listM12040T0.iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8785b() {
        mg8 mg8Var;
        Object value;
        this.f29050q++;
        this.f29044k.mo240b();
        do {
            mg8Var = this.f29045l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, rn0.m9332a((rn0) value, this.f29050q, null, null, null, null, null, null, false, false, false, false, null, null, null, null, 65533)));
        this.f29051r++;
        xf8 xf8Var = this.f29021B;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f29022C;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        boolean zM5220a = this.f29055v.m5220a();
        in0 in0Var = in0.f14880l;
        in0 in0Var2 = in0.f14877i;
        this.f29055v = zM5220a ? in0Var2 : in0Var;
        if (this.f29056w.m5220a()) {
            in0Var = in0Var2;
        }
        this.f29056w = in0Var;
        m8787d();
        LinkedHashMap linkedHashMap = this.f29028I;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.f29027H;
        Iterator it2 = linkedHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((b44) ((y22) it2.next())).mo895i(null);
        }
        linkedHashMap2.clear();
        this.f29026G.clear();
        this.f29030K = co2.f4694i;
    }

    /* JADX INFO: renamed from: c */
    public final void m8786c() {
        ro0 ro0Var;
        Set set = this.f29030K;
        cm0 cm0Var = ((rn0) this.f29045l.getValue()).f30792p;
        LinkedHashSet linkedHashSetM4848r = i15.m4848r(set, zl5.m13007G((cm0Var == null || (ro0Var = cm0Var.f4636a.f20109d) == null) ? null : ro0Var.f30860n));
        LinkedHashMap linkedHashMap = this.f29027H;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!linkedHashSetM4848r.contains((ij0) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            p34 p34Var = (y22) linkedHashMap.remove((ij0) obj2);
            if (p34Var != null) {
                ((b44) p34Var).mo895i(null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8787d() {
        mg8 mg8Var;
        Object value;
        this.f29024E = false;
        this.f29052s++;
        xf8 xf8Var = this.f29023D;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        do {
            mg8Var = this.f29045l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, rn0.m9332a((rn0) value, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, null, 32767)));
        m8786c();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8788e(long j, t07 t07Var) {
        return (this.f29049p || this.f29024E) && this.f29050q == j && z14.m12812k(this.f29035b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8789f(long j, long j2, t07 t07Var) {
        return m8788e(j, t07Var) && this.f29052s == j2 && ((rn0) this.f29045l.getValue()).f30792p != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m8790g(String str) {
        in0 in0Var;
        t07 t07Var;
        in0 in0Var2 = this.f29055v;
        in0Var2.getClass();
        in0 in0Var3 = in0.f14878j;
        if (in0Var2 == in0Var3 || in0Var2 == (in0Var = in0.f14879k) || (t07Var = (t07) this.f29035b.f32186i.getValue()) == null) {
            return;
        }
        long j = this.f29050q;
        String str2 = ((rn0) this.f29045l.getValue()).f30777a;
        if (str != null) {
            in0Var3 = in0Var;
        }
        this.f29055v = in0Var3;
        this.f29057x = null;
        m8796m();
        this.f29021B = e65.m2776G(this.f29034a, null, null, new jn0(str2, this, str, j, t07Var, (nn1) null), 3);
    }

    /* JADX INFO: renamed from: h */
    public final void m8791h(String str) {
        in0 in0Var;
        t07 t07Var;
        in0 in0Var2 = this.f29056w;
        in0Var2.getClass();
        in0 in0Var3 = in0.f14878j;
        if (in0Var2 == in0Var3 || in0Var2 == (in0Var = in0.f14879k) || (t07Var = (t07) this.f29035b.f32186i.getValue()) == null) {
            return;
        }
        long j = this.f29050q;
        long j2 = this.f29051r;
        rn0 rn0Var = (rn0) this.f29045l.getValue();
        if (str != null) {
            in0Var3 = in0Var;
        }
        this.f29056w = in0Var3;
        this.f29058y = null;
        m8796m();
        this.f29022C = e65.m2776G(this.f29034a, null, null, new kn0(str, rn0Var, this, j, t07Var, j2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:68:0x0144 A[Catch: all -> 0x0195, TryCatch #0 {all -> 0x0195, blocks: (B:12:0x0034, B:30:0x0098, B:31:0x009a, B:33:0x00a8, B:41:0x00c4, B:43:0x00c8, B:44:0x00d3, B:46:0x00db, B:47:0x00ec, B:48:0x00ee, B:50:0x00f9, B:58:0x011a, B:60:0x011e, B:62:0x0124, B:64:0x0128, B:66:0x012e, B:68:0x0144, B:70:0x0158, B:69:0x014e, B:71:0x017a, B:52:0x00ff, B:53:0x0103, B:55:0x0109), top: B:91:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x014e A[Catch: all -> 0x0195, TryCatch #0 {all -> 0x0195, blocks: (B:12:0x0034, B:30:0x0098, B:31:0x009a, B:33:0x00a8, B:41:0x00c4, B:43:0x00c8, B:44:0x00d3, B:46:0x00db, B:47:0x00ec, B:48:0x00ee, B:50:0x00f9, B:58:0x011a, B:60:0x011e, B:62:0x0124, B:64:0x0128, B:66:0x012e, B:68:0x0144, B:70:0x0158, B:69:0x014e, B:71:0x017a, B:52:0x00ff, B:53:0x0103, B:55:0x0109), top: B:91:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: i */
    public final Object m8792i(ij0 ij0Var, long j, t07 t07Var, nn1 nn1Var) throws Throwable {
        ln0 ln0Var;
        y22 y22Var;
        ij0 ij0Var2;
        y22 y22Var2;
        t07 t07Var2;
        long j2;
        Object obj;
        qq7 qq7Var;
        Object value;
        rn0 rn0VarM9332a;
        Map map;
        String str;
        Map map2;
        cm0 cm0Var;
        ij0 ij0Var3;
        ro0 ro0Var;
        if (nn1Var instanceof ln0) {
            ln0Var = (ln0) nn1Var;
            int i = ln0Var.f20087r;
            if ((i & Integer.MIN_VALUE) != 0) {
                ln0Var.f20087r = i - Integer.MIN_VALUE;
            } else {
                ln0Var = new ln0(this, nn1Var);
            }
        } else {
            ln0Var = new ln0(this, nn1Var);
        }
        Object obj2 = ln0Var.f20085p;
        int i2 = ln0Var.f20087r;
        nn1 nn1Var2 = null;
        LinkedHashMap linkedHashMap = this.f29026G;
        LinkedHashMap linkedHashMap2 = this.f29027H;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            fj0 fj0Var = (fj0) linkedHashMap.get(ij0Var);
            if (fj0Var == null) {
                Object objM2788l = linkedHashMap2.get(ij0Var);
                if (objM2788l == null) {
                    objM2788l = e65.m2788l(this.f29034a, null, null, new C0520o(this, ij0Var, nn1Var2, (byte) 16), 3);
                    linkedHashMap2.put(ij0Var, objM2788l);
                }
                y22Var = (y22) objM2788l;
            } else {
                y22Var = null;
            }
            try {
                if (fj0Var != null) {
                    pq7 pq7Var = new pq7(fj0Var);
                    t07Var2 = t07Var;
                    ij0Var2 = ij0Var;
                    y22Var2 = y22Var;
                    qq7Var = pq7Var;
                    j2 = j;
                } else {
                    y22Var.getClass();
                    ln0Var.f20081l = ij0Var;
                    t07Var2 = t07Var;
                    ln0Var.f20082m = t07Var2;
                    ln0Var.f20083n = y22Var;
                    j2 = j;
                    ln0Var.f20084o = j2;
                    ln0Var.f20087r = 1;
                    Object objMo3488P = y22Var.mo3488P(ln0Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo3488P == ap1Var) {
                        return ap1Var;
                    }
                    ij0Var2 = ij0Var;
                    y22Var2 = y22Var;
                    obj = objMo3488P;
                    qq7Var = (qq7) obj;
                }
            } catch (Throwable th) {
                th = th;
                ij0Var2 = ij0Var;
                y22Var2 = y22Var;
                if (y22Var2 != null) {
                    linkedHashMap2.remove(ij0Var2);
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = ln0Var.f20084o;
            y22Var2 = ln0Var.f20083n;
            t07 t07Var3 = ln0Var.f20082m;
            ij0Var2 = ln0Var.f20081l;
            try {
                yy4.m12769w(obj2);
                obj = obj2;
                t07Var2 = t07Var3;
                qq7Var = (qq7) obj;
            } catch (Throwable th2) {
                th = th2;
                if (y22Var2 != null && ((b44) y22Var2).m887b0() && linkedHashMap2.get(ij0Var2) == y22Var2) {
                    linkedHashMap2.remove(ij0Var2);
                }
                throw th;
            }
        }
        qo1 qo1Var = ln0Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!m8788e(j2, t07Var2)) {
            nq7 nq7Var = new nq7(yo0.f42122i);
            if (y22Var2 != null && ((b44) y22Var2).m887b0() && linkedHashMap2.get(ij0Var2) == y22Var2) {
                linkedHashMap2.remove(ij0Var2);
            }
            return nq7Var;
        }
        if (qq7Var instanceof pq7) {
            linkedHashMap.remove(ij0Var2);
            linkedHashMap.put(ij0Var2, ((pq7) qq7Var).f27693a);
            while (linkedHashMap.size() > 32) {
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                linkedHashMap.remove(xb1.m12057h0(setKeySet));
            }
            mg8 mg8Var = this.f29045l;
            do {
                value = mg8Var.getValue();
                rn0VarM9332a = (rn0) value;
                List list = rn0VarM9332a.f30781e;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            cm0Var = rn0VarM9332a.f30792p;
                            if (cm0Var != null || (ro0Var = cm0Var.f4636a.f20109d) == null) {
                                ij0Var3 = null;
                            } else {
                                ij0Var3 = ro0Var.f30860n;
                            }
                            if (z14.m12812k(ij0Var3, ij0Var2)) {
                            }
                        } else if (z14.m12812k(((lo0) it.next()).f20109d.f30860n, ij0Var2)) {
                        }
                        map = rn0VarM9332a.f30790n;
                        str = ((fj0) ((pq7) qq7Var).f27693a).f9497g.f4382e;
                        map.getClass();
                        if (map.isEmpty()) {
                            Map mapSingletonMap = Collections.singletonMap(ij0Var2, str);
                            mapSingletonMap.getClass();
                            map2 = mapSingletonMap;
                        } else {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(map);
                            linkedHashMap3.put(ij0Var2, str);
                            map2 = linkedHashMap3;
                        }
                        rn0VarM9332a = rn0.m9332a(rn0VarM9332a, 0L, null, null, null, null, null, null, false, false, false, false, null, map2, null, null, 57343);
                    }
                } else {
                    cm0Var = rn0VarM9332a.f30792p;
                    if (cm0Var != null) {
                        ij0Var3 = null;
                    } else {
                        ij0Var3 = null;
                    }
                    if (z14.m12812k(ij0Var3, ij0Var2)) {
                        map = rn0VarM9332a.f30790n;
                        str = ((fj0) ((pq7) qq7Var).f27693a).f9497g.f4382e;
                        map.getClass();
                        if (map.isEmpty()) {
                            Map mapSingletonMap2 = Collections.singletonMap(ij0Var2, str);
                            mapSingletonMap2.getClass();
                            map2 = mapSingletonMap2;
                        } else {
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(map);
                            linkedHashMap4.put(ij0Var2, str);
                            map2 = linkedHashMap4;
                        }
                        rn0VarM9332a = rn0.m9332a(rn0VarM9332a, 0L, null, null, null, null, null, null, false, false, false, false, null, map2, null, null, 57343);
                    }
                }
            } while (!mg8Var.m7179k(value, rn0VarM9332a));
        }
        if (y22Var2 != null && ((b44) y22Var2).m887b0() && linkedHashMap2.get(ij0Var2) == y22Var2) {
            linkedHashMap2.remove(ij0Var2);
        }
        return qq7Var;
    }

    /* JADX INFO: renamed from: j */
    public final void m8793j(lo0 lo0Var) {
        if (this.f29049p) {
            mg8 mg8Var = this.f29045l;
            List list = ((rn0) mg8Var.getValue()).f30781e;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (z14.m12812k(((lo0) it.next()).f20106a, lo0Var.f20106a)) {
                        t07 t07Var = (t07) this.f29035b.f32186i.getValue();
                        if (t07Var == null) {
                            return;
                        }
                        m8787d();
                        long j = this.f29050q;
                        long j2 = this.f29052s;
                        ij0 ij0Var = lo0Var.f20109d.f30860n;
                        fj0 fj0Var = ij0Var != null ? (fj0) this.f29026G.get(ij0Var) : null;
                        while (true) {
                            Object value = mg8Var.getValue();
                            if (mg8Var.m7179k(value, rn0.m9332a((rn0) value, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, new cm0(lo0Var, j2, fj0Var, fj0Var == null, null, false, null, false), 32767))) {
                                this.f29023D = e65.m2776G(this.f29034a, null, null, new mn0(this, lo0Var, j, j2, t07Var, null), 3);
                                return;
                            }
                            lo0Var = lo0Var;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: k */
    public final Object m8794k(lo0 lo0Var, nn1 nn1Var) throws Throwable {
        nn0 nn0Var;
        List<lo0> list;
        long j;
        t07 t07Var;
        if (nn1Var instanceof nn0) {
            nn0Var = (nn0) nn1Var;
            int i = nn0Var.f24088p;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn0Var.f24088p = i - Integer.MIN_VALUE;
            } else {
                nn0Var = new nn0(this, nn1Var);
            }
        } else {
            nn0Var = new nn0(this, nn1Var);
        }
        nn0 nn0Var2 = nn0Var;
        Object objM8792i = nn0Var2.f24086n;
        int i2 = nn0Var2.f24088p;
        if (i2 == 0) {
            yy4.m12769w(objM8792i);
            t07 t07Var2 = (t07) this.f29035b.f32186i.getValue();
            if (t07Var2 != null) {
                long j2 = this.f29050q;
                ij0 ij0Var = lo0Var.f20109d.f30860n;
                if (ij0Var != null && this.f29049p && this.f29048o && ((list = ((rn0) this.f29045l.getValue()).f30781e) == null || !list.isEmpty())) {
                    for (lo0 lo0Var2 : list) {
                        if (z14.m12812k(lo0Var2.f20106a, lo0Var.f20106a) && z14.m12812k(lo0Var2.f20109d.f30860n, ij0Var)) {
                            nn0Var2.f24084l = t07Var2;
                            nn0Var2.f24085m = j2;
                            nn0Var2.f24088p = 1;
                            objM8792i = m8792i(ij0Var, j2, t07Var2, nn0Var2);
                            Object obj = ap1.f1423i;
                            if (objM8792i == obj) {
                                return obj;
                            }
                            j = j2;
                            t07Var = t07Var2;
                        }
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = nn0Var2.f24085m;
        t07Var = nn0Var2.f24084l;
        yy4.m12769w(objM8792i);
        qq7 qq7Var = (qq7) objM8792i;
        if (qq7Var instanceof pq7) {
            Object obj2 = ((pq7) qq7Var).f27693a;
            return (fj0) (m8788e(j, t07Var) ? obj2 : null);
        }
        if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            break;
        }
        break;
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final void m8795l(String str, Map map) {
        mg8 mg8Var;
        Object value;
        rn0 rn0Var;
        Map map2;
        Map mapM9527z;
        do {
            mg8Var = this.f29045l;
            value = mg8Var.getValue();
            rn0Var = (rn0) value;
            Map map3 = rn0Var.f30791o;
            List listM12040T0 = xb1.m12040T0(map.values());
            map3.getClass();
            if (map3.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(str, listM12040T0);
                mapSingletonMap.getClass();
                map2 = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
                linkedHashMap.put(str, listM12040T0);
                map2 = linkedHashMap;
            }
            boolean zM12812k = z14.m12812k(rn0Var.f30777a, str);
            mapM9527z = rn0Var.f30790n;
            if (zM12812k) {
                mapM9527z = s05.m9527z(mapM9527z, map);
            }
        } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, null, null, null, null, false, false, false, false, null, mapM9527z, map2, null, 40959)));
    }

    /* JADX INFO: renamed from: m */
    public final void m8796m() {
        mg8 mg8Var;
        Object value;
        rn0 rn0Var;
        boolean z;
        boolean z2;
        String str;
        do {
            mg8Var = this.f29045l;
            value = mg8Var.getValue();
            rn0Var = (rn0) value;
            z = this.f29055v.m5220a() || this.f29056w.m5220a();
            in0 in0Var = this.f29055v;
            in0 in0Var2 = in0.f14879k;
            z2 = in0Var == in0Var2 || this.f29056w == in0Var2;
            str = this.f29057x;
            if (str == null) {
                str = this.f29058y;
            }
        } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, null, null, null, null, z, z2, false, false, str, null, null, null, 60671)));
    }

    /* JADX INFO: renamed from: n */
    public final void m8797n() {
        mg8 mg8Var;
        Object value;
        if (this.f29048o && this.f29049p && this.f29035b.f32186i.getValue() != null) {
            m8785b();
            in0 in0Var = in0.f14877i;
            this.f29055v = in0Var;
            this.f29056w = in0Var;
            this.f29053t = null;
            this.f29054u = null;
            this.f29057x = null;
            this.f29058y = null;
            do {
                mg8Var = this.f29045l;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, rn0.m9332a((rn0) value, 0L, null, null, null, null, null, null, true, false, false, false, null, null, null, null, 57599)));
            m8790g(null);
            m8791h(null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m8798o(String str) {
        t07 t07Var = (t07) this.f29035b.f32186i.getValue();
        if (t07Var != null) {
            String str2 = ((rn0) this.f29045l.getValue()).f30777a;
            LinkedHashMap linkedHashMap = this.f29031L;
            p34 p34Var = (p34) linkedHashMap.get(str);
            if (p34Var == null || !p34Var.mo892g()) {
                xf8 xf8VarM2776G = e65.m2776G(this.f29034a, null, cp1.f4895j, new on0(this, t07Var, str2, str, (nn1) null), 1);
                linkedHashMap.put(str, xf8VarM2776G);
                xf8VarM2776G.start();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m8799p(t07 t07Var) {
        qn0 qn0Var;
        t07 t07Var2;
        if (z14.m12812k(this.f29047n, t07Var)) {
            return;
        }
        this.f29047n = t07Var;
        mg8 mg8Var = this.f29045l;
        String str = ((rn0) mg8Var.getValue()).f30777a;
        xf8 xf8Var = this.f29025F;
        nn1 nn1Var = null;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        m8784a();
        m8785b();
        in0 in0Var = in0.f14877i;
        this.f29055v = in0Var;
        this.f29056w = in0Var;
        this.f29053t = null;
        this.f29054u = null;
        this.f29057x = null;
        this.f29058y = null;
        mg8Var.m7181m(null, new rn0(this.f29050q, 65532, str));
        if (str == null || (t07Var2 = (t07) this.f29035b.f32186i.getValue()) == null) {
            qn0Var = this;
        } else {
            qn0Var = this;
            qn0Var.f29025F = e65.m2776G(qn0Var.f29034a, null, null, new C0594q(qn0Var, str, t07Var2, nn1Var, (byte) 17), 3);
        }
        if (qn0Var.f29049p && qn0Var.f29048o && t07Var != null) {
            qn0Var.m8797n();
        }
    }
}
