package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yy7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public long f42532m;

    /* JADX INFO: renamed from: n */
    public byte f42533n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f42534o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ zy7 f42535p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy7(zy7 zy7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42535p = zy7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        long j = ((wi9) obj).f38829a;
        yy7 yy7Var = new yy7(this.f42535p, (nn1) obj2);
        yy7Var.f42534o = j;
        return yy7Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        yy7 yy7Var = new yy7(this.f42535p, nn1Var);
        yy7Var.f42534o = ((wi9) obj).f38829a;
        return yy7Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        byte b = this.f42533n;
        zy7 zy7Var = this.f42535p;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            j = this.f42534o;
            ck5 ck5Var = zy7Var.f44111f;
            this.f42534o = j;
            this.f42533n = (byte) 1;
            obj = ck5Var.m1798b(j, this);
            if (obj != ap1Var) {
            }
            return ap1Var;
        }
        if (b == 1) {
            j = this.f42534o;
            yy4.m12769w(obj);
        } else {
            if (b == 2) {
                j2 = this.f42532m;
                j = this.f42534o;
                yy4.m12769w(obj);
                j3 = ((wi9) obj).f38829a;
                ck5 ck5Var2 = zy7Var.f44111f;
                long jM11537d = wi9.m11537d(j2, j3);
                this.f42534o = j;
                this.f42532m = j3;
                this.f42533n = (byte) 3;
                obj = ck5Var2.m1797a(jM11537d, j3, this);
                if (obj != ap1Var) {
                    j4 = j;
                    j5 = j3;
                }
                return ap1Var;
            }
            if (b != 3) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = this.f42532m;
            j4 = this.f42534o;
            yy4.m12769w(obj);
        }
        return new wi9(wi9.m11537d(j4, wi9.m11537d(j5, ((wi9) obj).f38829a)));
        long jM11537d2 = wi9.m11537d(j, ((wi9) obj).f38829a);
        this.f42534o = j;
        this.f42532m = jM11537d2;
        this.f42533n = (byte) 2;
        obj = zy7Var.m13166a(jM11537d2, this);
        if (obj != ap1Var) {
            j2 = jM11537d2;
            j3 = ((wi9) obj).f38829a;
            ck5 ck5Var3 = zy7Var.f44111f;
            long jM11537d3 = wi9.m11537d(j2, j3);
            this.f42534o = j;
            this.f42532m = j3;
            this.f42533n = (byte) 3;
            obj = ck5Var3.m1797a(jM11537d3, j3, this);
            if (obj != ap1Var) {
                j4 = j;
                j5 = j3;
                return new wi9(wi9.m11537d(j4, wi9.m11537d(j5, ((wi9) obj).f38829a)));
            }
        }
        return ap1Var;
    }
}
