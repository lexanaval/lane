package p000;

import android.app.PendingIntent;

/* JADX INFO: renamed from: c8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0085c8 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3825m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3826n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0085c8(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f3825m = b;
        this.f3826n = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) throws PendingIntent.CanceledException {
        byte b = this.f3825m;
        byte b2 = 3;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Number) obj2).longValue();
                return new C0085c8(this.f3826n, (nn1) obj3, (byte) 0).mo7w(dc9Var);
            case 1:
                C0085c8 c0085c8 = new C0085c8((int) b2, (nn1) obj3, (byte) 1);
                c0085c8.f3826n = (ho3) obj;
                c0085c8.mo7w(dc9Var);
                return null;
            case 2:
                new C0085c8(this.f3826n, (nn1) obj3, (byte) 2).mo7w(dc9Var);
                return dc9Var;
            case 3:
                t07 t07Var = (t07) obj;
                ((Number) obj2).longValue();
                new C0085c8(b2, (nn1) obj3, b2).f3826n = t07Var;
                yy4.m12769w(dc9Var);
                return t07Var;
            default:
                ((Number) obj2).floatValue();
                new C0085c8(this.f3826n, (nn1) obj3, (byte) 4).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws PendingIntent.CanceledException {
        byte b = this.f3825m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return ((C0197f8) this.f3826n).f8952b.mo240b();
            case 1:
                ho3 ho3Var = (ho3) this.f3826n;
                yy4.m12769w(obj);
                if (ho3Var.f13113f.m12204d(iy0.f15353a) == null) {
                    return null;
                }
                px7.m8567c();
                return null;
            case 2:
                yy4.m12769w(obj);
                ((xj7) this.f3826n).f40405i = true;
                return dc9Var;
            case 3:
                t07 t07Var = (t07) this.f3826n;
                yy4.m12769w(obj);
                return t07Var;
            default:
                yy4.m12769w(obj);
                ((dc8) this.f3826n).f5865o.mo240b();
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0085c8(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f3825m = b;
    }
}
