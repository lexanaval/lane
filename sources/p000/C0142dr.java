package p000;

/* JADX INFO: renamed from: dr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0142dr extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f6541m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f6542n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC0179er f6543o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f6544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0142dr(boolean z, AbstractC0179er abstractC0179er, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6542n = z;
        this.f6543o = abstractC0179er;
        this.f6544p = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((C0142dr) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new C0142dr(this.f6542n, this.f6543o, this.f6544p, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f6541m;
        if (b == 0) {
            yy4.m12769w(obj);
            ck5 ck5Var = this.f6543o.f8225i;
            ap1 ap1Var = ap1.f1423i;
            if (this.f6542n) {
                this.f6541m = (byte) 2;
                Object objM1797a = ck5Var.m1797a(this.f6544p, 0L, this);
                if (objM1797a != ap1Var) {
                    obj = objM1797a;
                    long j = ((wi9) obj).f38829a;
                }
            } else {
                this.f6541m = (byte) 1;
                Object objM1797a2 = ck5Var.m1797a(0L, this.f6544p, this);
                if (objM1797a2 != ap1Var) {
                    obj = objM1797a2;
                    long j2 = ((wi9) obj).f38829a;
                }
            }
            return ap1Var;
        }
        if (b == 1) {
            yy4.m12769w(obj);
            long j3 = ((wi9) obj).f38829a;
        } else {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            long j4 = ((wi9) obj).f38829a;
        }
        return dc9.f5870a;
    }
}
