package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16840i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ww8 f16841j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f16842k;

    public /* synthetic */ jw0(ww8 ww8Var, y73 y73Var, byte b) {
        this.f16840i = b;
        this.f16841j = ww8Var;
        this.f16842k = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f16840i;
        y73 y73Var = this.f16842k;
        ww8 ww8Var = this.f16841j;
        switch (b) {
            case 0:
                sw8 sw8Var = (sw8) obj;
                if (ww8Var != null) {
                    ww8Var.f39369a.setValue(sw8Var);
                }
                if (y73Var != null) {
                    y73Var.mo37c(sw8Var);
                }
                return dc9.f5870a;
            default:
                ww8Var.f39371c.add(y73Var);
                return new f90(ww8Var, y73Var, (byte) 22);
        }
    }
}
