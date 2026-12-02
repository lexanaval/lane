package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class su0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32873i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bz0 f32874j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f32875k;

    public /* synthetic */ su0(bz0 bz0Var, ef5 ef5Var, byte b) {
        this.f32873i = b;
        this.f32874j = bz0Var;
        this.f32875k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32873i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f32875k;
        bz0 bz0Var = this.f32874j;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                bool.booleanValue();
                if (!bz0Var.m1382b()) {
                    ef5Var.setValue(bool);
                }
                break;
            default:
                bool.getClass();
                if (!bz0Var.m1382b()) {
                    ef5Var.setValue(bool);
                }
                break;
        }
        return dc9Var;
    }
}
