package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k15 {

    /* JADX INFO: renamed from: a */
    public static pr3 f17134a;

    /* JADX INFO: renamed from: b */
    public static pr3 f17135b;

    /* JADX INFO: renamed from: a */
    public static final void m5944a(bi5 bi5Var, jv7 jv7Var, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(233973821);
        if ((((k93Var.m6074h(bi5Var) ? 4 : 2) | i | (k93Var.m6074h(jv7Var) ? 32 : 16)) & 147) == 146 && k93Var.m6039E()) {
            k93Var.m6056W();
        } else {
            yb4.m12573c(new fb7[]{zs4.f43857a.mo1659a(bi5Var), os4.f26174a.mo1659a(bi5Var), ss4.f32800a.mo1659a(bi5Var)}, e72.m2831y(1808964477, new j82(jv7Var, bh1Var, (byte) 1), k93Var), k93Var, 56);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 26, i, bi5Var, jv7Var, bh1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m5945b(final es6 es6Var, final y73 y73Var, final w73 w73Var, ob5 ob5Var, String str, List list, k93 k93Var, final int i, final int i2) {
        final String strM2880a;
        List list2;
        int i3;
        boolean z;
        final ob5 ob5Var2;
        final List list3;
        hj7 hj7VarM6095u;
        int i4;
        int i5;
        ob5 ob5Var3;
        bz0 bz0VarM5341K;
        boolean z2;
        boolean z3;
        Object objM6051Q;
        es6Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1173772426);
        int i6 = (k93Var.m6066d(es6Var.ordinal()) ? 4 : 2) | i | (k93Var.m6074h(y73Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i6 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        int i7 = i6 | 3072;
        if ((i2 & 16) == 0) {
            strM2880a = str;
            int i8 = k93Var.m6070f(strM2880a) ? 16384 : 8192;
            int i9 = i7 | i8;
            if ((i2 & 32) == 0) {
                list2 = list;
                int i10 = k93Var.m6070f(list2) ? 131072 : 65536;
                i3 = i9 | i10;
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i3 & 1, z)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0 || k93Var.m6036B()) {
                        if ((i2 & 16) != 0) {
                            strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                            i3 &= -57345;
                        }
                        i4 = i2 & 32;
                        lb5 lb5Var = lb5.f19503i;
                        if (i4 != 0) {
                            list2 = es6.f8342q;
                            i3 &= -458753;
                        }
                        i5 = i3;
                        ob5Var3 = lb5Var;
                    } else {
                        k93Var.m6056W();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        i5 = i3;
                        ob5Var3 = ob5Var;
                    }
                    k93Var.m6091q();
                    c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
                    bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
                    boolean zM6070f = k93Var.m6070f(bz0VarM5341K);
                    if ((i5 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zM6070f | z2;
                    objM6051Q = k93Var.m6051Q();
                    if (z3 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    y73 y73Var2 = (y73) objM6051Q;
                    String str2 = strM2880a;
                    iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, ob5Var3, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), jo7.m5801h(4279374354L), 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new ff6((byte) 10), null, e72.m2831y(-611106826, new C0150dz(str2, list2, es6Var, bz0VarM5341K, y73Var2, y73Var, (byte) 3), k93Var), k93Var, ((i5 >> 6) & 14) | 100666368, 197046, 17008);
                    ob5Var2 = ob5Var3;
                    strM2880a = str2;
                    list3 = list2;
                } else {
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                    list3 = list2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: tq6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            k15.m5945b(es6Var, y73Var, w73Var, ob5Var2, strM2880a, list3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            list2 = list;
            i3 = i9 | i10;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if ((i2 & 16) != 0) {
                        strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                        i3 &= -57345;
                    }
                    i4 = i2 & 32;
                    lb5 lb5Var2 = lb5.f19503i;
                    if (i4 != 0) {
                        list2 = es6.f8342q;
                        i3 &= -458753;
                    }
                    i5 = i3;
                    ob5Var3 = lb5Var2;
                } else {
                    if ((i2 & 16) != 0) {
                        strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                        i3 &= -57345;
                    }
                    i4 = i2 & 32;
                    lb5 lb5Var3 = lb5.f19503i;
                    if (i4 != 0) {
                        list2 = es6.f8342q;
                        i3 &= -458753;
                    }
                    i5 = i3;
                    ob5Var3 = lb5Var3;
                }
                k93Var.m6091q();
                c98 c98VarM4224C2 = gp4.m4224C(null, k93Var, 6, 2);
                bz0VarM5341K = iz1.m5341K(c98VarM4224C2, k93Var, 0);
                boolean zM6070f2 = k93Var.m6070f(bz0VarM5341K);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zM6070f2 | z2;
                objM6051Q = k93Var.m6051Q();
                if (z3) {
                    objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q);
                }
                y73 y73Var3 = (y73) objM6051Q;
                String str3 = strM2880a;
                iz1.m5362i(w73Var, c98VarM4224C2, bz0VarM5341K, ob5Var3, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), jo7.m5801h(4279374354L), 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new ff6((byte) 10), null, e72.m2831y(-611106826, new C0150dz(str3, list2, es6Var, bz0VarM5341K, y73Var3, y73Var, (byte) 3), k93Var), k93Var, ((i5 >> 6) & 14) | 100666368, 197046, 17008);
                ob5Var2 = ob5Var3;
                strM2880a = str3;
                list3 = list2;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                list3 = list2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: tq6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        k15.m5945b(es6Var, y73Var, w73Var, ob5Var2, strM2880a, list3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        strM2880a = str;
        int i11 = i7 | i8;
        if ((i2 & 32) == 0) {
            list2 = list;
            if (k93Var.m6070f(list2)) {
            }
            i3 = i11 | i10;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if ((i2 & 16) != 0) {
                        strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                        i3 &= -57345;
                    }
                    i4 = i2 & 32;
                    lb5 lb5Var4 = lb5.f19503i;
                    if (i4 != 0) {
                        list2 = es6.f8342q;
                        i3 &= -458753;
                    }
                    i5 = i3;
                    ob5Var3 = lb5Var4;
                } else {
                    if ((i2 & 16) != 0) {
                        strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                        i3 &= -57345;
                    }
                    i4 = i2 & 32;
                    lb5 lb5Var5 = lb5.f19503i;
                    if (i4 != 0) {
                        list2 = es6.f8342q;
                        i3 &= -458753;
                    }
                    i5 = i3;
                    ob5Var3 = lb5Var5;
                }
                k93Var.m6091q();
                c98 c98VarM4224C3 = gp4.m4224C(null, k93Var, 6, 2);
                bz0VarM5341K = iz1.m5341K(c98VarM4224C3, k93Var, 0);
                boolean zM6070f3 = k93Var.m6070f(bz0VarM5341K);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zM6070f3 | z2;
                objM6051Q = k93Var.m6051Q();
                if (z3) {
                    objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q);
                }
                y73 y73Var4 = (y73) objM6051Q;
                String str4 = strM2880a;
                iz1.m5362i(w73Var, c98VarM4224C3, bz0VarM5341K, ob5Var3, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), jo7.m5801h(4279374354L), 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new ff6((byte) 10), null, e72.m2831y(-611106826, new C0150dz(str4, list2, es6Var, bz0VarM5341K, y73Var4, y73Var, (byte) 3), k93Var), k93Var, ((i5 >> 6) & 14) | 100666368, 197046, 17008);
                ob5Var2 = ob5Var3;
                strM2880a = str4;
                list3 = list2;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                list3 = list2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: tq6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        k15.m5945b(es6Var, y73Var, w73Var, ob5Var2, strM2880a, list3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        list2 = list;
        i3 = i11 | i10;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if ((i2 & 16) != 0) {
                    strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                    i3 &= -57345;
                }
                i4 = i2 & 32;
                lb5 lb5Var6 = lb5.f19503i;
                if (i4 != 0) {
                    list2 = es6.f8342q;
                    i3 &= -458753;
                }
                i5 = i3;
                ob5Var3 = lb5Var6;
            } else {
                if ((i2 & 16) != 0) {
                    strM2880a = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var);
                    i3 &= -57345;
                }
                i4 = i2 & 32;
                lb5 lb5Var7 = lb5.f19503i;
                if (i4 != 0) {
                    list2 = es6.f8342q;
                    i3 &= -458753;
                }
                i5 = i3;
                ob5Var3 = lb5Var7;
            }
            k93Var.m6091q();
            c98 c98VarM4224C4 = gp4.m4224C(null, k93Var, 6, 2);
            bz0VarM5341K = iz1.m5341K(c98VarM4224C4, k93Var, 0);
            boolean zM6070f4 = k93Var.m6070f(bz0VarM5341K);
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zM6070f4 | z2;
            objM6051Q = k93Var.m6051Q();
            if (z3) {
                objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var5 = (y73) objM6051Q;
            String str5 = strM2880a;
            iz1.m5362i(w73Var, c98VarM4224C4, bz0VarM5341K, ob5Var3, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), jo7.m5801h(4279374354L), 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new ff6((byte) 10), null, e72.m2831y(-611106826, new C0150dz(str5, list2, es6Var, bz0VarM5341K, y73Var5, y73Var, (byte) 3), k93Var), k93Var, ((i5 >> 6) & 14) | 100666368, 197046, 17008);
            ob5Var2 = ob5Var3;
            strM2880a = str5;
            list3 = list2;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            list3 = list2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: tq6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k15.m5945b(es6Var, y73Var, w73Var, ob5Var2, strM2880a, list3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5946c(final boolean z, final w73 w73Var, vx6 vx6Var, final jf5 jf5Var, final int i, final w73 w73Var2, final w73 w73Var3, k93 k93Var, final int i2) {
        final vx6 vx6Var2;
        int i3;
        vx6 vx6Var3;
        vx6 vx6Var4;
        w73Var.getClass();
        k93Var.m6067d0(539072539);
        int i4 = i2 | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | 128 | (k93Var.m6070f(jf5Var) ? 2048 : 1024) | (k93Var.m6066d(i) ? 16384 : 8192) | (k93Var.m6074h(w73Var2) ? 131072 : 65536) | (k93Var.m6074h(w73Var3) ? 1048576 : 524288) | 12582912;
        if (k93Var.m6053T(i4 & 1, (4793491 & i4) != 4793490)) {
            k93Var.m6058Y();
            if ((i2 & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i4 & (-897);
                    vx6Var3 = (vx6) x11.m11772I(fk7.m3566a(vx6.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i3 = i4 & (-897);
                vx6Var3 = vx6Var;
            }
            k93Var.m6091q();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = ((((i3 & 7168) ^ 3072) > 2048 && k93Var.m6074h(jf5Var)) || (i3 & 3072) == 2048) | ((i3 & 14) == 4);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new o63(jf5Var, z, null, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7556k((m83) objM6051Q, k93Var, boolValueOf);
            if (!z && !((Boolean) jf5Var.f16159j.getValue()).booleanValue() && jf5Var.m5686G1()) {
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final byte b = 0;
                    final vx6 vx6Var5 = vx6Var3;
                    hj7VarM6095u.f12920d = new m83(z, w73Var, vx6Var5, jf5Var, i, w73Var2, w73Var3, i2, b) { // from class: gx6

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f11906i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ boolean f11907j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ w73 f11908k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ vx6 f11909l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ jf5 f11910m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ int f11911n;

                        /* JADX INFO: renamed from: o */
                        public final /* synthetic */ w73 f11912o;

                        /* JADX INFO: renamed from: p */
                        public final /* synthetic */ w73 f11913p;

                        {
                            this.f11906i = b;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b2 = this.f11906i;
                            dc9 dc9Var = dc9.f5870a;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iM4828F = i15.m4828F(1);
                                    k15.m5946c(this.f11907j, this.f11908k, this.f11909l, this.f11910m, this.f11911n, this.f11912o, this.f11913p, (k93) obj, iM4828F);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iM4828F2 = i15.m4828F(1);
                                    k15.m5946c(this.f11907j, this.f11908k, this.f11909l, this.f11910m, this.f11911n, this.f11912o, this.f11913p, (k93) obj, iM4828F2);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            vx6 vx6Var6 = vx6Var3;
            ef5 ef5VarM3832u = fy5.m3832u(vx6Var6.f37792k, k93Var, 0);
            boolean zM6070f = k93Var.m6070f(vx6Var6);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new bt5(1, vx6Var6, vx6.class, "setBadgeVisible", "setBadgeVisible(Z)V", 0, (byte) 27);
                k93Var.m6083l0(objM6051Q2);
            }
            x83 x83Var = (x83) objM6051Q2;
            boolean zM6070f2 = k93Var.m6070f(vx6Var6);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new uh6(0, vx6Var6, vx6.class, "retryBadge", "retryBadge()V", 0, (byte) 17);
                vx6Var4 = vx6Var6;
                k93Var.m6083l0(objM6051Q3);
            } else {
                vx6Var4 = vx6Var6;
            }
            x83 x83Var2 = (x83) objM6051Q3;
            boolean zM6074h = k93Var.m6074h(vx6Var4);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == c0769up) {
                objM6051Q4 = new oy4(vx6Var4, (byte) 28);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7542b(vx6Var4, (y73) objM6051Q4, k93Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q5);
            }
            ef5 ef5Var = (ef5) objM6051Q5;
            boolean z3 = (i3 & 112) == 32;
            Object objM6051Q6 = k93Var.m6051Q();
            if (z3 || objM6051Q6 == c0769up) {
                objM6051Q6 = new k50(w73Var, ef5Var, (byte) 5);
                k93Var.m6083l0(objM6051Q6);
            }
            b04.m765c((w73) objM6051Q6, i15.m4850t(), e72.m2831y(1107567218, new hq2(jf5Var, z, ef5VarM3832u, w73Var, i, x83Var, x83Var2, ef5Var, w73Var2, w73Var3), k93Var), k93Var, 384);
            vx6Var2 = vx6Var4;
        } else {
            k93Var.m6056W();
            vx6Var2 = vx6Var;
        }
        hj7 hj7VarM6095u2 = k93Var.m6095u();
        if (hj7VarM6095u2 != null) {
            final byte b2 = 1;
            hj7VarM6095u2.f12920d = new m83(z, w73Var, vx6Var2, jf5Var, i, w73Var2, w73Var3, i2, b2) { // from class: gx6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f11906i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f11907j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f11908k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ vx6 f11909l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ jf5 f11910m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ int f11911n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f11912o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ w73 f11913p;

                {
                    this.f11906i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f11906i;
                    dc9 dc9Var = dc9.f5870a;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(1);
                            k15.m5946c(this.f11907j, this.f11908k, this.f11909l, this.f11910m, this.f11911n, this.f11912o, this.f11913p, (k93) obj, iM4828F);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F2 = i15.m4828F(1);
                            k15.m5946c(this.f11907j, this.f11908k, this.f11909l, this.f11910m, this.f11911n, this.f11912o, this.f11913p, (k93) obj, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5947d(final w73 w73Var, final float f, final bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-598380523);
        int i2 = i | (k93Var.m6064c(f) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            mt7 mt7VarM8137c = ot7.m8137c(36.0f, 36.0f, 12);
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, e38.m2744b(lb5.f19503i, false, (y73) objM6051Q), null, 0.0f, false, mt7VarM8137c, jo7.m5801h(4279308561L), bc1.f2451e, bc1.m1005c(0.64f, bc1.f2448b), z14.f42695e, new ff6((byte) 12), null, e72.m2831y(1933461545, new n83() { // from class: ix6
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
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        ob5 ob5VarM5470z = j15.m5470z(ob8.m7966j(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, f, 1));
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM5470z);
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
                        bz0 bz0Var = bz0VarM5341K;
                        boolean zM6070f = k93Var2.m6070f(bz0Var);
                        w73 w73Var2 = w73Var;
                        boolean zM6070f2 = zM6070f | k93Var2.m6070f(w73Var2);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q2 == ti1.f33974a) {
                            objM6051Q2 = new r20(bz0Var, w73Var2, (byte) 7);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        bh1Var.mo25g((w73) objM6051Q2, k93Var2, 0);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 905969670, 197046, 16496);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(w73Var, f, bh1Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5948e(jv7 jv7Var, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(832919318);
        int i2 = (k93Var.m6074h(jv7Var) ? 4 : 2) | i | (k93Var.m6074h(bh1Var) ? 32 : 16);
        if ((i2 & 19) == 18 && k93Var.m6039E()) {
            k93Var.m6056W();
        } else {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yx4((byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var = (y73) objM6051Q;
            pk9 pk9VarM13103a = zs4.m13103a(k93Var);
            if (pk9VarM13103a == null) {
                fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            p91 p91VarM3566a = fk7.m3566a(di0.class);
            rg2 rg2Var = new rg2((byte) 10);
            rg2Var.m9271f(fk7.m3566a(di0.class), y73Var);
            ny3 ny3VarM9274n = rg2Var.m9274n();
            kr1 kr1VarMo1182c = pk9VarM13103a instanceof qe3 ? ((qe3) pk9VarM13103a).mo1182c() : ir1.f15048b;
            kr1VarMo1182c.getClass();
            ok9 ok9VarMo1183e = pk9VarM13103a.mo1183e();
            ok9VarMo1183e.getClass();
            s58 s58Var = new s58(ok9VarMo1183e, ny3VarM9274n, kr1VarMo1182c);
            String strM8337c = p91VarM3566a.m8337c();
            if (strM8337c == null) {
                fr2.m3618q("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                di0 di0Var = (di0) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
                di0Var.f6179d = new ct7(jv7Var);
                jv7Var.mo1770b(di0Var.f6178c, bh1Var, k93Var, (i2 & 112) | ((i2 << 6) & 896));
            }
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(jv7Var, bh1Var, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m5949f(String str, ob5 ob5Var, w73 w73Var, w73 w73Var2, long j, k93 k93Var, int i) {
        ob5 ob5Var2;
        ob5 ob5Var3;
        k93Var.m6067d0(-2078815310);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | 48 | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6068e(j) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            k93Var.m6058Y();
            int i3 = i & 1;
            ob5 ob5VarM2744b = lb5.f19503i;
            if (i3 == 0 || k93Var.m6036B()) {
                ob5Var3 = ob5VarM2744b;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
            }
            k93Var.m6091q();
            if (j != 16) {
                k93Var.m6065c0(-853219337);
                C0769up c0769up = ti1.f33974a;
                if (w73Var != null) {
                    k93Var.m6065c0(-853120974);
                    int i4 = i2 & 896;
                    boolean z = i4 == 256;
                    Object objM6051Q = k93Var.m6051Q();
                    if (z || objM6051Q == c0769up) {
                        objM6051Q = new nf6(w73Var, (byte) 2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2744b, w73Var, (PointerInputEventHandler) objM6051Q);
                    boolean z2 = ((i2 & 14) == 4) | (i4 == 256);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (z2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new gf6(str, w73Var, (byte) 1);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5VarM2744b = e38.m2744b(ob5VarM1243a, true, (y73) objM6051Q2);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-852623672);
                    k93Var.m6090p(false);
                }
                ob5 ob5VarMo6714D = ob8.m7960d(ob5Var3, 1.0f).mo6714D(ob5VarM2744b);
                boolean z3 = ((((57344 & i2) ^ 24576) > 16384 && k93Var.m6068e(j)) || (i2 & 24576) == 16384) | ((i2 & 7168) == 2048);
                Object objM6051Q3 = k93Var.m6051Q();
                if (z3 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new fk0(j, w73Var2, (byte) 7);
                    k93Var.m6083l0(objM6051Q3);
                }
                z14.m12803a(ob5VarMo6714D, (y73) objM6051Q3, k93Var, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-852426512);
                k93Var.m6090p(false);
            }
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new h30(str, ob5Var2, w73Var, w73Var2, j, i);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m5950g(kl8 kl8Var, kl8 kl8Var2) {
        for (Map.Entry entry : kl8Var2.mo5288a()) {
            kl8Var.mo5297j0((String) entry.getKey(), (List) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: h */
    public static final long m5951h(p79 p79Var, pv8 pv8Var, uw8 uw8Var, long j) {
        long j2;
        long jM8549n = pv8Var.m8549n();
        if ((9223372034707292159L & jM8549n) != 9205357640488583168L && p79Var.m8327d().f37527k.length() != 0) {
            long j3 = p79Var.m8327d().f37528l;
            ce3 ce3VarM8547l = pv8Var.m8547l();
            int i = ce3VarM8547l == null ? -1 : ju8.f16798a[ce3VarM8547l.ordinal()];
            if (i != -1) {
                if (i == 1 || i == 2) {
                    int i2 = dx8.f6869c;
                    j2 = j3 >> 32;
                } else {
                    if (i != 3) {
                        fr2.m3615n();
                        return 0L;
                    }
                    int i3 = dx8.f6869c;
                    j2 = j3 & 4294967295L;
                }
                int i4 = (int) j2;
                sw8 sw8VarM10814c = uw8Var.m10814c();
                if (sw8VarM10814c != null) {
                    fd5 fd5Var = sw8VarM10814c.f32983b;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM8549n >> 32));
                    int iM3456d = fd5Var.m3456d(i4);
                    float fM9954g = sw8VarM10814c.m9954g(iM3456d);
                    float fM9955h = sw8VarM10814c.m9955h(iM3456d);
                    float fM7751j = nv4.m7751j(fIntBitsToFloat, Math.min(fM9954g, fM9955h), Math.max(fM9954g, fM9955h));
                    if (x04.m11749a(j, 0L) || Math.abs(fIntBitsToFloat - fM7751j) <= ((int) (j >> 32)) / 2) {
                        float fM3458f = fd5Var.m3458f(iM3456d);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM7751j)) << 32) | (((long) Float.floatToRawIntBits(((fd5Var.m3454b(iM3456d) - fM3458f) / 2.0f) + fM3458f)) & 4294967295L);
                        be4 be4VarM10816e = uw8Var.m10816e();
                        nq5 nq5Var = null;
                        if (be4VarM10816e != null) {
                            if (!be4VarM10816e.mo639g()) {
                                be4VarM10816e = null;
                            }
                            if (be4VarM10816e != null) {
                                jFloatToRawIntBits = cp4.m2040w(jFloatToRawIntBits, qr4.m8895K(be4VarM10816e));
                            }
                        }
                        be4 be4VarM10816e2 = uw8Var.m10816e();
                        if (be4VarM10816e2 != null) {
                            if (!be4VarM10816e2.mo639g()) {
                                be4VarM10816e2 = null;
                            }
                            if (be4VarM10816e2 != null) {
                                be4 be4Var = (be4) uw8Var.f36232d.getValue();
                                if (be4Var != null) {
                                    if (!be4Var.mo639g()) {
                                        be4Var = null;
                                    }
                                    if (be4Var != null) {
                                        nq5Var = new nq5(be4Var.mo632J(be4VarM10816e2, jFloatToRawIntBits));
                                    }
                                }
                                if (nq5Var != null) {
                                    return nq5Var.f24231a;
                                }
                            }
                        }
                        return jFloatToRawIntBits;
                    }
                }
            }
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: i */
    public static final float m5952i(long j, uj7 uj7Var) {
        if (qr4.m8904g(j, uj7Var)) {
            return 0.0f;
        }
        float fM7693e = nq5.m7693e(nq5.m7694f(uj7Var.m10734h(), j));
        if (fM7693e >= Float.MAX_VALUE) {
            fM7693e = Float.MAX_VALUE;
        }
        float fM7693e2 = nq5.m7693e(nq5.m7694f((((long) Float.floatToRawIntBits(uj7Var.f35801c)) << 32) | (((long) Float.floatToRawIntBits(uj7Var.f35800b)) & 4294967295L), j));
        if (fM7693e2 < fM7693e) {
            fM7693e = fM7693e2;
        }
        float fM7693e3 = nq5.m7693e(nq5.m7694f(uj7Var.m10730d(), j));
        if (fM7693e3 < fM7693e) {
            fM7693e = fM7693e3;
        }
        float fM7693e4 = nq5.m7693e(nq5.m7694f(uj7Var.m10731e(), j));
        return fM7693e4 < fM7693e ? fM7693e4 : fM7693e;
    }

    /* JADX INFO: renamed from: j */
    public static final String m5953j(es6 es6Var) {
        es6Var.getClass();
        switch (es6Var.ordinal()) {
            case 0:
                return jd4.m5641b(mc4.f21343J4, new Object[0]);
            case 1:
                return jd4.m5641b(mc4.f21591Zc, new Object[0]);
            case 2:
                return jd4.m5641b(mc4.f21606ad, new Object[0]);
            case 3:
                return jd4.m5641b(mc4.f21518V, new Object[0]);
            case 4:
                return jd4.m5641b(mc4.f21533W, new Object[0]);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return jd4.m5641b(mc4.f21553X4, new Object[0]);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return jd4.m5641b(mc4.f21538W4, new Object[0]);
            default:
                fr2.m3615n();
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final pr3 m5954k() {
        pr3 pr3Var = f17134a;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(6.0f, 19.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11049C(10.0f, 5.0f);
        vk1Var.m11049C(6.0f, 5.0f);
        vk1Var.m11061O(14.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(14.0f, 5.0f);
        vk1Var.m11061O(14.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11049C(18.0f, 5.0f);
        vk1Var.m11048B(-4.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f17134a = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: l */
    public static final void m5955l(ho3 ho3Var, String str, String str2) {
        ho3Var.f13110c.m5282S0(str, str2.toString());
    }

    /* JADX INFO: renamed from: m */
    public static final int m5956m(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* JADX INFO: renamed from: n */
    public static final Object[] m5957n(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        r00.m9118w(0, i, 6, objArr, objArr2);
        r00.m9109r(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: renamed from: o */
    public static final long m5958o(long j, long j2, float f) {
        float fM4843m = i15.m4843m(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fM4843m2 = i15.m4843m(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (((long) Float.floatToRawIntBits(fM4843m)) << 32) | (((long) Float.floatToRawIntBits(fM4843m2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: p */
    public static final sa6 m5959p(sa6 sa6Var, String str, String str2) {
        String lowerCase;
        String str3;
        String string;
        j39 j39VarM9709c = sa6Var.m9709c();
        if (z14.m12812k(j39VarM9709c != null ? j39VarM9709c.f15651a : null, str)) {
            j39 j39VarM9709c2 = sa6Var.m9709c();
            if (j39VarM9709c2 == null || (str3 = j39VarM9709c2.f15652b) == null || (string = nl8.m7639L0(str3).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (z14.m12812k(lowerCase, str2)) {
                return sa6Var;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r2.equals("INCOMPLETE_PHOTO_UPLOAD") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r2.equals("INVALID_PHOTO_FILE") != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        return p000.jd4.m5641b(p000.mc4.f21762l3, new java.lang.Object[0]);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m5960q(p000.uk5 r2, java.lang.String r3) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k15.m5960q(uk5, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: r */
    public static final void m5961r(ho3 ho3Var, String str, Object obj) {
        ho3Var.getClass();
        if (obj != null) {
            ho3Var.f13108a.f484j.m9273j(str, obj.toString());
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Object[] m5962s(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        r00.m9118w(0, i, 6, objArr, objArr2);
        r00.m9109r(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: t */
    public static final Object[] m5963t(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        r00.m9118w(0, i, 6, objArr, objArr2);
        r00.m9109r(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: u */
    public static void m5964u(kj7 kj7Var) {
        mg8 mg8Var;
        x16 x16Var;
        x16 x16Var2;
        do {
            mg8Var = oj7.f25569z;
            x16Var = (x16) mg8Var.getValue();
            o16 o16VarM7793d = x16Var.f39586k;
            yo4 yo4Var = (yo4) o16VarM7793d.get(kj7Var);
            if (yo4Var == null) {
                x16Var2 = x16Var;
            } else {
                Object obj = yo4Var.f42159a;
                Object obj2 = yo4Var.f42160b;
                s89 s89Var = o16VarM7793d.f24675i;
                s89 s89VarM9701v = s89Var.m9701v(kj7Var != null ? kj7Var.hashCode() : 0, kj7Var, 0);
                if (s89Var != s89VarM9701v) {
                    o16VarM7793d = s89VarM9701v == null ? o16.f24674k : new o16(s89VarM9701v, o16VarM7793d.f24676j - 1);
                }
                fv7 fv7Var = fv7.f10081L;
                if (obj != fv7Var) {
                    Object obj3 = o16VarM7793d.get(obj);
                    obj3.getClass();
                    o16VarM7793d = o16VarM7793d.m7793d(obj, new yo4(((yo4) obj3).f42159a, obj2));
                }
                if (obj2 != fv7Var) {
                    Object obj4 = o16VarM7793d.get(obj2);
                    obj4.getClass();
                    o16VarM7793d = o16VarM7793d.m7793d(obj2, new yo4(obj, ((yo4) obj4).f42160b));
                }
                Object obj5 = obj != fv7Var ? x16Var.f39584i : obj2;
                if (obj2 != fv7Var) {
                    obj = x16Var.f39585j;
                }
                x16Var2 = new x16(obj5, obj, o16VarM7793d);
            }
            if (x16Var == x16Var2) {
                return;
            }
        } while (!mg8Var.m7179k(x16Var, x16Var2));
    }

    /* JADX INFO: renamed from: v */
    public static ob5 m5965v(ob5 ob5Var, long j, List list, List list2, int i) {
        if ((i & 4) != 0) {
            list2 = wn2.f38991i;
        }
        List list3 = list2;
        ob5Var.getClass();
        list.getClass();
        list3.getClass();
        return ld0.m6765r(ob5Var, new z31(j, list, list3, 1.0f));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public static final Object m5966w(y73 y73Var, pn1 pn1Var) throws IOException {
        rs7 rs7Var;
        if (pn1Var instanceof rs7) {
            rs7Var = (rs7) pn1Var;
            int i = rs7Var.f31096m;
            if ((i & Integer.MIN_VALUE) != 0) {
                rs7Var.f31096m = i - Integer.MIN_VALUE;
            } else {
                rs7Var = new rs7(pn1Var);
            }
        } else {
            rs7Var = new rs7(pn1Var);
        }
        Object obj = rs7Var.f31095l;
        int i2 = rs7Var.f31096m;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            rs7Var.f31096m = 1;
            Object objMo37c = y73Var.mo37c(rs7Var);
            Object obj2 = ap1.f1423i;
            return objMo37c == obj2 ? obj2 : objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Playback storage unavailable", e2);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m5967x(CharSequence charSequence, char[] cArr, int i, int i2, int i3) {
        if (charSequence instanceof vs8) {
            m5967x(((vs8) charSequence).f37527k, cArr, i, i2, i3);
            return;
        }
        while (i2 < i3) {
            cArr[i] = charSequence.charAt(i2);
            i2++;
            i++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static final wz3 m5968y(nz3 nz3Var) {
        return new wz3(nz3Var.f24592a, nz3Var.f24593b, nz3Var.f24594c, nz3Var.f24595d);
    }
}
