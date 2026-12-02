package p000;

import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ml */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0468ml implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AtomicBoolean f22387i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ t61 f22388j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ vl7 f22389k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Executor f22390l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ CancellationSignal f22391m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ kc3 f22392n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0616ql f22393o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ck7 f22394p;

    public C0468ml(C0616ql c0616ql, t61 t61Var, kc3 kc3Var, ck7 ck7Var, vl7 vl7Var, CancellationSignal cancellationSignal, Executor executor, AtomicBoolean atomicBoolean) {
        this.f22387i = atomicBoolean;
        this.f22388j = t61Var;
        this.f22389k = vl7Var;
        this.f22390l = executor;
        this.f22391m = cancellationSignal;
        this.f22392n = kc3Var;
        this.f22393o = c0616ql;
        this.f22394p = ck7Var;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        if (dn4Var == dn4.ON_DESTROY) {
            C0616ql.m8743a(this.f22387i, this.f22388j, this.f22389k, this.f22390l, this.f22391m, this.f22392n, this.f22393o, this.f22394p, sc3.f32106a);
        }
    }
}
