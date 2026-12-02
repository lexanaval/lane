package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hz9 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f13559a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasePendingResult f13560b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13561c;

    public hz9(gm9 gm9Var, BasePendingResult basePendingResult) {
        this.f13560b = basePendingResult;
        Objects.requireNonNull(gm9Var);
        this.f13561c = gm9Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4807a(Status status) {
        sq7 sq7Var;
        switch (this.f13559a) {
            case 0:
                if (status.f4791i > 0) {
                    ((vq8) this.f13561c).m11093a(status.f4793k != null ? new yn7(status) : new C0442lw(status));
                    return;
                }
                BasePendingResult basePendingResult = this.f13560b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                tt4.m10389o("Result has already been consumed.", !basePendingResult.f4802g);
                try {
                    if (!basePendingResult.f4797b.await(0L, timeUnit)) {
                        basePendingResult.m1939c(Status.f4789p);
                    }
                } catch (InterruptedException unused) {
                    basePendingResult.m1939c(Status.f4787n);
                }
                tt4.m10389o("Result is not ready.", basePendingResult.m1940d());
                synchronized (basePendingResult.f4796a) {
                    tt4.m10389o("Result has already been consumed.", !basePendingResult.f4802g);
                    tt4.m10389o("Result is not ready.", basePendingResult.m1940d());
                    sq7Var = basePendingResult.f4800e;
                    basePendingResult.f4800e = null;
                    basePendingResult.f4802g = true;
                    break;
                }
                if (basePendingResult.f4799d.getAndSet(null) != null) {
                    px7.m8567c();
                    return;
                } else {
                    tt4.m10387m(sq7Var);
                    ((vq8) this.f13561c).m11094b(null);
                    return;
                }
            default:
                ((Map) ((gm9) this.f13561c).f11497b).remove(this.f13560b);
                return;
        }
    }

    public hz9(BasePendingResult basePendingResult, vq8 vq8Var, de7 de7Var) {
        this.f13560b = basePendingResult;
        this.f13561c = vq8Var;
    }
}
