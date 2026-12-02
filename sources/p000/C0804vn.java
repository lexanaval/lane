package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: vn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0804vn implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37320i;

    /* JADX INFO: renamed from: j */
    public Object f37321j;

    public /* synthetic */ C0804vn(Object obj, byte b) {
        this.f37320i = b;
        this.f37321j = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f37320i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k36.m5998j((k36) obj, (l36) this.f37321j, 0, 0);
                break;
            case 1:
                ((u61) this.f37321j).cancel();
                break;
            case 2:
                ((ye7) this.f37321j).m12625c();
                break;
            case 3:
                ((t61) this.f37321j).mo913k(dc9Var);
                break;
            case 4:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, ho0.m4634g(((yp0) this.f37321j).f42176b.f25974b));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                tt6 tt6Var = (tt6) this.f37321j;
                if (tt6Var != null) {
                    tt6Var.f34654k = zBooleanValue;
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Throwable th = (Throwable) obj;
                ep8 ep8Var = (ep8) this.f37321j;
                t61 t61Var = ep8Var.f8174k;
                if (t61Var != null) {
                    t61Var.mo9633a(th);
                }
                ep8Var.f8174k = null;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                float[] fArr = ((l15) obj).f18932a;
                be4 be4Var = (be4) this.f37321j;
                if (be4Var.mo639g()) {
                    C0863x8.m11930E(be4Var).mo641j(be4Var, fArr);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((z92) this.f37321j).mo1627a();
                break;
            default:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    CancellationException cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException(th2.getMessage());
                    }
                    ((r34) this.f37321j).mo868E(cancellationException);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0804vn() {
        this.f37320i = (byte) 5;
    }
}
