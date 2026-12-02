package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qj6 {

    /* JADX INFO: renamed from: a */
    public static final long f28896a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f28897b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final long f28898c = jo7.m5801h(4294921292L);

    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x0134  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m8727a(final String str, final w73 w73Var, final boolean z, final ob5 ob5Var, boolean z2, boolean z3, k93 k93Var, final int i, final int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        final boolean z7;
        final boolean z8;
        hj7 hj7VarM6095u;
        boolean z9;
        long j;
        long jM5801h;
        long j2;
        float f;
        k93Var.m6067d0(-1037456220);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                z4 = z2;
                i3 |= k93Var.m6072g(z4) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((i & 196608) == 0) {
                    z5 = z3;
                    if (k93Var.m6072g(z5)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (k93Var.m6053T(i3 & 1, z6)) {
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    }
                    mt7 mt7VarM8136b = ot7.m8136b(28.0f);
                    if (z5) {
                        jM5801h = bc1.f2451e;
                    } else {
                        if (z9) {
                            j = 4280948760L;
                        } else {
                            j = 4279703319L;
                        }
                        jM5801h = jo7.m5801h(j);
                    }
                    if (z5) {
                        j2 = bc1.f2448b;
                    } else if (z9) {
                        j2 = f28898c;
                    } else {
                        j2 = bc1.f2451e;
                    }
                    long j3 = j2;
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7966j(ob5Var, 56.0f, 0.0f, 2), mt7VarM8136b);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.35f;
                    }
                    qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(f, jM5801h), e65.f7205r), 0.5f, bc1.m1005c(z5 ? 0.0f : 0.12f, bc1.f2451e), mt7VarM8136b), z, null, null, e72.m2831y(-1168005190, new kj6(j3, str, z), k93Var), k93Var, ((i3 >> 3) & 14) | 196608 | (i3 & 896), 24);
                    z7 = z9;
                } else {
                    k93Var.m6056W();
                    z7 = z4;
                }
                z8 = z5;
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: lj6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            qj6.m8727a(str, w73Var, z, ob5Var, z7, z8, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 196608;
            z5 = z3;
            if ((74899 & i3) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (k93Var.m6053T(i3 & 1, z6)) {
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i4 != 0) {
                    z5 = false;
                }
                mt7 mt7VarM8136b2 = ot7.m8136b(28.0f);
                if (z5) {
                    jM5801h = bc1.f2451e;
                } else {
                    if (z9) {
                        j = 4280948760L;
                    } else {
                        j = 4279703319L;
                    }
                    jM5801h = jo7.m5801h(j);
                }
                if (z5) {
                    j2 = bc1.f2448b;
                } else if (z9) {
                    j2 = f28898c;
                } else {
                    j2 = bc1.f2451e;
                }
                long j4 = j2;
                ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7966j(ob5Var, 56.0f, 0.0f, 2), mt7VarM8136b2);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.35f;
                }
                qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(f, jM5801h), e65.f7205r), 0.5f, bc1.m1005c(z5 ? 0.0f : 0.12f, bc1.f2451e), mt7VarM8136b2), z, null, null, e72.m2831y(-1168005190, new kj6(j4, str, z), k93Var), k93Var, ((i3 >> 3) & 14) | 196608 | (i3 & 896), 24);
                z7 = z9;
            } else {
                k93Var.m6056W();
                z7 = z4;
            }
            z8 = z5;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: lj6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        qj6.m8727a(str, w73Var, z, ob5Var, z7, z8, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        z4 = z2;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((i & 196608) == 0) {
                z5 = z3;
                if (k93Var.m6072g(z5)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (k93Var.m6053T(i3 & 1, z6)) {
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i4 != 0) {
                    z5 = false;
                }
                mt7 mt7VarM8136b3 = ot7.m8136b(28.0f);
                if (z5) {
                    jM5801h = bc1.f2451e;
                } else {
                    if (z9) {
                        j = 4280948760L;
                    } else {
                        j = 4279703319L;
                    }
                    jM5801h = jo7.m5801h(j);
                }
                if (z5) {
                    j2 = bc1.f2448b;
                } else if (z9) {
                    j2 = f28898c;
                } else {
                    j2 = bc1.f2451e;
                }
                long j5 = j2;
                ob5 ob5VarM2814h3 = e72.m2814h(ob8.m7966j(ob5Var, 56.0f, 0.0f, 2), mt7VarM8136b3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.35f;
                }
                qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h3, bc1.m1005c(f, jM5801h), e65.f7205r), 0.5f, bc1.m1005c(z5 ? 0.0f : 0.12f, bc1.f2451e), mt7VarM8136b3), z, null, null, e72.m2831y(-1168005190, new kj6(j5, str, z), k93Var), k93Var, ((i3 >> 3) & 14) | 196608 | (i3 & 896), 24);
                z7 = z9;
            } else {
                k93Var.m6056W();
                z7 = z4;
            }
            z8 = z5;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: lj6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        qj6.m8727a(str, w73Var, z, ob5Var, z7, z8, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        z5 = z3;
        if ((74899 & i3) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (k93Var.m6053T(i3 & 1, z6)) {
            if (i6 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i4 != 0) {
                z5 = false;
            }
            mt7 mt7VarM8136b4 = ot7.m8136b(28.0f);
            if (z5) {
                jM5801h = bc1.f2451e;
            } else {
                if (z9) {
                    j = 4280948760L;
                } else {
                    j = 4279703319L;
                }
                jM5801h = jo7.m5801h(j);
            }
            if (z5) {
                j2 = bc1.f2448b;
            } else if (z9) {
                j2 = f28898c;
            } else {
                j2 = bc1.f2451e;
            }
            long j6 = j2;
            ob5 ob5VarM2814h4 = e72.m2814h(ob8.m7966j(ob5Var, 56.0f, 0.0f, 2), mt7VarM8136b4);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h4, bc1.m1005c(f, jM5801h), e65.f7205r), 0.5f, bc1.m1005c(z5 ? 0.0f : 0.12f, bc1.f2451e), mt7VarM8136b4), z, null, null, e72.m2831y(-1168005190, new kj6(j6, str, z), k93Var), k93Var, ((i3 >> 3) & 14) | 196608 | (i3 & 896), 24);
            z7 = z9;
        } else {
            k93Var.m6056W();
            z7 = z4;
        }
        z8 = z5;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: lj6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qj6.m8727a(str, w73Var, z, ob5Var, z7, z8, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX INFO: renamed from: b */
    public static final void m8728b(jk4 jk4Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        String strM2880a;
        k93Var.m6067d0(-1351022653);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(jk4Var) : k93Var.m6074h(jk4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM7966j = ob8.m7966j(ob5Var, 24.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7966j);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            String str = jk4Var != null ? jk4Var.f16352b : null;
            if (str == null) {
                str = "";
            }
            m8729c(4, 432, k93Var, ob8.m7970n(lb5.f19503i, 24.0f), str);
            if (jk4Var == null || (strM2880a = jk4Var.f16353c) == null) {
                if (z) {
                    k93Var.m6065c0(816977699);
                    strM2880a = ec4.m2880a((dl8) cj8.f4415C.getValue(), new Object[0], k93Var);
                } else {
                    if ((jk4Var != null ? jk4Var.f16365o : null) == lk4.f19990k) {
                        k93Var.m6065c0(816980746);
                        strM2880a = ec4.m2880a((dl8) bk8.f2822I0.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(816982310);
                        strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var);
                    }
                }
                k93Var.m6090p(false);
            } else {
                if (nl8.m7654p0(strM2880a)) {
                    strM2880a = null;
                }
                if (strM2880a == null) {
                    if (z) {
                        k93Var.m6065c0(816977699);
                        strM2880a = ec4.m2880a((dl8) cj8.f4415C.getValue(), new Object[0], k93Var);
                    } else {
                        if ((jk4Var != null ? jk4Var.f16365o : null) == lk4.f19990k) {
                            k93Var.m6065c0(816980746);
                            strM2880a = ec4.m2880a((dl8) bk8.f2822I0.getValue(), new Object[0], k93Var);
                        } else {
                            k93Var.m6065c0(816982310);
                            strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var);
                        }
                    }
                    k93Var.m6090p(false);
                }
            }
            pw8.m8565b(strM2880a, new if4(1.0f, false), f28897b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239464);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(jk4Var, ob5Var, z, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8729c(int i, int i2, k93 k93Var, ob5 ob5Var, String str) {
        boolean z;
        boolean z2;
        k93 k93Var2 = k93Var;
        String str2 = str;
        k93Var2.m6067d0(-1141471844);
        int i3 = i2 | (k93Var2.m6070f(str2) ? 4 : 2);
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(i)), jo7.m5801h(4280624421L), e65.f7205r);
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
            pr3 pr3VarM12763q = yy4.m12763q();
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3VarM12763q, null, ob8.m7970n(lb5Var, 16.0f), f28897b, k93Var2, 3504, 0);
            if (nl8.m7654p0(str2)) {
                k93Var2 = k93Var2;
                z = false;
                z2 = true;
                k93Var2.m6065c0(-621014964);
            } else {
                k93Var2.m6065c0(-1266961303);
                z2 = true;
                z = false;
                k93Var2 = k93Var;
                l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, (i3 & 14) | 12583344, 0, 8056);
                str2 = str;
            }
            k93Var2.m6090p(z);
            k93Var2.m6090p(z2);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0680sa(str2, ob5Var, i, i2);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38291. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d */
    public static final void m8730d(p000.uj6 r67, p000.y73 r68, p000.w73 r69, p000.w73 r70, p000.w73 r71, p000.w73 r72, p000.y73 r73, p000.ob5 r74, boolean r75, p000.k93 r76, int r77) {
        /*
            Method dump skipped, instruction units count: 3829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qj6.m8730d(uj6, y73, w73, w73, w73, w73, y73, ob5, boolean, k93, int):void");
    }

    /* JADX INFO: renamed from: e */
    public static final void m8731e(uj6 uj6Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1067129541);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(uj6Var) : k93Var.m6074h(uj6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i3 = i2;
        byte b = 18;
        boolean z = true;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            long j = uj6Var.f35791l;
            double dM7750i = j > 0 ? nv4.m7750i(uj6Var.f35790k / j, 0.0d, 1.0d) : 0.0d;
            float fM7751j = 0.0f;
            if (uj6Var.m10726b() > 0) {
                fM7751j = nv4.m7751j((float) ((((double) (uj6Var.f35787h + uj6Var.f35788i)) + dM7750i) / ((double) uj6Var.m10726b())), 0.0f, 1.0f);
            }
            float f = fM7751j;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(f, x11.m11780Q(200, 0, null, 6), "playlist-download-progress", k93Var, 3120, 20);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ob5Var, 1.0f), 44.0f);
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !k93Var.m6074h(uj6Var))) {
                z = false;
            }
            boolean zM6064c = z | k93Var.m6064c(f);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6064c || objM6051Q == obj) {
                objM6051Q = new ks1((Object) uj6Var, f, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7964h, false, (y73) objM6051Q);
            boolean zM6070f = k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new ip0(jg8VarM8873b, (byte) 20);
                k93Var.m6083l0(objM6051Q2);
            }
            qz0.m9034a(ld0.m6765r(ob5VarM2744b, (y73) objM6051Q2), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(uj6Var, ob5Var, i, b);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m8732f(final boolean z, final boolean z2, final w73 w73Var, ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        int i3;
        final ob5 ob5Var2;
        k93Var.m6067d0(1430673114);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6072g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            ob5 ob5Var3 = i4 != 0 ? lb5.f19503i : ob5Var;
            ob5 ob5VarM7970n = ob8.m7970n(ob5Var3, 52.0f);
            boolean z3 = (i3 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z3 || objM6051Q == ti1.f33974a) {
                objM6051Q = new h20((byte) 25, z);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q);
            mt7 mt7Var = ot7.f26218a;
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM2744b, mt7Var), jo7.m5801h(4279703319L), e65.f7205r), 0.5f, bc1.m1005c(0.12f, bc1.f2451e), mt7Var), z2, null, null, e72.m2831y(-503463184, new eb3((byte) 5, z), k93Var), k93Var, ((i3 >> 6) & 14) | 196608 | ((i3 << 3) & 896), 24);
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: jj6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qj6.m8732f(z, z2, w73Var, ob5Var2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m8733g(final uj6 uj6Var, final y73 y73Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final y73 y73Var2, k93 k93Var, final int i) {
        int i2;
        y73 y73Var3;
        w73 w73Var5;
        w73 w73Var6;
        w73 w73Var7;
        hj7 hj7VarM6095u;
        m83 m83Var;
        uj6Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        y73Var2.getClass();
        k93Var.m6067d0(639889212);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(uj6Var) : k93Var.m6074h(uj6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            y73Var3 = y73Var;
            i2 |= k93Var.m6074h(y73Var3) ? 32 : 16;
        } else {
            y73Var3 = y73Var;
        }
        if ((i & 384) == 0) {
            w73Var5 = w73Var;
            i2 |= k93Var.m6074h(w73Var5) ? 256 : 128;
        } else {
            w73Var5 = w73Var;
        }
        if ((i & 3072) == 0) {
            w73Var6 = w73Var2;
            i2 |= k93Var.m6074h(w73Var6) ? 2048 : 1024;
        } else {
            w73Var6 = w73Var2;
        }
        if ((i & 24576) == 0) {
            w73Var7 = w73Var3;
            i2 |= k93Var.m6074h(w73Var7) ? 16384 : 8192;
        } else {
            w73Var7 = w73Var3;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(y73Var2) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            if (uj6Var.f35780a) {
                c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
                bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
                boolean zM6070f = k93Var.m6070f(bz0VarM5341K) | ((458752 & i3) == 131072);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == ti1.f33974a) {
                    objM6051Q = new r20(bz0VarM5341K, w73Var4, (byte) 5);
                    k93Var.m6083l0(objM6051Q);
                }
                iz1.m5362i(w73Var4, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f28896a, bc1.f2451e, bc1.m1005c(0.45f, bc1.f2448b), null, new ff6((byte) 3), null, e72.m2831y(618513488, new oj6(uj6Var, y73Var, w73Var, w73Var2, w73Var3, (w73) objM6051Q, y73Var2, bz0VarM5341K, (byte) 0), k93Var), k93Var, ((i3 >> 15) & 14) | 905969664, 197040, 17528);
            } else {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                final y73 y73Var4 = y73Var3;
                final w73 w73Var8 = w73Var5;
                final w73 w73Var9 = w73Var6;
                final w73 w73Var10 = w73Var7;
                m83Var = new m83() { // from class: nj6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i4 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).intValue();
                                int iM4828F = i15.m4828F(i4 | 1);
                                qj6.m8733g(uj6Var, y73Var4, w73Var8, w73Var9, w73Var10, w73Var4, y73Var2, (k93) obj, iM4828F);
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                int iM4828F2 = i15.m4828F(i4 | 1);
                                qj6.m8733g(uj6Var, y73Var4, w73Var8, w73Var9, w73Var10, w73Var4, y73Var2, (k93) obj, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83() { // from class: nj6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i4 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iM4828F = i15.m4828F(i4 | 1);
                            qj6.m8733g(uj6Var, y73Var, w73Var, w73Var2, w73Var3, w73Var4, y73Var2, (k93) obj, iM4828F);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iM4828F2 = i15.m4828F(i4 | 1);
                            qj6.m8733g(uj6Var, y73Var, w73Var, w73Var2, w73Var3, w73Var4, y73Var2, (k93) obj, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m8734h(j39 j39Var, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        qh1 qh1Var;
        pr3 pr3VarM8125e;
        long jM1005c;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1214155664);
        int i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(j39Var) : k93Var2.m6074h(j39Var) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6072g(z2) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            boolean z3 = (i2 & 7168) == 2048;
            Object objM6051Q = k93Var2.m6051Q();
            if (z3 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0790v9(w73Var, (byte) 12);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8832A(ob5VarM7962f, z, z2, new tr7(1), (y73) objM6051Q), 24.0f, 12.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z4 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z4) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
            if (z) {
                pr3 pr3Var = o99.f25036C;
                if (pr3Var != null) {
                    qh1Var = qh1Var5;
                    pr3VarM8125e = pr3Var;
                } else {
                    or3 or3Var = new or3("Filled.CheckBox", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = hi9.f12865a;
                    qh1Var = qh1Var5;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(19.0f, 3.0f);
                    vk1Var.m11049C(5.0f, 3.0f);
                    vk1Var.m11066y(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    vk1Var.m11061O(14.0f);
                    vk1Var.m11066y(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                    vk1Var.m11048B(14.0f);
                    vk1Var.m11066y(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    vk1Var.m11049C(21.0f, 5.0f);
                    vk1Var.m11066y(0.0f, -1.1f, -0.89f, -2.0f, -2.0f, -2.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(10.0f, 17.0f);
                    vk1Var.m11050D(-5.0f, -5.0f);
                    vk1Var.m11050D(1.41f, -1.41f);
                    vk1Var.m11049C(10.0f, 14.17f);
                    vk1Var.m11050D(7.59f, -7.59f);
                    vk1Var.m11049C(19.0f, 8.0f);
                    vk1Var.m11050D(-9.0f, 9.0f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                    pr3VarM8125e = or3Var.m8125e();
                    o99.f25036C = pr3VarM8125e;
                }
            } else {
                qh1Var = qh1Var5;
                pr3 pr3Var2 = mr9.f22688m;
                if (pr3Var2 != null) {
                    pr3VarM8125e = pr3Var2;
                } else {
                    or3 or3Var2 = new or3("Outlined.CheckBoxOutlineBlank", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = hi9.f12865a;
                    te8 te8Var2 = new te8(bc1.f2448b);
                    vk1 vk1Var2 = new vk1((byte) 14);
                    vk1Var2.m11052F(19.0f, 5.0f);
                    vk1Var2.m11061O(14.0f);
                    vk1Var2.m11047A(5.0f);
                    vk1Var2.m11060N(5.0f);
                    vk1Var2.m11048B(14.0f);
                    vk1Var2.m11053G(0.0f, -2.0f);
                    vk1Var2.m11047A(5.0f);
                    vk1Var2.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    vk1Var2.m11061O(14.0f);
                    vk1Var2.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    vk1Var2.m11048B(14.0f);
                    vk1Var2.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    vk1Var2.m11060N(5.0f);
                    vk1Var2.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    vk1Var2.m11064w();
                    or3.m8122d(or3Var2, (ArrayList) vk1Var2.f37208i, te8Var2);
                    pr3VarM8125e = or3Var2.m8125e();
                    mr9.f22688m = pr3VarM8125e;
                }
            }
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 22.0f);
            long j = f28897b;
            if (z && z2) {
                jM1005c = bc1.f2451e;
            } else {
                jM1005c = bc1.m1005c(z2 ? 1.0f : 0.4f, j);
            }
            qh1 qh1Var6 = qh1Var;
            lq3.m6935a(pr3VarM8125e, null, ob5VarM7970n, jM1005c, k93Var2, 432, 0);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 16.0f));
            m8729c(10, 432, k93Var2, ob8.m7970n(lb5Var, 44.0f), j39Var.f15655e);
            if4 if4VarM10165h = tc5.m10165h(lb5Var, 12.0f, k93Var2, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(2.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4VarM10165h);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
            tt4.m10372G(qh1Var6, k93Var2, ob5VarM11941P2);
            pw8.m8565b(j39Var.f15653c, null, bc1.m1005c(z2 ? 1.0f : 0.4f, bc1.f2451e), qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var, 24576, 25008, 239466);
            pw8.m8565b(j39Var.f15654d, null, bc1.m1005c(z2 ? 1.0f : 0.5f, j), qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 2, false, 1, 0, null, null, k93Var, 24576, 25008, 239466);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new wp5(j39Var, z, z2, w73Var, i, (byte) 1);
        }
    }
}
