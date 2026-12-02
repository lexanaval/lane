package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tz3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34893i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f34894j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ l36 f34895k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f34896l;

    public /* synthetic */ tz3(int i, l36 l36Var, int i2) {
        this.f34893i = (byte) 1;
        this.f34894j = i;
        this.f34895k = l36Var;
        this.f34896l = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f34893i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f34896l;
        int i2 = this.f34894j;
        l36 l36Var = this.f34895k;
        k36 k36Var = (k36) obj;
        switch (b) {
            case 0:
                k36Var.m6007f(l36Var, i2, i, 0.0f);
                break;
            case 1:
                k36Var.m6007f(l36Var, j15.m5435C((i2 - l36Var.f19043i) / 2.0f), j15.m5435C((i - l36Var.f19044j) / 2.0f), 0.0f);
                break;
            default:
                k36Var.m6007f(l36Var, i2, i, 0.0f);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ tz3(l36 l36Var, int i, int i2, byte b) {
        this.f34893i = b;
        this.f34895k = l36Var;
        this.f34894j = i;
        this.f34896l = i2;
    }
}
