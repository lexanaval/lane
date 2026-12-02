package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ne6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23724i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fx2 f23725j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f23726k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f23727l;

    public /* synthetic */ ne6(fx2 fx2Var, String str, String str2, byte b) {
        this.f23724i = b;
        this.f23725j = fx2Var;
        this.f23726k = str;
        this.f23727l = str2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        me6 me6Var;
        aq6 aq6Var;
        byte b = this.f23724i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f23727l;
        String str2 = this.f23726k;
        fx2 fx2Var = this.f23725j;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof me6) {
                    me6Var = (me6) nn1Var;
                    int i = me6Var.f22118m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        me6Var.f22118m = i - Integer.MIN_VALUE;
                    } else {
                        me6Var = new me6(this, nn1Var);
                    }
                } else {
                    me6Var = new me6(this, nn1Var);
                }
                Object obj2 = me6Var.f22117l;
                int i2 = me6Var.f22118m;
                if (i2 == 0) {
                    yy4.m12769w(obj2);
                    Boolean boolValueOf = Boolean.valueOf(bz4.m1399m((sa6) obj, str2, str));
                    me6Var.f22118m = 1;
                    return fx2Var.mo104j(boolValueOf, me6Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (i2 == 1) {
                    yy4.m12769w(obj2);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (nn1Var instanceof aq6) {
                    aq6Var = (aq6) nn1Var;
                    int i3 = aq6Var.f1488m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        aq6Var.f1488m = i3 - Integer.MIN_VALUE;
                    } else {
                        aq6Var = new aq6(this, nn1Var);
                    }
                } else {
                    aq6Var = new aq6(this, nn1Var);
                }
                Object obj3 = aq6Var.f1487l;
                int i4 = aq6Var.f1488m;
                if (i4 == 0) {
                    yy4.m12769w(obj3);
                    gm6 gm6VarM4668D = hq6.m4668D((sa6) obj, str2, str);
                    aq6Var.f1488m = 1;
                    return fx2Var.mo104j(gm6VarM4668D, aq6Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (i4 == 1) {
                    yy4.m12769w(obj3);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
