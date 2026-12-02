package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class by2 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3427m;

    /* JADX INFO: renamed from: n */
    public Object f3428n;

    /* JADX INFO: renamed from: o */
    public byte f3429o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f3430p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f3431q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f3432r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ by2(byte b, nn1 nn1Var, i83 i83Var) {
        super(3, nn1Var);
        this.f3427m = b;
        this.f3432r = i83Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f3427m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f3432r;
        switch (b) {
            case 0:
                by2 by2Var = new by2((m83) obj4, (nn1) obj3, (byte) 0);
                by2Var.f3430p = (fx2) obj;
                by2Var.f3431q = obj2;
                return by2Var.mo7w(dc9Var);
            case 1:
                by2 by2Var2 = new by2((byte) 1, (nn1) obj3, (o83) obj4);
                by2Var2.f3430p = (fx2) obj;
                by2Var2.f3431q = (Object[]) obj2;
                return by2Var2.mo7w(dc9Var);
            case 2:
                by2 by2Var3 = new by2((byte) 2, (nn1) obj3, (q83) obj4);
                by2Var3.f3430p = (fx2) obj;
                by2Var3.f3431q = (Object[]) obj2;
                return by2Var3.mo7w(dc9Var);
            case 3:
                by2 by2Var4 = new by2((n83) obj4, (nn1) obj3, (byte) 3);
                by2Var4.f3430p = (fx2) obj;
                by2Var4.f3431q = (Object[]) obj2;
                return by2Var4.mo7w(dc9Var);
            default:
                by2 by2Var5 = new by2((List) obj4, (nn1) obj3, (byte) 4);
                by2Var5.f3430p = (w38) obj;
                by2Var5.f3431q = (ho3) obj2;
                return by2Var5.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        Object objMo272m;
        Object objMo1172s;
        Object objMo25g;
        Object objMo11610a;
        byte b = this.f3427m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f3432r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                fx2 fx2Var = (fx2) this.f3430p;
                Object obj3 = this.f3431q;
                byte b2 = this.f3429o;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    this.f3430p = null;
                    this.f3431q = null;
                    this.f3428n = fx2Var;
                    this.f3429o = (byte) 1;
                    objMo5o = ((m83) obj2).mo5o(obj3, this);
                    if (objMo5o != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx2Var = (fx2) this.f3428n;
                yy4.m12769w(obj);
                objMo5o = obj;
                this.f3430p = null;
                this.f3431q = null;
                this.f3428n = null;
                this.f3429o = (byte) 2;
                if (fx2Var.mo104j(objMo5o, this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            case 1:
                fx2 fx2Var2 = (fx2) this.f3430p;
                Object[] objArr = (Object[]) this.f3431q;
                byte b3 = this.f3429o;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    Object obj4 = objArr[0];
                    Object obj5 = objArr[1];
                    Object obj6 = objArr[2];
                    this.f3430p = null;
                    this.f3431q = null;
                    this.f3428n = fx2Var2;
                    this.f3429o = (byte) 1;
                    objMo272m = ((o83) obj2).mo272m(obj4, obj5, obj6, this);
                    if (objMo272m != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx2Var2 = (fx2) this.f3428n;
                yy4.m12769w(obj);
                objMo272m = obj;
                this.f3430p = null;
                this.f3431q = null;
                this.f3428n = null;
                this.f3429o = (byte) 2;
                if (fx2Var2.mo104j(objMo272m, this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            case 2:
                fx2 fx2Var3 = (fx2) this.f3430p;
                Object[] objArr2 = (Object[]) this.f3431q;
                byte b4 = this.f3429o;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    q83 q83Var = (q83) obj2;
                    Object obj7 = objArr2[0];
                    Object obj8 = objArr2[1];
                    Object obj9 = objArr2[2];
                    Object obj10 = objArr2[3];
                    Object obj11 = objArr2[4];
                    this.f3430p = null;
                    this.f3431q = null;
                    this.f3428n = fx2Var3;
                    this.f3429o = (byte) 1;
                    objMo1172s = q83Var.mo1172s(obj7, obj8, obj9, obj10, obj11, this);
                    if (objMo1172s != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx2Var3 = (fx2) this.f3428n;
                yy4.m12769w(obj);
                objMo1172s = obj;
                this.f3430p = null;
                this.f3431q = null;
                this.f3428n = null;
                this.f3429o = (byte) 2;
                if (fx2Var3.mo104j(objMo1172s, this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            case 3:
                fx2 fx2Var4 = (fx2) this.f3430p;
                Object[] objArr3 = (Object[]) this.f3431q;
                byte b5 = this.f3429o;
                if (b5 == 0) {
                    yy4.m12769w(obj);
                    Object obj12 = objArr3[0];
                    Object obj13 = objArr3[1];
                    this.f3430p = null;
                    this.f3431q = null;
                    this.f3428n = fx2Var4;
                    this.f3429o = (byte) 1;
                    objMo25g = ((n83) obj2).mo25g(obj12, obj13, this);
                    if (objMo25g != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx2Var4 = (fx2) this.f3428n;
                yy4.m12769w(obj);
                objMo25g = obj;
                this.f3430p = null;
                this.f3431q = null;
                this.f3428n = null;
                this.f3429o = (byte) 2;
                if (fx2Var4.mo104j(objMo25g, this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            default:
                w38 w38Var = (w38) this.f3430p;
                ho3 ho3Var = (ho3) this.f3431q;
                byte b6 = this.f3429o;
                if (b6 == 0) {
                    yy4.m12769w(obj);
                    this.f3430p = null;
                    this.f3431q = null;
                    this.f3429o = (byte) 1;
                    objMo11610a = w38Var.f38085i.mo11610a(ho3Var, this);
                    if (objMo11610a == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (b6 != 1) {
                        if (b6 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        nm3 nm3Var = (nm3) this.f3428n;
                        yy4.m12769w(obj);
                        return nm3Var;
                    }
                    yy4.m12769w(obj);
                    objMo11610a = obj;
                }
                nm3 nm3Var2 = (nm3) objMo11610a;
                v02 v02VarM7669e = nm3Var2.m7669e();
                this.f3430p = null;
                this.f3431q = null;
                this.f3428n = nm3Var2;
                this.f3429o = (byte) 2;
                return im3.m5144b((List) obj2, v02VarM7669e, this) != ap1Var ? nm3Var2 : ap1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ by2(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f3427m = b;
        this.f3432r = obj;
    }
}
