package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class re5 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public v93 f30363k;

    /* JADX INFO: renamed from: l */
    public se5 f30364l;

    /* JADX INFO: renamed from: m */
    public long[] f30365m;

    /* JADX INFO: renamed from: n */
    public int f30366n;

    /* JADX INFO: renamed from: o */
    public boolean f30367o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ nn1 f30368p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ se5 f30369q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ v93 f30370r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re5(se5 se5Var, v93 v93Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30369q = se5Var;
        this.f30370r = v93Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((re5) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        re5 re5Var = new re5(this.f30369q, this.f30370r, nn1Var);
        re5Var.f30368p = (nn1) obj;
        return re5Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        b48 b48Var;
        se5 se5Var;
        long[] jArr;
        int i;
        v93 v93Var;
        boolean z = this.f30367o;
        if (!z) {
            yy4.m12769w(obj);
            b48Var = (b48) this.f30368p;
            se5Var = this.f30369q;
            qe5 qe5Var = se5Var.f32180j;
            jArr = qe5Var.f28686c;
            i = qe5Var.f28688e;
            v93Var = this.f30370r;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.f30366n;
            jArr = this.f30365m;
            se5Var = this.f30364l;
            v93Var = this.f30363k;
            b48Var = (b48) this.f30368p;
            yy4.m12769w(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return dc9.f5870a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        v93Var.f36788j = i;
        Object obj2 = se5Var.f32180j.f28685b[i];
        this.f30368p = b48Var;
        this.f30363k = v93Var;
        this.f30364l = se5Var;
        this.f30365m = jArr;
        this.f30366n = i2;
        this.f30367o = true;
        b48Var.m912d(this, obj2);
        return ap1.f1423i;
    }
}
