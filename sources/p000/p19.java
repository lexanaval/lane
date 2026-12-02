package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p19 {

    /* JADX INFO: renamed from: a */
    public static final long f26649a = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: b */
    public static final float f26650b = 42.0f;

    /* JADX INFO: renamed from: c */
    public static final long f26651c = jo7.m5801h(4288914339L);

    /* JADX INFO: renamed from: d */
    public static final float f26652d = 144.0f;

    /* JADX INFO: renamed from: a */
    public static final void m8257a(String str, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(847286945);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = {str};
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new sk8((byte) 23);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            float f = f26652d;
            int iMo849H0 = e42Var.mo849H0(f);
            boolean zM6070f = k93Var.m6070f(context) | ((i2 & 14) == 4) | k93Var.m6066d(iMo849H0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                yq3 yq3Var = new yq3(context);
                yq3Var.f42225c = str;
                yq3Var.f42237o = new mf7(du4.m2546f(iMo849H0, iMo849H0));
                objM6051Q2 = yq3Var.m12708a();
                k93Var.m6083l0(objM6051Q2);
            }
            br3 br3Var = (br3) objM6051Q2;
            String strM2880a = ec4.m2880a((dl8) bk8.f2823J.getValue(), new Object[0], k93Var);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(b04.m771i(ob8.m7966j(ob8.m7975s(lb5.f19503i, 0.0f, f, 1), 0.0f, f, 1), ((Number) ef5Var.getValue()).floatValue()).mo6714D(ob5Var), ot7.m8136b(10.0f)), jo7.m5801h(4280558628L), e65.f7205r);
            boolean zM6070f2 = k93Var.m6070f(ef5Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new h19(ef5Var, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            l14.m6457d(br3Var, strM2880a, ob5VarM11969p, (y73) objM6051Q3, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var, 12582912, 0, 8040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150  */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    /* JADX INFO: renamed from: b */
    public static final void m8258b(String str, String str2, float f, w73 w73Var, ob5 ob5Var, w73 w73Var2, ng0 ng0Var, k93 k93Var, int i, int i2) {
        int i3;
        w73 w73Var3;
        int i4;
        int i5;
        w73 w73Var4;
        int i6;
        boolean z;
        ob5 ob5Var2;
        w73 w73Var5;
        w73 w73Var6;
        hj7 hj7VarM6095u;
        w73 w73Var7;
        w73 w73Var8;
        lb5 lb5Var;
        lb5 lb5Var2;
        ob5 ob5VarM8834C;
        String str3;
        String str4;
        w73 w73Var9;
        String str5;
        String str6;
        Object objM6051Q;
        boolean zM6074h;
        int i7;
        k93Var.m6067d0(-1453118114);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6064c(f) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                w73Var3 = w73Var;
                i3 |= k93Var.m6074h(w73Var3) ? 2048 : 1024;
            }
            i4 = i3 | 24576;
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    w73Var4 = w73Var2;
                    if (k93Var.m6074h(w73Var4)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
                if ((1572864 & i) == 0) {
                    if ((2097152 & i) == 0) {
                        zM6074h = k93Var.m6070f(ng0Var);
                    } else {
                        zM6074h = k93Var.m6074h(ng0Var);
                    }
                    if (zM6074h) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i4 |= i7;
                }
                if ((599187 & i4) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i4 & 1, z)) {
                    if (i8 != 0) {
                        w73Var7 = null;
                    } else {
                        w73Var7 = w73Var3;
                    }
                    if (i5 != 0) {
                        w73Var8 = null;
                    } else {
                        w73Var8 = w73Var4;
                    }
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, f);
                    if (w73Var8 != null) {
                        k93Var.m6065c0(-866037186);
                        if (w73Var7 == null) {
                            k93Var.m6065c0(-865975806);
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new sk8((byte) 22);
                                k93Var.m6083l0(objM6051Q);
                            }
                            k93Var.m6090p(false);
                            w73Var9 = (w73) objM6051Q;
                        } else {
                            k93Var.m6065c0(-582124373);
                            k93Var.m6090p(false);
                            w73Var9 = w73Var7;
                        }
                        dl8 dl8Var = (dl8) kk8.f18134E.getValue();
                        if (str2 == null) {
                            str5 = "";
                        } else {
                            str5 = str2;
                        }
                        String strM2880a = ec4.m2880a(dl8Var, new Object[]{str5}, k93Var);
                        dl8 dl8Var2 = (dl8) cj8.f4472h.getValue();
                        if (str2 == null) {
                            str6 = "";
                        } else {
                            str6 = str2;
                        }
                        ob5 ob5VarM8867z = qp4.m8867z(lb5Var, w73Var8, w73Var9, 0.0f, strM2880a, ec4.m2880a(dl8Var2, new Object[]{str6}, k93Var), new tr7(0), 4);
                        k93Var.m6090p(false);
                        ob5VarM8834C = ob5VarM8867z;
                        lb5Var2 = lb5Var;
                    } else if (w73Var7 != null) {
                        k93Var.m6065c0(-865713546);
                        dl8 dl8Var3 = (dl8) kk8.f18134E.getValue();
                        if (str2 == null) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        lb5Var2 = lb5Var;
                        ob5VarM8834C = qp4.m8834C(lb5Var2, 0.0f, false, ec4.m2880a(dl8Var3, new Object[]{str3}, k93Var), new tr7(0), w73Var7, 3);
                        k93Var.m6090p(false);
                    } else {
                        lb5Var2 = lb5Var;
                        k93Var.m6065c0(-582110618);
                        k93Var.m6090p(false);
                        ob5VarM8834C = lb5Var2;
                    }
                    ob5 ob5VarMo6714D = ob5VarM7970n.mo6714D(ob5VarM8834C);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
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
                    if (str == null) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    m15.m7046g(str4, str2 != null ? str2 : "", ng0Var, ob8.m7970n(lb5Var2, f), k93Var, ((i4 >> 12) & 896) | (ng0.f23771f << 6));
                    k93Var.m6090p(true);
                    ob5Var2 = lb5Var2;
                    w73Var6 = w73Var7;
                    w73Var5 = w73Var8;
                } else {
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                    w73Var5 = w73Var4;
                    w73Var6 = w73Var3;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new vq3(str, str2, f, w73Var6, ob5Var2, w73Var5, ng0Var, i, i2);
                }
            }
            i4 = 221184 | i3;
            w73Var4 = w73Var2;
            if ((1572864 & i) == 0) {
                if ((2097152 & i) == 0) {
                    zM6074h = k93Var.m6070f(ng0Var);
                } else {
                    zM6074h = k93Var.m6074h(ng0Var);
                }
                if (zM6074h) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i4 |= i7;
            }
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                if (i8 != 0) {
                    w73Var7 = null;
                } else {
                    w73Var7 = w73Var3;
                }
                if (i5 != 0) {
                    w73Var8 = null;
                } else {
                    w73Var8 = w73Var4;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, f);
                if (w73Var8 != null) {
                    k93Var.m6065c0(-866037186);
                    if (w73Var7 == null) {
                        k93Var.m6065c0(-865975806);
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new sk8((byte) 22);
                            k93Var.m6083l0(objM6051Q);
                        }
                        k93Var.m6090p(false);
                        w73Var9 = (w73) objM6051Q;
                    } else {
                        k93Var.m6065c0(-582124373);
                        k93Var.m6090p(false);
                        w73Var9 = w73Var7;
                    }
                    dl8 dl8Var4 = (dl8) kk8.f18134E.getValue();
                    if (str2 == null) {
                        str5 = "";
                    } else {
                        str5 = str2;
                    }
                    String strM2880a2 = ec4.m2880a(dl8Var4, new Object[]{str5}, k93Var);
                    dl8 dl8Var5 = (dl8) cj8.f4472h.getValue();
                    if (str2 == null) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    ob5 ob5VarM8867z2 = qp4.m8867z(lb5Var, w73Var8, w73Var9, 0.0f, strM2880a2, ec4.m2880a(dl8Var5, new Object[]{str6}, k93Var), new tr7(0), 4);
                    k93Var.m6090p(false);
                    ob5VarM8834C = ob5VarM8867z2;
                    lb5Var2 = lb5Var;
                } else if (w73Var7 != null) {
                    k93Var.m6065c0(-865713546);
                    dl8 dl8Var6 = (dl8) kk8.f18134E.getValue();
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    lb5Var2 = lb5Var;
                    ob5VarM8834C = qp4.m8834C(lb5Var2, 0.0f, false, ec4.m2880a(dl8Var6, new Object[]{str3}, k93Var), new tr7(0), w73Var7, 3);
                    k93Var.m6090p(false);
                } else {
                    lb5Var2 = lb5Var;
                    k93Var.m6065c0(-582110618);
                    k93Var.m6090p(false);
                    ob5VarM8834C = lb5Var2;
                }
                ob5 ob5VarMo6714D2 = ob5VarM7970n2.mo6714D(ob5VarM8834C);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarMo6714D2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                m15.m7046g(str4, str2 != null ? str2 : "", ng0Var, ob8.m7970n(lb5Var2, f), k93Var, ((i4 >> 12) & 896) | (ng0.f23771f << 6));
                k93Var.m6090p(true);
                ob5Var2 = lb5Var2;
                w73Var6 = w73Var7;
                w73Var5 = w73Var8;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                w73Var5 = w73Var4;
                w73Var6 = w73Var3;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new vq3(str, str2, f, w73Var6, ob5Var2, w73Var5, ng0Var, i, i2);
            }
        }
        i3 |= 3072;
        w73Var3 = w73Var;
        i4 = i3 | 24576;
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                w73Var4 = w73Var2;
                if (k93Var.m6074h(w73Var4)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((1572864 & i) == 0) {
                if ((2097152 & i) == 0) {
                    zM6074h = k93Var.m6070f(ng0Var);
                } else {
                    zM6074h = k93Var.m6074h(ng0Var);
                }
                if (zM6074h) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i4 |= i7;
            }
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                if (i8 != 0) {
                    w73Var7 = null;
                } else {
                    w73Var7 = w73Var3;
                }
                if (i5 != 0) {
                    w73Var8 = null;
                } else {
                    w73Var8 = w73Var4;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7970n3 = ob8.m7970n(lb5Var, f);
                if (w73Var8 != null) {
                    k93Var.m6065c0(-866037186);
                    if (w73Var7 == null) {
                        k93Var.m6065c0(-865975806);
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new sk8((byte) 22);
                            k93Var.m6083l0(objM6051Q);
                        }
                        k93Var.m6090p(false);
                        w73Var9 = (w73) objM6051Q;
                    } else {
                        k93Var.m6065c0(-582124373);
                        k93Var.m6090p(false);
                        w73Var9 = w73Var7;
                    }
                    dl8 dl8Var7 = (dl8) kk8.f18134E.getValue();
                    if (str2 == null) {
                        str5 = "";
                    } else {
                        str5 = str2;
                    }
                    String strM2880a3 = ec4.m2880a(dl8Var7, new Object[]{str5}, k93Var);
                    dl8 dl8Var8 = (dl8) cj8.f4472h.getValue();
                    if (str2 == null) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    ob5 ob5VarM8867z3 = qp4.m8867z(lb5Var, w73Var8, w73Var9, 0.0f, strM2880a3, ec4.m2880a(dl8Var8, new Object[]{str6}, k93Var), new tr7(0), 4);
                    k93Var.m6090p(false);
                    ob5VarM8834C = ob5VarM8867z3;
                    lb5Var2 = lb5Var;
                } else if (w73Var7 != null) {
                    k93Var.m6065c0(-865713546);
                    dl8 dl8Var9 = (dl8) kk8.f18134E.getValue();
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    lb5Var2 = lb5Var;
                    ob5VarM8834C = qp4.m8834C(lb5Var2, 0.0f, false, ec4.m2880a(dl8Var9, new Object[]{str3}, k93Var), new tr7(0), w73Var7, 3);
                    k93Var.m6090p(false);
                } else {
                    lb5Var2 = lb5Var;
                    k93Var.m6065c0(-582110618);
                    k93Var.m6090p(false);
                    ob5VarM8834C = lb5Var2;
                }
                ob5 ob5VarMo6714D3 = ob5VarM7970n3.mo6714D(ob5VarM8834C);
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarMo6714D3);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c3);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P3);
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                m15.m7046g(str4, str2 != null ? str2 : "", ng0Var, ob8.m7970n(lb5Var2, f), k93Var, ((i4 >> 12) & 896) | (ng0.f23771f << 6));
                k93Var.m6090p(true);
                ob5Var2 = lb5Var2;
                w73Var6 = w73Var7;
                w73Var5 = w73Var8;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                w73Var5 = w73Var4;
                w73Var6 = w73Var3;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new vq3(str, str2, f, w73Var6, ob5Var2, w73Var5, ng0Var, i, i2);
            }
        }
        i4 = 221184 | i3;
        w73Var4 = w73Var2;
        if ((1572864 & i) == 0) {
            if ((2097152 & i) == 0) {
                zM6074h = k93Var.m6070f(ng0Var);
            } else {
                zM6074h = k93Var.m6074h(ng0Var);
            }
            if (zM6074h) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i4 |= i7;
        }
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i4 & 1, z)) {
            if (i8 != 0) {
                w73Var7 = null;
            } else {
                w73Var7 = w73Var3;
            }
            if (i5 != 0) {
                w73Var8 = null;
            } else {
                w73Var8 = w73Var4;
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n4 = ob8.m7970n(lb5Var, f);
            if (w73Var8 != null) {
                k93Var.m6065c0(-866037186);
                if (w73Var7 == null) {
                    k93Var.m6065c0(-865975806);
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new sk8((byte) 22);
                        k93Var.m6083l0(objM6051Q);
                    }
                    k93Var.m6090p(false);
                    w73Var9 = (w73) objM6051Q;
                } else {
                    k93Var.m6065c0(-582124373);
                    k93Var.m6090p(false);
                    w73Var9 = w73Var7;
                }
                dl8 dl8Var10 = (dl8) kk8.f18134E.getValue();
                if (str2 == null) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                String strM2880a4 = ec4.m2880a(dl8Var10, new Object[]{str5}, k93Var);
                dl8 dl8Var11 = (dl8) cj8.f4472h.getValue();
                if (str2 == null) {
                    str6 = "";
                } else {
                    str6 = str2;
                }
                ob5 ob5VarM8867z4 = qp4.m8867z(lb5Var, w73Var8, w73Var9, 0.0f, strM2880a4, ec4.m2880a(dl8Var11, new Object[]{str6}, k93Var), new tr7(0), 4);
                k93Var.m6090p(false);
                ob5VarM8834C = ob5VarM8867z4;
                lb5Var2 = lb5Var;
            } else if (w73Var7 != null) {
                k93Var.m6065c0(-865713546);
                dl8 dl8Var12 = (dl8) kk8.f18134E.getValue();
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                lb5Var2 = lb5Var;
                ob5VarM8834C = qp4.m8834C(lb5Var2, 0.0f, false, ec4.m2880a(dl8Var12, new Object[]{str3}, k93Var), new tr7(0), w73Var7, 3);
                k93Var.m6090p(false);
            } else {
                lb5Var2 = lb5Var;
                k93Var.m6065c0(-582110618);
                k93Var.m6090p(false);
                ob5VarM8834C = lb5Var2;
            }
            ob5 ob5VarMo6714D4 = ob5VarM7970n4.mo6714D(ob5VarM8834C);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarMo6714D4);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c4);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P4);
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            m15.m7046g(str4, str2 != null ? str2 : "", ng0Var, ob8.m7970n(lb5Var2, f), k93Var, ((i4 >> 12) & 896) | (ng0.f23771f << 6));
            k93Var.m6090p(true);
            ob5Var2 = lb5Var2;
            w73Var6 = w73Var7;
            w73Var5 = w73Var8;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            w73Var5 = w73Var4;
            w73Var6 = w73Var3;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vq3(str, str2, f, w73Var6, ob5Var2, w73Var5, ng0Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0211  */
    /* JADX WARN: Code duplicated, block: B:152:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x0434  */
    /* JADX WARN: Code duplicated, block: B:158:0x0454  */
    /* JADX WARN: Code duplicated, block: B:161:0x046a  */
    /* JADX WARN: Code duplicated, block: B:164:0x047e  */
    /* JADX WARN: Code duplicated, block: B:175:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:177:0x0504  */
    /* JADX WARN: Code duplicated, block: B:182:0x0518  */
    /* JADX WARN: Code duplicated, block: B:185:0x051d  */
    /* JADX WARN: Code duplicated, block: B:187:0x052d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0538  */
    /* JADX WARN: Code duplicated, block: B:191:0x054c  */
    /* JADX WARN: Code duplicated, block: B:192:0x054e  */
    /* JADX WARN: Code duplicated, block: B:196:0x055c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0588  */
    /* JADX WARN: Code duplicated, block: B:200:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:201:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:210:0x0613  */
    /* JADX WARN: Code duplicated, block: B:211:0x0617  */
    /* JADX WARN: Code duplicated, block: B:214:0x0634  */
    /* JADX WARN: Code duplicated, block: B:217:0x0640  */
    /* JADX WARN: Code duplicated, block: B:218:0x064a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0650  */
    /* JADX WARN: Code duplicated, block: B:221:0x065f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0665  */
    /* JADX WARN: Code duplicated, block: B:224:0x0678  */
    /* JADX WARN: Code duplicated, block: B:227:0x0772  */
    /* JADX WARN: Code duplicated, block: B:228:0x0774  */
    /* JADX WARN: Code duplicated, block: B:232:0x077d  */
    /* JADX WARN: Code duplicated, block: B:240:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:244:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:247:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:248:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:251:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:252:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:255:0x080a  */
    /* JADX WARN: Code duplicated, block: B:256:0x080e  */
    /* JADX WARN: Code duplicated, block: B:259:0x082c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0834  */
    /* JADX WARN: Code duplicated, block: B:263:0x0837  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [ob5] */
    /* JADX WARN: Type inference failed for: r11v14, types: [ob5] */
    /* JADX WARN: Type inference failed for: r12v84 */
    /* JADX WARN: Type inference failed for: r12v85, types: [ob5] */
    /* JADX WARN: Type inference failed for: r12v86 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [ob5] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r32v5, types: [k93] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [lb5, ob5] */
    /* JADX WARN: Type inference failed for: r9v12, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v14, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v18, types: [eu7] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v9, types: [eu7] */
    /* JADX INFO: renamed from: c */
    public static final void m8259c(final pd4 pd4Var, final long j, final boolean z, final boolean z2, final w73 w73Var, final w73 w73Var2, final y73 y73Var, final y73 y73Var2, final ob5 ob5Var, final w73 w73Var3, final w73 w73Var4, final ng0 ng0Var, final Long l, k93 k93Var, final int i, final int i2) throws Exception {
        int i3;
        w73 w73Var5;
        float f;
        String str;
        ob5 ob5Var2;
        boolean z3;
        lb5 lb5Var;
        ob5 ob5VarM8867z;
        k93 k93Var2;
        eu7 eu7Var;
        String str2;
        float f2;
        ob5 ob5Var3;
        qh1 qh1Var;
        ?? r8;
        ob5 ob5VarM8834C;
        ob5 ob5Var4;
        k93 k93Var3;
        String str3;
        k93 k93Var4;
        String str4;
        boolean z4;
        boolean zM6070f;
        Object objM6051Q;
        ob5 ob5VarM8834C2;
        ?? r1;
        ?? r14;
        ?? r9;
        boolean z5;
        boolean zM6070f2;
        Object objM6051Q2;
        ?? r10;
        ?? r2;
        long j2;
        long j3;
        String strM5641b;
        long j4;
        boolean z6;
        Object objM6051Q3;
        boolean z7;
        Object objM6051Q4;
        pr3 pr3VarM12826z;
        long j5;
        long j6;
        boolean zM6070f3;
        Object objM6051Q5;
        ?? r12;
        List list;
        Object next;
        k93 k93Var5 = k93Var;
        pd4Var.getClass();
        String str5 = pd4Var.f27142e;
        String str6 = pd4Var.f27139b;
        boolean z8 = pd4Var.f27145h;
        w73Var.getClass();
        w73Var2.getClass();
        y73Var.getClass();
        k93Var5.m6067d0(-1110670377);
        int i4 = i | ((i & 8) == 0 ? k93Var5.m6070f(pd4Var) : k93Var5.m6074h(pd4Var) ? 4 : 2) | (k93Var5.m6068e(j) ? 32 : 16) | (k93Var5.m6072g(z) ? 256 : 128) | (k93Var5.m6072g(z2) ? 2048 : 1024) | (k93Var5.m6074h(w73Var) ? 16384 : 8192) | (k93Var5.m6074h(w73Var2) ? 131072 : 65536) | (k93Var5.m6074h(y73Var) ? 1048576 : 524288) | (k93Var5.m6074h(y73Var2) ? 8388608 : 4194304) | (k93Var5.m6070f(ob5Var) ? 67108864 : 33554432) | (k93Var5.m6074h(w73Var3) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var5.m6074h(w73Var4) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? k93Var5.m6070f(ng0Var) : k93Var5.m6074h(ng0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var5.m6070f(l) ? 256 : 128;
        }
        int i5 = i3;
        if (k93Var5.m6053T(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            k93Var5.m6058Y();
            if ((i & 1) != 0 && !k93Var5.m6036B()) {
                k93Var5.m6056W();
            }
            k93Var5.m6091q();
            C0769up c0769up = ti1.f33974a;
            if (y73Var2 == null) {
                k93Var5.m6065c0(447411874);
                k93Var5.m6090p(false);
                w73Var5 = null;
            } else {
                k93Var5.m6065c0(447411875);
                boolean zM6070f4 = k93Var5.m6070f(y73Var2) | ((i4 & 14) == 4 || ((i4 & 8) != 0 && k93Var5.m6074h(pd4Var)));
                Object objM6051Q6 = k93Var5.m6051Q();
                if (zM6070f4 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new my6(y73Var2, pd4Var, (byte) 29);
                    k93Var5.m6083l0(objM6051Q6);
                }
                k93Var5.m6090p(false);
                w73Var5 = (w73) objM6051Q6;
            }
            String strM2880a = ec4.m2880a((dl8) cj8.f4472h.getValue(), new Object[]{str6}, k93Var5);
            float f3 = z ? 32.0f : 36.0f;
            if (ng0Var == null || (list = ng0Var.f23777e) == null) {
                f = 0.0f;
            } else {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((tg0) next).f33913a != 1);
                tg0 tg0Var = (tg0) next;
                if (tg0Var != null) {
                    double d = (((double) tg0Var.f33916d) * 3.141592653589793d) / 180.0d;
                    float fAbs = (((((float) Math.abs(Math.cos(d))) * 0.48f) + (((float) Math.abs(Math.sin(d))) * 0.82f)) - 0.48f) / 2.0f;
                    if (fAbs < 0.0f) {
                        fAbs = 0.0f;
                    }
                    f = ((fAbs + 0.16f) * f3) + 1.0f;
                } else {
                    f = 0.0f;
                }
            }
            ex6 ex6VarM9486A = s05.m9486A(l, false, j, 2);
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            lb5 lb5Var2 = lb5.f19503i;
            if (w73Var3 != null) {
                z3 = z8;
                ob5Var2 = ob5VarM7962f;
                lb5Var = lb5Var2;
                str = strM2880a;
                ob5VarM8867z = qp4.m8867z(lb5Var, w73Var3, w73Var4, 1.0f, null, strM2880a, null, 40);
            } else {
                str = strM2880a;
                ob5Var2 = ob5VarM7962f;
                z3 = z8;
                lb5Var = lb5Var2;
                ob5VarM8867z = lb5Var;
            }
            ob5 ob5VarM7533T = ni0.m7533T(ob5Var2.mo6714D(ob5VarM8867z), z ? f26650b : 0.0f, f, 0.0f, 0.0f, 12);
            lx0 lx0Var = fv7.f10114s;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var5, 48);
            int iHashCode = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l = k93Var5.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var5.m6071f0();
            boolean z9 = k93Var5.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z9) {
                k93Var5.m6080k(dc4Var);
            } else {
                k93Var5.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var5, cu7VarM628a);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var5, numValueOf);
            tt4.m10369D(k93Var5);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var5, ob5VarM11941P);
            lb5 lb5Var3 = lb5Var;
            boolean z10 = z3;
            m8258b(pd4Var.f27140c, pd4Var.f27139b, f3, w73Var5, null, w73Var3, ng0Var, k93Var5, ((i4 >> 12) & 458752) | (ng0.f23771f << 18) | ((i5 << 15) & 3670016), 16);
            xo4.m12268c(k93Var5, ob8.m7974r(lb5Var3, 10.0f));
            eu7 eu7Var2 = eu7.f8415a;
            ob5 ob5VarMo2574b = eu7Var2.mo2574b(lb5Var3, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var5, 0);
            int iHashCode2 = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l2 = k93Var5.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarMo2574b);
            k93Var5.m6071f0();
            if (k93Var5.f17469S) {
                k93Var5.m6080k(dc4Var);
            } else {
                k93Var5.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var5, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var5, qh1Var4, k93Var5);
            tt4.m10372G(qh1Var5, k93Var5, ob5VarM11941P2);
            if (w73Var3 != null) {
                eu7Var = eu7Var2;
                k93Var2 = k93Var5;
                String str7 = str;
                qh1Var = qh1Var3;
                f2 = 10.0f;
                ob5VarM8834C = qp4.m8867z(lb5Var3, w73Var3, w73Var5 == null ? w73Var4 : w73Var5, 0.0f, jd4.m5641b(mc4.f21832p9, str6), str7, new tr7(0), 4);
                str2 = str7;
                ob5Var4 = lb5Var3;
            } else {
                k93Var2 = k93Var5;
                eu7Var = eu7Var2;
                str2 = str;
                f2 = 10.0f;
                ob5Var3 = lb5Var3;
                qh1Var = qh1Var3;
                if (w73Var5 != null) {
                    ob5VarM8834C = qp4.m8834C(ob5Var3, 0.0f, false, jd4.m5641b(mc4.f21832p9, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0395: INVOKE (r41v3 'ob5VarM8834C' ob5) = 
                          (r11v7 'ob5Var3' ob5)
                          (0.0f float)
                          false
                          (wrap java.lang.String:0x0382: INVOKE 
                          (wrap mc4:0x037c: SGET  A[WRAPPED] (LINE:893) mc4.p9 mc4)
                          (wrap java.lang.Object[]:0x037e: FILLED_NEW_ARRAY (r19v0 ?? I:??[OBJECT, ARRAY]) A[WRAPPED] (LINE:895) elemType: java.lang.Object)
                         STATIC call: jd4.b(mc4, java.lang.Object[]):java.lang.String A[MD:(mc4, java.lang.Object[]):java.lang.String VARARG (m), VARARG_CALL, WRAPPED] (LINE:899))
                          (wrap tr7:0x0388: CONSTRUCTOR (0 int) A[MD:(int):void (m), WRAPPED] (LINE:905) call: tr7.<init>(int):void type: CONSTRUCTOR)
                          (r32v1 'w73Var5' w73)
                          (3 int)
                         STATIC call: qp4.C(ob5, float, boolean, java.lang.String, tr7, w73, int):ob5 A[MD:(ob5, float, boolean, java.lang.String, tr7, w73, int):ob5 (m)] (LINE:918) in method: p19.c(pd4, long, boolean, boolean, w73, w73, y73, y73, ob5, w73, w73, ng0, java.lang.Long, k93, int, int):void, file: classes.dex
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
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2221
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000.p19.m8259c(pd4, long, boolean, boolean, w73, w73, y73, y73, ob5, w73, w73, ng0, java.lang.Long, k93, int, int):void");
                }
            }
