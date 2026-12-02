package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ww1 {

    /* JADX INFO: renamed from: a */
    public final gv1 f39360a;

    /* JADX INFO: renamed from: b */
    public final l54 f39361b = yb4.m12578h(new xp1((byte) 5));

    public ww1(gv1 gv1Var) {
        this.f39360a = gv1Var;
    }

    /* JADX INFO: renamed from: b */
    public static fv6 m11694b(String str) {
        return new fv6(wv8.m11686e("platform_import_session:", str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11695a(String str, pn1 pn1Var) {
        tw1 tw1Var;
        if (pn1Var instanceof tw1) {
            tw1Var = (tw1) pn1Var;
            int i = tw1Var.f34763n;
            if ((i & Integer.MIN_VALUE) != 0) {
                tw1Var.f34763n = i - Integer.MIN_VALUE;
            } else {
                tw1Var = new tw1(this, pn1Var);
            }
        } else {
            tw1Var = new tw1(this, pn1Var);
        }
        Object obj = tw1Var.f34761l;
        int i2 = tw1Var.f34763n;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0872xh c0872xh = new C0872xh((Object) this, str, nn1Var, (byte) 8);
            tw1Var.f34763n = 1;
            Object objM3733T = fy4.m3733T(this.f39360a, c0872xh, tw1Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, java.lang.String] */
    /* JADX INFO: renamed from: c */
    public final Object m11696c(String str, pn1 pn1Var) {
        uw1 uw1Var;
        String str2;
        x36 x36Var;
        x36 x36Var2;
        if (pn1Var instanceof uw1) {
            uw1Var = (uw1) pn1Var;
            int i = uw1Var.f36207o;
            if ((i & Integer.MIN_VALUE) != 0) {
                uw1Var.f36207o = i - Integer.MIN_VALUE;
            } else {
                uw1Var = new uw1(this, pn1Var);
            }
        } else {
            uw1Var = new uw1(this, pn1Var);
        }
        Object objM6767t = uw1Var.f36205m;
        ?? r3 = uw1Var.f36207o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (r3 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = this.f39360a.getData();
                str2 = str;
                uw1Var.f36204l = str2;
                uw1Var.f36207o = 1;
                objM6767t = ld0.m6767t(data, uw1Var);
                if (objM6767t != ap1Var) {
                }
                return ap1Var;
            }
            if (r3 != 1) {
                if (r3 == 2) {
                    yy4.m12769w(objM6767t);
                    return null;
                }
                if (r3 == 3) {
                    String str3 = uw1Var.f36204l;
                    yy4.m12769w(objM6767t);
                    return null;
                }
                if (r3 == 4) {
                    yy4.m12769w(objM6767t);
                    return null;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = uw1Var.f36204l;
            yy4.m12769w(objM6767t);
            String str4 = (String) ((te5) objM6767t).m10259c(m11694b(str2));
            if (str4 != null) {
                if (str4.length() > 64000) {
                    uw1Var.f36204l = null;
                    uw1Var.f36207o = 2;
                    if (m11695a(str2, uw1Var) != ap1Var) {
                    }
                } else {
                    Object objM2762b = this.f39361b.m2762b(hi8.Companion.serializer(), str4);
                    hi8 hi8Var = (hi8) objM2762b;
                    try {
                        s85.m9647B(hi8Var.f12857a);
                        if (!r00.m9108q0(new String[]{"spotify", "soundcloud", "yandex"}).contains(hi8Var.f12858b) || !r00.m9108q0(new String[]{"likes", "playlist"}).contains(hi8Var.f12859c) || hi8Var.f12863g.size() > 256 || ((x36Var2 = hi8Var.f12861e) != null && !z14.m12812k(x36Var2.f39672a, hi8Var.f12857a))) {
                            objM2762b = null;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    hi8 hi8Var2 = (hi8) objM2762b;
                    if (hi8Var2 != null) {
                        x36 x36Var3 = hi8Var2.f12861e;
                        if (x36Var3 != null) {
                            try {
                                r00.m9114t0(x36Var3);
                            } catch (IllegalArgumentException unused2) {
                                x36Var3 = null;
                            }
                            x36Var = x36Var3;
                        } else {
                            x36Var = null;
                        }
                        return hi8.m4539a(hi8Var2, x36Var, false, null, null, 239);
                    }
                    uw1Var.f36204l = str2;
                    uw1Var.f36207o = 3;
                    if (m11695a(str2, uw1Var) != ap1Var) {
                        return null;
                    }
                }
                return ap1Var;
            }
            return null;
        } catch (m48 unused3) {
            uw1Var.f36204l = null;
            uw1Var.f36207o = 4;
            if (m11695a(r3, uw1Var) != ap1Var) {
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m11697d(String str, hi8 hi8Var, pn1 pn1Var) {
        vw1 vw1Var;
        if (pn1Var instanceof vw1) {
            vw1Var = (vw1) pn1Var;
            int i = vw1Var.f37700n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vw1Var.f37700n = i - Integer.MIN_VALUE;
            } else {
                vw1Var = new vw1(this, pn1Var);
            }
        } else {
            vw1Var = new vw1(this, pn1Var);
        }
        Object obj = vw1Var.f37698l;
        int i2 = vw1Var.f37700n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            String strM2764d = this.f39361b.m2764d(hi8.Companion.serializer(), hi8Var);
            if (strM2764d.length() > 64000) {
                fr2.m3618q("Failed requirement.");
                return null;
            }
            C0240ge c0240ge = new C0240ge((Object) this, (Object) str, (Object) strM2764d, (nn1) null, (byte) 3);
            vw1Var.f37700n = 1;
            Object objM3733T = fy4.m3733T(this.f39360a, c0240ge, vw1Var);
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
}
