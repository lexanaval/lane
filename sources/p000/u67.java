package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u67 {

    /* JADX INFO: renamed from: a */
    public final db1 f35192a;

    /* JADX INFO: renamed from: b */
    public final se7 f35193b;

    /* JADX INFO: renamed from: c */
    public final ba7 f35194c;

    /* JADX INFO: renamed from: d */
    public final ba7 f35195d;

    /* JADX INFO: renamed from: e */
    public final zh6 f35196e;

    /* JADX INFO: renamed from: f */
    public final C0092cf f35197f;

    /* JADX INFO: renamed from: g */
    public final mg8 f35198g;

    /* JADX INFO: renamed from: h */
    public final se7 f35199h;

    /* JADX INFO: renamed from: i */
    public t07 f35200i;

    /* JADX INFO: renamed from: j */
    public boolean f35201j;

    /* JADX INFO: renamed from: k */
    public q67 f35202k;

    /* JADX INFO: renamed from: l */
    public boolean f35203l;

    /* JADX INFO: renamed from: m */
    public boolean f35204m;

    /* JADX INFO: renamed from: n */
    public String f35205n;

    /* JADX INFO: renamed from: o */
    public long f35206o;

    /* JADX INFO: renamed from: p */
    public long f35207p;

    /* JADX INFO: renamed from: q */
    public long f35208q;

    /* JADX INFO: renamed from: r */
    public xf8 f35209r;

    /* JADX INFO: renamed from: s */
    public xf8 f35210s;

    /* JADX INFO: renamed from: t */
    public long f35211t;

    /* JADX INFO: renamed from: u */
    public final LinkedHashMap f35212u;

    /* JADX INFO: renamed from: v */
    public final LinkedHashSet f35213v;

    /* JADX INFO: renamed from: w */
    public final t38 f35214w;

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f35215x;

    /* JADX INFO: renamed from: y */
    public final LinkedHashMap f35216y;

    /* JADX INFO: renamed from: z */
    public final xf8 f35217z;

    public u67(db1 db1Var, se7 se7Var, ba7 ba7Var, ba7 ba7Var2, zh6 zh6Var, C0092cf c0092cf) {
        this.f35192a = db1Var;
        this.f35193b = se7Var;
        this.f35194c = ba7Var;
        this.f35195d = ba7Var2;
        this.f35196e = zh6Var;
        this.f35197f = c0092cf;
        mg8 mg8VarM51e = a25.m51e(new v67(255, false));
        this.f35198g = mg8VarM51e;
        this.f35199h = ni0.m7572t(mg8VarM51e);
        this.f35200i = (t07) se7Var.f32186i.getValue();
        this.f35204m = true;
        this.f35212u = new LinkedHashMap();
        this.f35213v = new LinkedHashSet();
        int i = u38.f35058a;
        this.f35214w = new t38(2);
        this.f35215x = new LinkedHashMap();
        this.f35216y = new LinkedHashMap();
        this.f35217z = e65.m2776G(db1Var, null, null, new w05(this, null, (byte) 15), 3);
    }

    /* JADX INFO: renamed from: a */
    public final void m10630a() {
        this.f35211t++;
        LinkedHashMap linkedHashMap = this.f35212u;
        List listM12040T0 = xb1.m12040T0(linkedHashMap.values());
        linkedHashMap.clear();
        this.f35213v.clear();
        Iterator it = listM12040T0.iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10631b() {
        this.f35206o++;
        this.f35207p++;
        xf8 xf8Var = this.f35209r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        m10630a();
        m10633d();
        m10632c();
        this.f35202k = null;
        this.f35205n = null;
        this.f35204m = true;
        v67 v67Var = new v67(255, false);
        mg8 mg8Var = this.f35198g;
        mg8Var.getClass();
        mg8Var.m7181m(null, v67Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m10632c() {
        LinkedHashMap linkedHashMap = this.f35216y;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((b44) ((y22) it.next())).mo895i(null);
        }
        linkedHashMap.clear();
        this.f35215x.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m10633d() {
        mg8 mg8Var;
        Object value;
        this.f35208q++;
        xf8 xf8Var = this.f35210s;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        do {
            mg8Var = this.f35198g;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, v67.m10959a((v67) value, null, false, false, false, null, null, null, 191)));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10634e(long j, t07 t07Var) {
        return this.f35206o == j && z14.m12812k(this.f35193b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m10635f(String str) {
        t07 t07Var;
        mg8 mg8Var;
        Object value;
        v67 v67Var;
        boolean z;
        boolean z2;
        q67 q67Var = this.f35202k;
        if (q67Var == null || (t07Var = (t07) this.f35193b.f32186i.getValue()) == null) {
            return;
        }
        long j = this.f35206o;
        long j2 = this.f35207p;
        do {
            mg8Var = this.f35198g;
            value = mg8Var.getValue();
            v67Var = (v67) value;
            z = true;
            if (str == null) {
                z2 = false;
            } else {
                z2 = true;
                z = false;
            }
        } while (!mg8Var.m7179k(value, v67.m10959a(v67Var, null, z, z2, false, null, null, null, 211)));
        this.f35209r = e65.m2776G(this.f35192a, null, null, new nz4(this, q67Var, str, j, t07Var, j2, (nn1) null), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m10636g() {
        t07 t07Var;
        LinkedHashSet linkedHashSet;
        if (!this.f35203l || this.f35202k == null || (t07Var = (t07) this.f35193b.f32186i.getValue()) == null) {
            return;
        }
        long j = this.f35206o;
        long j2 = this.f35211t;
        mg8 mg8Var = this.f35198g;
        List list = ((v67) mg8Var.getValue()).f36663a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = ((yp0) it.next()).f42176b.f25985m;
            if (str2 != null && !nl8.m7654p0(str2)) {
                str = str2;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listM12040T0.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            linkedHashSet = this.f35213v;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            String str3 = (String) next;
            if (!((v67) mg8Var.getValue()).f36670h.containsKey(str3) && !linkedHashSet.contains(str3)) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            String str4 = (String) arrayList2.get(i);
            linkedHashSet.add(str4);
            u67 u67Var = this;
            xf8 xf8VarM2776G = e65.m2776G(u67Var.f35192a, null, cp1.f4895j, new r67(u67Var, j2, str4, j, t07Var, this.f35197f, null), 1);
            u67Var.f35212u.put(str4, xf8VarM2776G);
            xf8VarM2776G.start();
            this = u67Var;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10637h() {
        String str = this.f35205n;
        if (str == null || this.f35202k == null) {
            return;
        }
        mg8 mg8Var = this.f35198g;
        if (((v67) mg8Var.getValue()).f36665c || ((v67) mg8Var.getValue()).f36666d || !this.f35203l) {
            return;
        }
        m10635f(str);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bf A[Catch: CancellationException -> 0x00d7, all -> 0x0105, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0105, blocks: (B:12:0x0030, B:29:0x007b, B:31:0x0081, B:33:0x0087, B:35:0x008b, B:36:0x0096, B:38:0x009e, B:45:0x00bf, B:58:0x00e2, B:60:0x00e6, B:62:0x00ec, B:63:0x00ed), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v11, types: [ij0] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [nn1, s67] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0, types: [ij0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [y22] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r14v6, types: [y22] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX INFO: renamed from: i */
    public final Object m10638i(ij0 ij0Var, long j, t07 t07Var, pn1 pn1Var) {
        ?? s67Var;
        ?? r0;
        ?? r10;
        CancellationException e;
        ?? r1;
        ?? r11;
        Object nq7Var;
        if (pn1Var instanceof s67) {
            s67 s67Var2 = (s67) pn1Var;
            int i = s67Var2.f31698r;
            if ((i & Integer.MIN_VALUE) != 0) {
                s67Var2.f31698r = i - Integer.MIN_VALUE;
                s67Var = s67Var2;
            } else {
                s67Var = new s67(this, pn1Var);
            }
        } else {
            s67Var = new s67(this, pn1Var);
        }
        Object obj = s67Var.f31696p;
        int i2 = s67Var.f31698r;
        nn1 nn1Var = null;
        yo0 yo0Var = yo0.f42122i;
        ?? r5 = this.f35215x;
        ?? r6 = this.f35216y;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = s67Var.f31695o;
                r10 = s67Var.f31694n;
                t07Var = s67Var.f31693m;
                r0 = s67Var.f31692l;
                try {
                    yy4.m12769w(obj);
                    r1 = r0;
                    r11 = r10;
                    nq7Var = (qq7) obj;
                    if (this.f35203l || !m10634e(j, t07Var)) {
                        nq7Var = new nq7(yo0Var);
                        if (((b44) r11).m887b0() && r6.get(r1) == r11) {
                        }
                        return nq7Var;
                    }
                    if (nq7Var instanceof pq7) {
                        r5.remove(r1);
                        r5.put(r1, ((pq7) nq7Var).f27693a);
                        while (r5.size() > 8) {
                            Set setKeySet = r5.keySet();
                            setKeySet.getClass();
                            r5.remove(xb1.m12057h0(setKeySet));
                        }
                    }
                    if (!((b44) r11).m887b0() || r6.get(r1) != r11) {
                        return nq7Var;
                    }
                    r6.remove(r1);
                    return nq7Var;
                } catch (CancellationException e2) {
                    e = e2;
                    if (!this.f35203l && m10634e(j, t07Var)) {
                        throw e;
                    }
                    nq7 nq7Var2 = new nq7(yo0Var);
                    if (((b44) r10).m887b0() && r6.get(r0) == r10) {
                        r6.remove(r0);
                    }
                    return nq7Var2;
                }
            }
            yy4.m12769w(obj);
            fj0 fj0Var = (fj0) r5.get(ij0Var);
            if (fj0Var != null) {
                return new pq7(fj0Var);
            }
            Object objM2788l = r6.get(ij0Var);
            if (objM2788l == null) {
                objM2788l = e65.m2788l(this.f35192a, null, null, new h86((Object) this, (Object) ij0Var, nn1Var, (byte) 18), 3);
                r6.put(ij0Var, objM2788l);
            }
            ?? r14 = (y22) objM2788l;
            try {
                s67Var.f31692l = ij0Var;
                s67Var.f31693m = t07Var;
                s67Var.f31694n = r14;
                s67Var.f31695o = j;
                s67Var.f31698r = 1;
                Object objMo3488P = r14.mo3488P(s67Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo3488P == ap1Var) {
                    return ap1Var;
                }
                r1 = ij0Var;
                r11 = r14;
                obj = objMo3488P;
                nq7Var = (qq7) obj;
                if (this.f35203l) {
                    nq7Var = new nq7(yo0Var);
                    if (((b44) r11).m887b0()) {
                        r6.remove(r1);
                    }
                } else {
                    nq7Var = new nq7(yo0Var);
                    if (((b44) r11).m887b0()) {
                        r6.remove(r1);
                    }
                }
                return nq7Var;
            } catch (CancellationException e3) {
                r0 = ij0Var;
                r10 = r14;
                e = e3;
                if (!this.f35203l) {
                }
                nq7 nq7Var3 = new nq7(yo0Var);
                if (((b44) r10).m887b0()) {
                    r6.remove(r0);
                }
                return nq7Var3;
            } catch (Throwable th) {
                th = th;
                s67Var = ij0Var;
                ij0Var = r14;
                if (((b44) ij0Var).m887b0() && r6.get(s67Var) == ij0Var) {
                    r6.remove(s67Var);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public final void m10639j(yp0 yp0Var) {
        t07 t07Var;
        p67 p67Var;
        String str;
        vp0 vp0Var;
        yp0 yp0Var2 = yp0Var;
        vp0 vp0Var2 = yp0Var2.f42175a;
        q67 q67Var = this.f35202k;
        if (q67Var == null || (t07Var = (t07) this.f35193b.f32186i.getValue()) == null) {
            return;
        }
        mg8 mg8Var = this.f35198g;
        List list = ((v67) mg8Var.getValue()).f36663a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    p67Var = ((v67) mg8Var.getValue()).f36669g;
                    if (p67Var != null || (vp0Var = p67Var.f26877a.f42175a) == null) {
                        str = null;
                    } else {
                        str = vp0Var.f37393a;
                    }
                    if (!z14.m12812k(str, vp0Var2.f37393a)) {
                        return;
                    }
                } else if (z14.m12812k(((yp0) it.next()).f42175a.f37393a, vp0Var2.f37393a)) {
                }
            }
        } else {
            p67Var = ((v67) mg8Var.getValue()).f36669g;
            if (p67Var != null) {
                str = null;
            } else {
                str = null;
            }
            if (!z14.m12812k(str, vp0Var2.f37393a)) {
                return;
            }
        }
        m10633d();
        long j = this.f35206o;
        long j2 = this.f35208q;
        fj0 fj0Var = (fj0) this.f35215x.get(vp0Var2.f37402j);
        while (true) {
            Object value = mg8Var.getValue();
            long j3 = j;
            long j4 = j2;
            fj0 fj0Var2 = fj0Var;
            if (mg8Var.m7179k(value, v67.m10959a((v67) value, null, false, false, false, null, new p67(yp0Var2, q67Var.f28436c, j4, fj0Var2, fj0Var == null, null, false), null, 191))) {
                this.f35210s = e65.m2776G(this.f35192a, null, null, new k86(this, q67Var, yp0Var, j3, j4, t07Var, null), 3);
                return;
            }
            yp0Var2 = yp0Var;
            fj0Var = fj0Var2;
            j2 = j4;
            j = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: k */
    public final Object m10640k(yp0 yp0Var, pn1 pn1Var) {
        t67 t67Var;
        List<yp0> list;
        long j;
        t07 t07Var;
        if (pn1Var instanceof t67) {
            t67Var = (t67) pn1Var;
            int i = t67Var.f33443p;
            if ((i & Integer.MIN_VALUE) != 0) {
                t67Var.f33443p = i - Integer.MIN_VALUE;
            } else {
                t67Var = new t67(this, pn1Var);
            }
        } else {
            t67Var = new t67(this, pn1Var);
        }
        t67 t67Var2 = t67Var;
        Object objM10638i = t67Var2.f33441n;
        int i2 = t67Var2.f33443p;
        Object obj = null;
        if (i2 == 0) {
            yy4.m12769w(objM10638i);
            t07 t07Var2 = (t07) this.f35193b.f32186i.getValue();
            if (t07Var2 != null) {
                long j2 = this.f35206o;
                if (this.f35203l && this.f35202k != null && ((list = ((v67) this.f35198g.getValue()).f36663a) == null || !list.isEmpty())) {
                    for (yp0 yp0Var2 : list) {
                        String str = yp0Var2.f42175a.f37393a;
                        vp0 vp0Var = yp0Var.f42175a;
                        vp0 vp0Var2 = yp0Var.f42175a;
                        if (z14.m12812k(str, vp0Var.f37393a) && z14.m12812k(yp0Var2.f42175a.f37402j, vp0Var2.f37402j)) {
                            ij0 ij0Var = vp0Var2.f37402j;
                            t67Var2.f33439l = t07Var2;
                            t67Var2.f33440m = j2;
                            t67Var2.f33443p = 1;
                            objM10638i = m10638i(ij0Var, j2, t07Var2, t67Var2);
                            Object obj2 = ap1.f1423i;
                            if (objM10638i == obj2) {
                                return obj2;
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
        j = t67Var2.f33440m;
        t07Var = t67Var2.f33439l;
        yy4.m12769w(objM10638i);
        qq7 qq7Var = (qq7) objM10638i;
        if (!(qq7Var instanceof pq7)) {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                break;
            }
            break;
            return null;
        }
        Object obj3 = ((pq7) qq7Var).f27693a;
        if (this.f35203l && m10634e(j, t07Var)) {
            obj = obj3;
        }
        return (fj0) obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m10641l() {
        if (this.f35202k == null || this.f35193b.f32186i.getValue() == null || !this.f35203l) {
            return;
        }
        this.f35207p++;
        xf8 xf8Var = this.f35209r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f35205n = null;
        m10635f(null);
    }
}
