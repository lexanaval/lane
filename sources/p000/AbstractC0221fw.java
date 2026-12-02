package p000;

/* JADX INFO: renamed from: fw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0221fw {

    /* JADX INFO: renamed from: a */
    public static final i90 f10131a;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(xt7.class);
        try {
            r99VarM3568c = fk7.m3568c(xt7.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f10131a = new i90("LaneApiRoute", new n99(p91VarM3566a, r99VarM3568c));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final Object m3704a(w73 w73Var, y73 y73Var, nn1 nn1Var) {
        C0184ew c0184ew;
        if (nn1Var instanceof C0184ew) {
            c0184ew = (C0184ew) nn1Var;
            int i = c0184ew.f8482o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0184ew.f8482o = i - Integer.MIN_VALUE;
            } else {
                c0184ew = new C0184ew(nn1Var);
            }
        } else {
            c0184ew = new C0184ew(nn1Var);
        }
        Object obj = c0184ew.f8481n;
        int i2 = c0184ew.f8482o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                c0184ew.f8479l = w73Var;
                c0184ew.f8480m = (zo8) y73Var;
                c0184ew.f8482o = 1;
                Object objMo37c = y73Var.mo37c(c0184ew);
                return objMo37c != ap1Var ? objMo37c : ap1Var;
            }
            if (i2 == 1) {
                w73 w73Var2 = c0184ew.f8479l;
                yy4.m12769w(obj);
                return obj;
            }
            if (i2 == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (C0296hx e) {
            qo1 qo1Var = c0184ew.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (e.f13424i != ((Number) w73Var.mo240b()).longValue()) {
                throw new kd0(sk5.f32500i);
            }
            c0184ew.f8479l = null;
            c0184ew.f8480m = null;
            c0184ew.f8482o = 2;
            Object objMo37c2 = y73Var.mo37c(c0184ew);
            if (objMo37c2 != ap1Var) {
                return objMo37c2;
            }
        }
    }
}
