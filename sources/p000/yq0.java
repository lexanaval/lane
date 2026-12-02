package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yq0 {

    /* JADX INFO: renamed from: a */
    public static final we2 f42219a = new we2(new xj2((byte) 7), (byte) 0);

    /* JADX INFO: renamed from: b */
    public static final we2 f42220b = new we2(new gp0((byte) 5), (byte) 0);

    /* JADX INFO: renamed from: c */
    public static final Set f42221c = r00.m9108q0(new String[]{"KHR_materials_unlit", "KHR_materials_pbrSpecularGlossiness", "KHR_materials_clearcoat", "KHR_materials_transmission", "KHR_materials_ior", "KHR_materials_volume", "KHR_materials_sheen", "KHR_materials_specular", "KHR_materials_emissive_strength", "KHR_texture_transform", "KHR_mesh_quantization", "KHR_lights_punctual"});

    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m12705a(final fj0 fj0Var, final ob5 ob5Var, final String str, final y73 y73Var, final w73 w73Var, Float f, boolean z, k93 k93Var, final int i, final int i2) {
        int i3;
        ob5 ob5Var2;
        String str2;
        w73 w73Var2;
        Float f2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        final Float f3;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        lj0 lj0VarM12707c;
        Float f4;
        boolean z6;
        Object objM6051Q;
        fj0Var.getClass();
        ob5Var.getClass();
        str.getClass();
        y73Var.getClass();
        k93Var.m6067d0(538432912);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(fj0Var) : k93Var.m6074h(fj0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            ob5Var2 = ob5Var;
            i3 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
        } else {
            ob5Var2 = ob5Var;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i3 |= k93Var.m6070f(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            w73Var2 = w73Var;
            i3 |= k93Var.m6074h(w73Var2) ? 16384 : 8192;
        } else {
            w73Var2 = w73Var;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                i3 |= k93Var.m6070f(f2) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                if ((599187 & i3) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i3 & 1, z3)) {
                    if (i6 != 0) {
                        f2 = null;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    lj0VarM12707c = m12707c(fj0Var);
                    if (lj0VarM12707c == null) {
                        k93Var.m6065c0(-1247614898);
                        z6 = (i3 & 7168) == 2048;
                        objM6051Q = k93Var.m6051Q();
                        if (z6 || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ej0 ej0Var = fj0.Companion;
                        ni0.m7556k((m83) objM6051Q, k93Var, fj0Var);
                        k93Var.m6090p(false);
                        f4 = f2;
                    } else {
                        k93Var.m6065c0(-1247506150);
                        ls0 ls0VarM10357a = tq0.m10357a(fj0Var.f9498h);
                        kj0 kj0Var = lj0.Companion;
                        ks0 ks0Var = ls0.Companion;
                        f4 = f2;
                        vv6.m11121g(lj0VarM12707c, ls0VarM10357a, ob5Var2, str2, y73Var, w73Var2, f4, z5, k93Var, (i3 << 3) & 33554304);
                        k93Var.m6090p(false);
                    }
                    f3 = f4;
                    z4 = z5;
                } else {
                    k93Var.m6056W();
                    f3 = f2;
                    z4 = z2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: uq0
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            yq0.m12705a(fj0Var, ob5Var, str, y73Var, w73Var, f3, z4, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            z2 = z;
            if ((599187 & i3) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                if (i6 != 0) {
                    f2 = null;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                lj0VarM12707c = m12707c(fj0Var);
                if (lj0VarM12707c == null) {
                    k93Var.m6065c0(-1247614898);
                    if ((i3 & 7168) == 2048) {
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ej0 ej0Var2 = fj0.Companion;
                    ni0.m7556k((m83) objM6051Q, k93Var, fj0Var);
                    k93Var.m6090p(false);
                    f4 = f2;
                } else {
                    k93Var.m6065c0(-1247506150);
                    ls0 ls0VarM10357a2 = tq0.m10357a(fj0Var.f9498h);
                    kj0 kj0Var2 = lj0.Companion;
                    ks0 ks0Var2 = ls0.Companion;
                    f4 = f2;
                    vv6.m11121g(lj0VarM12707c, ls0VarM10357a2, ob5Var2, str2, y73Var, w73Var2, f4, z5, k93Var, (i3 << 3) & 33554304);
                    k93Var.m6090p(false);
                }
                f3 = f4;
                z4 = z5;
            } else {
                k93Var.m6056W();
                f3 = f2;
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: uq0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        yq0.m12705a(fj0Var, ob5Var, str, y73Var, w73Var, f3, z4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        f2 = f;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                if (k93Var.m6072g(z2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((599187 & i3) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                if (i6 != 0) {
                    f2 = null;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                lj0VarM12707c = m12707c(fj0Var);
                if (lj0VarM12707c == null) {
                    k93Var.m6065c0(-1247614898);
                    if ((i3 & 7168) == 2048) {
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ej0 ej0Var3 = fj0.Companion;
                    ni0.m7556k((m83) objM6051Q, k93Var, fj0Var);
                    k93Var.m6090p(false);
                    f4 = f2;
                } else {
                    k93Var.m6065c0(-1247506150);
                    ls0 ls0VarM10357a3 = tq0.m10357a(fj0Var.f9498h);
                    kj0 kj0Var3 = lj0.Companion;
                    ks0 ks0Var3 = ls0.Companion;
                    f4 = f2;
                    vv6.m11121g(lj0VarM12707c, ls0VarM10357a3, ob5Var2, str2, y73Var, w73Var2, f4, z5, k93Var, (i3 << 3) & 33554304);
                    k93Var.m6090p(false);
                }
                f3 = f4;
                z4 = z5;
            } else {
                k93Var.m6056W();
                f3 = f2;
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: uq0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        yq0.m12705a(fj0Var, ob5Var, str, y73Var, w73Var, f3, z4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z2 = z;
        if ((599187 & i3) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i3 & 1, z3)) {
            if (i6 != 0) {
                f2 = null;
            }
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            lj0VarM12707c = m12707c(fj0Var);
            if (lj0VarM12707c == null) {
                k93Var.m6065c0(-1247614898);
                if ((i3 & 7168) == 2048) {
                }
                objM6051Q = k93Var.m6051Q();
                if (z6) {
                    objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0935z6(y73Var, null, (byte) 4);
                    k93Var.m6083l0(objM6051Q);
                }
                ej0 ej0Var4 = fj0.Companion;
                ni0.m7556k((m83) objM6051Q, k93Var, fj0Var);
                k93Var.m6090p(false);
                f4 = f2;
            } else {
                k93Var.m6065c0(-1247506150);
                ls0 ls0VarM10357a4 = tq0.m10357a(fj0Var.f9498h);
                kj0 kj0Var4 = lj0.Companion;
                ks0 ks0Var4 = ls0.Companion;
                f4 = f2;
                vv6.m11121g(lj0VarM12707c, ls0VarM10357a4, ob5Var2, str2, y73Var, w73Var2, f4, z5, k93Var, (i3 << 3) & 33554304);
                k93Var.m6090p(false);
            }
            f3 = f4;
            z4 = z5;
        } else {
            k93Var.m6056W();
            f3 = f2;
            z4 = z2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: uq0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yq0.m12705a(fj0Var, ob5Var, str, y73Var, w73Var, f3, z4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12706b(final ob5 ob5Var, final String str, final Float f, final ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi, final bh1 bh1Var, k93 k93Var, final int i) {
        int i2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        ob5Var.getClass();
        str.getClass();
        k93Var.m6067d0(1615193841);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? k93Var.m6070f(choreographerFrameCallbackC0539oi) : k93Var.m6074h(choreographerFrameCallbackC0539oi) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            if (f == null) {
                k93Var.m6065c0(1721320834);
                bh1Var.mo25g(ob5Var, k93Var, Integer.valueOf((i2 & 14) | ((i2 >> 9) & 112)));
                k93Var.m6090p(false);
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                m83Var = new m83() { // from class: vq0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i3 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i3 | 1);
                                yq0.m12706b(ob5Var, str, f, choreographerFrameCallbackC0539oi, bh1Var, (k93) obj, iM4828F);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F2 = i15.m4828F(i3 | 1);
                                yq0.m12706b(ob5Var, str, f, choreographerFrameCallbackC0539oi, bh1Var, (k93) obj, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                k93Var.m6065c0(1721366001);
                k93Var.m6090p(false);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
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
                lb5 lb5Var = lb5.f19503i;
                bh1Var.mo25g(ob8.m7960d(lb5Var, 1.0f), k93Var, Integer.valueOf(((i2 >> 9) & 112) | 6));
                if (choreographerFrameCallbackC0539oi != null) {
                    k93Var.m6065c0(1581759747);
                    ob5 ob5VarM7960d = ob8.m7960d(uz0.f36301a.m10834b(lb5Var, fv7.f10109n), f.floatValue());
                    boolean z = (i2 & 112) == 32;
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (z || objM6051Q == c0769up) {
                        objM6051Q = new C0712t5(str, (byte) 8);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM7960d, false, (y73) objM6051Q);
                    boolean z2 = ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && k93Var.m6074h(choreographerFrameCallbackC0539oi))) | ((i2 & 896) == 256);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (z2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new xq0(choreographerFrameCallbackC0539oi, f, (byte) 0);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    qz0.m9034a(bp8.m1243a(ob5VarM2744b, choreographerFrameCallbackC0539oi, (PointerInputEventHandler) objM6051Q2), k93Var, 0);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1582751499);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(true);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83() { // from class: vq0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i3 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i3 | 1);
                            yq0.m12706b(ob5Var, str, f, choreographerFrameCallbackC0539oi, bh1Var, (k93) obj, iM4828F);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F2 = i15.m4828F(i3 | 1);
                            yq0.m12706b(ob5Var, str, f, choreographerFrameCallbackC0539oi, bh1Var, (k93) obj, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final lj0 m12707c(fj0 fj0Var) {
        fj0Var.getClass();
        Object obj = null;
        if (fj0Var.f9491a != 1 || !z14.m12812k(fj0Var.f9494d, "lane_badge_scene_v1")) {
            return null;
        }
        ls0 ls0Var = fj0Var.f9498h;
        int i = ls0Var.f20304a;
        bq0 bq0Var = ls0Var.f20313j;
        List list = ls0Var.f20308e;
        double d = ls0Var.f20312i;
        double d2 = ls0Var.f20307d;
        tk0 tk0Var = ls0Var.f20311h;
        List list2 = ls0Var.f20309f;
        wk0 wk0Var = ls0Var.f20310g;
        if (i != 1 || !z14.m12812k(ls0Var.f20305b, "studio_soft_v1") || !z14.m12812k(ls0Var.f20306c, "right_handed_y_up")) {
            return null;
        }
        String str = wk0Var.f38855a;
        List list3 = wk0Var.f38858d;
        double d3 = wk0Var.f38856b;
        double d4 = wk0Var.f38857c;
        if (!z14.m12812k(str, "perspective") || !z14.m12812k(tk0Var.f34180a, "solid")) {
            return null;
        }
        String str2 = tk0Var.f34181b;
        Pattern patternCompile = Pattern.compile("#[a-fA-F0-9]{6}");
        patternCompile.getClass();
        str2.getClass();
        if (!patternCompile.matcher(str2).matches() || !z14.m12812k(ls0Var.f20314k.f40341a, "none") || !z14.m12812k(ls0Var.f20315l.f5098a, "ui_overlay") || Math.abs(d2) > Double.MAX_VALUE || 0.001d > d2 || d2 > 100.0d || Math.abs(d4) > Double.MAX_VALUE || 0.01d > d4 || d4 > 1000.0d || Math.abs(d3) > Double.MAX_VALUE || 1.0d > d3 || d3 > 150.0d || Math.abs(d) > Double.MAX_VALUE || 0.01d > d || d > 16.0d || list.size() != 3) {
            return null;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                double dDoubleValue = ((Number) it.next()).doubleValue();
                if (Math.abs(dDoubleValue) > Double.MAX_VALUE || -10000.0d > dDoubleValue || dDoubleValue > 10000.0d) {
                    return null;
                }
            }
        }
        if (list3.size() != 3) {
            return null;
        }
        if (!list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                double dDoubleValue2 = ((Number) it2.next()).doubleValue();
                if (Math.abs(dDoubleValue2) > Double.MAX_VALUE || -10000.0d > dDoubleValue2 || dDoubleValue2 > 10000.0d) {
                    return null;
                }
            }
        }
        if (list2.size() != 4) {
            return null;
        }
        if (!list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                if (Math.abs(((Number) it3.next()).doubleValue()) > Double.MAX_VALUE) {
                    return null;
                }
            }
        }
        Iterator it4 = list2.iterator();
        double d5 = 0.0d;
        while (it4.hasNext()) {
            double dDoubleValue3 = ((Number) it4.next()).doubleValue();
            d5 += dDoubleValue3 * dDoubleValue3;
        }
        if (d5 <= 1.0E-6d || Math.abs(bq0Var.f3116c) > Double.MAX_VALUE) {
            return null;
        }
        double d6 = bq0Var.f3116c;
        if (-60.0d > d6 || d6 > 60.0d) {
            return null;
        }
        String str3 = "glb".equals("glb") ? "model/gltf-binary" : "model/vnd.usdz+zip";
        for (Object obj2 : fj0Var.f9495e) {
            lj0 lj0Var = (lj0) obj2;
            if (z14.m12812k(lj0Var.f19910a, "glb") && lj0Var.f19917h.contains("android") && z14.m12812k(lj0Var.f19916g, "standard") && z14.m12812k(lj0Var.f19911b, str3)) {
                List list4 = lj0Var.f19918i;
                if (list4 == null || !list4.isEmpty()) {
                    Iterator it5 = list4.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (f42221c.contains((String) it5.next())) {
                            }
                        }
                    }
                }
                long j = lj0Var.f19912c;
                if (1 <= j && j < 33554433) {
                    Long l = lj0Var.f19919j;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    if (0 <= jLongValue && jLongValue < 134217729) {
                        Long l2 = lj0Var.f19920k;
                        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                        if (0 <= jLongValue2 && jLongValue2 < 250001) {
                            String str4 = lj0Var.f19913d;
                            Pattern patternCompile2 = Pattern.compile("[a-fA-F0-9]{64}");
                            patternCompile2.getClass();
                            str4.getClass();
                            if (patternCompile2.matcher(str4).matches()) {
                                obj = obj2;
                                break;
                            }
                        }
                    }
                }
            }
        }
        return (lj0) obj;
    }
}
