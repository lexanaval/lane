package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pq0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27666m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ byte[] f27667n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ lj0 f27668o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pq0(byte[] bArr, lj0 lj0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27666m = b;
        this.f27667n = bArr;
        this.f27668o = lj0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27666m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((pq0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27666m;
        lj0 lj0Var = this.f27668o;
        byte[] bArr = this.f27667n;
        switch (b) {
            case 0:
                return new pq0(bArr, lj0Var, nn1Var, (byte) 0);
            default:
                return new pq0(bArr, lj0Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f27666m;
        lj0 lj0Var = this.f27668o;
        byte[] bArr = this.f27667n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                break;
            default:
                yy4.m12769w(obj);
                break;
        }
        return Boolean.valueOf(rq0.m9380a(bArr, lj0Var));
    }
}
