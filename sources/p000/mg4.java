package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mg4 implements uy7 {

    /* JADX INFO: renamed from: w */
    public static final d65 f22178w = qp4.m8864w(new q24((byte) 26), new m84(22));

    /* JADX INFO: renamed from: a */
    public final c12 f22179a;

    /* JADX INFO: renamed from: b */
    public boolean f22180b;

    /* JADX INFO: renamed from: c */
    public cg4 f22181c;

    /* JADX INFO: renamed from: d */
    public final fg4 f22182d;

    /* JADX INFO: renamed from: e */
    public final ky5 f22183e;

    /* JADX INFO: renamed from: f */
    public final ee5 f22184f;

    /* JADX INFO: renamed from: g */
    public float f22185g;

    /* JADX INFO: renamed from: h */
    public final i22 f22186h;

    /* JADX INFO: renamed from: i */
    public final boolean f22187i;

    /* JADX INFO: renamed from: j */
    public te4 f22188j;

    /* JADX INFO: renamed from: k */
    public final jg4 f22189k;

    /* JADX INFO: renamed from: l */
    public final lh0 f22190l;

    /* JADX INFO: renamed from: m */
    public final gh4 f22191m;

    /* JADX INFO: renamed from: n */
    public final rg2 f22192n;

    /* JADX INFO: renamed from: o */
    public final xh4 f22193o;

    /* JADX INFO: renamed from: p */
    public final vk1 f22194p;

    /* JADX INFO: renamed from: q */
    public final uh4 f22195q;

    /* JADX INFO: renamed from: r */
    public final ef5 f22196r;

    /* JADX INFO: renamed from: s */
    public final ef5 f22197s;

    /* JADX INFO: renamed from: t */
    public final ky5 f22198t;

    /* JADX INFO: renamed from: u */
    public final ky5 f22199u;

    /* JADX INFO: renamed from: v */
    public final dz3 f22200v;

    public mg4(int i, int i2) {
        c12 c12Var = new c12();
        c12Var.f3526a = -1;
        c12Var.f3530e = new kf5(0, new wh4[16]);
        c12Var.f3528c = -1;
        this.f22179a = c12Var;
        this.f22182d = new fg4(i, i2, (byte) 0);
        this.f22183e = new ky5(og4.f25346a, ko3.f18341A);
        this.f22184f = new ee5();
        this.f22186h = new i22(new mi3((Object) this, (byte) 19));
        this.f22187i = true;
        this.f22189k = new jg4(this, (byte) 0);
        this.f22190l = new lh0();
        this.f22191m = new gh4();
        this.f22192n = new rg2((byte) 12);
        this.f22193o = new xh4(new zb4((Object) this, i, (byte) 2));
        this.f22194p = new vk1(this);
        this.f22195q = new uh4();
        this.f22196r = yy4.m12757k();
        this.f22197s = yy4.m12757k();
        Boolean bool = Boolean.FALSE;
        this.f22198t = i15.m4847q(bool);
        this.f22199u = i15.m4847q(bool);
        this.f22200v = new dz3((byte) 15);
    }

    /* JADX INFO: renamed from: i */
    public static Object m7173i(mg4 mg4Var, int i, zo8 zo8Var) {
        mg4Var.getClass();
        Object objMo2591b = mg4Var.mo2591b(nf5.f23753i, new lg4(mg4Var, i, null, (byte) 0), zo8Var);
        return objMo2591b == ap1.f1423i ? objMo2591b : dc9.f5870a;
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return this.f22186h.mo2590a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.f22186h.mo2591b(r7, r8, r0) == r5) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo2591b(p000.nf5 r7, p000.m83 r8, p000.nn1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.kg4
            if (r0 == 0) goto L13
            r0 = r9
            kg4 r0 = (p000.kg4) r0
            int r1 = r0.f17854p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17854p = r1
            goto L18
        L13:
            kg4 r0 = new kg4
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f17852n
            int r1 = r0.f17854p
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            p000.yy4.m12769w(r9)
            goto L69
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L31:
            zo8 r7 = r0.f17851m
            r8 = r7
            m83 r8 = (p000.m83) r8
            nf5 r7 = r0.f17850l
            p000.yy4.m12769w(r9)
            goto L5a
        L3c:
            p000.yy4.m12769w(r9)
            ky5 r9 = r6.f22183e
            java.lang.Object r9 = r9.getValue()
            cg4 r1 = p000.og4.f25346a
            if (r9 != r1) goto L5a
            r0.f17850l = r7
            r9 = r8
            zo8 r9 = (p000.zo8) r9
            r0.f17851m = r9
            r0.f17854p = r4
            lh0 r9 = r6.f22190l
            java.lang.Object r9 = r9.m6815f(r0)
            if (r9 == r5) goto L68
        L5a:
            r0.f17850l = r2
            r0.f17851m = r2
            r0.f17854p = r3
            i22 r6 = r6.f22186h
            java.lang.Object r6 = r6.mo2591b(r7, r8, r0)
            if (r6 != r5) goto L69
        L68:
            return r5
        L69:
            dc9 r6 = p000.dc9.f5870a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mg4.mo2591b(nf5, m83, nn1):java.lang.Object");
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: c */
    public final boolean mo2592c() {
        return ((Boolean) this.f22199u.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: d */
    public final boolean mo2593d() {
        return ((Boolean) this.f22198t.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return this.f22186h.mo2594e(f);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX INFO: renamed from: f */
    public final void m7174f(cg4 cg4Var, boolean z, boolean z2) {
        Object obj;
        int i;
        dg4 dg4Var;
        List list = cg4Var.f4247n;
        int i2 = cg4Var.f4250q;
        eg4 eg4Var = cg4Var.f4234a;
        int i3 = cg4Var.f4235b;
        this.f22193o.f40302e = list.size();
        fg4 fg4Var = this.f22182d;
        dz3 dz3Var = this.f22200v;
        if (z) {
            this.f22180b = true;
        } else if (this.f22180b) {
            this.f22181c = cg4Var;
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                if (!(((Number) ((C0255gt) dz3Var.f6938k).f11763j.getValue()).floatValue() == 0.0f) && i3 == fg4Var.f9355c.m4727h() && eg4Var != null) {
                    dg4[] dg4VarArr = eg4Var.f7642b;
                    dg4Var = dg4VarArr.length != 0 ? dg4VarArr[0] : null;
                    if (dg4Var != null && dg4Var.f6107a == fg4Var.f9354b.m4727h()) {
                        dz3Var.m2689F();
                    }
                }
                return;
            } finally {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            }
        }
        this.f22185g -= cg4Var.f4237d;
        this.f22183e.setValue(cg4Var);
        this.f22199u.setValue(Boolean.valueOf(((eg4Var != null ? eg4Var.f7641a : 0) == 0 && i3 == 0) ? false : true));
        this.f22198t.setValue(Boolean.valueOf(cg4Var.f4236c));
        if (z2) {
            fg4Var.getClass();
            if (i3 < 0.0f) {
                vy3.m11159c("scrollOffset should be non-negative");
            }
            fg4Var.f9355c.m4728i(i3);
        } else {
            fg4Var.getClass();
            if (eg4Var != null) {
                dg4[] dg4VarArr2 = eg4Var.f7642b;
                dg4 dg4Var2 = dg4VarArr2.length == 0 ? null : dg4VarArr2[0];
                if (dg4Var2 != null) {
                    obj = dg4Var2.f6108b;
                } else {
                    obj = null;
                }
            } else {
                obj = null;
            }
            fg4Var.f9357e = obj;
            if (fg4Var.f9356d || i2 > 0) {
                fg4Var.f9356d = true;
                if (i3 < 0.0f) {
                    vy3.m11159c("scrollOffset should be non-negative (" + i3 + ")");
                }
                if (eg4Var != null) {
                    dg4[] dg4VarArr3 = eg4Var.f7642b;
                    dg4Var = dg4VarArr3.length != 0 ? dg4VarArr3[0] : null;
                    if (dg4Var != null) {
                        i = dg4Var.f6107a;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                fg4Var.m3503a(i, i3);
            }
            if (this.f22187i) {
                c12 c12Var = this.f22179a;
                kf5 kf5Var = (kf5) c12Var.f3530e;
                int i4 = c12Var.f3526a;
                boolean z3 = c12Var.f3527b;
                if (i4 != -1 && !list.isEmpty() && i4 != c12.m1418b(cg4Var, z3)) {
                    c12Var.f3526a = -1;
                    Object[] objArr = kf5Var.f17776i;
                    int i5 = kf5Var.f17778k;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ((wh4) objArr[i6]).cancel();
                    }
                    kf5Var.m6253g();
                }
                int i7 = c12Var.f3528c;
                if (i7 != -1 && c12Var.f3529d != 0.0f && i7 != i2 && !list.isEmpty()) {
                    int iM1418b = c12.m1418b(cg4Var, c12Var.f3529d < 0.0f);
                    int i8 = c12Var.f3529d < 0.0f ? ((dg4) xb1.m12067r0(list)).f6107a + 1 : ((dg4) xb1.m12058i0(list)).f6107a - 1;
                    if (i8 >= 0 && i8 < i2 && iM1418b != c12Var.f3526a && iM1418b >= 0) {
                        c12Var.f3526a = iM1418b;
                        kf5Var.m6253g();
                        kf5Var.m6250d(kf5Var.f17778k, this.f22194p.m11058L(iM1418b));
                    }
                }
                c12Var.f3528c = i2;
            }
        }
        if (z) {
            dz3Var.m2690G(cg4Var.f4239f, cg4Var.f4242i, cg4Var.f4241h);
        }
    }

    /* JADX INFO: renamed from: g */
    public final cg4 m7175g() {
        return (cg4) this.f22183e.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m7176h(float f, cg4 cg4Var) {
        if (this.f22187i) {
            c12 c12Var = this.f22179a;
            kf5 kf5Var = (kf5) c12Var.f3530e;
            List list = cg4Var.f4247n;
            List list2 = cg4Var.f4247n;
            bv5 bv5Var = cg4Var.f4251r;
            if (!list.isEmpty()) {
                int i = 0;
                boolean z = f < 0.0f;
                int iM1418b = c12.m1418b(cg4Var, z);
                int i2 = z ? ((dg4) xb1.m12067r0(list2)).f6107a + 1 : ((dg4) xb1.m12058i0(list2)).f6107a - 1;
                if (i2 >= 0 && i2 < cg4Var.f4250q) {
                    if (iM1418b != c12Var.f3526a && iM1418b >= 0) {
                        if (c12Var.f3527b != z) {
                            Object[] objArr = kf5Var.f17776i;
                            int i3 = kf5Var.f17778k;
                            for (int i4 = 0; i4 < i3; i4++) {
                                ((wh4) objArr[i4]).cancel();
                            }
                        }
                        c12Var.f3527b = z;
                        c12Var.f3526a = iM1418b;
                        kf5Var.m6253g();
                        kf5Var.m6250d(kf5Var.f17778k, this.f22194p.m11058L(iM1418b));
                    }
                    if (z) {
                        dg4 dg4Var = (dg4) xb1.m12067r0(list2);
                        if (((jo7.m5785H(dg4Var, bv5Var) + ((int) (bv5Var == bv5.f3294i ? dg4Var.f6128v & 4294967295L : dg4Var.f6128v >> 32))) + cg4Var.f4253t) - cg4Var.f4249p < (-f)) {
                            Object[] objArr2 = kf5Var.f17776i;
                            int i5 = kf5Var.f17778k;
                            while (i < i5) {
                                ((wh4) objArr2[i]).mo8701a();
                                i++;
                            }
                        }
                    } else if (cg4Var.f4248o - jo7.m5785H((dg4) xb1.m12058i0(list2), bv5Var) < f) {
                        Object[] objArr3 = kf5Var.f17776i;
                        int i6 = kf5Var.f17778k;
                        while (i < i6) {
                            ((wh4) objArr3[i]).mo8701a();
                            i++;
                        }
                    }
                }
            }
            c12Var.f3529d = f;
        }
    }
}
