package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aw1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f1737c = new fv6("cached_current_account");

    /* JADX INFO: renamed from: a */
    public final gv1 f1738a;

    /* JADX INFO: renamed from: b */
    public final l54 f1739b = yb4.m12578h(new xp1((byte) 4));

    public aw1(gv1 gv1Var) {
        this.f1738a = gv1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m648a(nn1 nn1Var) {
        vv1 vv1Var;
        if (nn1Var instanceof vv1) {
            vv1Var = (vv1) nn1Var;
            int i = vv1Var.f37607n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vv1Var.f37607n = i - Integer.MIN_VALUE;
            } else {
                vv1Var = new vv1(this, nn1Var);
            }
        } else {
            vv1Var = new vv1(this, nn1Var);
        }
        Object obj = vv1Var.f37605l;
        int i2 = vv1Var.f37607n;
        nn1 nn1Var2 = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                gv1 gv1Var = this.f1738a;
                C0650rh c0650rh = new C0650rh(2, nn1Var2, (byte) 10);
                vv1Var.f37607n = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0650rh, vv1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (IOException unused) {
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m649b(String str, nn1 nn1Var) {
        wv1 wv1Var;
        if (nn1Var instanceof wv1) {
            wv1Var = (wv1) nn1Var;
            int i = wv1Var.f39333o;
            if ((i & Integer.MIN_VALUE) != 0) {
                wv1Var.f39333o = i - Integer.MIN_VALUE;
            } else {
                wv1Var = new wv1(this, nn1Var);
            }
        } else {
            wv1Var = new wv1(this, nn1Var);
        }
        Object objM6767t = wv1Var.f39331m;
        int i2 = wv1Var.f39333o;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = this.f1738a.getData();
                wv1Var.f39330l = str;
                wv1Var.f39333o = 1;
                objM6767t = ld0.m6767t(data, wv1Var);
                if (objM6767t != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    yy4.m12769w(objM6767t);
                    return null;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = wv1Var.f39330l;
            yy4.m12769w(objM6767t);
            String str2 = (String) ((te5) objM6767t).m10259c(f1737c);
            if (str2 != null) {
                try {
                    rv7 rv7Var = (rv7) this.f1739b.m2762b(rv7.Companion.serializer(), str2);
                    if (rv7Var.f31218a != 2) {
                        wv1Var.f39330l = null;
                        wv1Var.f39333o = 3;
                        if (m648a(wv1Var) == obj) {
                            return obj;
                        }
                    } else {
                        C0561p3 c0561p3 = rv7Var.f31220c;
                        if (z14.m12812k(rv7Var.f31219b, AbstractC0454m7.m7106a(str))) {
                            return c0561p3;
                        }
                    }
                } catch (m48 unused) {
                    wv1Var.f39330l = null;
                    wv1Var.f39333o = 2;
                    if (m648a(wv1Var) == obj) {
                        return obj;
                    }
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m650c(nn1 nn1Var) {
        xv1 xv1Var;
        if (nn1Var instanceof xv1) {
            xv1Var = (xv1) nn1Var;
            int i = xv1Var.f40950n;
            if ((i & Integer.MIN_VALUE) != 0) {
                xv1Var.f40950n = i - Integer.MIN_VALUE;
            } else {
                xv1Var = new xv1(this, nn1Var);
            }
        } else {
            xv1Var = new xv1(this, nn1Var);
        }
        Object obj = xv1Var.f40948l;
        int i2 = xv1Var.f40950n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0905yd c0905yd = new C0905yd(this, nn1Var2, (byte) 11);
            xv1Var.f40950n = 1;
            Object objM3733T = fy4.m3733T(this.f1738a, c0905yd, xv1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM3733T == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m651d(String str, C0561p3 c0561p3, nn1 nn1Var) {
        yv1 yv1Var;
        if (nn1Var instanceof yv1) {
            yv1Var = (yv1) nn1Var;
            int i = yv1Var.f42423n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yv1Var.f42423n = i - Integer.MIN_VALUE;
            } else {
                yv1Var = new yv1(this, nn1Var);
            }
        } else {
            yv1Var = new yv1(this, nn1Var);
        }
        Object obj = yv1Var.f42421l;
        int i2 = yv1Var.f42423n;
        nn1 nn1Var2 = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                rv7 rv7Var = new rv7(AbstractC0454m7.m7106a(str), c0561p3);
                String strM2764d = this.f1739b.m2764d(rv7.Companion.serializer(), rv7Var);
                gv1 gv1Var = this.f1738a;
                C0124d8 c0124d8 = new C0124d8(strM2764d, nn1Var2, (byte) 2);
                yv1Var.f42423n = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0124d8, yv1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (IOException unused) {
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final Object m652e(String str, C0561p3 c0561p3, w73 w73Var, pn1 pn1Var) {
        zv1 zv1Var;
        if (pn1Var instanceof zv1) {
            zv1Var = (zv1) pn1Var;
            int i = zv1Var.f43967o;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv1Var.f43967o = i - Integer.MIN_VALUE;
            } else {
                zv1Var = new zv1(this, pn1Var);
            }
        } else {
            zv1Var = new zv1(this, pn1Var);
        }
        Object obj = zv1Var.f43965m;
        int i2 = zv1Var.f43967o;
        nn1 nn1Var = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                rv7 rv7Var = new rv7(AbstractC0454m7.m7106a(str), c0561p3);
                String strM2764d = this.f1739b.m2764d(rv7.Companion.serializer(), rv7Var);
                gv1 gv1Var = this.f1738a;
                C0872xh c0872xh = new C0872xh((Object) w73Var, strM2764d, nn1Var, (byte) 7);
                zv1Var.f43964l = (x83) w73Var;
                zv1Var.f43967o = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0872xh, zv1Var);
                ap1 ap1Var = ap1.f1423i;
                w73Var = w73Var;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w73 w73Var2 = (w73) zv1Var.f43964l;
                yy4.m12769w(obj);
                w73Var = w73Var2;
            }
        } catch (IOException unused) {
        }
        return w73Var.mo240b();
    }
}
