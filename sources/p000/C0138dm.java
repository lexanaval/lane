package p000;

/* JADX INFO: renamed from: dm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0138dm extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ lj4 f6352p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0138dm(lj4 lj4Var) {
        super(1, C0863x8.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f6352p = lj4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        float[] fArr = ((l15) obj).f18932a;
        be4 be4Var = (be4) this.f6352p.f19940z.getValue();
        if (be4Var != null) {
            if (!be4Var.mo639g()) {
                be4Var = null;
            }
            if (be4Var != null) {
                be4Var.mo640i(fArr);
            }
        }
        return dc9.f5870a;
    }
}
