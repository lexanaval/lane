package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f94 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9007i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lo2 f9008j;

    public /* synthetic */ f94(lo2 lo2Var, byte b) {
        this.f9007i = b;
        this.f9008j = lo2Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        d94 d94Var;
        yo7 yo7Var;
        byte b = this.f9007i;
        lo2 lo2Var = this.f9008j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof d94) {
                    d94Var = (d94) nn1Var;
                    int i = d94Var.f5708m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        d94Var.f5708m = i - Integer.MIN_VALUE;
                    } else {
                        d94Var = new d94(this, nn1Var);
                    }
                } else {
                    d94Var = new d94(this, nn1Var);
                }
                Object obj = d94Var.f5707l;
                int i2 = d94Var.f5708m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                y90 y90Var = new y90(fx2Var, (byte) 17);
                d94Var.f5708m = 1;
                lo2Var.mo418a(y90Var, d94Var);
                return ap1Var;
            default:
                if (nn1Var instanceof yo7) {
                    yo7Var = (yo7) nn1Var;
                    int i3 = yo7Var.f42162m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        yo7Var.f42162m = i3 - Integer.MIN_VALUE;
                    } else {
                        yo7Var = new yo7(this, nn1Var);
                    }
                } else {
                    yo7Var = new yo7(this, nn1Var);
                }
                Object obj2 = yo7Var.f42161l;
                int i4 = yo7Var.f42162m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        yy4.m12769w(obj2);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj2);
                y90 y90Var2 = new y90(fx2Var, (byte) 29);
                yo7Var.f42162m = 1;
                lo2Var.mo418a(y90Var2, yo7Var);
                return ap1Var;
        }
    }
}
