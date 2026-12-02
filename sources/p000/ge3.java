package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ge3 extends so1 implements h32 {

    /* JADX INFO: renamed from: k */
    public final Handler f10961k;

    /* JADX INFO: renamed from: l */
    public final String f10962l;

    /* JADX INFO: renamed from: m */
    public final boolean f10963m;

    /* JADX INFO: renamed from: n */
    public final ge3 f10964n;

    public ge3(Handler handler, String str, boolean z) {
        this.f10961k = handler;
        this.f10962l = str;
        this.f10963m = z;
        this.f10964n = z ? this : new ge3(handler, str, true);
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: H */
    public final void mo3039H(long j, t61 t61Var) {
        RunnableC0172ek runnableC0172ek = new RunnableC0172ek((Object) t61Var, (Object) this, (byte) 18);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f10961k.postDelayed(runnableC0172ek, j)) {
            t61Var.m10090x(new sa3(this, runnableC0172ek, (byte) 3));
        } else {
            m4047c0(t61Var.f33424m, runnableC0172ek);
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        if (this.f10961k.post(runnable)) {
            return;
        }
        m4047c0(qo1Var, runnable);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: a0 */
    public final boolean mo841a0(qo1 qo1Var) {
        return (this.f10963m && z14.m12812k(Looper.myLooper(), this.f10961k.getLooper())) ? false : true;
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        ds7.m2495n(i);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m4047c0(qo1 qo1Var, Runnable runnable) {
        b04.m773k(qo1Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        f22 f22Var = p92.f26968a;
        b12.f1947k.mo840Y(qo1Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ge3)) {
            return false;
        }
        ge3 ge3Var = (ge3) obj;
        return ge3Var.f10961k == this.f10961k && ge3Var.f10963m == this.f10963m;
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: f */
    public final z92 mo3042f(long j, final Runnable runnable, qo1 qo1Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f10961k.postDelayed(runnable, j)) {
            return new z92() { // from class: fe3
                @Override // p000.z92
                /* JADX INFO: renamed from: a */
                public final void mo1627a() {
                    this.f9269i.f10961k.removeCallbacks(runnable);
                }
            };
        }
        m4047c0(qo1Var, runnable);
        return qm5.f28993i;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f10961k) ^ (this.f10963m ? 1231 : 1237);
    }

    @Override // p000.so1
    public final String toString() {
        ge3 ge3Var;
        String str;
        f22 f22Var = p92.f26968a;
        ge3 ge3Var2 = sv4.f32931a;
        if (this == ge3Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ge3Var = ge3Var2.f10964n;
            } catch (UnsupportedOperationException unused) {
                ge3Var = null;
            }
            str = this == ge3Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f10962l;
        if (string == null) {
            string = this.f10961k.toString();
        }
        if (!this.f10963m) {
            return string;
        }
        return string + ".immediate";
    }

    public ge3(Handler handler) {
        this(handler, null, false);
    }
}
