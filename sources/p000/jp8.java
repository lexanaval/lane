package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp8 {

    /* JADX INFO: renamed from: a */
    public static final we2 f16647a = new we2(new sk8((byte) 13), (byte) 1);

    /* JADX INFO: renamed from: a */
    public static final void m5824a(final j39 j39Var, ob5 ob5Var, final bh1 bh1Var, k93 k93Var, final int i, final int i2) {
        int i3;
        final ob5 ob5Var2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        k93Var.m6067d0(1630762778);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        boolean z = false;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            final ob5 ob5Var3 = ob5Var;
            y73 y73Var = (y73) k93Var.m6078j(f16647a);
            if (j39Var != null) {
                String str = j39Var.f15651a;
                if (!nl8.m7654p0(str) && y73Var != null) {
                    k93Var.m6065c0(1679153768);
                    k93Var.m6090p(false);
                    d99 d99Var = new d99(j39Var.f15652b, str, y73Var);
                    boolean zM6070f = k93Var.m6070f(y73Var);
                    if ((i3 & 14) == 4 || ((i3 & 8) != 0 && k93Var.m6074h(j39Var))) {
                        z = true;
                    }
                    boolean z2 = zM6070f | z;
                    Object objM6051Q = k93Var.m6051Q();
                    if (z2 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new f30(y73Var, j39Var, (byte) 5);
                        k93Var.m6083l0(objM6051Q);
                    }
                    int i5 = i3 << 6;
                    qu4.m8949e(t59.f33409i, d99Var, (w73) objM6051Q, ob5Var3, bh1Var, k93Var, (i5 & 7168) | 6 | (i5 & 57344));
                    ob5Var2 = ob5Var3;
                }
                hj7VarM6095u.f12920d = m83Var;
            }
            k93Var.m6065c0(1679067278);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var3);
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
            bh1Var.mo5o(k93Var, Integer.valueOf((i3 >> 6) & 14));
            k93Var.m6090p(true);
            k93Var.m6090p(false);
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                final byte b = 0;
                m83Var = new m83() { // from class: ip8
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i6 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i6 | 1);
                                jp8.m5824a(j39Var, ob5Var3, bh1Var, (k93) obj, iM4828F, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F2 = i15.m4828F(i6 | 1);
                                jp8.m5824a(j39Var, ob5Var3, bh1Var, (k93) obj, iM4828F2, i2);
                                break;
                        }
                        return dc9Var;
                    }
                };
                hj7VarM6095u.f12920d = m83Var;
            }
            return;
        }
        k93Var.m6056W();
        ob5Var2 = ob5Var;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83() { // from class: ip8
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i6 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i6 | 1);
                            jp8.m5824a(j39Var, ob5Var2, bh1Var, (k93) obj, iM4828F, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F2 = i15.m4828F(i6 | 1);
                            jp8.m5824a(j39Var, ob5Var2, bh1Var, (k93) obj, iM4828F2, i2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }
}
