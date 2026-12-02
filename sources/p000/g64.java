package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g64 extends AbstractC0892y0 {

    /* JADX INFO: renamed from: f */
    public final g44 f10596f;

    /* JADX INFO: renamed from: g */
    public final int f10597g;

    /* JADX INFO: renamed from: h */
    public int f10598h;

    public g64(e44 e44Var, g44 g44Var) {
        super(e44Var, null);
        this.f10596f = g44Var;
        this.f10597g = g44Var.f10486i.size();
        this.f10598h = -1;
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: F */
    public final b54 mo3313F(String str) {
        str.getClass();
        return (b54) this.f10596f.f10486i.get(Integer.parseInt(str));
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: R */
    public final String mo3314R(g48 g48Var, int i) {
        g48Var.getClass();
        return String.valueOf(i);
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: T */
    public final b54 mo3315T() {
        return this.f10596f;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        g48Var.getClass();
        int i = this.f10598h;
        if (i >= this.f10597g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f10598h = i2;
        return i2;
    }
}
