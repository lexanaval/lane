package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22244i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ai8 f22245j;

    public /* synthetic */ mh8(ai8 ai8Var, byte b) {
        this.f22244i = b;
        this.f22245j = ai8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22244i;
        ai8 ai8Var = this.f22245j;
        byte b2 = 1;
        sn4 sn4Var = (sn4) obj;
        switch (b) {
            case 0:
                sn4Var.getClass();
                ai8Var.m320t(true);
                return new nh8(sn4Var, ai8Var, b2);
            default:
                sn4Var.getClass();
                ai8Var.m320t(true);
                return new nh8(sn4Var, ai8Var, (byte) 0);
        }
    }
}
