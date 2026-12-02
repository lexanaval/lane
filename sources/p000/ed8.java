package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7558i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zj7 f7559j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f7560k;

    public /* synthetic */ ed8(zj7 zj7Var, y73 y73Var, byte b) {
        this.f7558i = b;
        this.f7559j = zj7Var;
        this.f7560k = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f7558i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f7560k;
        zj7 zj7Var = this.f7559j;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                float f = zj7Var.f43474i - fFloatValue;
                zj7Var.f43474i = f;
                y73Var.mo37c(Float.valueOf(f));
                break;
            default:
                float f2 = zj7Var.f43474i - fFloatValue;
                zj7Var.f43474i = f2;
                y73Var.mo37c(Float.valueOf(f2));
                break;
        }
        return dc9Var;
    }
}
