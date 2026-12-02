package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fy2 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10210i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f10211j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ck7 f10212k;

    public /* synthetic */ fy2(m83 m83Var, ck7 ck7Var, byte b) {
        this.f10210i = b;
        this.f10211j = m83Var;
        this.f10212k = ck7Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        ey2 ey2Var;
        iy2 iy2Var;
        byte b = this.f10210i;
        ck7 ck7Var = this.f10212k;
        dc9 dc9Var = dc9.f5870a;
        m83 m83Var = this.f10211j;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof ey2) {
                    ey2Var = (ey2) nn1Var;
                    int i = ey2Var.f8584m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ey2Var.f8584m = i - Integer.MIN_VALUE;
                    } else {
                        ey2Var = new ey2(this, nn1Var);
                    }
                } else {
                    ey2Var = new ey2(this, nn1Var);
                }
                Object objMo5o = ey2Var.f8583l;
                int i2 = ey2Var.f8584m;
                if (i2 == 0) {
                    yy4.m12769w(objMo5o);
                    ey2Var.f8586o = obj;
                    ey2Var.f8584m = 1;
                    objMo5o = m83Var.mo5o(obj, ey2Var);
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = ey2Var.f8586o;
                    yy4.m12769w(objMo5o);
                }
                if (!((Boolean) objMo5o).booleanValue()) {
                    return dc9Var;
                }
                ck7Var.f4584i = obj;
                throw new C0225g(this);
            default:
                if (nn1Var instanceof iy2) {
                    iy2Var = (iy2) nn1Var;
                    int i3 = iy2Var.f15357m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        iy2Var.f15357m = i3 - Integer.MIN_VALUE;
                    } else {
                        iy2Var = new iy2(this, nn1Var);
                    }
                } else {
                    iy2Var = new iy2(this, nn1Var);
                }
                Object objMo5o2 = iy2Var.f15356l;
                int i4 = iy2Var.f15357m;
                if (i4 == 0) {
                    yy4.m12769w(objMo5o2);
                    iy2Var.f15359o = obj;
                    iy2Var.f15357m = 1;
                    objMo5o2 = m83Var.mo5o(obj, iy2Var);
                    if (objMo5o2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i4 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = iy2Var.f15359o;
                    yy4.m12769w(objMo5o2);
                }
                if (!((Boolean) objMo5o2).booleanValue()) {
                    return dc9Var;
                }
                ck7Var.f4584i = obj;
                throw new C0225g(this);
        }
    }
}
