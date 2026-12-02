package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc2 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17591i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zj7 f17592j;

    public /* synthetic */ kc2(zj7 zj7Var, byte b) {
        this.f17591i = b;
        this.f17592j = zj7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17591i;
        dc9 dc9Var = dc9.f5870a;
        zj7 zj7Var = this.f17592j;
        nt6 nt6Var = (nt6) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                nt6Var.m7707a();
                zj7Var.f43474i = fFloatValue;
                break;
            case 1:
                nt6Var.m7707a();
                zj7Var.f43474i = fFloatValue;
                break;
            case 2:
                nt6Var.m7707a();
                zj7Var.f43474i = fFloatValue;
                break;
            case 3:
                nt6Var.getClass();
                zj7Var.f43474i += fFloatValue;
                break;
            default:
                nt6Var.getClass();
                nt6Var.m7707a();
                zj7Var.f43474i += fFloatValue;
                break;
        }
        return dc9Var;
    }
}
