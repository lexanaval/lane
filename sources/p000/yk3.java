package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yk3 extends nb5 implements qt6 {

    /* JADX INFO: renamed from: w */
    public ee5 f41987w;

    /* JADX INFO: renamed from: x */
    public sk3 f41988x;

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        if (gt6Var == gt6.f11791j) {
            byte b = ft6Var.f9988f;
            nn1 nn1Var = null;
            if (b == 4) {
                e65.m2776G(m7465b1(), null, null, new xk3(this, nn1Var, (byte) 0), 3);
            } else if (b == 5) {
                e65.m2776G(m7465b1(), null, null, new xk3(this, nn1Var, (byte) 1), 3);
            }
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        m12661p1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m12661p1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n1 */
    public final Object m12659n1(pn1 pn1Var) throws Throwable {
        vk3 vk3Var;
        sk3 sk3Var;
        if (pn1Var instanceof vk3) {
            vk3Var = (vk3) pn1Var;
            int i = vk3Var.f37219o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vk3Var.f37219o = i - Integer.MIN_VALUE;
            } else {
                vk3Var = new vk3(this, pn1Var);
            }
        } else {
            vk3Var = new vk3(this, pn1Var);
        }
        Object obj = vk3Var.f37217m;
        int i2 = vk3Var.f37219o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (this.f41988x == null) {
                sk3 sk3Var2 = new sk3();
                ee5 ee5Var = this.f41987w;
                vk3Var.f37216l = sk3Var2;
                vk3Var.f37219o = 1;
                Object objM2885a = ee5Var.m2885a(sk3Var2, vk3Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM2885a == ap1Var) {
                    return ap1Var;
                }
                sk3Var = sk3Var2;
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        sk3Var = vk3Var.f37216l;
        yy4.m12769w(obj);
        this.f41988x = sk3Var;
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o1 */
    public final Object m12660o1(pn1 pn1Var) throws Throwable {
        wk3 wk3Var;
        if (pn1Var instanceof wk3) {
            wk3Var = (wk3) pn1Var;
            int i = wk3Var.f38869n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wk3Var.f38869n = i - Integer.MIN_VALUE;
            } else {
                wk3Var = new wk3(this, pn1Var);
            }
        } else {
            wk3Var = new wk3(this, pn1Var);
        }
        Object obj = wk3Var.f38867l;
        int i2 = wk3Var.f38869n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            sk3 sk3Var = this.f41988x;
            if (sk3Var != null) {
                tk3 tk3Var = new tk3(sk3Var);
                ee5 ee5Var = this.f41987w;
                wk3Var.f38869n = 1;
                Object objM2885a = ee5Var.m2885a(tk3Var, wk3Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM2885a == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f41988x = null;
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m12661p1() {
        sk3 sk3Var = this.f41988x;
        if (sk3Var != null) {
            this.f41987w.m2886b(new tk3(sk3Var));
            this.f41988x = null;
        }
    }
}
