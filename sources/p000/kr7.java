package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kr7 extends AbstractC0818w0 {

    /* JADX INFO: renamed from: k */
    public int f18513k;

    /* JADX INFO: renamed from: l */
    public int f18514l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ lr7 f18515m;

    public kr7(lr7 lr7Var) {
        this.f18515m = lr7Var;
        this.f18513k = lr7Var.f20278l;
        this.f18514l = lr7Var.f20277k;
    }

    @Override // p000.AbstractC0818w0
    /* JADX INFO: renamed from: a */
    public final void mo2869a() {
        int i = this.f18513k;
        if (i == 0) {
            this.f37883i = (byte) 2;
            return;
        }
        lr7 lr7Var = this.f18515m;
        Object[] objArr = lr7Var.f20275i;
        int i2 = this.f18514l;
        this.f37884j = objArr[i2];
        this.f37883i = (byte) 1;
        this.f18514l = (i2 + 1) % lr7Var.f20276j;
        this.f18513k = i - 1;
    }
}
