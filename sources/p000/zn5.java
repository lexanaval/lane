package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zn5 {

    /* JADX INFO: renamed from: a */
    public static final long f43640a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f43641b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final long f43642c = jo7.m5801h(4280953386L);

    /* JADX INFO: renamed from: d */
    public static final float f43643d = 28.0f;

    /* JADX INFO: renamed from: e */
    public static final List f43644e = zl5.m13004D(new pe8(jo7.m5801h(4282466621L), 4522334602173685432L, 1.04f, 0.51f, 0.44f));

    /* JADX INFO: renamed from: a */
    public static final void m13066a(String str, String str2, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-983454002);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 48.0f), ot7.f26218a), jo7.m5801h(4280887593L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            String upperCase = nl8.m7637J0(1, str).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            pw8.m8565b(upperCase, null, f43641b, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            String str3 = null;
            if (str2 != null && !nl8.m7654p0(str2)) {
                str3 = str2;
            }
            if (str3 == null) {
                k93Var2.m6065c0(-395682209);
            } else {
                k93Var2.m6065c0(-395682208);
                l14.m6457d(str3, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
            }
            k93Var2.m6090p(false);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new wn5(i, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13067b(int i, w73 w73Var, k93 k93Var, ob5 ob5Var, String str, boolean z, boolean z2) {
        ob5 ob5Var2;
        k93Var.m6067d0(421465938);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6070f(ob5Var) ? 16384 : 8192);
        byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            ob5Var2 = ob5Var;
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob5Var2, 48.0f), mt7VarM8136b);
            long jM1005c = bc1.f2451e;
            if (!z2) {
                jM1005c = bc1.m1005c(0.025f, jM1005c);
            }
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, jM1005c, e65.f7205r), 0.7f, z2 ? bc1.f2454h : bc1.m1005c(0.09f, jM1005c), mt7VarM8136b), z, str, null, e72.m2831y(-1817496452, new vn5(z2, z, str, b), k93Var), k93Var, ((i2 >> 9) & 14) | 196608 | ((i2 << 3) & 896) | ((i2 << 9) & 7168), 16);
        } else {
            ob5Var2 = ob5Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new os1(i, w73Var, ob5Var2, str, z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0520  */
    /* JADX WARN: Code duplicated, block: B:148:0x0522  */
    /* JADX WARN: Code duplicated, block: B:153:0x052d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0537  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m13068c(final in5 in5Var, final y73 y73Var, final y73 y73Var2, final y73 y73Var3, k93 k93Var, int i) {
        String str;
        qh1 qh1Var;
        qh1 qh1Var2;
        float f;
        boolean z;
        final in5 in5Var2;
        C0769up c0769up;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objM6051Q;
        boolean z5;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1613407877);
        int i3 = i | (k93Var2.m6074h(in5Var) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(y73Var2) ? 256 : 128) | (k93Var2.m6074h(y73Var3) ? 2048 : 1024);
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            gn5 gn5Var = in5Var.f14904b;
            String str2 = in5Var.f14908f;
            String str3 = in5Var.f14903a;
            boolean z6 = gn5Var == gn5.f11520m;
            k93Var2.m6065c0(1785204);
            String strM2880a = in5Var.f14905c;
            if (nl8.m7654p0(strM2880a)) {
                strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            boolean z7 = (nl8.m7654p0(str3) || in5Var.f14912j) ? false : true;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(AbstractC0021ak.m340i(ob8.m7962f(lb5Var, 1.0f), in5Var.f14911i ? 0.55f : 1.0f), "notification_".concat(str3));
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2477S);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z8 = z7;
            boolean z9 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z9) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var3 = fv7.f10075F;
            tt4.m10372G(qh1Var3, k93Var2, xc1VarM11457a);
            qh1 qh1Var4 = fv7.f10074E;
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var5 = fv7.f10076G;
            tt4.m10372G(qh1Var5, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var6 = fv7.f10073D;
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 48.0f, 0.0f, 2);
            String strM5641b = jd4.m5641b(mc4.f21784m9, strM2880a);
            tr7 tr7Var = new tr7(0);
            int i4 = i3 & 14;
            boolean z10 = ((i3 & 112) == 32) | (i4 == 4 || k93Var2.m6074h(in5Var));
            Object objM6051Q2 = k93Var2.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (z10 || objM6051Q2 == c0769up2) {
                final byte b = 0;
                objM6051Q2 = new w73() { // from class: un5
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        in5 in5Var3 = in5Var;
                        y73 y73Var4 = y73Var;
                        switch (b2) {
                            case 0:
                                y73Var4.mo37c(in5Var3.f14903a);
                                break;
                            case 1:
                                y73Var4.mo37c(in5Var3.f14903a);
                                break;
                            default:
                                y73Var4.mo37c(in5Var3.f14903a);
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM8833B = qp4.m8833B(ob5VarM7966j, 0.98f, z8, strM5641b, tr7Var, (w73) objM6051Q2);
            boolean z11 = i4 == 4 || k93Var2.m6074h(in5Var);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (z11 || objM6051Q3 == c0769up2) {
                objM6051Q3 = new oy4(in5Var, (byte) 7);
                k93Var2.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM2477S2 = ds7.m2477S(e38.m2744b(ob5VarM8833B, false, (y73) objM6051Q3), "notification_open_".concat(str3));
            lx0 lx0Var = fv7.f10114s;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM2477S2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var5, k93Var2);
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P2);
            m13066a(strM2880a, in5Var.f14906d, k93Var2, 0);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
            eu7 eu7Var = eu7.f8415a;
            ob5 ob5VarMo2574b = eu7Var.mo2574b(lb5Var, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarMo2574b);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var5, k93Var2);
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P3);
            C0624qt c0624qt = new C0624qt();
            int iM8932d = c0624qt.m8932d(new ff8(0L, 0L, p13.f26603o, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
            try {
                c0624qt.m8930b(strM2880a);
                c0624qt.m8931c(iM8932d);
                c0624qt.m8930b(" ");
                c0624qt.m8930b(in5Var.f14907e);
                if (z6 || str2 == null || nl8.m7654p0(str2)) {
                    str = str2;
                } else {
                    int iM8932d2 = c0624qt.m8932d(new ff8(f43641b, 0L, p13.f26601m, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                    try {
                        c0624qt.m8930b(" “");
                        str = str2;
                        c0624qt.m8930b(str);
                        c0624qt.m8930b("”");
                        c0624qt.m8931c(iM8932d2);
                    } catch (Throwable th) {
                        c0624qt.m8931c(iM8932d2);
                        throw th;
                    }
                }
                String str4 = str;
                qh1 qh1Var7 = qh1Var4;
                pw8.m8566c(c0624qt.m8933e(), null, bc1.f2451e, qu4.m8959o(15), p13.f26602n, cp4.m1997D(k93Var), 0L, null, qu4.m8959o(23), 2, false, z6 ? 3 : 6, 0, null, null, null, k93Var, 1597824, 432, 501546);
                k93Var2 = k93Var;
                if (!z6 || str4 == null || nl8.m7654p0(str4)) {
                    k93Var2.m6065c0(1439741101);
                    k93Var2.m6090p(false);
                } else {
                    tc5.m10179v(k93Var2, 1439468177, lb5Var, 4.0f, k93Var2);
                    pw8.m8565b(in5Var.f14908f, null, f43641b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(23), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                if (in5Var.f14904b != gn5.f11518k) {
                    k93Var2.m6065c0(735834019);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(new ij9(), 36.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280427554L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var3, k93Var2, s15VarM9036c);
                    qh1Var7 = qh1Var7;
                    tt4.m10372G(qh1Var7, k93Var2, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var2, qh1Var5, k93Var2);
                    tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P4);
                    k93 k93Var3 = k93Var2;
                    qh1Var2 = qh1Var6;
                    lq3.m6935a(bz4.m1394h(), null, ob8.m7970n(lb5Var, 18.0f), bc1.m1005c(0.55f, f43641b), k93Var3, 3504, 0);
                    k93Var2 = k93Var3;
                    String str5 = in5Var.f14909g;
                    if (str5 == null || nl8.m7654p0(str5)) {
                        str5 = null;
                    }
                    if (str5 == null) {
                        k93Var2.m6065c0(278873065);
                        z5 = false;
                        k93Var2.m6090p(false);
                        qh1Var = qh1Var3;
                        f = 1.0f;
                    } else {
                        k93Var2.m6065c0(278873066);
                        f = 1.0f;
                        qh1Var = qh1Var3;
                        l14.m6457d(str5, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                        k93Var2 = k93Var;
                        z5 = false;
                        k93Var2.m6090p(false);
                    }
                    z = true;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(z5);
                } else {
                    qh1Var5 = qh1Var5;
                    qh1Var = qh1Var3;
                    qh1Var2 = qh1Var6;
                    f = 1.0f;
                    z = true;
                    k93Var2.m6065c0(736437527);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(z);
                if (z6) {
                    tc5.m10179v(k93Var2, -451059664, lb5Var, 16.0f, k93Var2);
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, f);
                    cu7 cu7VarM628a2 = au7.m628a(new C0964zz(8.0f, z, new fr2((byte) 3)), lx0Var, k93Var2, 6);
                    int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l5 = k93Var2.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var7, k93Var2, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var2, qh1Var5, k93Var2);
                    tt4.m10372G(qh1Var2, k93Var2, ob5VarM11941P5);
                    String strM2880a2 = ec4.m2880a((dl8) kk8.f18182e.getValue(), new Object[0], k93Var2);
                    in5Var2 = in5Var;
                    boolean z12 = ((i3 & 7168) == 2048) | (i4 == 4 || k93Var2.m6074h(in5Var2));
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (z12) {
                        c0769up = c0769up2;
                    } else {
                        c0769up = c0769up2;
                        boolean z13 = objM6051Q4 != c0769up ? true : true;
                        m13067b(384, (w73) objM6051Q4, k93Var2, ds7.m2477S(eu7Var.mo2574b(lb5Var, f, z13), "notification_decline_".concat(str3)), strM2880a2, z8, false);
                        String strM2880a3 = ec4.m2880a((dl8) bk8.f2870j0.getValue(), new Object[0], k93Var2);
                        if ((i3 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i4 != 4 || k93Var2.m6074h(in5Var2)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objM6051Q = k93Var2.m6051Q();
                        if (z4 || objM6051Q == c0769up) {
                            final byte b2 = 2;
                            objM6051Q = new w73() { // from class: un5
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b3 = b2;
                                    dc9 dc9Var = dc9.f5870a;
                                    in5 in5Var3 = in5Var2;
                                    y73 y73Var4 = y73Var2;
                                    switch (b3) {
                                        case 0:
                                            y73Var4.mo37c(in5Var3.f14903a);
                                            break;
                                        case 1:
                                            y73Var4.mo37c(in5Var3.f14903a);
                                            break;
                                        default:
                                            y73Var4.mo37c(in5Var3.f14903a);
                                            break;
                                    }
                                    return dc9Var;
                                }
                            };
                            k93Var2.m6083l0(objM6051Q);
                        }
                        m13067b(384, (w73) objM6051Q, k93Var2, ds7.m2477S(eu7Var.mo2574b(lb5Var, f, true), "notification_accept_".concat(str3)), strM2880a3, z8, true);
                        k93Var2.m6090p(true);
                        i2 = 0;
                        k93Var2.m6090p(false);
                    }
                    final boolean z14 = true ? 1 : 0;
                    objM6051Q4 = new w73() { // from class: un5
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b3 = z14;
                            dc9 dc9Var = dc9.f5870a;
                            in5 in5Var3 = in5Var2;
                            y73 y73Var4 = y73Var3;
                            switch (b3) {
                                case 0:
                                    y73Var4.mo37c(in5Var3.f14903a);
                                    break;
                                case 1:
                                    y73Var4.mo37c(in5Var3.f14903a);
                                    break;
                                default:
                                    y73Var4.mo37c(in5Var3.f14903a);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q4);
                    m13067b(384, (w73) objM6051Q4, k93Var2, ds7.m2477S(eu7Var.mo2574b(lb5Var, f, z13), "notification_decline_".concat(str3)), strM2880a2, z8, false);
                    String strM2880a4 = ec4.m2880a((dl8) bk8.f2870j0.getValue(), new Object[0], k93Var2);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i4 != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    z4 = z2 | z3;
                    objM6051Q = k93Var2.m6051Q();
                    if (z4) {
                        final byte b3 = 2;
                        objM6051Q = new w73() { // from class: un5
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b3;
                                dc9 dc9Var = dc9.f5870a;
                                in5 in5Var3 = in5Var2;
                                y73 y73Var4 = y73Var2;
                                switch (b4) {
                                    case 0:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                    case 1:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                    default:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        final byte b4 = 2;
                        objM6051Q = new w73() { // from class: un5
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b5 = b4;
                                dc9 dc9Var = dc9.f5870a;
                                in5 in5Var3 = in5Var2;
                                y73 y73Var4 = y73Var2;
                                switch (b5) {
                                    case 0:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                    case 1:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                    default:
                                        y73Var4.mo37c(in5Var3.f14903a);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                        k93Var2.m6083l0(objM6051Q);
                    }
                    m13067b(384, (w73) objM6051Q, k93Var2, ds7.m2477S(eu7Var.mo2574b(lb5Var, f, true), "notification_accept_".concat(str3)), strM2880a4, z8, true);
                    k93Var2.m6090p(true);
                    i2 = 0;
                    k93Var2.m6090p(false);
                } else {
                    in5Var2 = in5Var;
                    c0769up = c0769up2;
                    i2 = 0;
                    k93Var2.m6065c0(-450472493);
                    k93Var2.m6090p(false);
                }
                uk5 uk5Var = in5Var2.f14913k;
                if (uk5Var == null) {
                    k93Var2.m6065c0(-450432039);
                    k93Var2.m6090p(i2);
                } else {
                    tc5.m10179v(k93Var2, -450432038, lb5Var, 8.0f, k93Var2);
                    String strM13073h = m13073h(uk5Var, ec4.m2880a((dl8) oj8.f25608G0.getValue(), new Object[i2], k93Var2));
                    long jM5801h = jo7.m5801h(4294939282L);
                    q03 q03VarM1997D = cp4.m1997D(k93Var2);
                    long jM8959o = qu4.m8959o(12);
                    long jM8959o2 = qu4.m8959o(18);
                    Object objM6051Q5 = k93Var2.m6051Q();
                    if (objM6051Q5 == c0769up) {
                        objM6051Q5 = new wl5((byte) 9);
                        k93Var2.m6083l0(objM6051Q5);
                    }
                    k93 k93Var4 = k93Var2;
                    pw8.m8565b(strM13073h, e38.m2744b(lb5Var, false, (y73) objM6051Q5), jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var4, 24960, 48, 259944);
                    k93Var2 = k93Var4;
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            } catch (Throwable th2) {
                c0624qt.m8931c(iM8932d);
                throw th2;
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) in5Var, (Object) y73Var, (Object) y73Var2, (Object) y73Var3, i, (byte) 22);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m13069d(kn5 kn5Var, boolean z, boolean z2, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        C0769up c0769up;
        ob5 ob5VarM2744b;
        boolean z3 = z;
        boolean z4 = z2;
        Object obj = y73Var;
        k93 k93Var2 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        k93Var2.m6067d0(974379394);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6066d(kn5Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(obj) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 16384 : 8192;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), f43643d, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            ob5 ob5VarM6741I = ld0.m6741I(tc5.m10164g(k93Var2, ob5VarM11941P, qh1Var, 1.0f, true), ld0.m6740H(k93Var2), true, false, true);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM6741I);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
            k93Var2.m6065c0(540190153);
            cq2 cq2Var = kn5.f18317l;
            cq2Var.getClass();
            C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
            while (true) {
                boolean zHasNext = c0002a1.hasNext();
                c0769up = ti1.f33974a;
                if (!zHasNext) {
                    break;
                }
                kn5 kn5Var2 = (kn5) c0002a1.next();
                boolean z6 = kn5Var == kn5Var2;
                C0002a1 c0002a2 = c0002a1;
                mt7 mt7VarM8136b = ot7.m8136b(24.0f);
                ob5 ob5VarM7964h = ob8.m7964h(lb5Var, 48.0f);
                String strM2880a = ec4.m2880a(kn5Var2.f18318i, new Object[0], k93Var2);
                tr7 tr7Var = new tr7(4);
                boolean zM6066d = ((i2 & 7168) == 2048) | k93Var2.m6066d(kn5Var2.ordinal());
                Object objM6051Q = k93Var2.m6051Q();
                if (zM6066d || objM6051Q == c0769up) {
                    objM6051Q = new qh5(obj, (Object) kn5Var2, (byte) 5);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7964h, 0.0f, false, strM2880a, tr7Var, (w73) objM6051Q, 3);
                boolean z7 = z6;
                boolean zM6072g = k93Var2.m6072g(z7);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6072g || objM6051Q2 == c0769up) {
                    objM6051Q2 = new h20((byte) 15, z7);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM2477S = ds7.m2477S(e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q2), "notifications_filter_" + kn5Var2.name());
                mx0 mx0Var = fv7.f10109n;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM2477S);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                int i3 = i2;
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
                ob5 ob5VarM7531R2 = ni0.m7531R(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7964h(lb5Var, 36.0f), mt7VarM8136b), z7 ? bc1.f2451e : bc1.f2454h, e65.f7205r), 0.7f, z7 ? bc1.f2454h : bc1.m1005c(0.06f, bc1.f2451e), mt7VarM8136b), z7 ? 16.0f : 12.0f, 0.0f, 2);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c2);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P4);
                pw8.m8565b(ec4.m2880a(kn5Var2.f18318i, new Object[0], k93Var2), null, z7 ? bc1.f2448b : f43641b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 1, 0, null, null, k93Var, 24576, 24624, 243562);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                lb5Var = lb5Var;
                qh1Var2 = qh1Var2;
                qh1Var4 = qh1Var4;
                dc4Var = dc4Var;
                i2 = i3;
                c0002a1 = c0002a2;
                qh1Var3 = qh1Var3;
                qh1Var = qh1Var;
                obj = y73Var;
            }
            int i4 = i2;
            lb5 lb5Var2 = lb5Var;
            k93Var2.m6090p(false);
            k93Var2.m6090p(true);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 10.0f));
            boolean z8 = z2 && !z;
            String strM5641b = jd4.m5641b(mc4.f21586Z7, new Object[0]);
            ob5 ob5VarM2477S2 = ds7.m2477S(ob8.m7970n(lb5Var2, 48.0f), "notifications_mark_all_read");
            if (z) {
                k93Var2.m6065c0(404029746);
                Object objM6051Q3 = k93Var2.m6051Q();
                if (objM6051Q3 == c0769up) {
                    objM6051Q3 = new wl5((byte) 11);
                    k93Var2.m6083l0(objM6051Q3);
                }
                ob5VarM2744b = e38.m2744b(lb5Var2, false, (y73) objM6051Q3);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(404032550);
                k93Var2.m6090p(false);
                ob5VarM2744b = lb5Var2;
            }
            ob5 ob5VarMo6714D = ob5VarM2477S2.mo6714D(ob5VarM2744b);
            z3 = z;
            z4 = z2;
            qp4.m8843b(w73Var, ob5VarMo6714D, z8, strM5641b, null, e72.m2831y(-1787427384, new wm0(z4, z3, (byte) 2), k93Var2), k93Var2, ((i4 >> 12) & 14) | 196608, 16);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yn5(kn5Var, z3, z4, y73Var, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m13070e(f98 f98Var, int i, k93 k93Var, int i2) {
        byte b;
        ob5 ob5VarM6216A;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        k93Var.m6067d0(-1701995178);
        int i3 = (k93Var.m6074h(f98Var) ? 4 : 2) | i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            byte b2 = 3;
            if (f98Var != null) {
                k93Var.m6065c0(765177830);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98Var, k93Var, 70 | ((i3 << 3) & 112), 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(765178526);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7962f.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new wl5((byte) 10);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(28.0f, true, new fr2(b2)), kx0Var, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-1024029874);
            int i4 = 0;
            while (i4 < i) {
                ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7962f2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                int i5 = i4;
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
                mt7 mt7Var = ot7.f26218a;
                long j = f43642c;
                xo4.m12268c(k93Var, C0863x8.m11969p(ob5VarM7970n, j, mt7Var));
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 14.0f));
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(9.0f, true, new fr2((byte) 3)), kx0Var, k93Var, 6);
                dc4 dc4Var2 = dc4Var;
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var2);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                k93Var.m6065c0(2007633756);
                Iterator it = zl5.m13005E(Float.valueOf(0.92f), Float.valueOf(1.0f), Float.valueOf(0.64f)).iterator();
                while (it.hasNext()) {
                    xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, ((Number) it.next()).floatValue()), 14.0f), j, ot7.m8136b(4.0f)));
                }
                k93Var.m6090p(false);
                k93Var.m6090p(true);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 12.0f));
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7970n(lb5Var, 36.0f), j, ot7.m8136b(8.0f)));
                k93Var.m6090p(true);
                dc4Var = dc4Var2;
                i4 = i5 + 1;
            }
            b = 1;
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            b = 1;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new uq4(f98Var, i, i2, b);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m13071f(uk5 uk5Var, String str, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1093153779);
        int i2 = i | (k93Var2.m6070f(uk5Var) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new wl5((byte) 8);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q);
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
            pw8.m8565b(m13073h(uk5Var, str), null, f43641b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            if (z14.m12812k(uk5Var, sk5.f32500i)) {
                k93Var2 = k93Var;
                k93Var2.m6065c0(-1716621141);
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(-1716958452);
                k93Var2 = k93Var;
                qp4.m8843b(w73Var, ni0.m7533T(lb5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), false, jd4.m5641b(mc4.f21259Da, new Object[0]), null, mr9.f22680e, k93Var2, ((i2 >> 6) & 14) | 196656, 20);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 28, i, uk5Var, str, w73Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m13072g(final fo5 fo5Var, final w73 w73Var, final y73 y73Var, final y73 y73Var2, final w73 w73Var2, final y73 y73Var3, final y73 y73Var4, final w73 w73Var3, final w73 w73Var4, ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        int i3;
        final ob5 ob5Var2;
        k93 k93Var2;
        k93 k93Var3 = k93Var;
        fo5Var.getClass();
        boolean z = fo5Var.f9711c;
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        w73Var2.getClass();
        y73Var3.getClass();
        y73Var4.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var3.m6067d0(664717982);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var3.m6070f(fo5Var) : k93Var3.m6074h(fo5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var3.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var3.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var3.m6074h(y73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var3.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var3.m6074h(y73Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var3.m6074h(y73Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var3.m6074h(w73Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var3.m6074h(w73Var4) ? 67108864 : 33554432;
        }
        if ((i2 & 512) != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i3 |= k93Var3.m6064c(0.0f) ? 536870912 : 268435456;
        }
        if (k93Var3.m6053T(i3 & 1, (306783379 & i3) != 306783378)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var3);
            int i4 = i3 & 14;
            ef5 ef5VarM4851u = i15.m4851u(fo5Var, k93Var3);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var3, k93Var3);
            kn5 kn5Var = fo5Var.f9709a;
            boolean zM6070f = k93Var3.m6070f(yi4VarM322a) | k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6070f(ef5VarM4851u2);
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up = ti1.f33974a;
            f98 f98Var = null;
            byte b = 0;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new C0177ep(yi4VarM322a, ef5VarM4851u, ef5VarM4851u2, b == true ? 1 : 0, (byte) 13);
                k93Var3.m6083l0(objM6051Q);
            }
            ni0.m7558l(yi4VarM322a, kn5Var, (m83) objM6051Q, k93Var3);
            ef5 ef5VarM11127m = vv6.m11127m(((mn4) k93Var3.m6078j(os4.f26174a)).mo1185g(), k93Var3);
            if ((z || fo5Var.f9712d) && ((en4) ef5VarM11127m.getValue()).compareTo(en4.f8027m) >= 0) {
                k93Var3.m6065c0(-1479390863);
                f98 f98VarM6961v = lq4.m6961v(f98Var, k93Var3, 2);
                k93Var3.m6090p(false);
                f98Var = f98VarM6961v;
            } else {
                k93Var3.m6065c0(-1479335777);
                k93Var3.m6090p(false);
            }
            WeakHashMap weakHashMap = nn9.f24117w;
            float fMo1367a = z14.m12814m(s05.m9513l(k93Var3).f24122e, k93Var3).mo1367a();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(k15.m5965v(ob8.m7960d(lb5Var, 1.0f), f43640a, f43644e, null, 12), "notifications_screen");
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int i5 = i3;
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2477S);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z2 = k93Var3.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            f98 f98Var2 = f98Var;
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
            ob5 ob5VarM7533T = ni0.m7533T(j15.m5440H(ob8.m7960d(lb5Var, 1.0f)), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7533T);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            String strM5641b = jd4.m5641b(mc4.f21653e0, new Object[0]);
            float f = f43643d;
            ob5 ob5VarM7970n = ob8.m7970n(ni0.m7531R(lb5Var, f, 0.0f, 2), 48.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long j = bc1.f2451e;
            qp4.m8843b(w73Var, ds7.m2477S(kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.015f, j), e65.f7205r), 0.7f, bc1.m1005c(0.13f, j), mt7Var), "notifications_back"), false, strM5641b, null, mr9.f22679d, k93Var3, ((i5 >> 3) & 14) | 196608, 20);
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 24.0f));
            String strM2880a = ec4.m2880a((dl8) kk8.f18188h.getValue(), new Object[0], k93Var3);
            q03 q03VarM1997D = cp4.m1997D(k93Var3);
            long jM8959o = qu4.m8959o(24);
            long jM8959o2 = qu4.m8959o(32);
            ob5 ob5VarM7531R = ni0.m7531R(lb5Var, f, 0.0f, 2);
            Object objM6051Q2 = k93Var3.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new wl5((byte) 5);
                k93Var3.m6083l0(objM6051Q2);
            }
            pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q2), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259944);
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 20.0f));
            int i6 = i5 & 57344;
            m13069d(fo5Var.f9709a, fo5Var.f9716h, (z || z14.m12812k(fo5Var.f9714f, sk5.f32500i)) ? false : true, y73Var, w73Var2, k93Var3, ((i5 << 3) & 7168) | i6);
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 20.0f));
            ob5 ob5VarM2477S2 = ds7.m2477S(ob8.m7962f(new if4(1.0f, true), 1.0f), "notifications_list");
            iw5 iw5VarM7566p = ni0.m7566p(f, 0.0f, f, fMo1367a + 0.0f + 24.0f, 2);
            C0964zz c0964zz = new C0964zz(24.0f, true, new fr2((byte) 3));
            boolean zM6074h = (i4 == 4 || ((i5 & 8) != 0 && k93Var3.m6074h(fo5Var))) | (i6 == 16384) | k93Var3.m6074h(f98Var2) | ((234881024 & i5) == 67108864) | ((i5 & 7168) == 2048) | ((458752 & i5) == 131072) | ((3670016 & i5) == 1048576);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up) {
                k93Var2 = k93Var3;
                uj2 uj2Var = new uj2(fo5Var, w73Var2, f98Var2, w73Var4, y73Var2, y73Var3, y73Var4, (byte) 4);
                k93Var2.m6083l0(uj2Var);
                objM6051Q3 = uj2Var;
            } else {
                k93Var2 = k93Var3;
            }
            k93 k93Var4 = k93Var2;
            zl5.m13026e(ob5VarM2477S2, yi4VarM322a, iw5VarM7566p, c0964zz, null, null, false, null, (y73) objM6051Q3, k93Var4, 24576, 488);
            k93Var3 = k93Var4;
            k93Var3.m6090p(true);
            k93Var3.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var3.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: xn5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zn5.m13072g(fo5Var, w73Var, y73Var, y73Var2, w73Var2, y73Var3, y73Var4, w73Var3, w73Var4, ob5Var2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m13073h(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        return z14.m12812k(uk5Var, sk5.f32500i) ? jd4.m5641b(mc4.f21261Dc, new Object[0]) : str;
    }
}
