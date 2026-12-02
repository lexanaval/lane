package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ek1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7859i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n65 f7860j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ o55 f7861k;

    public /* synthetic */ ek1(n65 n65Var, o55 o55Var, byte b) {
        this.f7859i = b;
        this.f7860j = n65Var;
        this.f7861k = o55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f7859i;
        byte b2 = 0;
        byte b3 = 28;
        byte b4 = 1;
        o55 o55Var = this.f7861k;
        n65 n65Var = this.f7860j;
        switch (b) {
            case 0:
                if (!n65Var.m7434l()) {
                    if (n65Var.f23334A) {
                        if (!n65.m7424m(o55Var)) {
                            if (n65Var.m7433k(o55Var)) {
                                n65Var.f23334A = false;
                            }
                        }
                    }
                    n65Var.f23342e.getClass();
                }
                break;
            case 1:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 7, q85.m8670K0(new b85(b2)));
                break;
            case 2:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 12, q85.m8670K0(new b85(b4)));
                break;
            case 3:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 11, q85.m8670K0(new x35((byte) 29)));
                break;
            case 4:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 3, q85.m8670K0(new b85((byte) 3)));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 1, q85.m8670K0(new x35(b3)));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                n65Var.f23344g.m8673D0(o55Var, Integer.MIN_VALUE);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                n65Var.f23344g.m8673D0(o55Var, Integer.MIN_VALUE);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 1, q85.m8670K0(new x35(b3)));
                break;
            default:
                n65Var.f23344g.m8675F0(o55Var, Integer.MIN_VALUE, 9, q85.m8670K0(new b85((byte) 2)));
                break;
        }
    }
}
