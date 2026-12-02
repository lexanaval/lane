package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ss6 extends y95 {

    /* JADX INFO: renamed from: d */
    public static final ss6 f32811d = new ss6((byte) 0);

    /* JADX INFO: renamed from: e */
    public static final ss6 f32812e = new ss6((byte) 1);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte f32813c;

    public /* synthetic */ ss6(byte b) {
        this.f32813c = b;
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: D */
    public final boolean mo9414D(int i) {
        switch (this.f32813c) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: Q */
    public final y95 mo9415Q() {
        byte b = this.f32813c;
        return this;
    }

    public final String toString() {
        switch (this.f32813c) {
            case 0:
                return "(false)";
            default:
                return "";
        }
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: y */
    public final boolean mo9416y(y95 y95Var) {
        byte b = this.f32813c;
        y95Var.getClass();
        switch (b) {
            case 0:
                return this == y95Var;
            default:
                return this == y95Var;
        }
    }
}
