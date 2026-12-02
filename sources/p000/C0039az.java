package p000;

import java.io.IOException;

/* JADX INFO: renamed from: az */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0039az {

    /* JADX INFO: renamed from: i */
    public static final fv6 f1855i = new fv6("appearance_animation_speed");

    /* JADX INFO: renamed from: j */
    public static final fv6 f1856j = new fv6("appearance_language");

    /* JADX INFO: renamed from: k */
    public static final fv6 f1857k = new fv6("appearance_player_style");

    /* JADX INFO: renamed from: a */
    public final gv1 f1858a;

    /* JADX INFO: renamed from: b */
    public final xf5 f1859b = new xf5();

    /* JADX INFO: renamed from: c */
    public final mg8 f1860c;

    /* JADX INFO: renamed from: d */
    public final mg8 f1861d;

    /* JADX INFO: renamed from: e */
    public final mg8 f1862e;

    /* JADX INFO: renamed from: f */
    public final se7 f1863f;

    /* JADX INFO: renamed from: g */
    public final se7 f1864g;

    /* JADX INFO: renamed from: h */
    public final se7 f1865h;

    public C0039az(gv1 gv1Var) {
        this.f1858a = gv1Var;
        mg8 mg8VarM51e = a25.m51e(EnumC0218ft.Standard);
        this.f1860c = mg8VarM51e;
        mg8 mg8VarM51e2 = a25.m51e(EnumC0629qy.f29549j);
        this.f1861d = mg8VarM51e2;
        cc6.f4070i.getClass();
        mg8 mg8VarM51e3 = a25.m51e(cc6.f4071j);
        this.f1862e = mg8VarM51e3;
        this.f1863f = ni0.m7572t(mg8VarM51e);
        this.f1864g = ni0.m7572t(mg8VarM51e2);
        this.f1865h = ni0.m7572t(mg8VarM51e3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m705a(pn1 pn1Var) throws Throwable {
        C0926yy c0926yy;
        xf5 xf5Var;
        xf5 xf5Var2;
        Object nq7Var;
        if (pn1Var instanceof C0926yy) {
            c0926yy = (C0926yy) pn1Var;
            int i = c0926yy.f42513p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0926yy.f42513p = i - Integer.MIN_VALUE;
            } else {
                c0926yy = new C0926yy(this, pn1Var);
            }
        } else {
            c0926yy = new C0926yy(this, pn1Var);
        }
        Object obj = c0926yy.f42511n;
        int i2 = c0926yy.f42513p;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f1859b;
                c0926yy.f42509l = xf5Var;
                c0926yy.f42513p = 1;
                if (xf5Var.mo11012f(c0926yy) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = c0926yy.f42510m;
                xf5Var2 = c0926yy.f42509l;
                try {
                    try {
                        yy4.m12769w(obj);
                        this.m706b((te5) obj);
                        nq7Var = new pq7(dc9.f5870a);
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (IOException unused) {
                    nq7Var = new nq7(EnumC0852wy.f39438i);
                }
                xf5Var2.mo11013g(null);
                return nq7Var;
            }
            xf5 xf5Var3 = c0926yy.f42509l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            ex2 data = this.f1858a.getData();
            c0926yy.f42509l = xf5Var;
            c0926yy.f42510m = this;
            c0926yy.f42513p = 2;
            Object objM6767t = ld0.m6767t(data, c0926yy);
            if (objM6767t != ap1Var) {
                xf5Var2 = xf5Var;
                obj = objM6767t;
                this.m706b((te5) obj);
                nq7Var = new pq7(dc9.f5870a);
                xf5Var2.mo11013g(null);
                return nq7Var;
            }
            return ap1Var;
        } catch (IOException unused2) {
            xf5Var2 = xf5Var;
            nq7Var = new nq7(EnumC0852wy.f39438i);
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m706b(te5 te5Var) {
        Object obj;
        Object next;
        Object next2;
        String str = (String) te5Var.m10259c(f1855i);
        String str2 = (String) te5Var.m10259c(f1856j);
        String str3 = (String) te5Var.m10259c(f1857k);
        cq2 cq2Var = EnumC0218ft.f9956l;
        cq2Var.getClass();
        byte b = 0;
        C0002a1 c0002a1 = new C0002a1(cq2Var, b);
        do {
            obj = null;
            if (!c0002a1.hasNext()) {
                next = null;
                break;
            }
            next = c0002a1.next();
        } while (!z14.m12812k(((EnumC0218ft) next).name(), str));
        EnumC0218ft enumC0218ft = (EnumC0218ft) next;
        if (enumC0218ft == null) {
            enumC0218ft = EnumC0218ft.Standard;
        }
        this.f1860c.m7181m(null, enumC0218ft);
        cq2 cq2Var2 = EnumC0629qy.f29551l;
        cq2Var2.getClass();
        C0002a1 c0002a2 = new C0002a1(cq2Var2, b);
        do {
            if (!c0002a2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = c0002a2.next();
        } while (!z14.m12812k(((EnumC0629qy) next2).f29552i, str2));
        EnumC0629qy enumC0629qy = (EnumC0629qy) next2;
        if (enumC0629qy == null) {
            enumC0629qy = EnumC0629qy.f29549j;
        }
        this.f1861d.m7181m(null, enumC0629qy);
        cq2 cq2Var3 = cc6.f4075n;
        cq2Var3.getClass();
        C0002a1 c0002a3 = new C0002a1(cq2Var3, b);
        while (c0002a3.hasNext()) {
            Object next3 = c0002a3.next();
            if (z14.m12812k(((cc6) next3).name(), str3)) {
                obj = next3;
                break;
            }
        }
        cc6 cc6Var = (cc6) obj;
        if (cc6Var == null) {
            cc6.f4070i.getClass();
            cc6Var = cc6.f4071j;
        }
        this.f1862e.m7180l(cc6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m707c(nn1 nn1Var, y73 y73Var) throws Throwable {
        C0963zy c0963zy;
        xf5 xf5Var;
        xf5 xf5Var2;
        Object nq7Var;
        if (nn1Var instanceof C0963zy) {
            c0963zy = (C0963zy) nn1Var;
            int i = c0963zy.f44071q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0963zy.f44071q = i - Integer.MIN_VALUE;
            } else {
                c0963zy = new C0963zy(this, nn1Var);
            }
        } else {
            c0963zy = new C0963zy(this, nn1Var);
        }
        Object obj = c0963zy.f44069o;
        int i2 = c0963zy.f44071q;
        byte b = 1;
        nn1 nn1Var2 = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                c0963zy.f44066l = y73Var;
                xf5Var = this.f1859b;
                c0963zy.f44067m = xf5Var;
                c0963zy.f44071q = 1;
                if (xf5Var.mo11012f(c0963zy) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = c0963zy.f44068n;
                xf5Var2 = c0963zy.f44067m;
                try {
                    try {
                        yy4.m12769w(obj);
                        this.m706b((te5) obj);
                        nq7Var = new pq7(dc9.f5870a);
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (IOException unused) {
                    nq7Var = new nq7(EnumC0852wy.f39439j);
                }
                xf5Var2.mo11013g(null);
                return nq7Var;
            }
            xf5 xf5Var3 = c0963zy.f44067m;
            y73 y73Var2 = c0963zy.f44066l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            y73Var = y73Var2;
            gv1 gv1Var = this.f1858a;
            C0946zh c0946zh = new C0946zh(b, nn1Var2, y73Var);
            c0963zy.f44066l = null;
            c0963zy.f44067m = xf5Var;
            c0963zy.f44068n = this;
            c0963zy.f44071q = 2;
            Object objM3733T = fy4.m3733T(gv1Var, c0946zh, c0963zy);
            if (objM3733T != ap1Var) {
                xf5Var2 = xf5Var;
                obj = objM3733T;
                this.m706b((te5) obj);
                nq7Var = new pq7(dc9.f5870a);
                xf5Var2.mo11013g(null);
                return nq7Var;
            }
            return ap1Var;
        } catch (IOException unused2) {
            xf5Var2 = xf5Var;
            nq7Var = new nq7(EnumC0852wy.f39439j);
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }
}
