package p000;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xm2 extends mr9 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ mr9 f40593p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ThreadPoolExecutor f40594q;

    public xm2(mr9 mr9Var, ThreadPoolExecutor threadPoolExecutor) {
        this.f40593p = mr9Var;
        this.f40594q = threadPoolExecutor;
    }

    @Override // p000.mr9
    /* JADX INFO: renamed from: s */
    public final void mo7317s(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f40594q;
        try {
            this.f40593p.mo7317s(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000.mr9
    /* JADX INFO: renamed from: t */
    public final void mo7318t(s58 s58Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f40594q;
        try {
            this.f40593p.mo7318t(s58Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
