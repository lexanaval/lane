package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: vh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0798vh implements sq0 {

    /* JADX INFO: renamed from: a */
    public final dz3 f37070a;

    /* JADX INFO: renamed from: b */
    public final se7 f37071b;

    /* JADX INFO: renamed from: c */
    public final C0170ei f37072c;

    /* JADX INFO: renamed from: d */
    public s58 f37073d;

    /* JADX INFO: renamed from: e */
    public int f37074e;

    /* JADX INFO: renamed from: f */
    public int f37075f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f37076g;

    /* JADX INFO: renamed from: h */
    public final fs0 f37077h;

    public C0798vh(dz3 dz3Var, qn4 qn4Var, zo1 zo1Var) {
        qn4Var.getClass();
        this.f37070a = dz3Var;
        this.f37071b = ni0.m7572t(qn4Var.f29074i);
        this.f37072c = new C0170ei();
        this.f37077h = new fs0(zo1Var, new m41(this, (byte) 7));
    }

    /* JADX INFO: renamed from: a */
    public final Object m11025a(lj0 lj0Var, ls0 ls0Var, cd0 cd0Var) {
        ls0 ls0VarM10357a = tq0.m10357a(ls0Var);
        String lowerCase = lj0Var.f19913d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return this.f37077h.m3640a(new C0095ci(lowerCase, ls0VarM10357a), new C0575ph(this, lj0Var, ls0VarM10357a, null, (byte) 0), cd0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11026b(nn1 nn1Var) {
        C0612qh c0612qh;
        if (nn1Var instanceof C0612qh) {
            c0612qh = (C0612qh) nn1Var;
            int i = c0612qh.f28801n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0612qh.f28801n = i - Integer.MIN_VALUE;
            } else {
                c0612qh = new C0612qh(this, nn1Var);
            }
        } else {
            c0612qh = new C0612qh(this, nn1Var);
        }
        Object objM6768u = c0612qh.f28799l;
        int i2 = c0612qh.f28801n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(objM6768u);
            C0650rh c0650rh = new C0650rh(2, nn1Var2, (byte) 0);
            c0612qh.f28801n = 1;
            objM6768u = ld0.m6768u(this.f37071b, c0650rh, c0612qh);
            ap1 ap1Var = ap1.f1423i;
            if (objM6768u == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM6768u);
        }
        if (((en4) objM6768u) != en4.f8023i) {
            return dc9.f5870a;
        }
        throw new CancellationException("Badge profile was destroyed");
    }

    /* JADX INFO: renamed from: c */
    public final void m11027c() {
        if (this.f37076g) {
            return;
        }
        this.f37076g = true;
        fs0 fs0Var = this.f37077h;
        LinkedHashMap linkedHashMap = (LinkedHashMap) fs0Var.f9907e;
        if (!fs0Var.f9904b) {
            fs0Var.f9904b = true;
            List listM12040T0 = xb1.m12040T0(linkedHashMap.values());
            linkedHashMap.clear();
            iz1.m5366m((q41) fs0Var.f9906d, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM12040T0) {
                if (((cs0) obj).f5021c == 0) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                fs0Var.m3641b((cs0) obj2);
            }
        }
        this.f37072c.m2906c(new C0673s3(0, this, C0798vh.class, "releaseSharedIfClosed", "releaseSharedIfClosed()V", 0, (byte) 9));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m11028d(lj0 lj0Var, ls0 ls0Var, pn1 pn1Var) {
        C0687sh c0687sh;
        if (pn1Var instanceof C0687sh) {
            c0687sh = (C0687sh) pn1Var;
            int i = c0687sh.f32263o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0687sh.f32263o = i - Integer.MIN_VALUE;
            } else {
                c0687sh = new C0687sh(this, pn1Var);
            }
        } else {
            c0687sh = new C0687sh(this, pn1Var);
        }
        Object objM3102P = c0687sh.f32261m;
        Object obj = ap1.f1423i;
        int i2 = c0687sh.f32263o;
        if (i2 == 0) {
            yy4.m12769w(objM3102P);
            ep3 ep3Var = new ep3((byte) 4);
            dz3 dz3Var = this.f37070a;
            c0687sh.f32260l = ls0Var;
            c0687sh.f32263o = 1;
            objM3102P = ep3Var.m3102P(lj0Var, dz3Var, c0687sh);
            if (objM3102P != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(objM3102P);
                return objM3102P;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ls0Var = c0687sh.f32260l;
        yy4.m12769w(objM3102P);
        ls0 ls0Var2 = ls0Var;
        byte[] bArr = (byte[]) objM3102P;
        qo1 qo1Var = c0687sh.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (this.f37076g) {
            fr2.m3619r("Check failed.");
            return null;
        }
        ge3 ge3Var = this.f37072c.f7705d;
        C0724th c0724th = new C0724th(this, ls0Var2, bArr, null, (byte) 0);
        C0761uh c0761uh = C0761uh.f35655p;
        c0687sh.f32260l = null;
        c0687sh.f32263o = 2;
        Object objM11771F = x11.m11771F(ge3Var, c0724th, c0761uh, c0687sh);
        return objM11771F == obj ? obj : objM11771F;
    }

    /* JADX INFO: renamed from: e */
    public final Object m11029e(fj0 fj0Var, nn1 nn1Var) {
        lj0 lj0VarM12707c = yq0.m12707c(fj0Var);
        if (lj0VarM12707c == null) {
            return dc9.f5870a;
        }
        ls0 ls0VarM10357a = tq0.m10357a(fj0Var.f9498h);
        String lowerCase = lj0VarM12707c.f19913d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return this.f37077h.m3643d(new C0095ci(lowerCase, ls0VarM10357a), new C0575ph(this, lj0VarM12707c, ls0VarM10357a, null, (byte) 1), nn1Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m11030f() {
        this.f37072c.m2904a();
        if (this.f37076g && this.f37074e == 0 && this.f37075f == 0) {
            s58 s58Var = this.f37073d;
            if (s58Var != null) {
                s58Var.m9629w();
            }
            this.f37073d = null;
            C0170ei c0170ei = this.f37072c;
            c0170ei.m2904a();
            if (c0170ei.f7706e) {
                return;
            }
            c0170ei.f7706e = true;
            c0170ei.f7702a.quitSafely();
        }
    }
}
