package p000;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ni2 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f23867m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f23868n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f23869o;

    /* JADX INFO: renamed from: p */
    public Object f23870p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f23871q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f23872r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f23873s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni2(l86 l86Var, h76 h76Var, cb6 cb6Var, i76 i76Var, long j, nn1 nn1Var) {
        super(1, nn1Var);
        this.f23870p = l86Var;
        this.f23871q = h76Var;
        this.f23872r = cb6Var;
        this.f23873s = i76Var;
        this.f23869o = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f23867m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ni2) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f23867m;
        Object obj = this.f23873s;
        Object obj2 = this.f23872r;
        Object obj3 = this.f23871q;
        switch (b) {
            case 0:
                return new ni2((zi2) obj3, (Map) obj2, (t07) obj, this.f23869o, nn1Var);
            default:
                return new ni2((l86) this.f23870p, (h76) obj3, (cb6) obj2, (i76) obj, this.f23869o, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws ji2 {
        zi2 zi2Var;
        byte b = this.f23867m;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f23869o;
        Object obj2 = this.f23873s;
        Object obj3 = this.f23871q;
        ap1 ap1Var = ap1.f1423i;
        Object obj4 = this.f23872r;
        switch (b) {
            case 0:
                boolean z = this.f23868n;
                if (!z) {
                    yy4.m12769w(obj);
                    zi2 zi2Var2 = (zi2) obj3;
                    Long l = new Long(j);
                    this.f23870p = zi2Var2;
                    this.f23868n = true;
                    Object objMo272m = zi2Var2.f43411f.mo272m(xb1.m12040T0(((Map) obj4).values()), (t07) obj2, l, this);
                    if (objMo272m == ap1Var) {
                        return ap1Var;
                    }
                    obj = objMo272m;
                    zi2Var = zi2Var2;
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zi2Var = (zi2) this.f23870p;
                    yy4.m12769w(obj);
                }
                Set set = zi2.f43405q;
                zi2Var.getClass();
                zi2.m12970f(null, (qq7) obj);
                return dc9Var;
            default:
                cb6 cb6Var = (cb6) obj4;
                l86 l86Var = (l86) this.f23870p;
                boolean z2 = this.f23868n;
                if (!z2) {
                    yy4.m12769w(obj);
                    y22 y22VarM6615J = l86Var.m6615J(((h76) obj3).f12329b, cb6Var);
                    if (y22VarM6615J != null) {
                        this.f23868n = true;
                        obj = y22VarM6615J.mo3488P(this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    }
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (l86.m6598V(l86Var, (i76) obj2, cb6Var, j)) {
                        return dc9Var;
                    }
                    throw new CancellationException("Preload replaced");
                }
                if (!z2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qo1 qo1Var2 = this.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
                if (l86.m6598V(l86Var, (i76) obj2, cb6Var, j)) {
                    return dc9Var;
                }
                throw new CancellationException("Preload replaced");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni2(zi2 zi2Var, Map map, t07 t07Var, long j, nn1 nn1Var) {
        super(1, nn1Var);
        this.f23871q = zi2Var;
        this.f23872r = map;
        this.f23873s = t07Var;
        this.f23869o = j;
    }
}
