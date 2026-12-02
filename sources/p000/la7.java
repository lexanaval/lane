package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class la7 {

    /* JADX INFO: renamed from: a */
    public static final ot1 f19468a = qc5.f28610a;

    /* JADX INFO: renamed from: b */
    public static final ot1 f19469b = qc5.f28612c;

    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x023d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0250  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m6675a(ob5 ob5Var, long j, float f, long j2, int i, float f2, k93 k93Var, final int i2, final int i3) {
        ob5 ob5Var2;
        int i4;
        long jM8382c;
        float f3;
        int i5;
        boolean z;
        k93 k93Var2;
        final long j3;
        final ob5 ob5Var3;
        final long j4;
        final float f4;
        final int i6;
        final float f5;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        long j5;
        int i7;
        final float f6;
        final int i8;
        final vl8 vl8Var;
        final by3 by3VarM5806m;
        final by3 by3VarM5806m2;
        final by3 by3VarM5806m3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zM6070f;
        Object objM6051Q;
        final long j6;
        final float f7;
        final long j7;
        k93Var.m6067d0(333154241);
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
            ob5Var2 = ob5Var;
        } else if ((i2 & 6) == 0) {
            ob5Var2 = ob5Var;
            i4 = (k93Var.m6070f(ob5Var2) ? 4 : 2) | i2;
        } else {
            ob5Var2 = ob5Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            jM8382c = j;
            i4 |= ((i3 & 2) == 0 && k93Var.m6068e(jM8382c)) ? 32 : 16;
        } else {
            jM8382c = j;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i4 |= k93Var.m6064c(f3) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i4 |= 1024;
            }
            i5 = i4 | 221184;
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                k93Var.m6058Y();
                if ((i2 & 1) != 0 || k93Var.m6036B()) {
                    if (i9 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i3 & 2) != 0) {
                        jM8382c = pc1.m8382c(z14.f42699i, k93Var);
                        i5 &= -113;
                    }
                    if (i10 != 0) {
                        f3 = 4.0f;
                    }
                    j5 = bc1.f2454h;
                    i7 = i5 & (-7169);
                    f6 = 4.0f;
                    i8 = 1;
                } else {
                    k93Var.m6056W();
                    if ((i3 & 2) != 0) {
                        i5 &= -113;
                    }
                    i7 = i5 & (-7169);
                    j5 = j2;
                    i8 = i;
                    f6 = f2;
                    ob5Var4 = ob5Var2;
                }
                k93Var.m6091q();
                vl8Var = new vl8(((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(f3), 0.0f, i8, 0, null, 26);
                cy3 cy3VarM5787J = jo7.m5787J(null, k93Var, 1);
                by3VarM5806m = jo7.m5806m(cy3VarM5787J, 0.0f, 1080.0f, x11.m11767B(x11.m11780Q(6000, 0, cf2.f4166c, 2), null, 0L, 6), null, k93Var, 4536, 8);
                h67 h67Var = new h67((byte) 29);
                x74 x74Var = new x74();
                h67Var.mo37c(x74Var);
                by3VarM5806m2 = jo7.m5806m(cy3VarM5787J, 0.0f, 360.0f, x11.m11767B(new y74(x74Var), null, 0L, 6), null, k93Var, 4536, 8);
                x74 x74Var2 = new x74();
                x74Var2.f39872a = 6000;
                x74Var2.m11912a(Float.valueOf(0.87f), 3000).f38329b = f19469b;
                x74Var2.m11912a(Float.valueOf(0.1f), 6000);
                by3VarM5806m3 = jo7.m5806m(cy3VarM5787J, 0.1f, 0.87f, x11.m11767B(new y74(x74Var2), null, 0L, 6), null, k93Var, 4536, 8);
                k93Var2 = k93Var;
                ob5 ob5VarM7970n = ob8.m7970n(e38.m2744b(ob5Var4, true, new oa7((byte) 0)), 40.0f);
                boolean zM6070f2 = k93Var2.m6070f(by3VarM5806m3);
                ob5 ob5Var5 = ob5Var4;
                if ((i7 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zM6070f2 | z2;
                if ((458752 & i7) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z6 = z5 | z3;
                if ((i7 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zM6070f = z6 | z4 | k93Var2.m6070f(by3VarM5806m) | k93Var2.m6070f(by3VarM5806m2) | k93Var2.m6068e(j5) | k93Var2.m6074h(vl8Var) | ((((i7 & 112) ^ 48) <= 32 && k93Var2.m6068e(jM8382c)) || (i7 & 48) == 32);
                objM6051Q = k93Var2.m6051Q();
                if (!zM6070f || objM6051Q == ti1.f33974a) {
                    j6 = jM8382c;
                    f7 = f3;
                    j7 = j5;
                    objM6051Q = new y73() { // from class: ja7
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            long j8 = j7;
                            vl8 vl8Var2 = vl8Var;
                            long j9 = j6;
                            md2 md2Var = (md2) obj;
                            float fFloatValue = ((Number) by3VarM5806m3.f3435k.getValue()).floatValue() * 360.0f;
                            boolean z7 = i8;
                            float f8 = f6;
                            if (z7 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                                f8 += f7;
                            }
                            float fMo858e0 = (f8 / ((float) (((double) md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) by3VarM5806m2.f3435k.getValue()).floatValue() + ((Number) by3VarM5806m.f3435k.getValue()).floatValue();
                            long jMo7154K0 = md2Var.mo7154K0();
                            oa1 oa1VarMo194y0 = md2Var.mo194y0();
                            long jM7889E = oa1VarMo194y0.m7889E();
                            oa1VarMo194y0.m7923v().mo9341i();
                            try {
                                ((ct7) oa1VarMo194y0.f25076j).m2127t(fFloatValue2, jMo7154K0);
                                la7.m6678d(md2Var, Math.min(fFloatValue, fMo858e0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fMo858e0) * 2.0f), j8, vl8Var2);
                                la7.m6678d(md2Var, 0.0f, fFloatValue, j9, vl8Var2);
                                return dc9.f5870a;
                            } finally {
                                ov6.m8194v(oa1VarMo194y0, jM7889E);
                            }
                        }
                    };
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    j6 = jM8382c;
                    f7 = f3;
                    j7 = j5;
                }
                z14.m12803a(ob5VarM7970n, (y73) objM6051Q, k93Var2, 0);
                ob5Var3 = ob5Var5;
                i6 = i8;
                f5 = f6;
                f4 = f7;
                j3 = j7;
                j4 = j6;
            } else {
                k93Var2 = k93Var;
                k93Var2.m6056W();
                j3 = j2;
                ob5Var3 = ob5Var2;
                j4 = jM8382c;
                f4 = f3;
                i6 = i;
                f5 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ka7
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i2 | 1);
                        ob5 ob5Var6 = ob5Var3;
                        long j8 = j4;
                        float f8 = f4;
                        long j9 = j3;
                        boolean z7 = i6;
                        float f9 = f5;
                        la7.m6675a(ob5Var6, j8, f8, j9, z7 ? 1 : 0, f9, (k93) obj, iM4828F, i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 384;
        f3 = f;
        if ((i2 & 3072) == 0) {
            i4 |= 1024;
        }
        i5 = i4 | 221184;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i5 & 1, z)) {
            k93Var.m6058Y();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if ((i3 & 2) != 0) {
                    jM8382c = pc1.m8382c(z14.f42699i, k93Var);
                    i5 &= -113;
                }
                if (i10 != 0) {
                    f3 = 4.0f;
                }
                j5 = bc1.f2454h;
                i7 = i5 & (-7169);
                f6 = 4.0f;
                i8 = 1;
            } else {
                if (i9 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if ((i3 & 2) != 0) {
                    jM8382c = pc1.m8382c(z14.f42699i, k93Var);
                    i5 &= -113;
                }
                if (i10 != 0) {
                    f3 = 4.0f;
                }
                j5 = bc1.f2454h;
                i7 = i5 & (-7169);
                f6 = 4.0f;
                i8 = 1;
            }
            k93Var.m6091q();
            vl8Var = new vl8(((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(f3), 0.0f, i8, 0, null, 26);
            cy3 cy3VarM5787J2 = jo7.m5787J(null, k93Var, 1);
            by3VarM5806m = jo7.m5806m(cy3VarM5787J2, 0.0f, 1080.0f, x11.m11767B(x11.m11780Q(6000, 0, cf2.f4166c, 2), null, 0L, 6), null, k93Var, 4536, 8);
            h67 h67Var2 = new h67((byte) 29);
            x74 x74Var3 = new x74();
            h67Var2.mo37c(x74Var3);
            by3VarM5806m2 = jo7.m5806m(cy3VarM5787J2, 0.0f, 360.0f, x11.m11767B(new y74(x74Var3), null, 0L, 6), null, k93Var, 4536, 8);
            x74 x74Var4 = new x74();
            x74Var4.f39872a = 6000;
            x74Var4.m11912a(Float.valueOf(0.87f), 3000).f38329b = f19469b;
            x74Var4.m11912a(Float.valueOf(0.1f), 6000);
            by3VarM5806m3 = jo7.m5806m(cy3VarM5787J2, 0.1f, 0.87f, x11.m11767B(new y74(x74Var4), null, 0L, 6), null, k93Var, 4536, 8);
            k93Var2 = k93Var;
            ob5 ob5VarM7970n2 = ob8.m7970n(e38.m2744b(ob5Var4, true, new oa7((byte) 0)), 40.0f);
            boolean zM6070f3 = k93Var2.m6070f(by3VarM5806m3);
            ob5 ob5Var6 = ob5Var4;
            if ((i7 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = zM6070f3 | z2;
            if ((458752 & i7) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z8 = z7 | z3;
            if ((i7 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zM6070f = z8 | z4 | k93Var2.m6070f(by3VarM5806m) | k93Var2.m6070f(by3VarM5806m2) | k93Var2.m6068e(j5) | k93Var2.m6074h(vl8Var) | ((((i7 & 112) ^ 48) <= 32 && k93Var2.m6068e(jM8382c)) || (i7 & 48) == 32);
            objM6051Q = k93Var2.m6051Q();
            if (zM6070f) {
                j6 = jM8382c;
                f7 = f3;
                j7 = j5;
                objM6051Q = new y73() { // from class: ja7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        long j8 = j7;
                        vl8 vl8Var2 = vl8Var;
                        long j9 = j6;
                        md2 md2Var = (md2) obj;
                        float fFloatValue = ((Number) by3VarM5806m3.f3435k.getValue()).floatValue() * 360.0f;
                        boolean z9 = i8;
                        float f8 = f6;
                        if (z9 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                            f8 += f7;
                        }
                        float fMo858e0 = (f8 / ((float) (((double) md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) by3VarM5806m2.f3435k.getValue()).floatValue() + ((Number) by3VarM5806m.f3435k.getValue()).floatValue();
                        long jMo7154K0 = md2Var.mo7154K0();
                        oa1 oa1VarMo194y0 = md2Var.mo194y0();
                        long jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        try {
                            ((ct7) oa1VarMo194y0.f25076j).m2127t(fFloatValue2, jMo7154K0);
                            la7.m6678d(md2Var, Math.min(fFloatValue, fMo858e0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fMo858e0) * 2.0f), j8, vl8Var2);
                            la7.m6678d(md2Var, 0.0f, fFloatValue, j9, vl8Var2);
                            return dc9.f5870a;
                        } finally {
                            ov6.m8194v(oa1VarMo194y0, jM7889E);
                        }
                    }
                };
                k93Var2.m6083l0(objM6051Q);
            } else {
                j6 = jM8382c;
                f7 = f3;
                j7 = j5;
                objM6051Q = new y73() { // from class: ja7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        long j8 = j7;
                        vl8 vl8Var2 = vl8Var;
                        long j9 = j6;
                        md2 md2Var = (md2) obj;
                        float fFloatValue = ((Number) by3VarM5806m3.f3435k.getValue()).floatValue() * 360.0f;
                        boolean z9 = i8;
                        float f8 = f6;
                        if (z9 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                            f8 += f7;
                        }
                        float fMo858e0 = (f8 / ((float) (((double) md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) by3VarM5806m2.f3435k.getValue()).floatValue() + ((Number) by3VarM5806m.f3435k.getValue()).floatValue();
                        long jMo7154K0 = md2Var.mo7154K0();
                        oa1 oa1VarMo194y0 = md2Var.mo194y0();
                        long jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        try {
                            ((ct7) oa1VarMo194y0.f25076j).m2127t(fFloatValue2, jMo7154K0);
                            la7.m6678d(md2Var, Math.min(fFloatValue, fMo858e0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fMo858e0) * 2.0f), j8, vl8Var2);
                            la7.m6678d(md2Var, 0.0f, fFloatValue, j9, vl8Var2);
                            return dc9.f5870a;
                        } finally {
                            ov6.m8194v(oa1VarMo194y0, jM7889E);
                        }
                    }
                };
                k93Var2.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7970n2, (y73) objM6051Q, k93Var2, 0);
            ob5Var3 = ob5Var6;
            i6 = i8;
            f5 = f6;
            f4 = f7;
            j3 = j7;
            j4 = j6;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            j3 = j2;
            ob5Var3 = ob5Var2;
            j4 = jM8382c;
            f4 = f3;
            i6 = i;
            f5 = f2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ka7
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    ob5 ob5Var7 = ob5Var3;
                    long j8 = j4;
                    float f8 = f4;
                    long j9 = j3;
                    boolean z9 = i6;
                    float f9 = f5;
                    la7.m6675a(ob5Var7, j8, f8, j9, z9 ? 1 : 0, f9, (k93) obj, iM4828F, i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6676b(final w73 w73Var, final ob5 ob5Var, final long j, final long j2, int i, final float f, y73 y73Var, k93 k93Var, final int i2, final int i3) {
        final int i4;
        int i5;
        final y73 y73Var2;
        final long j3;
        final int i6;
        final y73 y73Var3;
        k93Var.m6067d0(-339970038);
        int i7 = i2 | (k93Var.m6074h(w73Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i7 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            i5 = i7 | 24576;
            i4 = i;
        } else {
            i4 = i;
            i5 = i7 | (k93Var.m6066d(i4) ? 16384 : 8192);
        }
        if ((i2 & 1572864) == 0) {
            if ((i3 & 64) == 0) {
                y73Var2 = y73Var;
                int i9 = k93Var.m6074h(y73Var2) ? 1048576 : 524288;
                i5 |= i9;
            } else {
                y73Var2 = y73Var;
            }
            i5 |= i9;
        } else {
            y73Var2 = y73Var;
        }
        boolean z = true;
        if (k93Var.m6053T(i5 & 1, (599187 & i5) != 599186)) {
            k93Var.m6058Y();
            int i10 = i2 & 1;
            int i11 = 57344;
            Object obj = ti1.f33974a;
            if (i10 == 0 || k93Var.m6036B()) {
                if (i8 != 0) {
                    i4 = 1;
                }
                if ((i3 & 64) != 0) {
                    boolean z2 = (i5 & 57344) == 16384;
                    Object objM6051Q = k93Var.m6051Q();
                    if (z2 || objM6051Q == obj) {
                        j3 = j;
                        objM6051Q = new y73() { // from class: ea7
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj2) {
                                md2 md2Var = (md2) obj2;
                                float fMin = Math.min(md2Var.mo859r0(4.0f), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                                float fMo859r0 = md2Var.mo859r0(6.0f);
                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMin) / 2.0f;
                                float f2 = fIntBitsToFloat > fMo859r0 ? fMo859r0 : fIntBitsToFloat;
                                ce4 layoutDirection = md2Var.getLayoutDirection();
                                ce4 ce4Var = ce4.f4131j;
                                long j4 = j3;
                                int i12 = i4;
                                if (layoutDirection == ce4Var) {
                                    long jMo7154K0 = md2Var.mo7154K0();
                                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                                    long jM7889E = oa1VarMo194y0.m7889E();
                                    oa1VarMo194y0.m7923v().mo9341i();
                                    try {
                                        ((ct7) oa1VarMo194y0.f25076j).m2128u(jMo7154K0, -1.0f, 1.0f);
                                        ka5.m6140n(md2Var, i12, j4, fMin, f2);
                                    } finally {
                                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                                    }
                                } else {
                                    ka5.m6140n(md2Var, i12, j4, fMin, f2);
                                }
                                return dc9.f5870a;
                            }
                        };
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        j3 = j;
                    }
                    y73Var2 = (y73) objM6051Q;
                    i5 &= -3670017;
                } else {
                    i11 = 57344;
                    j3 = j;
                }
                i6 = i4;
            } else {
                k93Var.m6056W();
                if ((i3 & 64) != 0) {
                    i5 &= -3670017;
                }
                i6 = i4;
                i11 = 57344;
                j3 = j;
            }
            k93Var.m6091q();
            boolean z3 = (i5 & 14) == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z3 || objM6051Q2 == obj) {
                objM6051Q2 = new e97(w73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            final w73 w73Var2 = (w73) objM6051Q2;
            ob5 ob5VarMo6714D = ob5Var.mo6714D(AbstractC0119d3.f5412b);
            boolean zM6070f = k93Var.m6070f(w73Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj) {
                objM6051Q3 = new C0790v9(w73Var2, (byte) 17);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM7971o = ob8.m7971o(e38.m2744b(ob5VarMo6714D, true, (y73) objM6051Q3), 240.0f, 4.0f);
            boolean zM6070f2 = ((i5 & i11) == 16384) | k93Var.m6070f(w73Var2);
            if ((((3670016 & i5) ^ 1572864) <= 1048576 || !k93Var.m6070f(y73Var2)) && (i5 & 1572864) != 1048576) {
                z = false;
            }
            boolean z4 = zM6070f2 | z;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z4 || objM6051Q4 == obj) {
                y73Var3 = y73Var2;
                final long j4 = j3;
                objM6051Q4 = new y73() { // from class: fa7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        md2 md2Var = (md2) obj2;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        boolean z5 = i6;
                        float fMo858e0 = f;
                        if (z5 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                            fMo858e0 += md2Var.mo858e0(fIntBitsToFloat);
                        }
                        float fMo858e1 = fMo858e0 / md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)));
                        float fFloatValue = ((Number) w73Var2.mo240b()).floatValue();
                        float fMin = Math.min(fFloatValue, fMo858e1) + fFloatValue;
                        if (fMin <= 1.0f) {
                            la7.m6679e(md2Var, fMin, 1.0f, j2, fIntBitsToFloat, z5 ? 1 : 0);
                        }
                        la7.m6679e(md2Var, 0.0f, fFloatValue, j4, fIntBitsToFloat, z5 ? 1 : 0);
                        y73Var3.mo37c(md2Var);
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(objM6051Q4);
            } else {
                y73Var3 = y73Var2;
            }
            z14.m12803a(ob5VarM7971o, (y73) objM6051Q4, k93Var, 0);
            i4 = i6;
            y73Var2 = y73Var3;
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ga7
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    w73 w73Var3 = w73Var;
                    ob5 ob5Var2 = ob5Var;
                    long j5 = j;
                    long j6 = j2;
                    boolean z5 = i4;
                    float f2 = f;
                    y73 y73Var4 = y73Var2;
                    la7.m6676b(w73Var3, ob5Var2, j5, j6, z5 ? 1 : 0, f2, y73Var4, (k93) obj2, iM4828F, i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0169 A[PHI: r6
  0x0169: PHI (r6v9 long) = (r6v5 long), (r6v10 long) binds: [B:36:0x0167, B:32:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0184  */
    /* JADX INFO: renamed from: c */
    public static final void m6677c(final ob5 ob5Var, final long j, final long j2, int i, float f, k93 k93Var, final int i2) {
        int i3;
        k93 k93Var2;
        final int i4;
        final float f2;
        int i5;
        final float f3;
        long j3;
        boolean z;
        boolean zM6070f;
        Object objM6051Q;
        final int i6;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        k93Var.m6067d0(567589233);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var.m6070f(ob5Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6068e(j) ? 32 : 16;
        }
        int i7 = i3 | 27648;
        if (k93Var.m6053T(i7 & 1, (i7 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i2 & 1) == 0 || k93Var.m6036B()) {
                i5 = 1;
                f3 = 4.0f;
            } else {
                k93Var.m6056W();
                i5 = i;
                f3 = f;
            }
            k93Var.m6091q();
            cy3 cy3VarM5787J = jo7.m5787J(null, k93Var, 1);
            x74 x74Var = new x74();
            x74Var.f39872a = 1750;
            w74 w74VarM11912a = x74Var.m11912a(fValueOf2, 0);
            ot1 ot1Var = f19468a;
            w74VarM11912a.f38329b = ot1Var;
            x74Var.m11912a(fValueOf, 1000);
            final by3 by3VarM5806m = jo7.m5806m(cy3VarM5787J, 0.0f, 1.0f, x11.m11767B(new y74(x74Var), null, 0L, 6), null, k93Var, 4536, 8);
            x74 x74Var2 = new x74();
            x74Var2.f39872a = 1750;
            x74Var2.m11912a(fValueOf2, 250).f38329b = ot1Var;
            x74Var2.m11912a(fValueOf, 1250);
            final by3 by3VarM5806m2 = jo7.m5806m(cy3VarM5787J, 0.0f, 1.0f, x11.m11767B(new y74(x74Var2), null, 0L, 6), null, k93Var, 4536, 8);
            x74 x74Var3 = new x74();
            x74Var3.f39872a = 1750;
            x74Var3.m11912a(fValueOf2, 650).f38329b = ot1Var;
            x74Var3.m11912a(fValueOf, 1500);
            final by3 by3VarM5806m3 = jo7.m5806m(cy3VarM5787J, 0.0f, 1.0f, x11.m11767B(new y74(x74Var3), null, 0L, 6), null, k93Var, 4536, 8);
            x74 x74Var4 = new x74();
            x74Var4.f39872a = 1750;
            x74Var4.m11912a(fValueOf2, 900).f38329b = ot1Var;
            x74Var4.m11912a(fValueOf, 1750);
            final by3 by3VarM5806m4 = jo7.m5806m(cy3VarM5787J, 0.0f, 1.0f, x11.m11767B(new y74(x74Var4), null, 0L, 6), null, k93Var, 4536, 8);
            k93Var2 = k93Var;
            ob5 ob5VarM7971o = ob8.m7971o(e38.m2744b(ob5Var.mo6714D(AbstractC0119d3.f5412b), true, new oa7((byte) 0)), 240.0f, 4.0f);
            boolean zM6070f2 = k93Var2.m6070f(by3VarM5806m) | k93Var2.m6070f(by3VarM5806m2);
            if (((i7 & 112) ^ 48) > 32) {
                j3 = j;
                if (k93Var2.m6068e(j3)) {
                    z = true;
                }
                zM6070f = zM6070f2 | z | k93Var2.m6070f(by3VarM5806m3) | k93Var2.m6070f(by3VarM5806m4);
                objM6051Q = k93Var2.m6051Q();
                if (!zM6070f || objM6051Q == ti1.f33974a) {
                    i6 = i5;
                    final long j4 = j3;
                    y73 y73Var = new y73() { // from class: ha7
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            long j5;
                            md2 md2Var = (md2) obj;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                            boolean z2 = i6;
                            float fMo858e0 = f3;
                            if (z2 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                                fMo858e0 += md2Var.mo858e0(fIntBitsToFloat);
                            }
                            float fMo858e1 = fMo858e0 / md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)));
                            by3 by3Var = by3VarM5806m;
                            ky5 ky5Var = by3Var.f3435k;
                            ky5 ky5Var2 = by3Var.f3435k;
                            float fFloatValue = ((Number) ky5Var.getValue()).floatValue();
                            float f4 = 1.0f - fMo858e1;
                            long j6 = j2;
                            if (fFloatValue < f4) {
                                la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue() > 0.0f ? ((Number) ky5Var2.getValue()).floatValue() + fMo858e1 : 0.0f, 1.0f, j6, fIntBitsToFloat, z2 ? 1 : 0);
                            }
                            long j7 = j6;
                            float fFloatValue2 = ((Number) ky5Var2.getValue()).floatValue();
                            by3 by3Var2 = by3VarM5806m2;
                            ky5 ky5Var3 = by3Var2.f3435k;
                            ky5 ky5Var4 = by3Var2.f3435k;
                            float fFloatValue3 = fFloatValue2 - ((Number) ky5Var3.getValue()).floatValue();
                            long j8 = j4;
                            if (fFloatValue3 > 0.0f) {
                                la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue(), ((Number) ky5Var4.getValue()).floatValue(), j8, fIntBitsToFloat, z2 ? 1 : 0);
                                j5 = j8;
                            } else {
                                j5 = j8;
                            }
                            float fFloatValue4 = ((Number) ky5Var4.getValue()).floatValue();
                            by3 by3Var3 = by3VarM5806m3;
                            if (fFloatValue4 > fMo858e1) {
                                la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue() > 0.0f ? ((Number) by3Var3.f3435k.getValue()).floatValue() + fMo858e1 : 0.0f, ((Number) ky5Var4.getValue()).floatValue() < 1.0f ? ((Number) ky5Var4.getValue()).floatValue() - fMo858e1 : 1.0f, j7, fIntBitsToFloat, z2 ? 1 : 0);
                                j7 = j7;
                            }
                            float fFloatValue5 = ((Number) by3Var3.f3435k.getValue()).floatValue();
                            by3 by3Var4 = by3VarM5806m4;
                            ky5 ky5Var5 = by3Var4.f3435k;
                            ky5 ky5Var6 = by3Var4.f3435k;
                            if (fFloatValue5 - ((Number) ky5Var5.getValue()).floatValue() > 0.0f) {
                                la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue(), ((Number) ky5Var6.getValue()).floatValue(), j5, fIntBitsToFloat, z2 ? 1 : 0);
                                md2Var = md2Var;
                                fIntBitsToFloat = fIntBitsToFloat;
                            }
                            if (((Number) ky5Var6.getValue()).floatValue() > fMo858e1) {
                                la7.m6679e(md2Var, 0.0f, ((Number) ky5Var6.getValue()).floatValue() < 1.0f ? ((Number) ky5Var6.getValue()).floatValue() - fMo858e1 : 1.0f, j7, fIntBitsToFloat, z2 ? 1 : 0);
                            }
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(y73Var);
                    objM6051Q = y73Var;
                } else {
                    i6 = i5;
                }
                z14.m12803a(ob5VarM7971o, (y73) objM6051Q, k93Var2, 0);
                i4 = i6;
                f2 = f3;
            } else {
                j3 = j;
            }
            if ((i7 & 48) == 32) {
                z = true;
            } else {
                z = false;
            }
            zM6070f = zM6070f2 | z | k93Var2.m6070f(by3VarM5806m3) | k93Var2.m6070f(by3VarM5806m4);
            objM6051Q = k93Var2.m6051Q();
            if (zM6070f) {
                i6 = i5;
                final long j5 = j3;
                y73 y73Var2 = new y73() { // from class: ha7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        long j6;
                        md2 md2Var = (md2) obj;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        boolean z2 = i6;
                        float fMo858e0 = f3;
                        if (z2 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                            fMo858e0 += md2Var.mo858e0(fIntBitsToFloat);
                        }
                        float fMo858e1 = fMo858e0 / md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)));
                        by3 by3Var = by3VarM5806m;
                        ky5 ky5Var = by3Var.f3435k;
                        ky5 ky5Var2 = by3Var.f3435k;
                        float fFloatValue = ((Number) ky5Var.getValue()).floatValue();
                        float f4 = 1.0f - fMo858e1;
                        long j7 = j2;
                        if (fFloatValue < f4) {
                            la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue() > 0.0f ? ((Number) ky5Var2.getValue()).floatValue() + fMo858e1 : 0.0f, 1.0f, j7, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        long j8 = j7;
                        float fFloatValue2 = ((Number) ky5Var2.getValue()).floatValue();
                        by3 by3Var2 = by3VarM5806m2;
                        ky5 ky5Var3 = by3Var2.f3435k;
                        ky5 ky5Var4 = by3Var2.f3435k;
                        float fFloatValue3 = fFloatValue2 - ((Number) ky5Var3.getValue()).floatValue();
                        long j9 = j5;
                        if (fFloatValue3 > 0.0f) {
                            la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue(), ((Number) ky5Var4.getValue()).floatValue(), j9, fIntBitsToFloat, z2 ? 1 : 0);
                            j6 = j9;
                        } else {
                            j6 = j9;
                        }
                        float fFloatValue4 = ((Number) ky5Var4.getValue()).floatValue();
                        by3 by3Var3 = by3VarM5806m3;
                        if (fFloatValue4 > fMo858e1) {
                            la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue() > 0.0f ? ((Number) by3Var3.f3435k.getValue()).floatValue() + fMo858e1 : 0.0f, ((Number) ky5Var4.getValue()).floatValue() < 1.0f ? ((Number) ky5Var4.getValue()).floatValue() - fMo858e1 : 1.0f, j8, fIntBitsToFloat, z2 ? 1 : 0);
                            j8 = j8;
                        }
                        float fFloatValue5 = ((Number) by3Var3.f3435k.getValue()).floatValue();
                        by3 by3Var4 = by3VarM5806m4;
                        ky5 ky5Var5 = by3Var4.f3435k;
                        ky5 ky5Var6 = by3Var4.f3435k;
                        if (fFloatValue5 - ((Number) ky5Var5.getValue()).floatValue() > 0.0f) {
                            la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue(), ((Number) ky5Var6.getValue()).floatValue(), j6, fIntBitsToFloat, z2 ? 1 : 0);
                            md2Var = md2Var;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) ky5Var6.getValue()).floatValue() > fMo858e1) {
                            la7.m6679e(md2Var, 0.0f, ((Number) ky5Var6.getValue()).floatValue() < 1.0f ? ((Number) ky5Var6.getValue()).floatValue() - fMo858e1 : 1.0f, j8, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        return dc9.f5870a;
                    }
                };
                k93Var2.m6083l0(y73Var2);
                objM6051Q = y73Var2;
            } else {
                i6 = i5;
                final long j6 = j3;
                y73 y73Var3 = new y73() { // from class: ha7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        long j7;
                        md2 md2Var = (md2) obj;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        boolean z2 = i6;
                        float fMo858e0 = f3;
                        if (z2 && Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) <= Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) {
                            fMo858e0 += md2Var.mo858e0(fIntBitsToFloat);
                        }
                        float fMo858e1 = fMo858e0 / md2Var.mo858e0(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)));
                        by3 by3Var = by3VarM5806m;
                        ky5 ky5Var = by3Var.f3435k;
                        ky5 ky5Var2 = by3Var.f3435k;
                        float fFloatValue = ((Number) ky5Var.getValue()).floatValue();
                        float f4 = 1.0f - fMo858e1;
                        long j8 = j2;
                        if (fFloatValue < f4) {
                            la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue() > 0.0f ? ((Number) ky5Var2.getValue()).floatValue() + fMo858e1 : 0.0f, 1.0f, j8, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        long j9 = j8;
                        float fFloatValue2 = ((Number) ky5Var2.getValue()).floatValue();
                        by3 by3Var2 = by3VarM5806m2;
                        ky5 ky5Var3 = by3Var2.f3435k;
                        ky5 ky5Var4 = by3Var2.f3435k;
                        float fFloatValue3 = fFloatValue2 - ((Number) ky5Var3.getValue()).floatValue();
                        long j10 = j6;
                        if (fFloatValue3 > 0.0f) {
                            la7.m6679e(md2Var, ((Number) ky5Var2.getValue()).floatValue(), ((Number) ky5Var4.getValue()).floatValue(), j10, fIntBitsToFloat, z2 ? 1 : 0);
                            j7 = j10;
                        } else {
                            j7 = j10;
                        }
                        float fFloatValue4 = ((Number) ky5Var4.getValue()).floatValue();
                        by3 by3Var3 = by3VarM5806m3;
                        if (fFloatValue4 > fMo858e1) {
                            la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue() > 0.0f ? ((Number) by3Var3.f3435k.getValue()).floatValue() + fMo858e1 : 0.0f, ((Number) ky5Var4.getValue()).floatValue() < 1.0f ? ((Number) ky5Var4.getValue()).floatValue() - fMo858e1 : 1.0f, j9, fIntBitsToFloat, z2 ? 1 : 0);
                            j9 = j9;
                        }
                        float fFloatValue5 = ((Number) by3Var3.f3435k.getValue()).floatValue();
                        by3 by3Var4 = by3VarM5806m4;
                        ky5 ky5Var5 = by3Var4.f3435k;
                        ky5 ky5Var6 = by3Var4.f3435k;
                        if (fFloatValue5 - ((Number) ky5Var5.getValue()).floatValue() > 0.0f) {
                            la7.m6679e(md2Var, ((Number) by3Var3.f3435k.getValue()).floatValue(), ((Number) ky5Var6.getValue()).floatValue(), j7, fIntBitsToFloat, z2 ? 1 : 0);
                            md2Var = md2Var;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) ky5Var6.getValue()).floatValue() > fMo858e1) {
                            la7.m6679e(md2Var, 0.0f, ((Number) ky5Var6.getValue()).floatValue() < 1.0f ? ((Number) ky5Var6.getValue()).floatValue() - fMo858e1 : 1.0f, j9, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        return dc9.f5870a;
                    }
                };
                k93Var2.m6083l0(y73Var3);
                objM6051Q = y73Var3;
            }
            z14.m12803a(ob5VarM7971o, (y73) objM6051Q, k93Var2, 0);
            i4 = i6;
            f2 = f3;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            i4 = i;
            f2 = f;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ia7
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    ob5 ob5Var2 = ob5Var;
                    long j7 = j;
                    long j8 = j2;
                    boolean z2 = i4;
                    float f4 = f2;
                    la7.m6677c(ob5Var2, j7, j8, z2 ? 1 : 0, f4, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6678d(md2 md2Var, float f, float f2, long j, vl8 vl8Var) {
        float f3 = vl8Var.f37252a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - (2.0f * f3);
        md2.m7143Q(md2Var, j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, vl8Var, 832);
    }

    /* JADX INFO: renamed from: e */
    public static final void m6679e(md2 md2Var, float f, float f2, long j, float f3, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
        float f4 = fIntBitsToFloat2 / 2.0f;
        boolean z = md2Var.getLayoutDirection() == ce4.f4130i;
        float f5 = (z ? f : 1.0f - f2) * fIntBitsToFloat;
        float f6 = (z ? f2 : 1.0f - f) * fIntBitsToFloat;
        if (i == 0 || fIntBitsToFloat2 > fIntBitsToFloat) {
            md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, 0, 496);
            return;
        }
        float f7 = f3 / 2.0f;
        float f8 = fIntBitsToFloat - f7;
        if (f5 < f7) {
            f5 = f7;
        }
        if (f5 > f8) {
            f5 = f8;
        }
        if (f6 < f7) {
            f6 = f7;
        }
        if (f6 <= f8) {
            f8 = f6;
        }
        if (Math.abs(f2 - f) > 0.0f) {
            md2.m7139F0(md2Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, i, 480);
        }
    }
}
