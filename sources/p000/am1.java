package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class am1 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ iw1 f1054i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Charset f1055j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ n99 f1056k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ n31 f1057l;

    public am1(iw1 iw1Var, Charset charset, n99 n99Var, n31 n31Var) {
        this.f1054i = iw1Var;
        this.f1055j = charset;
        this.f1056k = n99Var;
        this.f1057l = n31Var;
    }

    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) throws Throwable {
        Object objMo418a = this.f1054i.mo418a(new c81(fx2Var, this.f1055j, this.f1056k, this.f1057l), nn1Var);
        return objMo418a == ap1.f1423i ? objMo418a : dc9.f5870a;
    }
}
