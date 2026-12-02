package p000;

/* JADX INFO: renamed from: fe */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0203fe implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9256i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ex2 f9257j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9258k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9259l;

    public /* synthetic */ C0203fe(ex2 ex2Var, Object obj, Object obj2, byte b) {
        this.f9256i = b;
        this.f9257j = ex2Var;
        this.f9258k = obj;
        this.f9259l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        C0091ce c0091ce;
        f60 f60Var;
        bq6 bq6Var;
        byte b = this.f9256i;
        byte b2 = 0;
        Object obj = this.f9259l;
        Object obj2 = this.f9258k;
        ex2 ex2Var = this.f9257j;
        nn1 nn1Var2 = null;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof C0091ce) {
                    c0091ce = (C0091ce) nn1Var;
                    int i = c0091ce.f4115m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0091ce.f4115m = i - Integer.MIN_VALUE;
                    } else {
                        c0091ce = new C0091ce(this, nn1Var);
                    }
                } else {
                    c0091ce = new C0091ce(this, nn1Var);
                }
                Object obj3 = c0091ce.f4114l;
                int i2 = c0091ce.f4115m;
                if (i2 != 0) {
                    if (i2 == 1) {
                        yy4.m12769w(obj3);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj3);
                C0166ee c0166ee = new C0166ee(fx2Var, (k96) obj2, (ef5) obj, b2);
                c0091ce.f4115m = 1;
                ((se7) ex2Var).mo418a(c0166ee, c0091ce);
                return ap1Var;
            case 1:
                if (nn1Var instanceof f60) {
                    f60Var = (f60) nn1Var;
                    int i3 = f60Var.f8875m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        f60Var.f8875m = i3 - Integer.MIN_VALUE;
                    } else {
                        f60Var = new f60(this, nn1Var);
                    }
                } else {
                    f60Var = new f60(this, nn1Var);
                }
                Object obj4 = f60Var.f8874l;
                int i4 = f60Var.f8875m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        yy4.m12769w(obj4);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj4);
                C0166ee c0166ee2 = new C0166ee((Object) fx2Var, obj2, obj, (byte) 4);
                f60Var.f8875m = 1;
                ((se7) ex2Var).mo418a(c0166ee2, f60Var);
                return ap1Var;
            case 2:
                Object objM342k = AbstractC0021ak.m342k(nn1Var, fx2Var, new by2(obj, nn1Var2, (byte) 3), new ex2[]{ex2Var, (ex2) obj2});
                return objM342k == ap1Var ? objM342k : dc9Var;
            default:
                if (nn1Var instanceof bq6) {
                    bq6Var = (bq6) nn1Var;
                    int i5 = bq6Var.f3130m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        bq6Var.f3130m = i5 - Integer.MIN_VALUE;
                    } else {
                        bq6Var = new bq6(this, nn1Var);
                    }
                } else {
                    bq6Var = new bq6(this, nn1Var);
                }
                Object obj5 = bq6Var.f3129l;
                int i6 = bq6Var.f3130m;
                if (i6 != 0) {
                    if (i6 == 1) {
                        yy4.m12769w(obj5);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj5);
                C0166ee c0166ee3 = new C0166ee((Object) fx2Var, obj2, obj, (byte) 12);
                bq6Var.f3130m = 1;
                ((se7) ex2Var).mo418a(c0166ee3, bq6Var);
                return ap1Var;
        }
    }
}
