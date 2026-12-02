package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v75 implements m85 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f36702a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q85 f36703b;

    public /* synthetic */ v75(q85 q85Var, byte b) {
        this.f36702a = b;
        this.f36703b = q85Var;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: a */
    public final void mo197a(o55 o55Var, int i) {
        byte b = this.f36702a;
        byte b2 = 1;
        q85 q85Var = this.f36703b;
        switch (b) {
            case 0:
                q85Var.m8675F0(o55Var, i, 11, q85.m8670K0(new x35((byte) 29)));
                break;
            case 1:
                q85Var.m8673D0(o55Var, i);
                break;
            case 2:
                q85Var.m8675F0(o55Var, i, 3, q85.m8670K0(new b85((byte) 3)));
                break;
            case 3:
                q85Var.m8675F0(o55Var, i, 12, q85.m8670K0(new b85(b2)));
                break;
            case 4:
                q85Var.m8675F0(o55Var, i, 1, q85.m8670K0(new x35((byte) 28)));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                q85Var.m8675F0(o55Var, i, 9, q85.m8670K0(new b85((byte) 2)));
                break;
            default:
                q85Var.m8675F0(o55Var, i, 7, q85.m8670K0(new b85((byte) 0)));
                break;
        }
    }
}
