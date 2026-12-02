package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jm5 {

    /* JADX INFO: renamed from: a */
    public static final le5 f16440a;

    static {
        le5 le5Var = ap5.f1442a;
        f16440a = new le5();
    }

    /* JADX INFO: renamed from: a */
    public static final void m5749a(nb5 nb5Var, int i, int i2) {
        if (!(nb5Var instanceof k32)) {
            m5750b(nb5Var, nb5Var.f23503k & i, i2);
            return;
        }
        k32 k32Var = (k32) nb5Var;
        int i3 = k32Var.f17224w;
        m5750b(nb5Var, i3 & i, i2);
        int i4 = i & (~i3);
        for (nb5 nb5Var2 = k32Var.f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
            m5749a(nb5Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m5750b(nb5 nb5Var, int i, int i2) {
        if (i2 != 0 || nb5Var.mo558c1()) {
            if ((i & 2) != 0 && (nb5Var instanceof ke4)) {
                yb4.m12594x((ke4) nb5Var);
                if (i2 == 2) {
                    C0823w5.m11352O(nb5Var, 2).m5189w1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                C0823w5.m11355R(nb5Var).m10210H();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                C0823w5.m11355R(nb5Var).m10225X(false);
            }
            if ((i & 256) != 0 && (nb5Var instanceof sb3)) {
                if (i2 == 1) {
                    te4 te4VarM11355R = C0823w5.m11355R(nb5Var);
                    te4VarM11355R.m10231d0(te4VarM11355R.f33838X + 1);
                } else if (i2 == 2) {
                    te4 te4VarM11355R2 = C0823w5.m11355R(nb5Var);
                    te4VarM11355R2.m10231d0(te4VarM11355R2.f33838X - 1);
                }
                if (i2 != 2) {
                    te4 te4VarM11355R3 = C0823w5.m11355R(nb5Var);
                    if (te4VarM11355R3.f33838X != 0 && !te4VarM11355R3.m10247p() && !te4VarM11355R3.m10248q() && !te4VarM11355R3.f33837W) {
                        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4VarM11355R3);
                        d65 d65Var = (d65) viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.f19866b0.f1683f;
                        if (te4VarM11355R3.f33838X > 0) {
                            ((kf5) d65Var.f5580j).m6248b(te4VarM11355R3);
                            te4VarM11355R3.f33837W = true;
                        }
                        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6841J(null);
                    }
                }
            }
            if ((i & 4) != 0 && (nb5Var instanceof kd2)) {
                x11.m11768C((kd2) nb5Var);
            }
            if ((i & 8) != 0 && (nb5Var instanceof f38)) {
                C0823w5.m11355R(nb5Var).f33857z = true;
            }
            if ((i & 64) != 0 && (nb5Var instanceof my5)) {
                xe4 xe4Var = C0823w5.m11355R((my5) nb5Var).f33829O;
                xe4Var.f40198p.f29763z = true;
                ev4 ev4Var = xe4Var.f40199q;
                if (ev4Var != null) {
                    ev4Var.f8449F = true;
                }
            }
            if ((i & 2048) != 0 && (nb5Var instanceof pz2)) {
                pz2 pz2Var = (pz2) nb5Var;
                h61.f12234b = null;
                pz2Var.mo736M(h61.f12233a);
                if (h61.f12234b != null) {
                    nb5 nb5Var2 = (nb5) pz2Var;
                    if (!nb5Var2.f23501i.f23514v) {
                        sy3.m9965b("visitChildren called on an unattached node");
                    }
                    kf5 kf5Var = new kf5(0, new nb5[16]);
                    nb5 nb5Var3 = nb5Var2.f23501i;
                    nb5 nb5Var4 = nb5Var3.f23506n;
                    if (nb5Var4 == null) {
                        C0823w5.m11371f(kf5Var, nb5Var3);
                    } else {
                        kf5Var.m6248b(nb5Var4);
                    }
                    while (true) {
                        int i3 = kf5Var.f17778k;
                        if (i3 == 0) {
                            break;
                        }
                        nb5 nb5VarM11348K = (nb5) kf5Var.m6257k(i3 - 1);
                        if ((nb5VarM11348K.f23504l & 1024) == 0) {
                            C0823w5.m11371f(kf5Var, nb5VarM11348K);
                        } else {
                            while (nb5VarM11348K != null) {
                                if ((nb5VarM11348K.f23503k & 1024) != 0) {
                                    kf5 kf5Var2 = null;
                                    while (nb5VarM11348K != null) {
                                        if (nb5VarM11348K instanceof zz2) {
                                            zz2 zz2Var = (zz2) nb5VarM11348K;
                                            iz2 iz2Var = ((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).f23030d;
                                            if (iz2Var.f15403c.m12610a(zz2Var)) {
                                                iz2Var.m5382a();
                                            }
                                        } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                            int i4 = 0;
                                            for (nb5 nb5Var5 = ((k32) nb5VarM11348K).f17225x; nb5Var5 != null; nb5Var5 = nb5Var5.f23506n) {
                                                if ((nb5Var5.f23503k & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        nb5VarM11348K = nb5Var5;
                                                    } else {
                                                        if (kf5Var2 == null) {
                                                            kf5Var2 = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K != null) {
                                                            kf5Var2.m6248b(nb5VarM11348K);
                                                            nb5VarM11348K = null;
                                                        }
                                                        kf5Var2.m6248b(nb5Var5);
                                                    }
                                                }
                                            }
                                            if (i4 != 1) {
                                            }
                                        }
                                        nb5VarM11348K = C0823w5.m11348K(kf5Var2);
                                    }
                                    break;
                                }
                                nb5VarM11348K = nb5VarM11348K.f23506n;
                            }
                        }
                    }
                }
            }
            if ((i & 4096) != 0 && (nb5Var instanceof bz2)) {
                bz2 bz2Var = (bz2) nb5Var;
                iz2 iz2Var2 = ((mz2) C0823w5.m11356S(bz2Var).getFocusOwner()).f23030d;
                if (iz2Var2.f15404d.m12610a(bz2Var)) {
                    iz2Var2.m5382a();
                }
            }
            if ((i & 2097152) != 0 && (nb5Var instanceof xx3) && i2 == 2) {
                ((xx3) nb5Var).mo3988w0();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5751c(nb5 nb5Var) {
        if (!nb5Var.f23514v) {
            sy3.m9965b("autoInvalidateUpdatedNode called on unattached node");
        }
        m5749a(nb5Var, -1, 0);
    }

    /* JADX INFO: renamed from: d */
    public static final int m5752d(mb5 mb5Var) {
        int i = mb5Var instanceof ie4 ? 3 : 1;
        if (mb5Var instanceof jd2) {
            i |= 4;
        }
        if (mb5Var instanceof d38) {
            i |= 8;
        }
        if (mb5Var instanceof tt6) {
            i |= 16;
        }
        if (mb5Var instanceof rb5) {
            i |= 32;
        }
        if (mb5Var instanceof ku8) {
            i |= 256;
        }
        if (mb5Var instanceof ly5) {
            i |= 64;
        }
        return mb5Var instanceof zz0 ? i | 524288 : i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0055  */
    /* JADX WARN: Code duplicated, block: B:43:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x006d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0073  */
    /* JADX WARN: Code duplicated, block: B:58:0x0079  */
    /* JADX WARN: Code duplicated, block: B:61:0x0081  */
    /* JADX WARN: Code duplicated, block: B:64:0x0088  */
    /* JADX WARN: Code duplicated, block: B:67:0x008f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0096  */
    /* JADX WARN: Code duplicated, block: B:73:0x009d  */
    /* JADX INFO: renamed from: e */
    public static final int m5753e(nb5 nb5Var) {
        int i;
        int i2 = nb5Var.f23503k;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = nb5Var.getClass();
        le5 le5Var = f16440a;
        int iM6779d = le5Var.m6779d(cls);
        if (iM6779d >= 0) {
            return le5Var.f19641c[iM6779d];
        }
        int i3 = nb5Var instanceof ke4 ? 3 : 1;
        if (nb5Var instanceof kd2) {
            i3 |= 4;
        }
        if (nb5Var instanceof f38) {
            i3 |= 8;
        }
        if (nb5Var instanceof qt6) {
            i3 |= 16;
        }
        if (nb5Var instanceof qb5) {
            i3 |= 32;
        }
        if (nb5Var instanceof my5) {
            i3 |= 64;
        }
        if (!(nb5Var instanceof ds5)) {
            if (nb5Var instanceof zd4) {
                i = 4194432;
            } else if (nb5Var instanceof x15) {
                i3 |= 128;
            }
            if (nb5Var instanceof sb3) {
                i3 |= 256;
            }
            if (nb5Var instanceof zz2) {
                i3 |= 1024;
            }
            if (nb5Var instanceof pz2) {
                i3 |= 2048;
            }
            if (nb5Var instanceof bz2) {
                i3 |= 4096;
            }
            if (nb5Var instanceof n74) {
                i3 |= 8192;
            }
            if (nb5Var instanceof C0208fj) {
                i3 |= 16384;
            }
            if (nb5Var instanceof jj1) {
                i3 |= 32768;
            }
            if (nb5Var instanceof m89) {
                i3 |= 262144;
            }
            if (nb5Var instanceof zz0) {
                i3 |= 524288;
            }
            if (nb5Var instanceof zz2) {
                i3 |= 1048576;
            }
            if (nb5Var instanceof xx3) {
                i3 |= 2097152;
            }
            if (nb5Var instanceof wg4) {
                i3 |= 8388608;
            }
            le5Var.m6783h(i3, cls);
            return i3;
        }
        i = 4194304;
        i3 |= i;
        if (nb5Var instanceof sb3) {
            i3 |= 256;
        }
        if (nb5Var instanceof zz2) {
            i3 |= 1024;
        }
        if (nb5Var instanceof pz2) {
            i3 |= 2048;
        }
        if (nb5Var instanceof bz2) {
            i3 |= 4096;
        }
        if (nb5Var instanceof n74) {
            i3 |= 8192;
        }
        if (nb5Var instanceof C0208fj) {
            i3 |= 16384;
        }
        if (nb5Var instanceof jj1) {
            i3 |= 32768;
        }
        if (nb5Var instanceof m89) {
            i3 |= 262144;
        }
        if (nb5Var instanceof zz0) {
            i3 |= 524288;
        }
        if (nb5Var instanceof zz2) {
            i3 |= 1048576;
        }
        if (nb5Var instanceof xx3) {
            i3 |= 2097152;
        }
        if (nb5Var instanceof wg4) {
            i3 |= 8388608;
        }
        le5Var.m6783h(i3, cls);
        return i3;
    }

    /* JADX INFO: renamed from: f */
    public static final int m5754f(nb5 nb5Var) {
        if (!(nb5Var instanceof k32)) {
            return m5753e(nb5Var);
        }
        k32 k32Var = (k32) nb5Var;
        int iM5754f = k32Var.f17224w;
        for (nb5 nb5Var2 = k32Var.f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
            iM5754f |= m5754f(nb5Var2);
        }
        return iM5754f;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m5755g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
