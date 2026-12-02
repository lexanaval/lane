package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jr5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f16704i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dc1 f16705j;

    public jr5(boolean z, dc1 dc1Var) {
        this.f16704i = z;
        this.f16705j = dc1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (!this.f16704i || !str.equals("Content-Length")) {
            C0333iz c0333iz = (C0333iz) this.f16705j.f5825k;
            c0333iz.getClass();
            qp4.m8861t(str);
            qp4.m8862u(str2, str);
            qp4.m8850i(c0333iz, str, str2);
        }
        return dc9.f5870a;
    }
}
