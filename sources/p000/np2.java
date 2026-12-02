package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class np2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f24185j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f24186k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np2(y73 y73Var, byte b) {
        super(1);
        this.f24185j = b;
        this.f24186k = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24185j;
        y73 y73Var = this.f24186k;
        switch (b) {
            case 0:
                return new p04(((long) ((Number) y73Var.mo37c(Integer.valueOf((int) (((x04) obj).f39501a >> 32)))).intValue()) << 32);
            case 1:
                return new p04(((long) ((Number) y73Var.mo37c(Integer.valueOf((int) (((x04) obj).f39501a & 4294967295L)))).intValue()) & 4294967295L);
            case 2:
                return new p04(((long) ((Number) y73Var.mo37c(Integer.valueOf((int) (((x04) obj).f39501a >> 32)))).intValue()) << 32);
            default:
                return new p04(((long) ((Number) y73Var.mo37c(Integer.valueOf((int) (((x04) obj).f39501a & 4294967295L)))).intValue()) & 4294967295L);
        }
    }
}
