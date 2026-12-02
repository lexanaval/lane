package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class no6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public byte f24149m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ wo6 f24150n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f24151o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f24152p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f24153q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ jk4 f24154r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f24155s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no6(wo6 wo6Var, String str, long j, boolean z, jk4 jk4Var, String str2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f24150n = wo6Var;
        this.f24151o = str;
        this.f24152p = j;
        this.f24153q = z;
        this.f24154r = jk4Var;
        this.f24155s = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((no6) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new no6(this.f24150n, this.f24151o, this.f24152p, this.f24153q, this.f24154r, this.f24155s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f24149m;
        if (b != 0) {
            if (b == 1) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            if (b == 2) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        long j = this.f24152p;
        wo6 wo6Var = this.f24150n;
        String str = this.f24151o;
        if (!wo6Var.m11638Q(j, str) || wo6Var.f39054b.f14301A) {
            return new nq7(sk5.f32500i);
        }
        ap1 ap1Var = ap1.f1423i;
        boolean z = this.f24153q;
        jk4 jk4Var = this.f24154r;
        String str2 = this.f24155s;
        if (z) {
            this.f24149m = (byte) 1;
            Object objM11639R = wo6Var.m11639R(this.f24152p, this, jk4Var, str2, str);
            if (objM11639R != ap1Var) {
                obj = objM11639R;
                return (qq7) obj;
            }
        } else {
            this.f24149m = (byte) 2;
            Object objM11636M = wo6Var.m11636M(this.f24152p, this, jk4Var, str2, str);
            if (objM11636M != ap1Var) {
                obj = objM11636M;
                return (qq7) obj;
            }
        }
        return ap1Var;
    }
}
