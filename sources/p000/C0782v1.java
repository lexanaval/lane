package p000;

/* JADX INFO: renamed from: v1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0782v1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f36378m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ty7 f36379n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f36380o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f36381p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0782v1(ty7 ty7Var, float f, float f2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36379n = ty7Var;
        this.f36380o = f;
        this.f36381p = f2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((C0782v1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new C0782v1(this.f36379n, this.f36380o, this.f36381p, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f36378m;
        if (!z) {
            yy4.m12769w(obj);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f36380o)) << 32) | (((long) Float.floatToRawIntBits(this.f36381p)) & 4294967295L);
            this.f36378m = true;
            Object objM8581b = py7.m8581b(this.f36379n.f34867Z, jFloatToRawIntBits, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM8581b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
