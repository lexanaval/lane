package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qq6 {

    /* JADX INFO: renamed from: a */
    public static final long f29229a = jo7.m5801h(4294943394L);

    /* JADX INFO: renamed from: a */
    public static final void m8868a(final int i, final boolean z, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final ob5 ob5Var, final boolean z2, final boolean z3, final boolean z4, k93 k93Var, final int i2) {
        boolean z5;
        String strM2880a;
        boolean z6;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var2.m6067d0(-23334846);
        int i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 2048 : 1024) | (k93Var2.m6074h(w73Var2) ? 16384 : 8192) | (k93Var2.m6074h(w73Var3) ? 131072 : 65536) | (k93Var2.m6070f(ob5Var) ? 1048576 : 524288) | (k93Var2.m6072g(z2) ? 8388608 : 4194304) | (k93Var2.m6072g(z3) ? 67108864 : 33554432) | 805306368;
        int i4 = k93Var2.m6072g(z4) ? 4 : 2;
        if (k93Var2.m6053T(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            boolean z7 = (!z2 || z3 || z4) ? false : true;
            boolean z8 = z7 && i > 0;
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new lk6((byte) 25);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5Var, false, (y73) objM6051Q);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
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
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pr3 pr3VarM5817x = jo7.m5817x();
            if (z) {
                k93Var2.m6065c0(-813735668);
                z5 = false;
                strM2880a = ec4.m2880a((dl8) oj8.f25641a0.getValue(), new Object[0], k93Var2);
            } else {
                z5 = false;
                k93Var2.m6065c0(-813734002);
                strM2880a = ec4.m2880a((dl8) ok8.f25792m0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(z5);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 52.0f);
            long jM5801h = z ? bc1.f2451e : jo7.m5801h(4289769648L);
            long jM5801h2 = jo7.m5801h(4279703319L);
            Boolean boolValueOf = Boolean.valueOf(z);
            byte b = nb3.f23497d;
            String str = strM2880a;
            int i5 = i3 >> 6;
            boolean z9 = z8;
            m8869b(null, pr3VarM5817x, str, w73Var, z7, ob5VarM7970n, z3, boolValueOf, jM5801h, jM5801h2, k93Var, b | 805502982 | (i3 & 7168) | (i5 & 3670016) | ((i3 << 18) & 29360128), 0);
            k93Var2 = k93Var;
            e72.m2809c(null, ot7.m8136b(28.0f), ob8.m7964h(new if4(1.0f, true), 52.0f), null, jo7.m5801h(4279703319L), e72.m2831y(-704016348, new C0658rp((byte) 3, w73Var2, z9), k93Var2), k93Var2, b | 221190, 8);
            if (w73Var3 != null) {
                k93Var2.m6065c0(546338632);
                z6 = true;
                m8869b(null, e72.m2820n(), ec4.m2880a((dl8) ok8.f25793n.getValue(), new Object[0], k93Var2), w73Var3, z9, ob8.m7970n(lb5Var, 52.0f), z4, null, f29229a, jo7.m5801h(4280948760L), k93Var, b | 906166278 | (i5 & 7168) | ((i4 << 18) & 3670016), 128);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                z6 = true;
                k93Var2.m6065c0(546836740);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z6);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(i, z, w73Var, w73Var2, w73Var3, ob5Var, z2, z3, z4, i2) { // from class: oq6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f26076i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f26077j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f26078k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f26079l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f26080m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ ob5 f26081n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ boolean f26082o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ boolean f26083p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ boolean f26084q;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(385);
                    qq6.m8868a(this.f26076i, this.f26077j, this.f26078k, this.f26079l, this.f26080m, this.f26081n, this.f26082o, this.f26083p, this.f26084q, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0119  */
    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:104:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0128  */
    /* JADX WARN: Code duplicated, block: B:107:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0131  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x017b  */
    /* JADX WARN: Code duplicated, block: B:115:0x018a  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb A[PHI: r17
  0x00fb: PHI (r17v5 int) = (r17v4 int), (r17v11 int), (r17v12 int) binds: [B:85:0x00e8, B:91:0x00f9, B:90:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117 A[DONT_INVERT] */
    /* JADX INFO: renamed from: b */
    public static final void m8869b(final nb3 nb3Var, final pr3 pr3Var, final String str, final w73 w73Var, final boolean z, final ob5 ob5Var, boolean z2, Boolean bool, long j, long j2, k93 k93Var, final int i, final int i2) {
        int i3;
        pr3 pr3Var2;
        String str2;
        ob5 ob5Var2;
        boolean z3;
        int i4;
        Boolean bool2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        final boolean z5;
        final Boolean bool3;
        final long j3;
        final long j4;
        hj7 hj7VarM6095u;
        final boolean z6;
        final Boolean bool4;
        final long j5;
        long jM1005c;
        k93Var.m6067d0(1534163806);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            pr3Var2 = pr3Var;
            i3 |= k93Var.m6070f(pr3Var2) ? 32 : 16;
        } else {
            pr3Var2 = pr3Var;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i3 |= k93Var.m6070f(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            ob5Var2 = ob5Var;
            i3 |= k93Var.m6070f(ob5Var2) ? 131072 : 65536;
        } else {
            ob5Var2 = ob5Var;
        }
        int i12 = i2 & 64;
        if (i12 == 0) {
            if ((1572864 & i) == 0) {
                z3 = z2;
                i3 |= k93Var.m6072g(z3) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    bool2 = bool;
                    if (k93Var.m6070f(bool2)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 256;
                if (i6 != 0) {
                    if ((i & 100663296) == 0) {
                        int i13 = i3;
                        if (k93Var.m6068e(j)) {
                            i7 = 67108864;
                        } else {
                            i7 = 33554432;
                        }
                        i8 = i13 | i7;
                    }
                    i9 = i2 & 512;
                    i10 = 805306368;
                    if (i9 != 0) {
                        i8 |= i10;
                    } else if ((i & 805306368) == 0) {
                        if (k93Var.m6068e(j2)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i8 |= i10;
                    }
                    i11 = i8;
                    if ((i11 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (k93Var.m6053T(i11 & 1, z4)) {
                        if (i12 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i4 != 0) {
                            bool4 = null;
                        } else {
                            bool4 = bool2;
                        }
                        if (i6 != 0) {
                            j5 = bc1.f2451e;
                        } else {
                            j5 = j;
                        }
                        if (i9 != 0) {
                            jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                        } else {
                            jM1005c = j2;
                        }
                        final pr3 pr3Var3 = pr3Var2;
                        final String str3 = str2;
                        e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final Object mo25g(Object obj, Object obj2, Object obj3) {
                                tz0 tz0Var = (tz0) obj;
                                k93 k93Var2 = (k93) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                tz0Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                                }
                                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    boolean z7 = z;
                                    boolean z8 = z6;
                                    boolean z9 = z7 && !z8;
                                    ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                                    String str4 = str3;
                                    boolean zM6070f = k93Var2.m6070f(str4);
                                    Boolean bool5 = bool4;
                                    boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                                    Object objM6051Q = k93Var2.m6051Q();
                                    if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                        objM6051Q = new C0753u9((Object) str4, (Object) bool5, z8, (byte) 11);
                                        k93Var2.m6083l0(objM6051Q);
                                    }
                                    z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var3), k93Var2), k93Var2, 1572864, 56);
                                } else {
                                    k93Var2.m6056W();
                                }
                                return dc9.f5870a;
                            }
                        }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                        j4 = jM1005c;
                        z5 = z6;
                        bool3 = bool4;
                        j3 = j5;
                    } else {
                        k93Var.m6056W();
                        z5 = z3;
                        bool3 = bool2;
                        j3 = j;
                        j4 = j2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: kq6
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i | 1);
                                qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i3 |= 100663296;
                i8 = i3;
                i9 = i2 & 512;
                i10 = 805306368;
                if (i9 != 0) {
                    i8 |= i10;
                } else if ((i & 805306368) == 0) {
                    if (k93Var.m6068e(j2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var.m6053T(i11 & 1, z4)) {
                    if (i12 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i4 != 0) {
                        bool4 = null;
                    } else {
                        bool4 = bool2;
                    }
                    if (i6 != 0) {
                        j5 = bc1.f2451e;
                    } else {
                        j5 = j;
                    }
                    if (i9 != 0) {
                        jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                    } else {
                        jM1005c = j2;
                    }
                    final pr3 pr3Var4 = pr3Var2;
                    final String str4 = str2;
                    e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            tz0 tz0Var = (tz0) obj;
                            k93 k93Var2 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            tz0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                            }
                            if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean z7 = z;
                                boolean z8 = z6;
                                boolean z9 = z7 && !z8;
                                ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                                String str5 = str4;
                                boolean zM6070f = k93Var2.m6070f(str5);
                                Boolean bool5 = bool4;
                                boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                                Object objM6051Q = k93Var2.m6051Q();
                                if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                    objM6051Q = new C0753u9((Object) str5, (Object) bool5, z8, (byte) 11);
                                    k93Var2.m6083l0(objM6051Q);
                                }
                                z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var4), k93Var2), k93Var2, 1572864, 56);
                            } else {
                                k93Var2.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                    j4 = jM1005c;
                    z5 = z6;
                    bool3 = bool4;
                    j3 = j5;
                } else {
                    k93Var.m6056W();
                    z5 = z3;
                    bool3 = bool2;
                    j3 = j;
                    j4 = j2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: kq6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            bool2 = bool;
            i6 = i2 & 256;
            if (i6 != 0) {
                if ((i & 100663296) == 0) {
                    int i14 = i3;
                    if (k93Var.m6068e(j)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                    i8 = i14 | i7;
                }
                i9 = i2 & 512;
                i10 = 805306368;
                if (i9 != 0) {
                    i8 |= i10;
                } else if ((i & 805306368) == 0) {
                    if (k93Var.m6068e(j2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var.m6053T(i11 & 1, z4)) {
                    if (i12 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i4 != 0) {
                        bool4 = null;
                    } else {
                        bool4 = bool2;
                    }
                    if (i6 != 0) {
                        j5 = bc1.f2451e;
                    } else {
                        j5 = j;
                    }
                    if (i9 != 0) {
                        jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                    } else {
                        jM1005c = j2;
                    }
                    final pr3 pr3Var5 = pr3Var2;
                    final String str5 = str2;
                    e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            tz0 tz0Var = (tz0) obj;
                            k93 k93Var2 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            tz0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                            }
                            if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean z7 = z;
                                boolean z8 = z6;
                                boolean z9 = z7 && !z8;
                                ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                                String str6 = str5;
                                boolean zM6070f = k93Var2.m6070f(str6);
                                Boolean bool5 = bool4;
                                boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                                Object objM6051Q = k93Var2.m6051Q();
                                if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                    objM6051Q = new C0753u9((Object) str6, (Object) bool5, z8, (byte) 11);
                                    k93Var2.m6083l0(objM6051Q);
                                }
                                z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var5), k93Var2), k93Var2, 1572864, 56);
                            } else {
                                k93Var2.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                    j4 = jM1005c;
                    z5 = z6;
                    bool3 = bool4;
                    j3 = j5;
                } else {
                    k93Var.m6056W();
                    z5 = z3;
                    bool3 = bool2;
                    j3 = j;
                    j4 = j2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: kq6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 100663296;
            i8 = i3;
            i9 = i2 & 512;
            i10 = 805306368;
            if (i9 != 0) {
                i8 |= i10;
            } else if ((i & 805306368) == 0) {
                if (k93Var.m6068e(j2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i8 |= i10;
            }
            i11 = i8;
            if ((i11 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var.m6053T(i11 & 1, z4)) {
                if (i12 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    bool4 = null;
                } else {
                    bool4 = bool2;
                }
                if (i6 != 0) {
                    j5 = bc1.f2451e;
                } else {
                    j5 = j;
                }
                if (i9 != 0) {
                    jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                } else {
                    jM1005c = j2;
                }
                final pr3 pr3Var6 = pr3Var2;
                final String str6 = str2;
                e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj, Object obj2, Object obj3) {
                        tz0 tz0Var = (tz0) obj;
                        k93 k93Var2 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        tz0Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                        }
                        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean z7 = z;
                            boolean z8 = z6;
                            boolean z9 = z7 && !z8;
                            ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                            String str7 = str6;
                            boolean zM6070f = k93Var2.m6070f(str7);
                            Boolean bool5 = bool4;
                            boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                            Object objM6051Q = k93Var2.m6051Q();
                            if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                objM6051Q = new C0753u9((Object) str7, (Object) bool5, z8, (byte) 11);
                                k93Var2.m6083l0(objM6051Q);
                            }
                            z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var6), k93Var2), k93Var2, 1572864, 56);
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                j4 = jM1005c;
                z5 = z6;
                bool3 = bool4;
                j3 = j5;
            } else {
                k93Var.m6056W();
                z5 = z3;
                bool3 = bool2;
                j3 = j;
                j4 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: kq6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z3 = z2;
        i4 = i2 & 128;
        if (i4 != 0) {
            if ((12582912 & i) == 0) {
                bool2 = bool;
                if (k93Var.m6070f(bool2)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            i6 = i2 & 256;
            if (i6 != 0) {
                if ((i & 100663296) == 0) {
                    int i15 = i3;
                    if (k93Var.m6068e(j)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                    i8 = i15 | i7;
                }
                i9 = i2 & 512;
                i10 = 805306368;
                if (i9 != 0) {
                    i8 |= i10;
                } else if ((i & 805306368) == 0) {
                    if (k93Var.m6068e(j2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var.m6053T(i11 & 1, z4)) {
                    if (i12 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i4 != 0) {
                        bool4 = null;
                    } else {
                        bool4 = bool2;
                    }
                    if (i6 != 0) {
                        j5 = bc1.f2451e;
                    } else {
                        j5 = j;
                    }
                    if (i9 != 0) {
                        jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                    } else {
                        jM1005c = j2;
                    }
                    final pr3 pr3Var7 = pr3Var2;
                    final String str7 = str2;
                    e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            tz0 tz0Var = (tz0) obj;
                            k93 k93Var2 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            tz0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                            }
                            if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean z7 = z;
                                boolean z8 = z6;
                                boolean z9 = z7 && !z8;
                                ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                                String str8 = str7;
                                boolean zM6070f = k93Var2.m6070f(str8);
                                Boolean bool5 = bool4;
                                boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                                Object objM6051Q = k93Var2.m6051Q();
                                if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                    objM6051Q = new C0753u9((Object) str8, (Object) bool5, z8, (byte) 11);
                                    k93Var2.m6083l0(objM6051Q);
                                }
                                z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var7), k93Var2), k93Var2, 1572864, 56);
                            } else {
                                k93Var2.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                    j4 = jM1005c;
                    z5 = z6;
                    bool3 = bool4;
                    j3 = j5;
                } else {
                    k93Var.m6056W();
                    z5 = z3;
                    bool3 = bool2;
                    j3 = j;
                    j4 = j2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: kq6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 100663296;
            i8 = i3;
            i9 = i2 & 512;
            i10 = 805306368;
            if (i9 != 0) {
                i8 |= i10;
            } else if ((i & 805306368) == 0) {
                if (k93Var.m6068e(j2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i8 |= i10;
            }
            i11 = i8;
            if ((i11 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var.m6053T(i11 & 1, z4)) {
                if (i12 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    bool4 = null;
                } else {
                    bool4 = bool2;
                }
                if (i6 != 0) {
                    j5 = bc1.f2451e;
                } else {
                    j5 = j;
                }
                if (i9 != 0) {
                    jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                } else {
                    jM1005c = j2;
                }
                final pr3 pr3Var8 = pr3Var2;
                final String str8 = str2;
                e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj, Object obj2, Object obj3) {
                        tz0 tz0Var = (tz0) obj;
                        k93 k93Var2 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        tz0Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                        }
                        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean z7 = z;
                            boolean z8 = z6;
                            boolean z9 = z7 && !z8;
                            ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                            String str9 = str8;
                            boolean zM6070f = k93Var2.m6070f(str9);
                            Boolean bool5 = bool4;
                            boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                            Object objM6051Q = k93Var2.m6051Q();
                            if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                objM6051Q = new C0753u9((Object) str9, (Object) bool5, z8, (byte) 11);
                                k93Var2.m6083l0(objM6051Q);
                            }
                            z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var8), k93Var2), k93Var2, 1572864, 56);
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                j4 = jM1005c;
                z5 = z6;
                bool3 = bool4;
                j3 = j5;
            } else {
                k93Var.m6056W();
                z5 = z3;
                bool3 = bool2;
                j3 = j;
                j4 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: kq6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 12582912;
        bool2 = bool;
        i6 = i2 & 256;
        if (i6 != 0) {
            if ((i & 100663296) == 0) {
                int i16 = i3;
                if (k93Var.m6068e(j)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i8 = i16 | i7;
            }
            i9 = i2 & 512;
            i10 = 805306368;
            if (i9 != 0) {
                i8 |= i10;
            } else if ((i & 805306368) == 0) {
                if (k93Var.m6068e(j2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i8 |= i10;
            }
            i11 = i8;
            if ((i11 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var.m6053T(i11 & 1, z4)) {
                if (i12 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    bool4 = null;
                } else {
                    bool4 = bool2;
                }
                if (i6 != 0) {
                    j5 = bc1.f2451e;
                } else {
                    j5 = j;
                }
                if (i9 != 0) {
                    jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                } else {
                    jM1005c = j2;
                }
                final pr3 pr3Var9 = pr3Var2;
                final String str9 = str2;
                e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj, Object obj2, Object obj3) {
                        tz0 tz0Var = (tz0) obj;
                        k93 k93Var2 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        tz0Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                        }
                        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean z7 = z;
                            boolean z8 = z6;
                            boolean z9 = z7 && !z8;
                            ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                            String str10 = str9;
                            boolean zM6070f = k93Var2.m6070f(str10);
                            Boolean bool5 = bool4;
                            boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                            Object objM6051Q = k93Var2.m6051Q();
                            if (zM6070f2 || objM6051Q == ti1.f33974a) {
                                objM6051Q = new C0753u9((Object) str10, (Object) bool5, z8, (byte) 11);
                                k93Var2.m6083l0(objM6051Q);
                            }
                            z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var9), k93Var2), k93Var2, 1572864, 56);
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
                j4 = jM1005c;
                z5 = z6;
                bool3 = bool4;
                j3 = j5;
            } else {
                k93Var.m6056W();
                z5 = z3;
                bool3 = bool2;
                j3 = j;
                j4 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: kq6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 100663296;
        i8 = i3;
        i9 = i2 & 512;
        i10 = 805306368;
        if (i9 != 0) {
            i8 |= i10;
        } else if ((i & 805306368) == 0) {
            if (k93Var.m6068e(j2)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i8 |= i10;
        }
        i11 = i8;
        if ((i11 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (k93Var.m6053T(i11 & 1, z4)) {
            if (i12 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i4 != 0) {
                bool4 = null;
            } else {
                bool4 = bool2;
            }
            if (i6 != 0) {
                j5 = bc1.f2451e;
            } else {
                j5 = j;
            }
            if (i9 != 0) {
                jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
            } else {
                jM1005c = j2;
            }
            final pr3 pr3Var10 = pr3Var2;
            final String str10 = str2;
            e72.m2809c(nb3Var, ot7.f26218a, ob5Var2, null, jM1005c, e72.m2831y(396744228, new n83() { // from class: pq6
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    tz0 tz0Var = (tz0) obj;
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    tz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var2.m6070f(tz0Var) ? 4 : 2;
                    }
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z7 = z;
                        boolean z8 = z6;
                        boolean z9 = z7 && !z8;
                        ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5.f19503i);
                        String str11 = str10;
                        boolean zM6070f = k93Var2.m6070f(str11);
                        Boolean bool5 = bool4;
                        boolean zM6070f2 = zM6070f | k93Var2.m6070f(bool5) | k93Var2.m6072g(z8);
                        Object objM6051Q = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0753u9((Object) str11, (Object) bool5, z8, (byte) 11);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        z14.m12806d(w73Var, e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q), z9, null, null, e72.m2831y(1383669442, new mq6(j5, z7, z8, pr3Var10), k93Var2), k93Var2, 1572864, 56);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, nb3.f23497d | 196608 | (i11 & 14) | ((i11 >> 9) & 896) | ((i11 >> 15) & 57344), 8);
            j4 = jM1005c;
            z5 = z6;
            bool3 = bool4;
            j3 = j5;
        } else {
            k93Var.m6056W();
            z5 = z3;
            bool3 = bool2;
            j3 = j;
            j4 = j2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: kq6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    qq6.m8869b(nb3Var, pr3Var, str, w73Var, z, ob5Var, z5, bool3, j3, j4, (k93) obj, iM4828F, i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8870c(int i, final nb3 nb3Var, final w73 w73Var, final ob5 ob5Var, final boolean z, k93 k93Var, final int i2) {
        int i3;
        w73 w73Var2;
        boolean z2;
        final int i4 = i;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        k93Var2.m6067d0(-483905776);
        if ((i2 & 6) == 0) {
            i3 = (k93Var2.m6066d(i4) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? k93Var2.m6070f(nb3Var) : k93Var2.m6074h(nb3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            w73Var2 = w73Var;
            i3 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
        } else {
            w73Var2 = w73Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            z2 = z;
            i3 |= k93Var2.m6072g(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new lk6((byte) 23);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5Var, false, (y73) objM6051Q);
            cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var2, 54);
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
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pr3 pr3VarM9058J = r00.m9058J();
            String strM2880a = ec4.m2880a((dl8) xj8.f40476o0.getValue(), new Object[0], k93Var2);
            lb5 lb5Var = lb5.f19503i;
            int i5 = i3;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
            byte b = nb3.f23497d;
            int i6 = (i5 >> 3) & 14;
            m8869b(nb3Var, pr3VarM9058J, strM2880a, w73Var2, z2, ob5VarM7970n, false, null, 0L, 0L, k93Var, b | i6 | ((i5 << 3) & 7168) | (i5 & 57344), 960);
            k93Var2 = k93Var;
            i4 = i;
            e72.m2809c(nb3Var, ot7.m8136b(28.0f), ob8.m7964h(lb5Var, 46.0f), null, 0L, e72.m2831y(1066745198, new ur0(i4, (byte) 1), k93Var2), k93Var2, b | 196608 | i6, 24);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nq6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qq6.m8870c(i4, nb3Var, w73Var, ob5Var, z, (k93) obj, i15.m4828F(i2 | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8871d(final long j, k93 k93Var, final int i) {
        k93Var.m6067d0(-449171578);
        int i2 = (k93Var.m6068e(j) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 22.0f);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new lk6((byte) 24);
                k93Var.m6083l0(objM6051Q);
            }
            la7.m6675a(e38.m2743a(ob5VarM7970n, (y73) objM6051Q), j, 2.0f, 0L, 0, 0.0f, k93Var, ((i2 << 3) & 112) | 384, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(j, i) { // from class: lq6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ long f20240i;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    qq6.m8871d(this.f20240i, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }
}
