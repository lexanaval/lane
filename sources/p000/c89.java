package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c89 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3906i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ b89 f3907j;

    public /* synthetic */ c89(b89 b89Var, byte b) {
        this.f3906i = b;
        this.f3907j = b89Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f3906i;
        b89 b89Var = this.f3907j;
        switch (b) {
            case 0:
                return new d89(b89Var, (byte) 1);
            default:
                return new d89(b89Var, (byte) 0);
        }
    }
}
