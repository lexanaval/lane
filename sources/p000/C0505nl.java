package p000;

import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: nl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0505nl implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AtomicBoolean f24007i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ vl7 f24008j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Executor f24009k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ CancellationSignal f24010l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ kc3 f24011m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0616ql f24012n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ck7 f24013o;

    public C0505nl(AtomicBoolean atomicBoolean, vl7 vl7Var, Executor executor, CancellationSignal cancellationSignal, kc3 kc3Var, C0616ql c0616ql, ck7 ck7Var) {
        this.f24007i = atomicBoolean;
        this.f24008j = vl7Var;
        this.f24009k = executor;
        this.f24010l = cancellationSignal;
        this.f24011m = kc3Var;
        this.f24012n = c0616ql;
        this.f24013o = ck7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        if (this.f24007i.compareAndSet(false, true)) {
            C0616ql.m8744b(this.f24008j, this.f24009k, this.f24010l, this.f24011m, this.f24012n, this.f24013o);
        }
        return dc9.f5870a;
    }
}
