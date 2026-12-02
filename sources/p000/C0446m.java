package p000;

/* JADX INFO: renamed from: m */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0446m implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20618i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC0817w f20619j;

    public /* synthetic */ C0446m(AbstractC0817w abstractC0817w, byte b) {
        this.f20618i = b;
        this.f20619j = abstractC0817w;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f20618i;
        AbstractC0817w abstractC0817w = this.f20619j;
        switch (b) {
            case 0:
                nx3 nx3Var = (nx3) z14.m12822v(abstractC0817w, kx3.f18693a);
                if (nx3Var == null) {
                    vy3.m11157a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + nx3Var);
                }
                nx3 nx3Var2 = abstractC0817w.f37869G;
                abstractC0817w.f37869G = nx3Var;
                if (nx3Var2 != null && !z14.m12812k(nx3Var, nx3Var2)) {
                    j32 j32Var = abstractC0817w.f37872J;
                    if (j32Var != null) {
                        abstractC0817w.m5994o1(j32Var);
                    } else if (!abstractC0817w.f37879Q) {
                    }
                    abstractC0817w.f37872J = null;
                    abstractC0817w.m11228y1();
                }
                return dc9.f5870a;
            default:
                abstractC0817w.m11219C1();
                return Boolean.TRUE;
        }
    }
}
