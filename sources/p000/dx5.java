package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dx5 implements uy7 {

    /* JADX INFO: renamed from: A */
    public final ef5 f6831A;

    /* JADX INFO: renamed from: B */
    public final ef5 f6832B;

    /* JADX INFO: renamed from: C */
    public final ky5 f6833C;

    /* JADX INFO: renamed from: D */
    public final ky5 f6834D;

    /* JADX INFO: renamed from: E */
    public final ky5 f6835E;

    /* JADX INFO: renamed from: F */
    public final ky5 f6836F;

    /* JADX INFO: renamed from: a */
    public boolean f6837a;

    /* JADX INFO: renamed from: b */
    public tw5 f6838b;

    /* JADX INFO: renamed from: c */
    public final ky5 f6839c;

    /* JADX INFO: renamed from: d */
    public final vw5 f6840d;

    /* JADX INFO: renamed from: e */
    public int f6841e;

    /* JADX INFO: renamed from: f */
    public int f6842f;

    /* JADX INFO: renamed from: g */
    public long f6843g;

    /* JADX INFO: renamed from: h */
    public long f6844h;

    /* JADX INFO: renamed from: i */
    public float f6845i;

    /* JADX INFO: renamed from: j */
    public float f6846j;

    /* JADX INFO: renamed from: k */
    public final i22 f6847k;

    /* JADX INFO: renamed from: l */
    public final boolean f6848l;

    /* JADX INFO: renamed from: m */
    public final ky5 f6849m;

    /* JADX INFO: renamed from: n */
    public e42 f6850n;

    /* JADX INFO: renamed from: o */
    public int f6851o;

    /* JADX INFO: renamed from: p */
    public final ee5 f6852p;

    /* JADX INFO: renamed from: q */
    public final hy5 f6853q;

    /* JADX INFO: renamed from: r */
    public final hy5 f6854r;

    /* JADX INFO: renamed from: s */
    public final q42 f6855s;

    /* JADX INFO: renamed from: t */
    public final xh4 f6856t;

    /* JADX INFO: renamed from: u */
    public final mw5 f6857u;

    /* JADX INFO: renamed from: v */
    public final rg2 f6858v;

    /* JADX INFO: renamed from: w */
    public final lh0 f6859w;

    /* JADX INFO: renamed from: x */
    public final ky5 f6860x;

    /* JADX INFO: renamed from: y */
    public final jg4 f6861y;

    /* JADX INFO: renamed from: z */
    public final uh4 f6862z;

    public dx5(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            vy3.m11157a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.f6839c = i15.m4847q(new nq5(0L));
        this.f6840d = new vw5(i, f, this);
        this.f6841e = i;
        this.f6843g = Long.MAX_VALUE;
        final byte b = 0;
        this.f6847k = new i22(new y73(this) { // from class: xw5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dx5 f40989j;

            {
                this.f40989j = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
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
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                tw5 tw5Var;
                byte b2 = b;
                dc9 dc9Var = dc9.f5870a;
                tw5 tw5Var2 = null;
                dx5 dx5Var = this.f40989j;
                switch (b2) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jM1346n = bv4.m1346n(dx5Var);
                        float f2 = dx5Var.f6845i + fFloatValue;
                        long jM5436D = j15.m5436D(f2);
                        dx5Var.f6845i = f2 - jM5436D;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jM1346n + jM5436D;
                            long jM7754m = nv4.m7754m(j, dx5Var.f6844h, dx5Var.f6843g);
                            ?? r0 = j != jM7754m;
                            long j2 = jM7754m - jM1346n;
                            float f3 = j2;
                            dx5Var.f6846j = f3;
                            if (Math.abs(j2) != 0) {
                                dx5Var.f6835E.setValue(Boolean.valueOf(f3 > 0.0f));
                                dx5Var.f6836F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            tw5 tw5VarM10421h = ((tw5) dx5Var.f6849m.getValue()).m10421h(i3);
                            if (tw5VarM10421h == null || (tw5Var = dx5Var.f6838b) == null) {
                                tw5Var2 = tw5VarM10421h;
                            } else {
                                tw5 tw5VarM10421h2 = tw5Var.m10421h(i3);
                                if (tw5VarM10421h2 != null) {
                                    dx5Var.f6838b = tw5VarM10421h2;
                                    tw5Var2 = tw5VarM10421h;
                                }
                            }
                            if (tw5Var2 != null) {
                                dx5Var.m2596h(tw5Var2, dx5Var.f6837a, true);
                                dx5Var.f6831A.setValue(dc9Var);
                            } else {
                                vw5 vw5Var = dx5Var.f6840d;
                                dx5 dx5Var2 = (dx5) vw5Var.f37707j;
                                gy5 gy5Var = (gy5) vw5Var.f37709l;
                                gy5Var.m4325i(gy5Var.m4324h() + (dx5Var2.m2604p() != 0 ? i2 / dx5Var2.m2604p() : 0.0f));
                                te4 te4Var = (te4) dx5Var.f6860x.getValue();
                                if (te4Var != null) {
                                    te4Var.m10242k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        vh4 vh4Var = (vh4) obj;
                        nd8 nd8VarM4155c = gm7.m4155c();
                        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                        try {
                            vh4Var.m11031a(dx5Var.f6841e);
                            return dc9Var;
                        } finally {
                            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        }
                }
            }
        });
        final byte b2 = 1;
        this.f6848l = true;
        this.f6849m = new ky5(fx5.f10191b, ko3.f18341A);
        this.f6850n = fx5.f10190a;
        this.f6852p = new ee5();
        this.f6853q = new hy5(-1);
        this.f6854r = new hy5(i);
        fv7 fv7Var = fv7.f10100e0;
        yw5 yw5Var = new yw5(this, (byte) 0);
        j05 j05Var = ae8.f651a;
        this.f6855s = new q42(yw5Var, fv7Var);
        new h90(0);
        sd8.m9761h().mo2857g();
        ap5.f1442a.getClass();
        xh4 xh4Var = new xh4(new y73(this) { // from class: xw5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dx5 f40989j;

            {
                this.f40989j = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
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
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                tw5 tw5Var;
                byte b3 = b2;
                dc9 dc9Var = dc9.f5870a;
                tw5 tw5Var2 = null;
                dx5 dx5Var = this.f40989j;
                switch (b3) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jM1346n = bv4.m1346n(dx5Var);
                        float f2 = dx5Var.f6845i + fFloatValue;
                        long jM5436D = j15.m5436D(f2);
                        dx5Var.f6845i = f2 - jM5436D;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jM1346n + jM5436D;
                            long jM7754m = nv4.m7754m(j, dx5Var.f6844h, dx5Var.f6843g);
                            ?? r0 = j != jM7754m;
                            long j2 = jM7754m - jM1346n;
                            float f3 = j2;
                            dx5Var.f6846j = f3;
                            if (Math.abs(j2) != 0) {
                                dx5Var.f6835E.setValue(Boolean.valueOf(f3 > 0.0f));
                                dx5Var.f6836F.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            tw5 tw5VarM10421h = ((tw5) dx5Var.f6849m.getValue()).m10421h(i3);
                            if (tw5VarM10421h == null || (tw5Var = dx5Var.f6838b) == null) {
                                tw5Var2 = tw5VarM10421h;
                            } else {
                                tw5 tw5VarM10421h2 = tw5Var.m10421h(i3);
                                if (tw5VarM10421h2 != null) {
                                    dx5Var.f6838b = tw5VarM10421h2;
                                    tw5Var2 = tw5VarM10421h;
                                }
                            }
                            if (tw5Var2 != null) {
                                dx5Var.m2596h(tw5Var2, dx5Var.f6837a, true);
                                dx5Var.f6831A.setValue(dc9Var);
                            } else {
                                vw5 vw5Var = dx5Var.f6840d;
                                dx5 dx5Var2 = (dx5) vw5Var.f37707j;
                                gy5 gy5Var = (gy5) vw5Var.f37709l;
                                gy5Var.m4325i(gy5Var.m4324h() + (dx5Var2.m2604p() != 0 ? i2 / dx5Var2.m2604p() : 0.0f));
                                te4 te4Var = (te4) dx5Var.f6860x.getValue();
                                if (te4Var != null) {
                                    te4Var.m10242k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        vh4 vh4Var = (vh4) obj;
                        nd8 nd8VarM4155c = gm7.m4155c();
                        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                        try {
                            vh4Var.m11031a(dx5Var.f6841e);
                            return dc9Var;
                        } finally {
                            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        }
                }
            }
        });
        this.f6856t = xh4Var;
        this.f6857u = new mw5(new ct7(this, (byte) 16), xh4Var, new yw5(this, (byte) 1));
        this.f6858v = new rg2((byte) 12);
        this.f6859w = new lh0();
        this.f6860x = i15.m4847q(null);
        this.f6861y = new jg4(this, (byte) 2);
        ol1.m8072b(0, 0, 0, 0, 15);
        this.f6862z = new uh4();
        this.f6831A = yy4.m12757k();
        this.f6832B = yy4.m12757k();
        Boolean bool = Boolean.FALSE;
        this.f6833C = i15.m4847q(bool);
        this.f6834D = i15.m4847q(bool);
        this.f6835E = i15.m4847q(bool);
        this.f6836F = i15.m4847q(bool);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m2588g(l12 l12Var, int i, k99 k99Var, zo8 zo8Var, int i2) {
        InterfaceC0181et interfaceC0181etM11775L = k99Var;
        if ((i2 & 4) != 0) {
            interfaceC0181etM11775L = x11.m11775L(0.0f, 0.0f, null, 7);
        }
        return l12Var.m2595f(i, interfaceC0181etM11775L, zo8Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r9.mo2591b(r7, r8, r0) == r5) goto L23;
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
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m2589s(p000.dx5 r6, p000.nf5 r7, p000.m83 r8, p000.nn1 r9) {
        /*
            boolean r0 = r9 instanceof p000.bx5
            if (r0 == 0) goto L13
            r0 = r9
            bx5 r0 = (p000.bx5) r0
            int r1 = r0.f3405q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3405q = r1
            goto L18
        L13:
            bx5 r0 = new bx5
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f3403o
            int r1 = r0.f3405q
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L40
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            dx5 r6 = r0.f3400l
            p000.yy4.m12769w(r9)
            goto L76
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L33:
            zo8 r6 = r0.f3402n
            r8 = r6
            m83 r8 = (p000.m83) r8
            nf5 r7 = r0.f3401m
            dx5 r6 = r0.f3400l
            p000.yy4.m12769w(r9)
            goto L54
        L40:
            p000.yy4.m12769w(r9)
            r0.f3400l = r6
            r0.f3401m = r7
            r9 = r8
            zo8 r9 = (p000.zo8) r9
            r0.f3402n = r9
            r0.f3405q = r4
            java.lang.Object r9 = r6.m2597i(r0)
            if (r9 == r5) goto L75
        L54:
            i22 r9 = r6.f6847k
            boolean r9 = r9.mo2590a()
            if (r9 != 0) goto L65
            int r9 = r6.m2599k()
            hy5 r1 = r6.f6854r
            r1.m4728i(r9)
        L65:
            i22 r9 = r6.f6847k
            r0.f3400l = r6
            r0.f3401m = r2
            r0.f3402n = r2
            r0.f3405q = r3
            java.lang.Object r7 = r9.mo2591b(r7, r8, r0)
            if (r7 != r5) goto L76
        L75:
            return r5
        L76:
            r7 = -1
            hy5 r6 = r6.f6853q
            r6.m4728i(r7)
            dc9 r6 = p000.dc9.f5870a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.dx5.m2589s(dx5, nf5, m83, nn1):java.lang.Object");
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return this.f6847k.mo2590a();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    public final Object mo2591b(nf5 nf5Var, m83 m83Var, nn1 nn1Var) {
        return m2589s(this, nf5Var, m83Var, nn1Var);
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: c */
    public final boolean mo2592c() {
        return ((Boolean) this.f6834D.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: d */
    public final boolean mo2593d() {
        return ((Boolean) this.f6833C.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return this.f6847k.mo2594e(f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: f */
    public final Object m2595f(int i, InterfaceC0181et interfaceC0181et, pn1 pn1Var) {
        zw5 zw5Var;
        int i2;
        InterfaceC0181et interfaceC0181et2;
        if (pn1Var instanceof zw5) {
            zw5Var = (zw5) pn1Var;
            int i3 = zw5Var.f44022p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zw5Var.f44022p = i3 - Integer.MIN_VALUE;
            } else {
                zw5Var = new zw5(this, pn1Var);
            }
        } else {
            zw5Var = new zw5(this, pn1Var);
        }
        zw5 zw5Var2 = zw5Var;
        Object obj = zw5Var2.f44020n;
        int i4 = zw5Var2.f44022p;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        if (i4 == 0) {
            yy4.m12769w(obj);
            if ((i != m2599k() || m2600l() != 0.0f) && mo2602n() != 0) {
                zw5Var2.f44019m = interfaceC0181et;
                zw5Var2.f44018l = i;
                zw5Var2.f44022p = 1;
                if (m2597i(zw5Var2) != obj2) {
                    i2 = i;
                    interfaceC0181et2 = interfaceC0181et;
                }
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = zw5Var2.f44018l;
        InterfaceC0181et interfaceC0181et3 = zw5Var2.f44019m;
        yy4.m12769w(obj);
        interfaceC0181et2 = interfaceC0181et3;
        m83 ax5Var = new ax5(this, m2598j(i2), m2604p() * 0.0f, interfaceC0181et2, null);
        zw5Var2.f44019m = null;
        zw5Var2.f44022p = 2;
        return mo2591b(nf5.f23753i, ax5Var, zw5Var2) == obj2 ? obj2 : dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:137:0x02fa A[Catch: all -> 0x036b, TryCatch #0 {all -> 0x036b, blocks: (B:131:0x02da, B:133:0x02e2, B:135:0x02ee, B:137:0x02fa, B:144:0x032f, B:142:0x0329, B:140:0x0312), top: B:158:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0311  */
    /* JADX WARN: Code duplicated, block: B:140:0x0312 A[Catch: all -> 0x036b, TryCatch #0 {all -> 0x036b, blocks: (B:131:0x02da, B:133:0x02e2, B:135:0x02ee, B:137:0x02fa, B:144:0x032f, B:142:0x0329, B:140:0x0312), top: B:158:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0329 A[Catch: all -> 0x036b, TryCatch #0 {all -> 0x036b, blocks: (B:131:0x02da, B:133:0x02e2, B:135:0x02ee, B:137:0x02fa, B:144:0x032f, B:142:0x0329, B:140:0x0312), top: B:158:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:147:0x034a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0351  */
    /* JADX WARN: Code duplicated, block: B:152:0x0367  */
    /* JADX WARN: Code duplicated, block: B:158:0x02da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v38 */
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
    /* JADX INFO: renamed from: h */
    public final void m2596h(tw5 tw5Var, boolean z, boolean z2) {
        j05 j05Var;
        boolean z3;
        boolean z4;
        boolean z5;
        float f;
        int i;
        Object obj;
        boolean z6;
        ?? r2;
        ?? r10;
        ?? r7;
        float f2;
        long jM10422i;
        long jM7752k;
        long j;
        List list = tw5Var.f34773a;
        int i2 = tw5Var.f34784l;
        w15 w15Var = tw5Var.f34781i;
        w15 w15Var2 = tw5Var.f34782j;
        float f3 = tw5Var.f34783k;
        this.f6856t.f40302e = list.size();
        this.f6851o = tw5Var.f34774b + tw5Var.f34775c;
        boolean z7 = true;
        if (z) {
            this.f6837a = true;
        } else if (this.f6837a) {
            this.f6838b = tw5Var;
            return;
        }
        mw5 mw5Var = this.f6857u;
        boolean z8 = this.f6848l;
        vw5 vw5Var = this.f6840d;
        if (!z2) {
            vw5Var.getClass();
            vw5Var.f37710m = w15Var2 != null ? w15Var2.f37955d : null;
            if (vw5Var.f37706i || !list.isEmpty()) {
                vw5Var.f37706i = true;
                int i3 = w15Var2 != null ? w15Var2.f37952a : 0;
                ((hy5) vw5Var.f37708k).m4728i(i3);
                ((ph4) vw5Var.f37711n).m8430a(i3);
                ((gy5) vw5Var.f37709l).m4325i(f3);
            }
            if (z8) {
                j05 j05Var2 = mw5Var.f22882o;
                ce5 ce5Var = mw5Var.f22872e;
                j05Var2.f15463k = tw5Var;
                j05Var2.f15464l = mw5Var.f22881n;
                ct7 ct7Var = mw5Var.f22868a;
                int i4 = mw5Var.f22874g;
                float f4 = 0.0f;
                int i5 = -1;
                if (i4 != -1 && i4 != j05Var2.m5412r()) {
                    mw5Var.f22879l = true;
                    if (j05Var2.m5407m()) {
                        int i6 = mw5Var.f22875h;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        mw5Var.f22875h = i6;
                        int iM5412r = j05Var2.m5409o().f34773a.isEmpty() ? -1 : j05Var2.m5412r() - 1;
                        if (iM5412r != -1) {
                            int i7 = mw5Var.f22876i;
                            if (i7 <= iM5412r) {
                                iM5412r = i7;
                            }
                            mw5Var.f22876i = iM5412r;
                        }
                        if (mw5Var.f22873f <= 0.0f) {
                            mw5Var.m7348f(j05Var2.m5408n(), mw5Var.f22880m - 1);
                        } else {
                            mw5Var.m7348f(0, j05Var2.m5405k());
                        }
                    }
                }
                mw5Var.f22880m = j05Var2.m5412r();
                if (j05Var2.m5407m()) {
                    int size = j05Var2.m5409o().f34790r.size() + j05Var2.m5409o().f34773a.size() + j05Var2.m5409o().f34789q.size();
                    int i8 = 0;
                    while (i8 < size) {
                        int size2 = j05Var2.m5409o().f34789q.size();
                        int size3 = j05Var2.m5409o().f34773a.size();
                        if (i8 < size2) {
                            i = ((w15) j05Var2.m5409o().f34789q.get(i8)).f37952a;
                            f = f4;
                        } else {
                            f = f4;
                            i = (i8 < size2 || i8 >= size2 + size3) ? i8 >= size2 + size3 ? ((w15) j05Var2.m5409o().f34790r.get((i8 - size2) - size3)).f37952a : i5 : ((w15) j05Var2.m5409o().f34773a.get(i8 - size2)).f37952a;
                        }
                        int size4 = j05Var2.m5409o().f34789q.size();
                        int size5 = j05Var2.m5409o().f34773a.size();
                        if (i8 < size4) {
                            obj = ((w15) j05Var2.m5409o().f34789q.get(i8)).f37955d;
                        } else if (i8 < size4 || i8 >= size4 + size5) {
                            obj = i8 >= size4 + size5 ? ((w15) j05Var2.m5409o().f34790r.get((i8 - size4) - size5)).f37955d : h51.f12180c;
                        } else {
                            obj = ((w15) j05Var2.m5409o().f34773a.get(i8 - size4)).f37955d;
                        }
                        int i9 = j05Var2.m5409o().f34774b;
                        if (i != i5) {
                            if (ce5Var.m7395a(i)) {
                                Object objM7396b = ce5Var.m7396b(i);
                                objM7396b.getClass();
                                int i10 = ((h51) objM7396b).f12182b;
                                Object objM7396b2 = ce5Var.m7396b(i);
                                objM7396b2.getClass();
                                Object obj2 = ((h51) objM7396b2).f12181a;
                                if (i10 == i9 && obj2.equals(obj)) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                    mw5Var.f22879l = true;
                                }
                            } else {
                                z6 = true;
                            }
                            h51 h51Var = (h51) ce5Var.m7396b(i);
                            if (h51Var != null) {
                                h51Var.f12182b = i9;
                                h51Var.f12181a = obj;
                            } else {
                                h51Var = new h51();
                                h51Var.f12181a = obj;
                                h51Var.f12182b = i9;
                            }
                            ce5Var.m1685i(i, h51Var);
                            mw5Var.f22875h = Math.min(mw5Var.f22875h, i);
                            mw5Var.f22876i = Math.max(mw5Var.f22876i, i);
                            List list2 = (List) mw5Var.f22869b.m1683g(i);
                            if (list2 != null) {
                                int size6 = list2.size();
                                for (int i11 = 0; i11 < size6; i11++) {
                                    ((wh4) list2.get(i11)).cancel();
                                }
                            }
                        } else {
                            z6 = true;
                        }
                        i8++;
                        f4 = f;
                        z7 = z6;
                        i5 = -1;
                    }
                    z4 = z7;
                    float f5 = f4;
                    if (mw5Var.f22879l) {
                        boolean z9 = mw5Var.f22873f <= f5 ? z4 : false;
                        if (j05Var2.m5407m()) {
                            du4.m2565y(j05Var2.m5409o());
                            int i12 = j05Var2.m5409o().f34792t != null ? ((dx5) ct7Var.f5083j).f6851o : 0;
                            int iM5405k = j05Var2.m5405k();
                            int iM5408n = j05Var2.m5408n();
                            int iM5411q = j05Var2.m5411q();
                            int iM5410p = j05Var2.m5410p();
                            j05Var = j05Var2;
                            z5 = false;
                            mw5Var.m7346d(j05Var, iM5405k, iM5408n, i12, iM5410p, iM5411q, 0.0f, z9);
                        } else {
                            j05Var = j05Var2;
                            z5 = false;
                        }
                        mw5Var.f22879l = z5;
                        z3 = z5;
                    } else {
                        j05Var = j05Var2;
                        z4 = z4;
                        z3 = false;
                    }
                } else {
                    j05Var = j05Var2;
                    z3 = false;
                    z4 = true;
                    mw5Var.m7349g();
                }
                mw5Var.f22874g = j05Var.m5412r();
                r2 = z3;
            }
            this.f6849m.setValue(tw5Var);
            this.f6833C.setValue(Boolean.valueOf(tw5Var.f34785m));
            if (w15Var != null) {
                r10 = w15Var.f37952a;
            } else {
                r10 = r2;
            }
            if (r10 == 0 || i2 != 0) {
                r7 = z4;
            } else {
                r7 = r2;
            }
            this.f6834D.setValue(Boolean.valueOf((boolean) r7));
            if (w15Var != null) {
                this.f6841e = w15Var.f37952a;
            }
            this.f6842f = i2;
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            if (z8) {
                try {
                    if (tw5Var.f34780h < mo2602n() && Math.abs(this.f6846j) > 0.5f) {
                        f2 = this.f6846j;
                        if (m2601m().f34777e == bv5.f3294i) {
                            if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (m2605q() & 4294967295L)))) {
                                if (m2606r()) {
                                }
                            }
                        } else if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (m2605q() >> 32)))) {
                            if (m2606r()) {
                            }
                        }
                        mw5Var.m7347e(this.f6846j, tw5Var);
                    }
                } catch (Throwable th) {
                    gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                    throw th;
                }
            }
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            this.f6843g = fx5.m3709a(tw5Var, mo2602n());
            mo2602n();
            if (tw5Var.f34777e == bv5.f3295j) {
                jM10422i = tw5Var.m10422i() >> 32;
            } else {
                jM10422i = tw5Var.m10422i() & 4294967295L;
            }
            int i13 = (int) jM10422i;
            tw5Var.f34786n.getClass();
            jM7752k = nv4.m7752k(r2, r2, i13);
            j = this.f6843g;
            if (jM7752k > j) {
                jM7752k = j;
            }
            this.f6844h = jM7752k;
        }
        ((gy5) vw5Var.f37709l).m4325i(f3);
        z4 = true;
        r2 = 0;
        this.f6849m.setValue(tw5Var);
        this.f6833C.setValue(Boolean.valueOf(tw5Var.f34785m));
        if (w15Var != null) {
            r10 = w15Var.f37952a;
        } else {
            r10 = r2;
        }
        if (r10 == 0) {
            r7 = z4;
        } else {
            r7 = z4;
        }
        this.f6834D.setValue(Boolean.valueOf((boolean) r7));
        if (w15Var != null) {
            this.f6841e = w15Var.f37952a;
        }
        this.f6842f = i2;
        nd8 nd8VarM4155c2 = gm7.m4155c();
        y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
        nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
        if (z8) {
            if (tw5Var.f34780h < mo2602n()) {
                f2 = this.f6846j;
                if (m2601m().f34777e == bv5.f3294i) {
                    if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (m2605q() & 4294967295L)))) {
                        if (m2606r()) {
                        }
                    }
                } else if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (m2605q() >> 32)))) {
                    if (m2606r()) {
                    }
                }
                mw5Var.m7347e(this.f6846j, tw5Var);
            }
        }
        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
        this.f6843g = fx5.m3709a(tw5Var, mo2602n());
        mo2602n();
        if (tw5Var.f34777e == bv5.f3295j) {
            jM10422i = tw5Var.m10422i() >> 32;
        } else {
            jM10422i = tw5Var.m10422i() & 4294967295L;
        }
        int i14 = (int) jM10422i;
        tw5Var.f34786n.getClass();
        jM7752k = nv4.m7752k(r2, r2, i14);
        j = this.f6843g;
        if (jM7752k > j) {
            jM7752k = j;
        }
        this.f6844h = jM7752k;
    }

    /* JADX INFO: renamed from: i */
    public final Object m2597i(nn1 nn1Var) {
        Object objM6815f;
        return (this.f6849m.getValue() == fx5.f10191b && (objM6815f = this.f6859w.m6815f(nn1Var)) == ap1.f1423i) ? objM6815f : dc9.f5870a;
    }

    /* JADX INFO: renamed from: j */
    public final int m2598j(int i) {
        if (mo2602n() > 0) {
            return nv4.m7752k(i, 0, mo2602n() - 1);
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m2599k() {
        return ((hy5) this.f6840d.f37708k).m4727h();
    }

    /* JADX INFO: renamed from: l */
    public final float m2600l() {
        return ((gy5) this.f6840d.f37709l).m4324h();
    }

    /* JADX INFO: renamed from: m */
    public final tw5 m2601m() {
        return (tw5) this.f6849m.getValue();
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo2602n();

    /* JADX INFO: renamed from: o */
    public final int m2603o() {
        return ((tw5) this.f6849m.getValue()).f34774b;
    }

    /* JADX INFO: renamed from: p */
    public final int m2604p() {
        return ((tw5) this.f6849m.getValue()).f34775c + m2603o();
    }

    /* JADX INFO: renamed from: q */
    public final long m2605q() {
        return ((nq5) this.f6839c.getValue()).f24231a;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m2606r() {
        return ((int) Float.intBitsToFloat((int) (m2605q() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (m2605q() & 4294967295L))) == 0;
    }

    /* JADX INFO: renamed from: t */
    public final void m2607t(int i, float f, boolean z) {
        vw5 vw5Var = this.f6840d;
        hy5 hy5Var = (hy5) vw5Var.f37708k;
        gy5 gy5Var = (gy5) vw5Var.f37709l;
        if (hy5Var.m4727h() != i || gy5Var.m4324h() != f) {
            this.f6857u.m7349g();
        }
        ((hy5) vw5Var.f37708k).m4728i(i);
        ((ph4) vw5Var.f37711n).m8430a(i);
        gy5Var.m4325i(f);
        vw5Var.f37710m = null;
        if (!z) {
            this.f6832B.setValue(dc9.f5870a);
            return;
        }
        te4 te4Var = (te4) this.f6860x.getValue();
        if (te4Var != null) {
            te4Var.m10242k();
        }
    }
}
