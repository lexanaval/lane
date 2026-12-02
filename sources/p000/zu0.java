package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zu0 {

    /* JADX INFO: renamed from: a */
    public static final long f43937a = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f43938b = 0;

    /* JADX INFO: renamed from: a */
    public static final void m13140a(int i, w73 w73Var, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        k93Var.m6067d0(-2067402048);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM7970n = ob8.m7970n(ob5Var, 44.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(ob5VarM2814h.mo6714D(z ? C0863x8.m11969p(kg3.m6292o(lb5Var, 0.5f, bc1.m1005c(0.15f, bc1.f2451e), mt7Var), bc1.m1005c(0.65f, jo7.m5801h(4279308561L)), e65.f7205r) : lb5Var), "badge_detail_expand");
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new h20((byte) 3, z);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q), 0.0f, false, null, new tr7(0), w73Var, 7);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8834C);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 20.0f);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new op0((byte) 15);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM7970n2, (y73) objM6051Q2);
            boolean z3 = i3 == 4;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new h20(b, z);
                k93Var.m6083l0(objM6051Q3);
            }
            z14.m12803a(ob5VarM2743a, (y73) objM6051Q3, k93Var, 0);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new eo0(z, w73Var, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13141b(final String str, final String str2, boolean z, final String str3, n83 n83Var, boolean z2, final ob5 ob5Var, boolean z3, final y73 y73Var, final boolean z4, final jg8 jg8Var, boolean z5, float f, final String str4, bh1 bh1Var, bh1 bh1Var2, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        boolean z6;
        boolean z7;
        bh1 bh1Var3;
        final boolean z8;
        bh1 bh1Var4;
        n83 n83Var2;
        k93 k93Var2;
        final boolean z9;
        final float f2;
        k93 k93Var3;
        C0769up c0769up;
        Object vu0Var;
        Boolean bool;
        int i7;
        k93 k93Var4;
        C0769up c0769up2;
        ef5 ef5Var;
        boolean z10;
        boolean z11;
        str.getClass();
        k93Var.m6067d0(1506521198);
        if ((i & 6) == 0) {
            i4 = i | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var.m6070f(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= k93Var.m6074h(n83Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= k93Var.m6072g(z2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= k93Var.m6070f(ob5Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= k93Var.m6072g(z3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= k93Var.m6074h(y73Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= k93Var.m6072g(z4) ? 536870912 : 268435456;
        }
        int i8 = i4;
        if ((i2 & 6) == 0) {
            i5 = i2 | (k93Var.m6070f(jg8Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i9 = i3 & 2048;
        if (i9 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= k93Var.m6072g(z5) ? 32 : 16;
        }
        int i10 = i5;
        int i11 = i3 & 4096;
        if (i11 != 0) {
            i6 = i10 | 384;
        } else if ((i2 & 384) == 0) {
            i6 = i10 | (k93Var.m6064c(f) ? 256 : 128);
        } else {
            i6 = i10;
        }
        if ((i2 & 3072) == 0) {
            i6 |= k93Var.m6070f(str4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i6 |= k93Var.m6074h(bh1Var2) ? 131072 : 65536;
        }
        int i12 = i6;
        if (k93Var.m6053T(i8 & 1, ((i8 & 306783379) == 306783378 && (74899 & i12) == 74898) ? false : true)) {
            boolean z12 = i9 != 0 ? false : z5;
            float f3 = i11 != 0 ? 30.0f : f;
            boolean z13 = (i12 & 7168) == 2048;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (z13 || objM6051Q == c0769up3) {
                objM6051Q = ao0.m518a(str4);
                k93Var.m6083l0(objM6051Q);
            }
            zn0 zn0Var = (zn0) objM6051Q;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z3 ? 1.0f : 0.0f, x11.m11780Q(360, 0, null, 6), ec4.m2880a((dl8) kj8.f18039R0.getValue(), new Object[0], k93Var), k93Var, 48, 20);
            boolean z14 = (i8 & 14) == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z14 || objM6051Q2 == c0769up3) {
                objM6051Q2 = l14.m6454a(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            C0585pr c0585pr = (C0585pr) objM6051Q2;
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            int i13 = i8 & 896;
            int i14 = i8 & 458752;
            boolean zM6074h = (i13 == 256) | (i14 == 131072) | k93Var.m6074h(c0585pr) | ((i12 & 112) == 32);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up3) {
                k93Var3 = k93Var;
                c0769up = c0769up3;
                objM6051Q3 = new tu0(z, z2, c0585pr, z12, null);
                k93Var3.m6083l0(objM6051Q3);
            } else {
                k93Var3 = k93Var;
                c0769up = c0769up3;
            }
            ni0.m7560m(boolValueOf, boolValueOf2, c0585pr, (m83) objM6051Q3, k93Var3);
            boolean zM6070f = k93Var3.m6070f(c0585pr) | ((
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x027e: ARITH (r1v7 'zM6070f' boolean) = (wrap boolean:0x0272: INVOKE (r15v5 'k93Var3' k93), (r6v4 'c0585pr' pr) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:19)) | (wrap boolean:?: TERNARY null = ((wrap int:0x0276: ARITH (r25v1 int) & (14 int) A[WRAPPED]) == (4 int)) ? true : false) A[DECLARE_VAR] (LINE:19) in method: zu0.b(java.lang.String, java.lang.String, boolean, java.lang.String, n83, boolean, ob5, boolean, y73, boolean, jg8, boolean, float, java.lang.String, bh1, bh1, k93, int, int, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v1 int
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1965
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.zu0.m13141b(java.lang.String, java.lang.String, boolean, java.lang.String, n83, boolean, ob5, boolean, y73, boolean, jg8, boolean, float, java.lang.String, bh1, bh1, k93, int, int, int):void");
        }

        /* JADX INFO: renamed from: c */
        public static final void m13142c(String str, w73 w73Var, boolean z, w73 w73Var2, bh1 bh1Var, k93 k93Var, int i, int i2) {
            w73 w73Var3;
            int i3;
            w73 w73Var4;
            c98 c98Var;
            Object obj;
            w73 w73Var5;
            str.getClass();
            w73Var.getClass();
            k93Var.m6067d0(1914931455);
            int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
            int i5 = i2 & 8;
            if (i5 != 0) {
                i3 = i4 | 3072;
                w73Var3 = w73Var2;
            } else {
                w73Var3 = w73Var2;
                i3 = i4 | (k93Var.m6074h(w73Var3) ? 2048 : 1024);
            }
            if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
                nn1 nn1Var = null;
                w73 w73Var6 = i5 != 0 ? null : w73Var3;
                Object[] objArr = {str};
                Object objM6051Q = k93Var.m6051Q();
                Object obj2 = ti1.f33974a;
                if (objM6051Q == obj2) {
                    objM6051Q = new gp0((byte) 10);
                    k93Var.m6083l0(objM6051Q);
                }
                ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
                c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
                bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
                if (w73Var6 != null) {
                    k93Var.m6065c0(1967938598);
                    Object objM4851u = i15.m4851u(w73Var6, k93Var);
                    boolean zM6070f = k93Var.m6070f(c98VarM4224C) | k93Var.m6070f(bz0VarM5341K) | k93Var.m6070f(objM4851u);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f || objM6051Q2 == obj2) {
                        obj = obj2;
                        Object c0177ep = new C0177ep(bz0VarM5341K, c98VarM4224C, objM4851u, nn1Var, (byte) 3);
                        c98Var = c98VarM4224C;
                        nn1Var = null;
                        k93Var.m6083l0(c0177ep);
                        objM6051Q2 = c0177ep;
                    } else {
                        c98Var = c98VarM4224C;
                        obj = obj2;
                    }
                    ni0.m7556k((m83) objM6051Q2, k93Var, c98Var);
                    k93Var.m6090p(false);
                } else {
                    bz0VarM5341K = bz0VarM5341K;
                    c98Var = c98VarM4224C;
                    obj = obj2;
                    k93Var.m6065c0(1968273987);
                    k93Var.m6090p(false);
                }
                ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean zM6070f2 = ((i3 & 896) == 256) | k93Var.m6070f(bz0VarM5341K) | k93Var.m6070f(ef5VarM4851u);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q3 == obj) {
                    w73Var5 = w73Var6;
                    Object c0162ea = new C0162ea(z, bz0VarM5341K, ef5VarM4851u, nn1Var, (byte) 1);
                    k93Var.m6083l0(c0162ea);
                    objM6051Q3 = c0162ea;
                } else {
                    w73Var5 = w73Var6;
                }
                ni0.m7558l(boolValueOf, bz0VarM5341K, (m83) objM6051Q3, k93Var);
                int iM5718a = (int) (((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5718a() & 4294967295L);
                Object objM6051Q4 = k93Var.m6051Q();
                if (objM6051Q4 == obj) {
                    objM6051Q4 = i15.m4847q(0);
                    k93Var.m6083l0(objM6051Q4);
                }
                ef5 ef5Var2 = (ef5) objM6051Q4;
                boolean zM6070f3 = k93Var.m6070f(c98Var) | k93Var.m6066d(iM5718a);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q5 == obj) {
                    objM6051Q5 = ae8.m271b(new ru0(c98Var, iM5718a, ef5Var2, (byte) 0));
                    k93Var.m6083l0(objM6051Q5);
                }
                jg8 jg8Var = (jg8) objM6051Q5;
                mt7 mt7VarM8137c = ot7.m8137c(((Boolean) ef5Var.getValue()).booleanValue() ? 0.0f : 32.0f, ((Boolean) ef5Var.getValue()).booleanValue() ? 0.0f : 32.0f, 12);
                boolean z2 = !((Boolean) ef5Var.getValue()).booleanValue();
                gb5 gb5Var = new gb5(!((Boolean) ef5Var.getValue()).booleanValue(), !((Boolean) ef5Var.getValue()).booleanValue());
                long jM5801h = jo7.m5801h(4279045389L);
                long j = bc1.f2451e;
                long jM1005c = bc1.m1005c(0.55f, bc1.f2448b);
                boolean zM6070f4 = k93Var.m6070f(ef5VarM4851u);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q6 == obj) {
                    objM6051Q6 = new zq0(ef5VarM4851u, (byte) 1);
                    k93Var.m6083l0(objM6051Q6);
                }
                iz1.m5362i((w73) objM6051Q6, c98Var, bz0VarM5341K, null, null, Float.NaN, z2, mt7VarM8137c, jM5801h, j, jM1005c, null, new hm0((byte) 3), gb5Var, e72.m2831y(482665235, new C0747u3(bz0VarM5341K, ef5Var, bh1Var, jg8Var, ef5Var2, (byte) 2), k93Var), k93Var, 906166272, 197040, 1048);
                w73Var4 = w73Var5;
            } else {
                k93Var.m6056W();
                w73Var4 = w73Var3;
            }
            hj7 hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new h40(str, w73Var, z, w73Var4, bh1Var, i, i2);
            }
        }
    }
