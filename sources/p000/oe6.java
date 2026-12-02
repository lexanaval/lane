package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oe6 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25252i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ se7 f25253j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f25254k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f25255l;

    public /* synthetic */ oe6(se7 se7Var, String str, String str2, byte b) {
        this.f25252i = b;
        this.f25253j = se7Var;
        this.f25254k = str;
        this.f25255l = str2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        le6 le6Var;
        zp6 zp6Var;
        byte b = this.f25252i;
        String str = this.f25255l;
        String str2 = this.f25254k;
        se7 se7Var = this.f25253j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (nn1Var instanceof le6) {
                    le6Var = (le6) nn1Var;
                    int i = le6Var.f19646m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        le6Var.f19646m = i - Integer.MIN_VALUE;
                    } else {
                        le6Var = new le6(this, nn1Var);
                    }
                } else {
                    le6Var = new le6(this, nn1Var);
                }
                Object obj = le6Var.f19645l;
                int i2 = le6Var.f19646m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ne6 ne6Var = new ne6(fx2Var, str2, str, (byte) 0);
                le6Var.f19646m = 1;
                se7Var.mo418a(ne6Var, le6Var);
                return ap1Var;
            default:
                if (nn1Var instanceof zp6) {
                    zp6Var = (zp6) nn1Var;
                    int i3 = zp6Var.f43727m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        zp6Var.f43727m = i3 - Integer.MIN_VALUE;
                    } else {
                        zp6Var = new zp6(this, nn1Var);
                    }
                } else {
                    zp6Var = new zp6(this, nn1Var);
                }
                Object obj2 = zp6Var.f43726l;
                int i4 = zp6Var.f43727m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        yy4.m12769w(obj2);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj2);
                ne6 ne6Var2 = new ne6(fx2Var, str2, str, b2);
                zp6Var.f43727m = 1;
                se7Var.mo418a(ne6Var2, zp6Var);
                return ap1Var;
        }
    }
}
