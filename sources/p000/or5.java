package p000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or5 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ nr5 f26129a;

    public or5(nr5 nr5Var) {
        this.f26129a = nr5Var;
    }

    public final void onBackCancelled() {
        nr5 nr5Var = this.f26129a;
        s58 s58Var = nr5Var.f25557a;
        if (s58Var == null) {
            fr2.m3619r("This input is not added to any dispatcher.");
            return;
        }
        if (!nr5Var.f25558b) {
            s58Var.m9631y(nr5Var, null);
        }
        pj5 pj5Var = (pj5) s58Var.f31636k;
        if (nr5Var.equals(pj5Var.f27380h) && -1 == pj5Var.f27379g) {
            mj5 mj5VarM8438c = pj5Var.f27378f;
            if (mj5VarM8438c == null) {
                mj5VarM8438c = pj5Var.m8438c(-1);
            }
            pj5Var.f27378f = null;
            pj5Var.f27379g = 0;
            pj5Var.f27380h = null;
            if (mj5VarM8438c != null) {
                mj5VarM8438c.mo7204a();
            }
            pj5Var.f27373a.m7181m(null, qj5.f28895b);
        }
        nr5Var.f25558b = false;
    }

    public final void onBackInvoked() {
        this.f26129a.m8044a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        kj5 kj5VarM5853a = jt4.m5853a(backEvent);
        nr5 nr5Var = this.f26129a;
        s58 s58Var = nr5Var.f25557a;
        if (s58Var == null) {
            fr2.m3619r("This input is not added to any dispatcher.");
            return;
        }
        if (nr5Var.f25558b) {
            pj5 pj5Var = (pj5) s58Var.f31636k;
            if (nr5Var.equals(pj5Var.f27380h) && -1 == pj5Var.f27379g) {
                mj5 mj5VarM8438c = pj5Var.f27378f;
                if (mj5VarM8438c == null) {
                    mj5VarM8438c = pj5Var.m8438c(-1);
                }
                if (mj5VarM8438c != null) {
                    mj5VarM8438c.mo7206c(kj5VarM5853a);
                }
                pj5Var.f27373a.m7181m(null, new rj5(kj5VarM5853a));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        kj5 kj5VarM5853a = jt4.m5853a(backEvent);
        nr5 nr5Var = this.f26129a;
        s58 s58Var = nr5Var.f25557a;
        if (s58Var == null) {
            fr2.m3619r("This input is not added to any dispatcher.");
        } else {
            if (nr5Var.f25558b) {
                return;
            }
            s58Var.m9631y(nr5Var, kj5VarM5853a);
            nr5Var.f25558b = true;
        }
    }
}
