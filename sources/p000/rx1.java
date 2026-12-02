package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rx1 {

    /* JADX INFO: renamed from: c */
    public static final fv6 f31268c = new fv6("cached_search_history");

    /* JADX INFO: renamed from: a */
    public final gv1 f31269a;

    /* JADX INFO: renamed from: b */
    public final l54 f31270b = yb4.m12578h(new xp1((byte) 8));

    public rx1(gv1 gv1Var) {
        this.f31269a = gv1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9439a(pn1 pn1Var) {
        ox1 ox1Var;
        if (pn1Var instanceof ox1) {
            ox1Var = (ox1) pn1Var;
            int i = ox1Var.f26443n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ox1Var.f26443n = i - Integer.MIN_VALUE;
            } else {
                ox1Var = new ox1(this, pn1Var);
            }
        } else {
            ox1Var = new ox1(this, pn1Var);
        }
        Object obj = ox1Var.f26441l;
        int i2 = ox1Var.f26443n;
        nn1 nn1Var = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                gv1 gv1Var = this.f31269a;
                C0650rh c0650rh = new C0650rh(2, nn1Var, (byte) 12);
                ox1Var.f26443n = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0650rh, ox1Var);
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
    /* JADX INFO: renamed from: b */
    public final Object m9440b(String str, pn1 pn1Var) {
        px1 px1Var;
        if (pn1Var instanceof px1) {
            px1Var = (px1) pn1Var;
            int i = px1Var.f28046o;
            if ((i & Integer.MIN_VALUE) != 0) {
                px1Var.f28046o = i - Integer.MIN_VALUE;
            } else {
                px1Var = new px1(this, pn1Var);
            }
        } else {
            px1Var = new px1(this, pn1Var);
        }
        Object objM6767t = px1Var.f28044m;
        int i2 = px1Var.f28046o;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6767t);
                ex2 data = this.f31269a.getData();
                px1Var.f28043l = str;
                px1Var.f28046o = 1;
                objM6767t = ld0.m6767t(data, px1Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6767t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = px1Var.f28043l;
                yy4.m12769w(objM6767t);
            }
            String str2 = (String) ((te5) objM6767t).m10259c(f31268c);
            if (str2 != null) {
                yv7 yv7Var = (yv7) this.f31270b.m2762b(yv7.Companion.serializer(), str2);
                e08 e08Var = yv7Var.f42436b;
                if (z14.m12812k(yv7Var.f42435a, f95.m3341i(str))) {
                    return e08Var;
                }
            }
        } catch (IOException | m48 unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: c */
    public final Object m9441c(String str, e08 e08Var, pn1 pn1Var) {
        qx1 qx1Var;
        wb4 ob4Var;
        if (pn1Var instanceof qx1) {
            qx1Var = (qx1) pn1Var;
            int i = qx1Var.f29504n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qx1Var.f29504n = i - Integer.MIN_VALUE;
            } else {
                qx1Var = new qx1(this, pn1Var);
            }
        } else {
            qx1Var = new qx1(this, pn1Var);
        }
        Object obj = qx1Var.f29502l;
        int i2 = qx1Var.f29504n;
        nn1 nn1Var = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                List<wb4> list = e08Var.f6992a;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                for (wb4 wb4Var : list) {
                    if (wb4Var instanceof vb4) {
                        j39 j39Var = ((vb4) wb4Var).f36830b;
                        ob4Var = new vb4(new j39(j39Var.f15651a, j39Var.f15652b, j39Var.f15653c, j39Var.f15654d, j39Var.f15655e, null, j39Var.f15663m, 4064));
                    } else if (wb4Var instanceof rb4) {
                        fb4 fb4Var = ((rb4) wb4Var).f30268b;
                        ob4Var = new rb4(new fb4(fb4Var.f9150a, fb4Var.f9151b, fb4Var.f9152c, fb4Var.f9155f));
                    } else {
                        if (!(wb4Var instanceof ob4)) {
                            fr2.m3615n();
                            return null;
                        }
                        wa4 wa4Var = ((ob4) wb4Var).f25141b;
                        ob4Var = new ob4(new wa4(872, wa4Var.f38437a, wa4Var.f38438b, wa4Var.f38439c, wa4Var.f38441e, wa4Var.f38444h));
                    }
                    arrayList.add(ob4Var);
                }
                yv7 yv7Var = new yv7(f95.m3341i(str), e08.m2724a(e08Var, arrayList, null, 2));
                String strM2764d = this.f31270b.m2764d(yv7.Companion.serializer(), yv7Var);
                gv1 gv1Var = this.f31269a;
                C0124d8 c0124d8 = new C0124d8(strM2764d, nn1Var, (byte) 3);
                qx1Var.f29504n = 1;
                Object objM3733T = fy4.m3733T(gv1Var, c0124d8, qx1Var);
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
}
