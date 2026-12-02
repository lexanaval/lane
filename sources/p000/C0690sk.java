package p000;

/* JADX INFO: renamed from: sk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0690sk implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32483i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r82 f32484j;

    public /* synthetic */ C0690sk(r82 r82Var, byte b) {
        this.f32483i = b;
        this.f32484j = r82Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32483i;
        r82 r82Var = this.f32484j;
        switch (b) {
            case 0:
                r82Var.show();
                return new C0198f9(r82Var, (byte) 1);
            default:
                if (r82Var.f30120n.f24974a) {
                    r82Var.f30119m.mo240b();
                }
                return dc9.f5870a;
        }
    }
}
