package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j64 extends mq7 implements n83 {

    /* JADX INFO: renamed from: k */
    public boolean f15778k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ uz1 f15779l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ is3 f15780m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j64(is3 is3Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f15780m = is3Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        j64 j64Var = new j64(this.f15780m, (nn1) obj3);
        j64Var.f15779l = (uz1) obj;
        return j64Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        is3 is3Var = this.f15780m;
        AbstractC0855x0 abstractC0855x0 = (AbstractC0855x0) is3Var.f15110c;
        uz1 uz1Var = this.f15779l;
        boolean z = this.f15778k;
        if (!z) {
            yy4.m12769w(obj);
            byte bM11747x = abstractC0855x0.m11747x();
            if (bM11747x == 1) {
                return is3Var.m5266i(true);
            }
            if (bM11747x == 0) {
                return is3Var.m5266i(false);
            }
            if (bM11747x != 6) {
                if (bM11747x == 8) {
                    return is3Var.m5264g();
                }
                AbstractC0855x0.m11731s(abstractC0855x0, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f15779l = null;
            this.f15778k = true;
            obj = is3Var.m5265h(uz1Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return (b54) obj;
    }
}
