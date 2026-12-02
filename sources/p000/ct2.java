package p000;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct2 extends sq8 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ wt7 f5074e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ dt2 f5075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct2(String str, wt7 wt7Var, dt2 dt2Var) {
        super(str, true);
        this.f5074e = wt7Var;
        this.f5075f = dt2Var;
    }

    @Override // p000.sq8
    /* JADX INFO: renamed from: a */
    public final long mo283a() throws InterruptedException {
        vt7 vt7Var;
        wt7 wt7Var = this.f5074e;
        try {
            vt7Var = wt7Var.mo587d();
        } catch (Throwable th) {
            vt7Var = new vt7(wt7Var, th, 2);
        }
        dt2 dt2Var = this.f5075f;
        if (!((CopyOnWriteArrayList) dt2Var.f6672l).contains(wt7Var)) {
            return -1L;
        }
        ((LinkedBlockingDeque) dt2Var.f6673m).put(vt7Var);
        return -1L;
    }
}
