package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ft7 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9989i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ it7 f9990j;

    public /* synthetic */ ft7(it7 it7Var, byte b) {
        this.f9989i = b;
        this.f9990j = it7Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3664a(t07 t07Var, nn1 nn1Var) {
        gt7 gt7Var;
        xf8 xf8Var;
        if (nn1Var instanceof gt7) {
            gt7Var = (gt7) nn1Var;
            int i = gt7Var.f11797o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt7Var.f11797o = i - Integer.MIN_VALUE;
            } else {
                gt7Var = new gt7(this, nn1Var);
            }
        } else {
            gt7Var = new gt7(this, nn1Var);
        }
        Object objM8421b = gt7Var.f11795m;
        int i2 = gt7Var.f11797o;
        it7 it7Var = this.f9990j;
        if (i2 == 0) {
            yy4.m12769w(objM8421b);
            pg7 pg7Var = it7Var.f15196g;
            if (pg7Var != null) {
                gt7Var.f11794l = t07Var;
                gt7Var.f11797o = 1;
                objM8421b = pg7Var.m8421b(gt7Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM8421b == ap1Var) {
                    return ap1Var;
                }
            }
            if (t07Var == null) {
                xf8Var = it7Var.f15206q;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                it7Var.f15206q = null;
                it7Var.f15193d.m10011j();
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t07Var = gt7Var.f11794l;
        yy4.m12769w(objM8421b);
        if (t07Var == null) {
            xf8Var = it7Var.f15206q;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            it7Var.f15206q = null;
            it7Var.f15193d.m10011j();
        }
        return dc9.f5870a;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        switch (this.f9989i) {
            case 0:
                u27 u27Var = (u27) obj;
                t17 t17Var = this.f9990j.f15193d;
                t17Var.f33240m.m7181m(null, new t48(u27Var.f35020a, u27Var.f35022c, u27Var.f35021b, u27Var.f35023d));
                return dc9.f5870a;
            default:
                return m3664a((t07) obj, nn1Var);
        }
    }
}
