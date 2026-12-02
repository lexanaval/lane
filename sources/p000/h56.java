package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h56 {

    /* JADX INFO: renamed from: a */
    public static final we2 f12201a = new we2(new ci5(18), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m4383a(e56 e56Var, m83 m83Var, pn1 pn1Var) {
        f56 f56Var;
        if (pn1Var instanceof f56) {
            f56Var = (f56) pn1Var;
            int i = f56Var.f8849m;
            if ((i & Integer.MIN_VALUE) != 0) {
                f56Var.f8849m = i - Integer.MIN_VALUE;
            } else {
                f56Var = new f56(pn1Var);
            }
        } else {
            f56Var = new f56(pn1Var);
        }
        Object obj = f56Var.f8848l;
        int i2 = f56Var.f8849m;
        if (i2 != 0) {
            if (i2 == 1) {
                throw ov6.m8176d(obj);
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        yy4.m12769w(obj);
        if (!((nb5) e56Var).f23501i.f23514v) {
            fr2.m3618q("establishTextInputSession called from an unattached node");
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S = C0823w5.m11356S(e56Var);
        n16 n16Var = (n16) C0823w5.m11355R(e56Var).f33824J;
        n16Var.getClass();
        if (j15.m5433A(n16Var, f12201a) != null) {
            px7.m8567c();
        } else {
            f56Var.f8849m = 1;
            m4384b(viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S, m83Var, f56Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final void m4384b(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, m83 m83Var, pn1 pn1Var) {
        g56 g56Var;
        if (pn1Var instanceof g56) {
            g56Var = (g56) pn1Var;
            int i = g56Var.f10539m;
            if ((i & Integer.MIN_VALUE) != 0) {
                g56Var.f10539m = i - Integer.MIN_VALUE;
            } else {
                g56Var = new g56(pn1Var);
            }
        } else {
            g56Var = new g56(pn1Var);
        }
        Object obj = g56Var.f10538l;
        int i2 = g56Var.f10539m;
        if (i2 == 0) {
            yy4.m12769w(obj);
            g56Var.f10539m = 1;
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6845N(m83Var, g56Var);
        } else {
            if (i2 == 1) {
                throw ov6.m8176d(obj);
            }
            if (i2 == 2) {
                throw ov6.m8176d(obj);
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
