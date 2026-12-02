package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d85 implements n85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5656i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n85 f5657j;

    public /* synthetic */ d85(n85 n85Var, byte b) {
        this.f5656i = b;
        this.f5657j = n85Var;
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        byte b = this.f5656i;
        n85 n85Var = this.f5657j;
        switch (b) {
            case 0:
                if (n65Var != null) {
                    throw new ClassCastException();
                }
                q85.m8668B0(null, o55Var, i, n85Var, new y35(i, o55Var));
                throw null;
            default:
                return q85.m8668B0(n65Var, o55Var, i, n85Var, new t25(n65Var, o55Var, i, (byte) 3));
        }
    }
}
