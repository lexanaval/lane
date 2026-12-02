package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tv1 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34719i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ex2 f34720j;

    public /* synthetic */ tv1(ex2 ex2Var, byte b) {
        this.f34719i = b;
        this.f34720j = ex2Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        rv1 rv1Var;
        dx1 dx1Var;
        pv4 pv4Var;
        byte b = this.f34719i;
        dc9 dc9Var = dc9.f5870a;
        ex2 ex2Var = this.f34720j;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof rv1) {
                    rv1Var = (rv1) nn1Var;
                    int i = rv1Var.f31181m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        rv1Var.f31181m = i - Integer.MIN_VALUE;
                    } else {
                        rv1Var = new rv1(this, nn1Var);
                    }
                } else {
                    rv1Var = new rv1(this, nn1Var);
                }
                Object obj = rv1Var.f31180l;
                int i2 = rv1Var.f31181m;
                if (i2 == 0) {
                    yy4.m12769w(obj);
                    y90 y90Var = new y90(fx2Var, (byte) 2);
                    rv1Var.f31181m = 1;
                    if (ex2Var.mo418a(y90Var, rv1Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 1:
                if (nn1Var instanceof dx1) {
                    dx1Var = (dx1) nn1Var;
                    int i3 = dx1Var.f6823m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        dx1Var.f6823m = i3 - Integer.MIN_VALUE;
                    } else {
                        dx1Var = new dx1(this, nn1Var);
                    }
                } else {
                    dx1Var = new dx1(this, nn1Var);
                }
                Object obj2 = dx1Var.f6822l;
                int i4 = dx1Var.f6823m;
                if (i4 == 0) {
                    yy4.m12769w(obj2);
                    y90 y90Var2 = new y90(fx2Var, (byte) 5);
                    dx1Var.f6823m = 1;
                    if (ex2Var.mo418a(y90Var2, dx1Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i4 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj2);
                }
                return dc9Var;
            case 2:
                Object objMo418a = ex2Var.mo418a(new s10(new ak7(), fx2Var, (byte) 3), nn1Var);
                return objMo418a == ap1Var ? objMo418a : dc9Var;
            default:
                if (nn1Var instanceof pv4) {
                    pv4Var = (pv4) nn1Var;
                    int i5 = pv4Var.f27944m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        pv4Var.f27944m = i5 - Integer.MIN_VALUE;
                    } else {
                        pv4Var = new pv4(this, nn1Var);
                    }
                } else {
                    pv4Var = new pv4(this, nn1Var);
                }
                Object obj3 = pv4Var.f27943l;
                int i6 = pv4Var.f27944m;
                if (i6 == 0) {
                    yy4.m12769w(obj3);
                    y90 y90Var3 = new y90(fx2Var, (byte) 20);
                    pv4Var.f27944m = 1;
                    if (ex2Var.mo418a(y90Var3, pv4Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i6 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj3);
                }
                return dc9Var;
        }
    }
}
