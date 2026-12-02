package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r29 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f29848i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ d39 f29849j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f29850k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f29851l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f29852m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f29853n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ c29 f29854o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ w73 f29855p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f29856q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ qz2 f29857r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ f98 f29858s;

    public r29(long j, qz2 qz2Var, w73 w73Var, y73 y73Var, ef5 ef5Var, f98 f98Var, c29 c29Var, d39 d39Var, List list, boolean z, boolean z2) {
        this.f29848i = list;
        this.f29849j = d39Var;
        this.f29850k = z;
        this.f29851l = z2;
        this.f29852m = y73Var;
        this.f29853n = j;
        this.f29854o = c29Var;
        this.f29855p = w73Var;
        this.f29856q = ef5Var;
        this.f29857r = qz2Var;
        this.f29858s = f98Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) throws Exception {
        int i;
        ob5 ob5VarM8419a;
        ob5 ob5VarM12788B;
        boolean z;
        boolean z2;
        String strM5641b;
        y73 y73Var;
        ng0 ng0Var;
        float f;
        l19 l19Var;
        boolean z3;
        pg4 pg4Var = (pg4) obj;
        int iIntValue = ((Number) obj2).intValue();
        k93 k93Var = (k93) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= k93Var.m6066d(iIntValue) ? 32 : 16;
        }
        if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
            oe1 oe1Var = (oe1) this.f29848i.get(iIntValue);
            k93Var.m6065c0(-129746489);
            boolean z4 = oe1Var instanceof je1;
            d39 d39Var = this.f29849j;
            boolean z5 = z4 && z14.m12812k(((je1) oe1Var).f16094a.f27138a, d39Var.f5438B);
            boolean z6 = this.f29850k;
            lb5 lb5Var = lb5.f19503i;
            nn1 nn1Var = null;
            if (z6) {
                k99 k99Var = z5 ? null : s29.f31497b;
                tf8 tf8Var = s29.f31499d;
                k99 k99Var2 = s29.f31498c;
                pg4Var.getClass();
                ob5VarM8419a = pg4.m8419a(lb5Var, k99Var, tf8Var, k99Var2);
            } else if (z4 && ((je1) oe1Var).f16095b && !z5) {
                k99 k99Var3 = s29.f31497b;
                pg4Var.getClass();
                ob5VarM8419a = pg4.m8419a(lb5Var, k99Var3, null, null);
            } else {
                ob5VarM8419a = lb5Var;
            }
            C0769up c0769up = ti1.f33974a;
            if (z5) {
                k93Var.m6065c0(-1389629637);
                Object[] objArr = new Object[0];
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new sk8((byte) 27);
                    k93Var.m6083l0(objM6051Q);
                }
                ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = l14.m6454a(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f);
                    k93Var.m6083l0(objM6051Q2);
                }
                C0585pr c0585pr = (C0585pr) objM6051Q2;
                boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(c0585pr);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f || objM6051Q3 == c0769up) {
                    objM6051Q3 = new m98(c0585pr, ef5Var, nn1Var, (byte) 9);
                    k93Var.m6083l0(objM6051Q3);
                }
                ni0.m7556k((m83) objM6051Q3, k93Var, c0585pr);
                boolean zM6074h = k93Var.m6074h(c0585pr);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6074h || objM6051Q4 == c0769up) {
                    objM6051Q4 = new z63(c0585pr, (byte) 4);
                    k93Var.m6083l0(objM6051Q4);
                }
                ob5VarM12788B = z14.m12788B(lb5Var, (y73) objM6051Q4);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1389628693);
                k93Var.m6090p(false);
                ob5VarM12788B = lb5Var;
            }
            ob5 ob5VarMo6714D = ob8.m7962f(lb5Var, 1.0f).mo6714D(ob5VarM8419a).mo6714D(ob5VarM12788B);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z7 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z7) {
                k93Var.m6080k(dc4Var);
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
            w73 w73Var = this.f29855p;
            c29 c29Var = this.f29854o;
            if (z4) {
                k93Var.m6065c0(-1784974398);
                je1 je1Var = (je1) oe1Var;
                pd4 pd4Var = je1Var.f16094a;
                boolean z8 = je1Var.f16095b;
                boolean z9 = this.f29851l;
                boolean z10 = z9 && !d39Var.f5467u.contains(pd4Var.f27138a);
                y73 y73Var2 = this.f29852m;
                if (y73Var2 == null) {
                    k93Var.m6065c0(-1784405053);
                    k93Var.m6090p(false);
                    y73Var = null;
                } else {
                    k93Var.m6065c0(-1784405052);
                    boolean zM6070f2 = k93Var.m6070f(w73Var) | k93Var.m6070f(y73Var2);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new m67(w73Var, y73Var2, (byte) 11);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    y73Var = (y73) objM6051Q5;
                    k93Var.m6090p(false);
                }
                ng0 ng0VarM2215a = d39Var.m2215a(pd4Var);
                String str = d39Var.f5469w;
                boolean z11 = z10;
                Long l = pd4Var.f27153p;
                if (l == null) {
                    l = (!d39Var.f5440D || str == null || nl8.m7654p0(str) || !str.equals(pd4Var.f27141d)) ? null : d39Var.f5472z;
                }
                if (je1Var.f16095b) {
                    ng0Var = ng0VarM2215a;
                    f = 12.0f;
                } else {
                    ng0Var = ng0VarM2215a;
                    f = (pd4Var.f27144g <= 0 || ((l19Var = (l19) d39Var.f5457k.get(pd4Var.f27138a)) != null && l19Var.f18944a)) ? 8.0f : 0.0f;
                }
                ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 0.0f, 0.0f, 0.0f, f, 7);
                boolean zM6074h2 = k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var) | k93Var.m6072g(z9);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new p29(c29Var, je1Var, z9, this.f29857r);
                    k93Var.m6083l0(objM6051Q6);
                }
                w73 w73Var2 = (w73) objM6051Q6;
                boolean zM6070f3 = k93Var.m6070f(w73Var) | k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new q29(w73Var, c29Var, je1Var, (byte) 0);
                    k93Var.m6083l0(objM6051Q7);
                }
                w73 w73Var3 = (w73) objM6051Q7;
                boolean zM6070f4 = k93Var.m6070f(w73Var);
                ef5 ef5Var2 = this.f29856q;
                boolean zM6070f5 = zM6070f4 | k93Var.m6070f(ef5Var2);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6070f5 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new m67(w73Var, ef5Var2, (byte) 12);
                    k93Var.m6083l0(objM6051Q8);
                }
                y73 y73Var3 = (y73) objM6051Q8;
                boolean zM6070f6 = k93Var.m6070f(w73Var) | k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var);
                Object objM6051Q9 = k93Var.m6051Q();
                if (zM6070f6 || objM6051Q9 == c0769up) {
                    z3 = true;
                    objM6051Q9 = new q29(w73Var, c29Var, je1Var, (byte) 1);
                    k93Var.m6083l0(objM6051Q9);
                } else {
                    z3 = true;
                }
                p19.m8259c(pd4Var, this.f29853n, z8, z11, w73Var2, w73Var3, y73Var3, y73Var, ob5VarM7533T, (w73) objM6051Q9, this.f29855p, ng0Var, l, k93Var, pd4.f27137q, ng0.f23771f << 3);
                k93Var = k93Var;
                k93Var.m6090p(false);
                z = false;
                z2 = z3;
            } else if (oe1Var instanceof ne1) {
                k93Var.m6065c0(-750270877);
                ne1 ne1Var = (ne1) oe1Var;
                boolean z12 = ne1Var.f23715c;
                long j = ne1Var.f23714b;
                float f2 = p19.f26650b;
                long j2 = j < 1 ? 1L : j;
                mc4 mc4Var = mc4.f21214Aa;
                String strM5642c = jd4.m5642c(j2, mc4Var, mc4.f21973ya, mc4.f21988za, new Object[0]);
                if (z12) {
                    strM5641b = jd4.m5641b(mc4.f21909u6, j2 == 1 ? jd4.m5641b(mc4Var, new Object[0]) : jd4.m5641b(mc4.f21958xa, new Object[0]));
                } else {
                    strM5641b = jd4.m5641b(mc4.f21232Bd, Long.valueOf(j2), strM5642c);
                }
                boolean zM6070f7 = k93Var.m6070f(w73Var) | k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var);
                Object objM6051Q10 = k93Var.m6051Q();
                if (zM6070f7 || objM6051Q10 == c0769up) {
                    objM6051Q10 = new C0754ua(w73Var, c29Var, ne1Var, (byte) 11);
                    k93Var.m6083l0(objM6051Q10);
                }
                s29.m9562f(strM5641b, z12, (w73) objM6051Q10, k93Var, 0);
                k93Var.m6090p(false);
                z2 = true;
                z = false;
            } else {
                if (oe1Var instanceof le1) {
                    k93Var.m6065c0(-750261012);
                    z = false;
                    ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var, p19.f26650b, 0.0f, 0.0f, 12.0f, 6);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                    s29.m9561e(this.f29858s, 1, k93Var, 56);
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                } else {
                    z = false;
                    if (oe1Var instanceof ke1) {
                        k93Var.m6065c0(-750255826);
                        ke1 ke1Var = (ke1) oe1Var;
                        String str2 = ke1Var.f17715b;
                        boolean zM6074h3 = k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var);
                        Object objM6051Q11 = k93Var.m6051Q();
                        if (zM6074h3 || objM6051Q11 == c0769up) {
                            objM6051Q11 = new C0199fa(c29Var, ke1Var, (byte) 21);
                            k93Var.m6083l0(objM6051Q11);
                        }
                        s29.m9558b(str2, (w73) objM6051Q11, ni0.m7533T(lb5Var, p19.f26650b, 0.0f, 0.0f, 14.0f, 6), k93Var, 0, 0);
                        k93Var.m6090p(false);
                    } else {
                        if (!(oe1Var instanceof me1)) {
                            throw tc5.m10163f(-750317530, k93Var, false);
                        }
                        k93Var.m6065c0(-750248306);
                        boolean zM6074h4 = k93Var.m6074h(c29Var) | k93Var.m6074h(oe1Var);
                        Object objM6051Q12 = k93Var.m6051Q();
                        if (zM6074h4 || objM6051Q12 == c0769up) {
                            objM6051Q12 = new C0199fa(c29Var, (me1) oe1Var, (byte) 22);
                            k93Var.m6083l0(objM6051Q12);
                        }
                        z2 = true;
                        qp4.m8843b((w73) objM6051Q12, ni0.m7531R(ob8.m7957a(ni0.m7533T(lb5Var, p19.f26650b, 0.0f, 0.0f, 8.0f, 6), 58.0f, 40.0f), 12.0f, 0.0f, 2), false, null, null, e72.f7254g, k93Var, 196608, 28);
                        k93Var = k93Var;
                        k93Var.m6090p(false);
                    }
                }
                z2 = true;
            }
            k93Var.m6090p(z2);
            k93Var.m6090p(z);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
