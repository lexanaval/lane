package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eo5 {

    /* JADX INFO: renamed from: A */
    public final LinkedHashMap f8077A;

    /* JADX INFO: renamed from: B */
    public final LinkedHashSet f8078B;

    /* JADX INFO: renamed from: C */
    public xf8 f8079C;

    /* JADX INFO: renamed from: D */
    public final LinkedHashMap f8080D;

    /* JADX INFO: renamed from: E */
    public final LinkedHashSet f8081E;

    /* JADX INFO: renamed from: F */
    public final LinkedHashMap f8082F;

    /* JADX INFO: renamed from: G */
    public long f8083G;

    /* JADX INFO: renamed from: a */
    public final db1 f8084a;

    /* JADX INFO: renamed from: b */
    public final io5 f8085b;

    /* JADX INFO: renamed from: c */
    public final d54 f8086c;

    /* JADX INFO: renamed from: d */
    public final v84 f8087d;

    /* JADX INFO: renamed from: e */
    public final C0056bf f8088e;

    /* JADX INFO: renamed from: f */
    public final d54 f8089f;

    /* JADX INFO: renamed from: g */
    public final C0572pe f8090g;

    /* JADX INFO: renamed from: h */
    public final go5 f8091h;

    /* JADX INFO: renamed from: i */
    public final go5 f8092i;

    /* JADX INFO: renamed from: j */
    public final tw3 f8093j;

    /* JADX INFO: renamed from: k */
    public final mg8 f8094k;

    /* JADX INFO: renamed from: l */
    public final se7 f8095l;

    /* JADX INFO: renamed from: m */
    public ao5 f8096m;

    /* JADX INFO: renamed from: n */
    public boolean f8097n;

    /* JADX INFO: renamed from: o */
    public boolean f8098o;

    /* JADX INFO: renamed from: p */
    public long f8099p;

    /* JADX INFO: renamed from: q */
    public long f8100q;

    /* JADX INFO: renamed from: r */
    public xf8 f8101r;

    /* JADX INFO: renamed from: s */
    public int f8102s;

    /* JADX INFO: renamed from: t */
    public int f8103t;

    /* JADX INFO: renamed from: u */
    public boolean f8104u;

    /* JADX INFO: renamed from: v */
    public List f8105v;

    /* JADX INFO: renamed from: w */
    public final LinkedHashSet f8106w;

    /* JADX INFO: renamed from: x */
    public long f8107x;

    /* JADX INFO: renamed from: y */
    public final LinkedHashMap f8108y;

    /* JADX INFO: renamed from: z */
    public final LinkedHashMap f8109z;

    public eo5(db1 db1Var, io5 io5Var, d54 d54Var, v84 v84Var, C0056bf c0056bf, d54 d54Var2, C0572pe c0572pe, go5 go5Var, go5 go5Var2, tw3 tw3Var) {
        this.f8084a = db1Var;
        this.f8085b = io5Var;
        this.f8086c = d54Var;
        this.f8087d = v84Var;
        this.f8088e = c0056bf;
        this.f8089f = d54Var2;
        this.f8090g = c0572pe;
        this.f8091h = go5Var;
        this.f8092i = go5Var2;
        this.f8093j = tw3Var;
        mg8 mg8VarM51e = a25.m51e(new fo5(null, null, false, null, 1023));
        this.f8094k = mg8VarM51e;
        this.f8095l = ni0.m7572t(mg8VarM51e);
        this.f8102s = 1;
        this.f8105v = wn2.f38991i;
        this.f8106w = new LinkedHashSet();
        this.f8108y = new LinkedHashMap();
        this.f8109z = new LinkedHashMap();
        this.f8077A = new LinkedHashMap();
        this.f8078B = new LinkedHashSet();
        this.f8080D = new LinkedHashMap();
        this.f8081E = new LinkedHashSet();
        this.f8082F = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3043a(ao5 ao5Var, long j) {
        if (!this.f8098o && this.f8099p == j && z14.m12812k(this.f8096m, ao5Var)) {
            return m3045c();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3044b(ao5 ao5Var, long j, long j2) {
        return this.f8097n && this.f8100q == j2 && m3043a(ao5Var, j);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3045c() {
        ao5 ao5Var = this.f8096m;
        if (ao5Var != null && z14.m12812k(ao5Var, m3047e())) {
            return true;
        }
        m3052j();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m3046d() {
        this.f8100q++;
        xf8 xf8Var = this.f8101r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f8101r = null;
    }

    /* JADX INFO: renamed from: e */
    public final ao5 m3047e() {
        String str = (String) this.f8091h.mo240b();
        if (str != null) {
            return new ao5(((Number) this.f8092i.mo240b()).longValue(), str);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m3048f(uk5 uk5Var) {
        this.f8099p++;
        m3046d();
        LinkedHashMap linkedHashMap = this.f8109z;
        Collection collectionValues = linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = this.f8077A;
        ArrayList arrayListM12073x0 = xb1.m12073x0(collectionValues, linkedHashMap2.values());
        LinkedHashMap linkedHashMap3 = this.f8082F;
        ArrayList arrayListM12073x1 = xb1.m12073x0(xb1.m12073x0(arrayListM12073x0, linkedHashMap3.values()), zl5.m13007G(this.f8079C));
        int size = arrayListM12073x1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12073x1.get(i);
            i++;
            ((p34) obj).mo895i(null);
        }
        linkedHashMap.clear();
        linkedHashMap2.clear();
        linkedHashMap3.clear();
        this.f8079C = null;
        this.f8096m = null;
        this.f8105v = wn2.f38991i;
        this.f8106w.clear();
        this.f8108y.clear();
        this.f8078B.clear();
        this.f8080D.clear();
        this.f8081E.clear();
        this.f8107x = 0L;
        this.f8102s = 1;
        this.f8103t = 0;
        this.f8104u = false;
        mg8 mg8Var = this.f8094k;
        mg8Var.m7181m(null, new fo5(((fo5) mg8Var.getValue()).f9709a, null, uk5Var == null && !this.f8098o, uk5Var, 986));
    }

    /* JADX INFO: renamed from: g */
    public final void m3049g(ArrayList arrayList, ao5 ao5Var, long j) {
        LinkedHashSet linkedHashSet;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            String str = null;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            AbstractC0704sy abstractC0704sy = (AbstractC0704sy) obj;
            if (abstractC0704sy instanceof sd1) {
                str = ((sd1) abstractC0704sy).f32133f;
            } else if (abstractC0704sy instanceof wd1) {
                str = ((wd1) abstractC0704sy).f38580f;
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listM12040T0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashSet = this.f8081E;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            if (!nl8.m7654p0(str2) && !this.f8080D.containsKey(str2) && !linkedHashSet.contains(str2)) {
                arrayList3.add(next);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        xb1.m12045Y(linkedHashSet, arrayList3);
        long j2 = this.f8083G + 1;
        this.f8083G = j2;
        xf8 xf8VarM2776G = e65.m2776G(this.f8084a, null, cp1.f4895j, new C0758ue(this, arrayList3, ao5Var, j, j2, (nn1) null, (byte) 6), 1);
        this.f8082F.put(Long.valueOf(j2), xf8VarM2776G);
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0704sy m3050h(String str) {
        Object obj = null;
        if (this.f8098o || !this.f8097n || !m3045c()) {
            return null;
        }
        for (Object obj2 : this.f8105v) {
            if (z14.m12812k(((AbstractC0704sy) obj2).mo4145a(), str)) {
                obj = obj2;
                break;
            }
        }
        return (AbstractC0704sy) obj;
    }

    /* JADX INFO: renamed from: i */
    public final void m3051i() {
        if (this.f8098o || !this.f8097n) {
            return;
        }
        xf8 xf8Var = this.f8101r;
        if (xf8Var == null || !xf8Var.mo892g()) {
            m3056n();
        } else {
            this.f8104u = true;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3052j() {
        if (this.f8098o || z14.m12812k(m3047e(), this.f8096m)) {
            return;
        }
        m3048f(this.f8091h.mo240b() == null ? sk5.f32500i : null);
        if (!this.f8097n || m3047e() == null) {
            return;
        }
        m3056n();
    }

    /* JADX INFO: renamed from: k */
    public final void m3053k(int i, uk5 uk5Var) {
        if (nv4.m7762u(uk5Var)) {
            m3048f(uk5Var);
            return;
        }
        boolean z = true;
        if (i == 1) {
            Set setM9108q0 = r00.m9108q0(new Integer[]{403, 404});
            pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
            if (xb1.m12051b0(setM9108q0, pk5Var != null ? Integer.valueOf(pk5Var.f27406i) : null)) {
                this.f8105v = wn2.f38991i;
            }
        }
        if (i != 1 && !this.f8105v.isEmpty()) {
            z = false;
        }
        m3054l(new C0753u9(this, uk5Var, z, (byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01df  */
    /* JADX WARN: Code duplicated, block: B:144:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:73:0x0104  */
    /* JADX WARN: Code duplicated, block: B:74:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x011c  */
    /* JADX INFO: renamed from: l */
    public final void m3054l(y73 y73Var) {
        mg8 mg8Var;
        Object value;
        fo5 fo5Var;
        ArrayList arrayList;
        boolean z;
        C0419l9 c0419l9;
        gn5 gn5Var;
        ol5 ol5Var;
        String strM5641b;
        l10 l10Var;
        String str;
        l10 l10Var2;
        String strM5641b2;
        String str2;
        String str3;
        String str4;
        String str5;
        do {
            eo5 eo5Var = this;
            mg8Var = eo5Var.f8094k;
            value = mg8Var.getValue();
            fo5Var = (fo5) y73Var.mo37c((fo5) value);
            List<AbstractC0704sy> list = eo5Var.f8105v;
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            for (AbstractC0704sy abstractC0704sy : list) {
                boolean z2 = abstractC0704sy.mo4146b() || eo5Var.f8106w.contains(abstractC0704sy.mo4145a());
                if (eo5Var.f8109z.containsKey(abstractC0704sy.mo4145a())) {
                    z = true;
                } else {
                    ik6 ik6Var = abstractC0704sy instanceof ik6 ? (ik6) abstractC0704sy : null;
                    if (eo5Var.f8077A.containsKey(ik6Var != null ? ik6Var.f14710i : null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                uk5 uk5Var = (uk5) eo5Var.f8108y.get(abstractC0704sy.mo4145a());
                boolean z3 = abstractC0704sy instanceof sd1;
                String str6 = z3 ? ((sd1) abstractC0704sy).f32133f : abstractC0704sy instanceof wd1 ? ((wd1) abstractC0704sy).f38580f : null;
                String str7 = str6 != null ? (String) eo5Var.f8080D.get(str6) : null;
                if (z3) {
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
                if (z3) {
                    gn5Var = gn5.f11516i;
                } else if (abstractC0704sy instanceof wd1) {
                    gn5Var = gn5.f11517j;
                } else if (abstractC0704sy instanceof gl5) {
                    gn5Var = gn5.f11518k;
                } else if (abstractC0704sy instanceof ik6) {
                    gn5Var = gn5.f11520m;
                } else {
                    if (!(abstractC0704sy instanceof ol5)) {
                        fr2.m3615n();
                        return;
                    }
                    gn5Var = gn5.f11519l;
                }
                String str8 = str7;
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
                if (c0419l9 == null || (str = c0419l9.f19411c) == null) {
                    ol5 ol5Var2 = abstractC0704sy instanceof ol5 ? (ol5) abstractC0704sy : null;
                    str = (ol5Var2 == null || (l10Var2 = ol5Var2.f25841e) == null) ? null : l10Var2.f18899c;
                }
                if (str == null || nl8.m7654p0(str)) {
                    str = null;
                }
                if (z3) {
                    strM5641b2 = jd4.m5641b(mc4.f21925v7, new Object[0]);
                } else if (abstractC0704sy instanceof wd1) {
                    strM5641b2 = jd4.m5641b(mc4.f21928va, new Object[0]);
                } else if (abstractC0704sy instanceof gl5) {
                    strM5641b2 = jd4.m5641b(mc4.f21524V5, new Object[0]);
                } else if (abstractC0704sy instanceof ik6) {
                    strM5641b2 = jd4.m5641b(mc4.f21480S6, new Object[0]);
                } else {
                    if (!(abstractC0704sy instanceof ol5)) {
                        fr2.m3615n();
                        return;
                    }
                    strM5641b2 = ul8.m10755S(((ol5) abstractC0704sy).f25843g, "album", true) ? jd4.m5641b(mc4.f21753ka, new Object[0]) : jd4.m5641b(mc4.f21769la, new Object[0]);
                }
                if (z3) {
                    str3 = ((sd1) abstractC0704sy).f32135h;
                } else if (abstractC0704sy instanceof wd1) {
                    str3 = ((wd1) abstractC0704sy).f38583i;
                } else if (abstractC0704sy instanceof ik6) {
                    str3 = ((ik6) abstractC0704sy).f14708g;
                } else {
                    if (abstractC0704sy instanceof ol5) {
                        str3 = ((ol5) abstractC0704sy).f25842f;
                    } else {
                        if (!(abstractC0704sy instanceof gl5)) {
                            fr2.m3615n();
                            return;
                        }
                        str2 = null;
                    }
                    if (abstractC0704sy instanceof ik6) {
                        str4 = ((ik6) abstractC0704sy).f14709h;
                    } else if (abstractC0704sy instanceof ol5) {
                        str4 = ((ol5) abstractC0704sy).f25844h;
                    } else {
                        str4 = str8;
                    }
                    if (str4 != null || nl8.m7654p0(str4)) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    arrayList.add(new in5(strMo4145a, gn5Var, strM5641b, str, strM5641b2, str2, str5, abstractC0704sy.mo4147c(), z2, z, uk5Var));
                    eo5Var = this;
                }
                str2 = str3;
                if (abstractC0704sy instanceof ik6) {
                    str4 = ((ik6) abstractC0704sy).f14709h;
                } else if (abstractC0704sy instanceof ol5) {
                    str4 = ((ol5) abstractC0704sy).f25844h;
                } else {
                    str4 = str8;
                }
                if (str4 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                arrayList.add(new in5(strMo4145a, gn5Var, strM5641b, str, strM5641b2, str2, str5, abstractC0704sy.mo4147c(), z2, z, uk5Var));
                eo5Var = this;
            }
        } while (!mg8Var.m7179k(value, fo5.m3597a(fo5Var, null, arrayList, false, false, false, null, null, false, null, null, 1021)));
    }

    /* JADX INFO: renamed from: m */
    public final void m3055m(String str) {
        this.f8078B.add(str);
        List list = this.f8105v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC0704sy abstractC0704sy = (AbstractC0704sy) obj;
            if (!(abstractC0704sy instanceof ik6) || !z14.m12812k(((ik6) abstractC0704sy).f14710i, str)) {
                arrayList.add(obj);
            }
        }
        this.f8105v = arrayList;
        m3054l(new wl5((byte) 12));
    }

    /* JADX INFO: renamed from: n */
    public final void m3056n() {
        if (this.f8098o || !this.f8097n) {
            return;
        }
        ao5 ao5VarM3047e = m3047e();
        if (ao5VarM3047e == null) {
            m3048f(sk5.f32500i);
            return;
        }
        if (!z14.m12812k(this.f8096m, ao5VarM3047e)) {
            m3048f(null);
        }
        this.f8096m = ao5VarM3047e;
        m3057o(1);
    }

    /* JADX INFO: renamed from: o */
    public final void m3057o(int i) {
        ao5 ao5Var;
        Object value;
        if (this.f8098o || !this.f8097n || !m3045c() || (ao5Var = this.f8096m) == null) {
            return;
        }
        m3046d();
        long j = this.f8100q;
        long j2 = this.f8099p;
        mg8 mg8Var = this.f8094k;
        kn5 kn5Var = ((fo5) mg8Var.getValue()).f9709a;
        this.f8104u = false;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, fo5.m3597a((fo5) value, null, null, i == 1, i > 1, false, null, null, false, null, null, 915)));
        xf8 xf8VarM2776G = e65.m2776G(this.f8084a, null, cp1.f4895j, new bo5(i, this, kn5Var, ao5Var, j2, j, null), 1);
        this.f8101r = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: p */
    public final void m3058p(nk6 nk6Var, boolean z) {
        ao5 ao5Var;
        nk6 nk6Var2;
        nk6 nk6Var3 = nk6Var;
        String str = nk6Var3.f23997a;
        String str2 = !nl8.m7654p0(str) ? str : null;
        if (str2 == null || this.f8078B.contains(str2)) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f8077A;
        p34 p34Var = (p34) linkedHashMap.get(str2);
        if ((p34Var != null && p34Var.mo892g()) || (ao5Var = this.f8096m) == null) {
            return;
        }
        long j = this.f8099p;
        List list = this.f8105v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ik6) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (z14.m12812k(((ik6) obj2).f14710i, str2)) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            this.f8108y.remove(((ik6) obj3).f14703b);
        }
        while (true) {
            mg8 mg8Var = this.f8094k;
            Object value = mg8Var.getValue();
            fo5 fo5VarM3597a = (fo5) value;
            ok6 ok6Var = fo5VarM3597a.f9718j;
            if (z14.m12812k((ok6Var == null || (nk6Var2 = ok6Var.f25714a) == null) ? null : nk6Var2.f23997a, str2)) {
                ok6Var.getClass();
                fo5VarM3597a = fo5.m3597a(fo5VarM3597a, null, null, false, false, false, null, null, false, null, ok6.m8064a(ok6Var, true, null, false, 51), 511);
            }
            if (mg8Var.m7179k(value, fo5VarM3597a)) {
                xf8 xf8VarM2776G = e65.m2776G(this.f8084a, null, cp1.f4895j, new do5(this, str2, z, ao5Var, j, nk6Var3, null), 1);
                linkedHashMap.put(str2, xf8VarM2776G);
                m3054l(new wl5((byte) 12));
                xf8VarM2776G.start();
                return;
            }
            nk6Var3 = nk6Var;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m3059q(String str, y73 y73Var) {
        mg8 mg8Var;
        Object value;
        fo5 fo5VarM3597a;
        nk6 nk6Var;
        do {
            mg8Var = this.f8094k;
            value = mg8Var.getValue();
            fo5VarM3597a = (fo5) value;
            ok6 ok6Var = fo5VarM3597a.f9718j;
            if (z14.m12812k((ok6Var == null || (nk6Var = ok6Var.f25714a) == null) ? null : nk6Var.f23997a, str)) {
                fo5VarM3597a = fo5.m3597a(fo5VarM3597a, null, null, false, false, false, null, null, false, null, (ok6) y73Var.mo37c(ok6Var), 511);
            }
        } while (!mg8Var.m7179k(value, fo5VarM3597a));
    }
}
