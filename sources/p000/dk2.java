package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dk2 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6279i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f6280j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f6281k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f6282l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f6283m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f6284n;

    public /* synthetic */ dk2(jv3 jv3Var, boolean z, List list, it3 it3Var, ef5 ef5Var) {
        this.f6279i = (byte) 1;
        this.f6282l = jv3Var;
        this.f6280j = z;
        this.f6281k = list;
        this.f6283m = it3Var;
        this.f6284n = ef5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: a */
    private final Object m2412a(Object obj, Object obj2, Object obj3) {
        long jM5801h;
        float f;
        m83 m83Var;
        dc4 dc4Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        ?? r1;
        int i;
        k93 k93Var;
        lb5 lb5Var;
        k93 k93Var2;
        m83 m83Var2 = (m83) this.f6281k;
        String str = (String) this.f6282l;
        String str2 = (String) this.f6283m;
        String strM11686e = (String) this.f6284n;
        m83 m83Var3 = (m83) obj;
        k93 k93Var3 = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        m83Var3.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= k93Var3.m6074h(m83Var3) ? 4 : 2;
        }
        int i2 = iIntValue;
        if (k93Var3.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 65.0f), ot7.m8136b(16.0f)), jo7.m5799f(1008475164), e65.f7205r);
            if (this.f6280j) {
                jM5801h = jo7.m5801h(4293227379L);
                f = 1.0f;
            } else {
                jM5801h = bc1.f2454h;
                f = 0.0f;
            }
            ob5 ob5VarM7531R = ni0.m7531R(kg3.m6292o(ob5VarM11969p, f, jM5801h, ot7.m8136b(16.0f)), 20.0f, 0.0f, 2);
            lx0 lx0Var = fv7.f10115t;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z = k93Var3.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var3, cu7VarM628a);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var8 = fv7.f10073D;
            if4 if4VarM10164g = tc5.m10164g(k93Var3, ob5VarM11941P, qh1Var8, 1.0f, true);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, if4VarM10164g);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var7, k93Var3);
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P2);
            if (str.length() == 0) {
                k93Var3.m6065c0(-1595969791);
                if (str2 != null) {
                    strM11686e = wv8.m11686e(str2, strM11686e);
                }
                m83Var = m83Var3;
                dc4Var = dc4Var2;
                qh1Var = qh1Var5;
                qh1Var3 = qh1Var8;
                r1 = 0;
                qh1Var2 = qh1Var6;
                i = 48;
                qh1Var4 = qh1Var7;
                pw8.m8565b(strM11686e, null, bc1.f2450d, qu4.m8959o(16), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261994);
                k93 k93Var4 = k93Var3;
                k93Var4.m6090p(false);
                k93Var = k93Var4;
            } else {
                m83Var = m83Var3;
                dc4Var = dc4Var2;
                qh1Var = qh1Var5;
                qh1Var2 = qh1Var6;
                qh1Var3 = qh1Var8;
                qh1Var4 = qh1Var7;
                r1 = 0;
                i = 48;
                k93Var3.m6065c0(-1595658582);
                k93Var3.m6090p(false);
                k93Var = k93Var3;
            }
            cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var, i);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c9: INVOKE (r7v11 'ob5VarM11941P3' ob5) = (r6v2 'k93Var' k93), (r40v2 lb5) STATIC call: x8.P(k93, ob5):ob5 A[DECLARE_VAR, MD:(k93, ob5):ob5 (m)] (LINE:458) in method: dk2.a(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r40v2 lb5
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 654
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.dk2.m2412a(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        @Override // p000.n83
        /* JADX INFO: renamed from: g */
        public final Object mo25g(Object obj, Object obj2, Object obj3) {
            boolean z;
            Long l;
            String strM2880a;
            w73 w73Var;
            boolean z2;
            String strM2880a2;
            boolean z3;
            Object objM7218f;
            Object objM7218f2;
            boolean z4;
            Object objM7218f3;
            int i;
            boolean z5;
            String strM2880a3;
            z37 z37Var;
            byte b = this.f6279i;
            dc4 dc4Var = te4.f33812a0;
            lb5 lb5Var = lb5.f19503i;
            C0769up c0769up = ti1.f33974a;
            boolean z6 = this.f6280j;
            dc9 dc9Var = dc9.f5870a;
            Object obj4 = this.f6284n;
            Object obj5 = this.f6283m;
            Object obj6 = this.f6282l;
            Object obj7 = this.f6281k;
            switch (b) {
                case 0:
                    List list = (List) obj7;
                    ak2 ak2Var = (ak2) obj6;
                    Map map = (Map) obj5;
                    jj2 jj2Var = (jj2) obj4;
                    k93 k93Var = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((pg4) obj).getClass();
                    if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(20.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var);
                        Iterator itM8190r = ov6.m8190r(k93Var, ob5VarM11941P, fv7.f10073D, -1260795155, list);
                        while (itM8190r.hasNext()) {
                            ff2 ff2Var = (ff2) itM8190r.next();
                            List list2 = ff2Var.f9302c;
                            String str = ff2Var.f9300a;
                            ArrayList arrayList = new ArrayList();
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if2 if2Var = (if2) jj2Var.f16297f.get((String) it.next());
                                String str2 = if2Var != null ? if2Var.f14472b : null;
                                if (str2 != null) {
                                    arrayList.add(str2);
                                }
                            }
                            String strM12066q0 = xb1.m12066q0(arrayList, ", ", null, null, null, 62);
                            if (z6) {
                                Long l2 = ff2Var.f9305f;
                                if (l2 == null) {
                                    l2 = (Long) ak2Var.f964f.get(str);
                                }
                                l = l2;
                            } else {
                                l = null;
                            }
                            C0765ul c0765ul = (C0765ul) map.get("album:" + str);
                            if (1.0f <= 0.0d) {
                                qy3.m9032a("invalid weight; must be greater than zero");
                            }
                            if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                            ef2 ef2Var = ff2.Companion;
                            gk2.m4120a(ff2Var, strM12066q0, l, c0765ul, if4Var, k93Var, 8);
                        }
                        boolean z7 = true;
                        k93Var.m6090p(false);
                        if (list.size() == 1) {
                            k93Var.m6065c0(-1260781169);
                            if (1.0f <= 0.0d) {
                                qy3.m9032a("invalid weight; must be greater than zero");
                            }
                            z7 = true;
                            xo4.m12268c(k93Var, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                            z = false;
                        } else {
                            z = false;
                            k93Var.m6065c0(-429484626);
                        }
                        k93Var.m6090p(z);
                        k93Var.m6090p(z7);
                    } else {
                        k93Var.m6056W();
                    }
                    return dc9Var;
                case 1:
                    jv3 jv3Var = (jv3) obj6;
                    List list3 = (List) obj7;
                    it3 it3Var = (it3) obj5;
                    ef5 ef5Var = (ef5) obj4;
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        String strM2880a4 = ec4.m2880a(jv3Var.f16819i, new Object[0], k93Var2);
                        if (z6) {
                            k93Var2.m6065c0(-949407209);
                            strM2880a = ec4.m2880a((dl8) bk8.f2841S.getValue(), new Object[0], k93Var2);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(-949404756);
                            strM2880a = ec4.m2880a((dl8) gj8.f11235J.getValue(), new Object[]{strM2880a4}, k93Var2);
                            k93Var2.m6090p(false);
                        }
                        iz1.m5361h(strM2880a, jv3Var.f16820j, null, 0, 0L, 0L, k93Var2, 0, 60);
                        ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 16.0f, k93Var2, lb5Var, 1.0f);
                        ob5 ob5VarM4228G = lb5Var;
                        if (!z6) {
                            ob5VarM4228G = gp4.m4228G(lb5Var);
                        }
                        ob5 ob5VarMo6714D = ob5VarM8180h.mo6714D(ob5VarM4228G);
                        xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                        tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                        tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                        tt4.m10369D(k93Var2);
                        Iterator itM8190r2 = ov6.m8190r(k93Var2, ob5VarM11941P2, fv7.f10073D, -693428031, list3);
                        while (itM8190r2.hasNext()) {
                            it3 it3Var2 = (it3) itM8190r2.next();
                            long j = jv3Var.f16820j;
                            boolean z8 = it3Var == it3Var2;
                            boolean z9 = it3Var != null;
                            if (z6) {
                                k93Var2.m6065c0(-1606693197);
                                k93Var2.m6090p(false);
                                w73Var = null;
                            } else {
                                k93Var2.m6065c0(-1606681540);
                                boolean zM6070f = k93Var2.m6070f(ef5Var) | k93Var2.m6066d(it3Var2.ordinal());
                                Object objM6051Q = k93Var2.m6051Q();
                                if (zM6070f || objM6051Q == c0769up) {
                                    objM6051Q = new ee1(it3Var2, ef5Var, (byte) 29);
                                    k93Var2.m6083l0(objM6051Q);
                                }
                                k93Var2.m6090p(false);
                                w73Var = (w73) objM6051Q;
                            }
                            ht3.m4707b(it3Var2, j, z8, z9, w73Var, k93Var2, 0);
                        }
                        k93Var2.m6090p(false);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9Var;
                case 2:
                    jv3 jv3Var2 = (jv3) obj7;
                    ef5 ef5Var2 = (ef5) obj6;
                    kz2 kz2Var = (kz2) obj5;
                    qe8 qe8Var = (qe8) obj4;
                    k93 k93Var3 = (k93) obj2;
                    int iIntValue3 = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                        iz1.m5361h(ec4.m2880a((dl8) xj8.f40424J.getValue(), new Object[]{ec4.m2880a(jv3Var2.f16819i, new Object[0], k93Var3), ec4.m2880a(z6 ? (dl8) kk8.f18217v0.getValue() : (dl8) kk8.f18199m0.getValue(), new Object[0], k93Var3)}, k93Var3), jv3Var2.f16820j, null, 0, 0L, 0L, k93Var3, 0, 60);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 36.0f));
                        String str3 = (String) ef5Var2.getValue();
                        boolean zM6070f2 = k93Var3.m6070f(ef5Var2);
                        Object objM6051Q2 = k93Var3.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new a53(ef5Var2, (byte) 17);
                            k93Var3.m6083l0(objM6051Q2);
                        }
                        y73 y73Var = (y73) objM6051Q2;
                        long j2 = jv3Var2.f16820j;
                        boolean zM6074h = k93Var3.m6074h(kz2Var) | k93Var3.m6070f(qe8Var);
                        Object objM6051Q3 = k93Var3.m6051Q();
                        if (zM6074h || objM6051Q3 == c0769up) {
                            objM6051Q3 = new xx4(kz2Var, qe8Var);
                            k93Var3.m6083l0(objM6051Q3);
                        }
                        w73 w73Var2 = (w73) ((x83) objM6051Q3);
                        if (z6) {
                            k93Var3.m6065c0(1978317333);
                            z2 = false;
                            strM2880a2 = ec4.m2880a((dl8) tk8.f34238I.getValue(), new Object[0], k93Var3);
                        } else {
                            z2 = false;
                            k93Var3.m6065c0(1978319211);
                            strM2880a2 = ec4.m2880a((dl8) kk8.f18197l0.getValue(), new Object[0], k93Var3);
                        }
                        k93Var3.m6090p(z2);
                        kf2.m6224d(str3, y73Var, j2, w73Var2, strM2880a2, true, k93Var3, 0);
                        k93Var3.m6065c0(1198650658);
                        k93Var3.m6090p(z2);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9Var;
                case 3:
                    sk4 sk4Var = (sk4) obj7;
                    um4 um4Var = sk4Var.f32491a;
                    w73 w73Var3 = (w73) obj6;
                    w73 w73Var4 = (w73) obj5;
                    y73 y73Var2 = (y73) obj4;
                    wz0 wz0Var = (wz0) obj;
                    k93 k93Var4 = (k93) obj2;
                    int iIntValue4 = ((Integer) obj3).intValue();
                    wz0Var.getClass();
                    if ((iIntValue4 & 6) == 0) {
                        iIntValue4 |= k93Var4.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                        k93Var4.m6056W();
                        return dc9Var;
                    }
                    e42 e42Var = (e42) k93Var4.m6078j(oj1.f25525h);
                    float fM7602g = nl1.m7602g(wz0Var.f39464b);
                    uj7 uj7Var = sk4Var.f32492b;
                    uk4 uk4Var = um4Var.f35875a;
                    float fMo858e0 = e42Var.mo858e0(uj7Var.f35801c - uj7Var.f35799a);
                    float f = uj7Var.f35802d;
                    float f2 = uj7Var.f35800b;
                    float fMo858e1 = e42Var.mo858e0(f - f2);
                    float fMo859r0 = e42Var.mo859r0(12.0f);
                    float fMo859r1 = e42Var.mo859r0(64.0f);
                    WeakHashMap weakHashMap = nn9.f24117w;
                    float fMo859r2 = e42Var.mo859r0(12.0f) + s05.m9513l(k93Var4).f24122e.m5833e().f24595d;
                    float f3 = f - f2;
                    float f4 = (((fM7602g - fMo859r1) - fMo859r2) - f3) - fMo859r0;
                    float fMo859r3 = e42Var.mo859r0(200.0f);
                    if (f4 >= fMo859r3) {
                        fMo859r3 = f4;
                    }
                    float fMo858e2 = e42Var.mo858e0(fMo859r3);
                    String str4 = um4Var.f35879e;
                    String str5 = um4Var.f35876b;
                    boolean zM6066d = k93Var4.m6066d(uk4Var.ordinal()) | k93Var4.m6070f(str5) | k93Var4.m6070f(str4);
                    Object objM6051Q4 = k93Var4.m6051Q();
                    if (zM6066d || objM6051Q4 == c0769up) {
                        objM6051Q4 = new hy5(0);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    hy5 hy5Var = (hy5) objM6051Q4;
                    boolean zM6066d2 = k93Var4.m6066d(uk4Var.ordinal()) | k93Var4.m6070f(str5) | k93Var4.m6070f(str4);
                    Object objM6051Q5 = k93Var4.m6051Q();
                    if (zM6066d2 || objM6051Q5 == c0769up) {
                        objM6051Q5 = i15.m4847q(null);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    ef5 ef5Var3 = (ef5) objM6051Q5;
                    C0007a6 c0007a6 = sk4Var.f32495e;
                    boolean zM6070f3 = k93Var4.m6070f(ef5Var3) | k93Var4.m6074h(sk4Var);
                    Object objM6051Q6 = k93Var4.m6051Q();
                    if (zM6070f3 || objM6051Q6 == c0769up) {
                        objM6051Q6 = new x42(sk4Var, ef5Var3, (nn1) null);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ni0.m7556k((m83) objM6051Q6, k93Var4, c0007a6);
                    float fM4727h = (((fM7602g - fMo859r2) - hy5Var.m4727h()) - fMo859r0) - f3;
                    if (fM4727h < fMo859r1) {
                        fM4727h = fMo859r1;
                    }
                    float fM7751j = nv4.m7751j(f2, fMo859r1, fM4727h);
                    boolean zM6070f4 = k93Var4.m6070f(sk4Var);
                    Object objM6051Q7 = k93Var4.m6051Q();
                    if (zM6070f4 || objM6051Q7 == c0769up) {
                        objM6051Q7 = i15.m4847q(Boolean.FALSE);
                        k93Var4.m6083l0(objM6051Q7);
                    }
                    ef5 ef5Var4 = (ef5) objM6051Q7;
                    boolean zM6070f5 = k93Var4.m6070f(ef5Var4);
                    Object objM6051Q8 = k93Var4.m6051Q();
                    if (zM6070f5 || objM6051Q8 == c0769up) {
                        objM6051Q8 = new v10(ef5Var4, null, (byte) 1);
                        k93Var4.m6083l0(objM6051Q8);
                    }
                    ni0.m7556k((m83) objM6051Q8, k93Var4, sk4Var);
                    boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
                    boolean z10 = this.f6280j;
                    b89 b89VarM6453H = l14.m6453H(Boolean.valueOf(zBooleanValue && z10), "library-menu-visibility", k93Var4, 48, 0);
                    iv0 iv0Var = b89VarM6453H.f2274a;
                    l99 l99Var = kg3.f17821B;
                    if (b89VarM6453H.m963h()) {
                        f2 = f2;
                        ef5Var3 = ef5Var3;
                        z3 = false;
                        objM7218f = ml1.m7218f(k93Var4, 1666827533, false, iv0Var);
                    } else {
                        k93Var4.m6065c0(1666573488);
                        boolean zM6070f6 = k93Var4.m6070f(b89VarM6453H);
                        objM7218f = k93Var4.m6051Q();
                        if (zM6070f6 || objM7218f == c0769up) {
                            nd8 nd8VarM4155c = gm7.m4155c();
                            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                            try {
                                Object objMo5295h1 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                k93Var4.m6083l0(objMo5295h1);
                                objM7218f = objMo5295h1;
                            } catch (Throwable th) {
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                throw th;
                            }
                        }
                        z3 = false;
                        k93Var4.m6090p(false);
                    }
                    boolean zBooleanValue2 = ((Boolean) objM7218f).booleanValue();
                    k93Var4.m6065c0(-305301005);
                    float f5 = zBooleanValue2 ? fM7751j : f2;
                    k93Var4.m6090p(z3);
                    Float fValueOf = Float.valueOf(f5);
                    boolean zM6070f7 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q9 = k93Var4.m6051Q();
                    if (zM6070f7 || objM6051Q9 == c0769up) {
                        objM6051Q9 = ae8.m271b(new d91(b89VarM6453H, (byte) 6));
                        k93Var4.m6083l0(objM6051Q9);
                    }
                    boolean zBooleanValue3 = ((Boolean) ((jg8) objM6051Q9).getValue()).booleanValue();
                    k93Var4.m6065c0(-305301005);
                    float f6 = zBooleanValue3 ? fM7751j : f2;
                    k93Var4.m6090p(false);
                    Float fValueOf2 = Float.valueOf(f6);
                    boolean zM6070f8 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q10 = k93Var4.m6051Q();
                    if (zM6070f8 || objM6051Q10 == c0769up) {
                        objM6051Q10 = ae8.m271b(new d91(b89VarM6453H, (byte) 7));
                        k93Var4.m6083l0(objM6051Q10);
                    }
                    ((w79) ((jg8) objM6051Q10).getValue()).getClass();
                    k93Var4.m6065c0(485595512);
                    k99 k99VarM11780Q = x11.m11780Q(320, 0, cf2.f4164a, 2);
                    k93Var4.m6090p(false);
                    y79 y79VarM6468p = l14.m6468p(b89VarM6453H, fValueOf, fValueOf2, k99VarM11780Q, l99Var, k93Var4, 196608);
                    if (b89VarM6453H.m963h()) {
                        fMo858e2 = fMo858e2;
                        objM7218f2 = ml1.m7218f(k93Var4, 1666827533, false, iv0Var);
                    } else {
                        k93Var4.m6065c0(1666573488);
                        boolean zM6070f9 = k93Var4.m6070f(b89VarM6453H);
                        objM7218f2 = k93Var4.m6051Q();
                        if (zM6070f9 || objM7218f2 == c0769up) {
                            nd8 nd8VarM4155c2 = gm7.m4155c();
                            y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
                            nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                            try {
                                Object objMo5295h2 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                                k93Var4.m6083l0(objMo5295h2);
                                objM7218f2 = objMo5295h2;
                            } catch (Throwable th2) {
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                                throw th2;
                            }
                        }
                        k93Var4.m6090p(false);
                    }
                    boolean zBooleanValue4 = ((Boolean) objM7218f2).booleanValue();
                    k93Var4.m6065c0(165714883);
                    float f7 = (!zBooleanValue4 || hy5Var.m4727h() <= 0) ? 0.0f : 1.0f;
                    k93Var4.m6090p(false);
                    Float fValueOf3 = Float.valueOf(f7);
                    boolean zM6070f10 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q11 = k93Var4.m6051Q();
                    if (zM6070f10 || objM6051Q11 == c0769up) {
                        objM6051Q11 = ae8.m271b(new d91(b89VarM6453H, (byte) 8));
                        k93Var4.m6083l0(objM6051Q11);
                    }
                    boolean zBooleanValue5 = ((Boolean) ((jg8) objM6051Q11).getValue()).booleanValue();
                    k93Var4.m6065c0(165714883);
                    float f8 = (!zBooleanValue5 || hy5Var.m4727h() <= 0) ? 0.0f : 1.0f;
                    k93Var4.m6090p(false);
                    Float fValueOf4 = Float.valueOf(f8);
                    boolean zM6070f11 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q12 = k93Var4.m6051Q();
                    if (zM6070f11 || objM6051Q12 == c0769up) {
                        objM6051Q12 = ae8.m271b(new d91(b89VarM6453H, (byte) 9));
                        k93Var4.m6083l0(objM6051Q12);
                    }
                    w79 w79Var = (w79) ((jg8) objM6051Q12).getValue();
                    w79Var.getClass();
                    k93Var4.m6065c0(329775006);
                    k99 k99VarM11780Q2 = x11.m11780Q(((Boolean) w79Var.mo6383d()).booleanValue() ? 230 : 320, 0, null, 6);
                    k93Var4.m6090p(false);
                    y79 y79VarM6468p2 = l14.m6468p(b89VarM6453H, fValueOf3, fValueOf4, k99VarM11780Q2, l99Var, k93Var4, 196608);
                    if (b89VarM6453H.m963h()) {
                        y79VarM6468p2 = y79VarM6468p2;
                        z4 = false;
                        objM7218f3 = ml1.m7218f(k93Var4, 1666827533, false, iv0Var);
                    } else {
                        k93Var4.m6065c0(1666573488);
                        boolean zM6070f12 = k93Var4.m6070f(b89VarM6453H);
                        objM7218f3 = k93Var4.m6051Q();
                        if (zM6070f12 || objM7218f3 == c0769up) {
                            nd8 nd8VarM4155c3 = gm7.m4155c();
                            y73 y73VarMo1705e3 = nd8VarM4155c3 != null ? nd8VarM4155c3.mo1705e() : null;
                            nd8 nd8VarM4156d3 = gm7.m4156d(nd8VarM4155c3);
                            try {
                                Object objMo5295h3 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c3, nd8VarM4156d3, y73VarMo1705e3);
                                k93Var4.m6083l0(objMo5295h3);
                                objM7218f3 = objMo5295h3;
                            } catch (Throwable th3) {
                                gm7.m4158f(nd8VarM4155c3, nd8VarM4156d3, y73VarMo1705e3);
                                throw th3;
                            }
                        }
                        z4 = false;
                        k93Var4.m6090p(false);
                    }
                    boolean zBooleanValue6 = ((Boolean) objM7218f3).booleanValue();
                    k93Var4.m6065c0(-1221186171);
                    float f9 = zBooleanValue6 ? 0.72f : 0.0f;
                    k93Var4.m6090p(z4);
                    Float fValueOf5 = Float.valueOf(f9);
                    boolean zM6070f13 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q13 = k93Var4.m6051Q();
                    if (zM6070f13 || objM6051Q13 == c0769up) {
                        objM6051Q13 = ae8.m271b(new d91(b89VarM6453H, (byte) 10));
                        k93Var4.m6083l0(objM6051Q13);
                    }
                    boolean zBooleanValue7 = ((Boolean) ((jg8) objM6051Q13).getValue()).booleanValue();
                    k93Var4.m6065c0(-1221186171);
                    float f10 = zBooleanValue7 ? 0.72f : 0.0f;
                    k93Var4.m6090p(false);
                    Float fValueOf6 = Float.valueOf(f10);
                    boolean zM6070f14 = k93Var4.m6070f(b89VarM6453H);
                    Object objM6051Q14 = k93Var4.m6051Q();
                    if (zM6070f14 || objM6051Q14 == c0769up) {
                        objM6051Q14 = ae8.m271b(new d91(b89VarM6453H, (byte) 11));
                        k93Var4.m6083l0(objM6051Q14);
                    }
                    w79 w79Var2 = (w79) ((jg8) objM6051Q14).getValue();
                    w79Var2.getClass();
                    k93Var4.m6065c0(-1057126048);
                    k99 k99VarM11780Q3 = x11.m11780Q(((Boolean) w79Var2.mo6383d()).booleanValue() ? 180 : 320, 0, null, 6);
                    k93Var4.m6090p(false);
                    y79 y79VarM6468p3 = l14.m6468p(b89VarM6453H, fValueOf5, fValueOf6, k99VarM11780Q3, l99Var, k93Var4, 196608);
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    Object objMo5295h4 = iv0Var.mo5295h1();
                    Object value = b89VarM6453H.f2277d.getValue();
                    boolean zM6072g = k93Var4.m6072g(z10) | k93Var4.m6070f(b89VarM6453H) | k93Var4.m6070f(w73Var3);
                    Object objM6051Q15 = k93Var4.m6051Q();
                    if (zM6072g || objM6051Q15 == c0769up) {
                        objM6051Q15 = new tw3(b89VarM6453H, w73Var3, z10, null, (byte) 12);
                        k93Var4.m6083l0(objM6051Q15);
                    }
                    ni0.m7560m(boolValueOf, objMo5295h4, value, (m83) objM6051Q15, k93Var4);
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    boolean zM6070f15 = k93Var4.m6070f(y79VarM6468p3);
                    Object objM6051Q16 = k93Var4.m6051Q();
                    if (zM6070f15 || objM6051Q16 == c0769up) {
                        i = 0;
                        objM6051Q16 = new pk4(y79VarM6468p3, (byte) 0);
                        k93Var4.m6083l0(objM6051Q16);
                    } else {
                        i = 0;
                    }
                    ob5 ob5VarM6764q = ld0.m6764q(ob5VarM7960d, (y73) objM6051Q16);
                    mc4 mc4Var = mc4.f21519V0;
                    qz0.m9034a(ds7.m2498q(ob5VarM6764q, false, jd4.m5641b(mc4Var, new Object[i]), new tr7(i), w73Var4, 9), k93Var4, i);
                    String strM5641b = jd4.m5641b(mc4Var, new Object[i]);
                    boolean zM6074h2 = k93Var4.m6074h(sk4Var) | k93Var4.m6070f(y79VarM6468p);
                    Object objM6051Q17 = k93Var4.m6051Q();
                    if (zM6074h2 || objM6051Q17 == c0769up) {
                        objM6051Q17 = new sa3(sk4Var, y79VarM6468p, (byte) 25);
                        k93Var4.m6083l0(objM6051Q17);
                    }
                    qm4.m8775f(um4Var, w73Var4, ob8.m7964h(ob8.m7974r(jo7.m5782E(lb5Var, (y73) objM6051Q17), fMo858e0), fMo858e1), null, false, strM5641b, k93Var4, 24576, 8);
                    String str6 = (String) ef5Var3.getValue();
                    boolean zM6074h3 = k93Var4.m6074h(sk4Var) | k93Var4.m6070f(y79VarM6468p) | k93Var4.m6064c(fMo859r0);
                    Object objM6051Q18 = k93Var4.m6051Q();
                    if (zM6074h3 || objM6051Q18 == c0769up) {
                        objM6051Q18 = new C0578pk(sk4Var, y79VarM6468p, fMo859r0, (byte) 3);
                        k93Var4.m6083l0(objM6051Q18);
                    }
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7974r(jo7.m5782E(lb5Var, (y73) objM6051Q18), fMo858e0), 0.0f, fMo858e2, 1);
                    boolean zM6070f16 = k93Var4.m6070f(hy5Var);
                    Object objM6051Q19 = k93Var4.m6051Q();
                    if (zM6070f16 || objM6051Q19 == c0769up) {
                        objM6051Q19 = new qk4(hy5Var, (byte) 0);
                        k93Var4.m6083l0(objM6051Q19);
                    }
                    ob5 ob5VarM7311u = mr9.m7311u(ob5VarM7966j, (y73) objM6051Q19);
                    y79 y79Var = y79VarM6468p2;
                    boolean zM6070f17 = k93Var4.m6070f(y79Var);
                    Object objM6051Q20 = k93Var4.m6051Q();
                    if (zM6070f17 || objM6051Q20 == c0769up) {
                        objM6051Q20 = new pk4(y79Var, (byte) 1);
                        k93Var4.m6083l0(objM6051Q20);
                    }
                    rk4.m9311b(sk4Var, str6, y73Var2, z14.m12788B(ob5VarM7311u, (y73) objM6051Q20), k93Var4, 0);
                    return dc9Var;
                case 4:
                    br4 br4Var = (br4) obj7;
                    List list4 = br4Var.f3176a;
                    ef5 ef5Var5 = (ef5) obj6;
                    y73 y73Var3 = (y73) obj5;
                    y73 y73Var4 = (y73) obj4;
                    pg4 pg4Var = (pg4) obj;
                    k93 k93Var5 = (k93) obj2;
                    int iIntValue5 = ((Integer) obj3).intValue();
                    pg4Var.getClass();
                    if ((iIntValue5 & 6) == 0) {
                        iIntValue5 |= k93Var5.m6070f(pg4Var) ? 4 : 2;
                    }
                    if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                        ob5 ob5VarM8419a = pg4.m8419a(lb5Var, x11.m11780Q(200, 0, null, 6), x11.m11780Q(250, 0, null, 6), x11.m11780Q(150, 0, null, 6));
                        xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var5, 0);
                        int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l3 = k93Var5.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM8419a);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var5, xc1VarM11457a2);
                        tt4.m10372G(fv7.f10074E, k93Var5, n16VarM6082l3);
                        tt4.m10372G(fv7.f10076G, k93Var5, Integer.valueOf(iHashCode3));
                        tt4.m10369D(k93Var5);
                        tt4.m10372G(fv7.f10073D, k93Var5, ob5VarM11941P3);
                        jp8.m5824a(lq4.m6959t(((fq4) xb1.m12058i0(list4)).f9802a), null, e72.m2831y(-1574306785, new C0618qn(br4Var, y73Var3, y73Var4, (byte) 21), k93Var5), k93Var5, j39.f15649n | 384, 2);
                        if (list4.size() > 1) {
                            k93Var5.m6065c0(255831242);
                            boolean zM6070f18 = k93Var5.m6070f(ef5Var5) | k93Var5.m6072g(z6) | k93Var5.m6074h(br4Var);
                            Object objM6051Q21 = k93Var5.m6051Q();
                            if (zM6070f18 || objM6051Q21 == c0769up) {
                                objM6051Q21 = new an0(z6, br4Var, ef5Var5, (byte) 2);
                                k93Var5.m6083l0(objM6051Q21);
                            }
                            ar4.m553d(br4Var, z6, (w73) objM6051Q21, k93Var5, 8);
                            k93Var5.m6090p(false);
                        } else {
                            k93Var5.m6065c0(-658969083);
                            k93Var5.m6090p(false);
                        }
                        k93Var5.m6090p(true);
                    } else {
                        k93Var5.m6056W();
                    }
                    return dc9Var;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    return m2412a(obj, obj2, obj3);
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    w73 w73Var5 = (w73) obj7;
                    ob5 ob5Var = (ob5) obj6;
                    jq6 jq6Var = (jq6) obj5;
                    e42 e42Var2 = (e42) obj4;
                    k93 k93Var6 = (k93) obj2;
                    int iIntValue6 = ((Integer) obj3).intValue();
                    ((pg4) obj).getClass();
                    if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                        if (z6) {
                            k93Var6.m6065c0(828487852);
                            z5 = false;
                            strM2880a3 = ec4.m2880a((dl8) tj8.f34145l.getValue(), new Object[0], k93Var6);
                        } else {
                            z5 = false;
                            k93Var6.m6065c0(828490123);
                            strM2880a3 = ec4.m2880a((dl8) tj8.f34147m.getValue(), new Object[0], k93Var6);
                        }
                        k93Var6.m6090p(z5);
                        boolean zM6070f19 = k93Var6.m6070f(jq6Var) | k93Var6.m6070f(e42Var2);
                        Object objM6051Q22 = k93Var6.m6051Q();
                        if (zM6070f19 || objM6051Q22 == c0769up) {
                            objM6051Q22 = new ap6(jq6Var, e42Var2, (byte) 4);
                            k93Var6.m6083l0(objM6051Q22);
                        }
                        hq6.m4677i(strM2880a3, w73Var5, mr9.m7311u(ob5Var, (y73) objM6051Q22), k93Var6, 0);
                    } else {
                        k93Var6.m6056W();
                    }
                    return dc9Var;
                default:
                    af9 af9Var = (af9) obj7;
                    l47 l47Var = (l47) obj6;
                    ef5 ef5Var6 = (ef5) obj5;
                    m83 m83Var = (m83) obj4;
                    a47 a47Var = (a47) obj;
                    k93 k93Var7 = (k93) obj2;
                    int iIntValue7 = ((Integer) obj3).intValue();
                    a47Var.getClass();
                    String str7 = a47Var.f154c;
                    b47 b47Var = a47Var.f152a;
                    if ((iIntValue7 & 6) == 0) {
                        iIntValue7 |= k93Var7.m6070f(a47Var) ? 4 : 2;
                    }
                    if (k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                        z37 z37VarM5857e = jt4.m5857e(af9Var, b47Var);
                        cq2 cq2Var = z37.f42801n;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj8 : cq2Var) {
                            if (jt4.m5859g(af9Var, b47Var, (z37) obj8)) {
                                arrayList2.add(obj8);
                            }
                        }
                        boolean zContains = l47Var.f19125c.contains(b47Var);
                        boolean z11 = (arrayList2.isEmpty() || zContains || l47Var.f19123a) ? false : true;
                        if (b47Var == b47.f2067j && z6) {
                            str7 = str7 + jd4.m5641b(mc4.f21692g9, new Object[0]);
                        }
                        String str8 = a47Var.f153b;
                        boolean z12 = z11 && ((b47) ef5Var6.getValue()) == b47Var;
                        int i2 = iIntValue7 & 14;
                        boolean zM6070f20 = k93Var7.m6070f(ef5Var6) | (i2 == 4);
                        Object objM6051Q23 = k93Var7.m6051Q();
                        if (zM6070f20 || objM6051Q23 == c0769up) {
                            objM6051Q23 = new my6(a47Var, ef5Var6, (byte) 3);
                            k93Var7.m6083l0(objM6051Q23);
                        }
                        w73 w73Var6 = (w73) objM6051Q23;
                        boolean zM6070f21 = k93Var7.m6070f(ef5Var6);
                        Object objM6051Q24 = k93Var7.m6051Q();
                        if (zM6070f21 || objM6051Q24 == c0769up) {
                            objM6051Q24 = new pp6(ef5Var6, (byte) 11);
                            k93Var7.m6083l0(objM6051Q24);
                        }
                        w73 w73Var7 = (w73) objM6051Q24;
                        boolean zM6070f22 = k93Var7.m6070f(ef5Var6) | k93Var7.m6066d(z37VarM5857e.ordinal()) | k93Var7.m6070f(m83Var) | (i2 == 4);
                        Object objM6051Q25 = k93Var7.m6051Q();
                        if (zM6070f22 || objM6051Q25 == c0769up) {
                            z37Var = z37VarM5857e;
                            objM6051Q25 = new C0437lr(z37Var, m83Var, a47Var, ef5Var6, (byte) 29);
                            k93Var7.m6083l0(objM6051Q25);
                        } else {
                            z37Var = z37VarM5857e;
                        }
                        i47.m4870b(str8, str7, z37Var, arrayList2, z11, zContains, z12, w73Var6, w73Var7, (y73) objM6051Q25, k93Var7, 0);
                    } else {
                        k93Var7.m6056W();
                    }
                    return dc9Var;
            }
        }

        public /* synthetic */ dk2(byte b, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
            this.f6279i = b;
            this.f6281k = obj;
            this.f6280j = z;
            this.f6282l = obj2;
            this.f6283m = obj3;
            this.f6284n = obj4;
        }

        public /* synthetic */ dk2(af9 af9Var, l47 l47Var, boolean z, ef5 ef5Var, m83 m83Var) {
            this.f6279i = (byte) 7;
            this.f6281k = af9Var;
            this.f6282l = l47Var;
            this.f6280j = z;
            this.f6283m = ef5Var;
            this.f6284n = m83Var;
        }

        public /* synthetic */ dk2(boolean z, i83 i83Var, Object obj, Object obj2, Object obj3, byte b) {
            this.f6279i = b;
            this.f6280j = z;
            this.f6281k = i83Var;
            this.f6282l = obj;
            this.f6283m = obj2;
            this.f6284n = obj3;
        }
    }
