package p000;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rz3 extends nb1 implements Runnable, mr5, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k */
    public final nn9 f31342k;

    /* JADX INFO: renamed from: l */
    public boolean f31343l;

    /* JADX INFO: renamed from: m */
    public boolean f31344m;

    /* JADX INFO: renamed from: n */
    public jn9 f31345n;

    public rz3(nn9 nn9Var) {
        super(!nn9Var.f24137t ? 1 : 0);
        this.f31342k = nn9Var;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: d */
    public final void mo7463d(pm9 pm9Var) {
        this.f31343l = false;
        this.f31344m = false;
        jn9 jn9Var = this.f31345n;
        if (pm9Var.f27526a.mo7671b() > 0 && jn9Var != null) {
            gn9 gn9Var = jn9Var.f16496a;
            nn9 nn9Var = this.f31342k;
            nn9Var.f24136s.m1187f(k15.m5968y(gn9Var.mo1826i(8)));
            nn9Var.f24135r.m1187f(k15.m5968y(gn9Var.mo1826i(8)));
            nn9.m7676b(nn9Var, jn9Var);
        }
        this.f31345n = null;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: e */
    public final void mo7464e(pm9 pm9Var) {
        this.f31343l = true;
        this.f31344m = true;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: f */
    public final jn9 mo1308f(jn9 jn9Var, List list) {
        nn9 nn9Var = this.f31342k;
        nn9.m7676b(nn9Var, jn9Var);
        return nn9Var.f24137t ? jn9.f16495b : jn9Var;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: g */
    public final gm9 mo1309g(pm9 pm9Var, gm9 gm9Var) {
        this.f31343l = false;
        return gm9Var;
    }

    @Override // p000.mr5
    /* JADX INFO: renamed from: i */
    public final jn9 mo3145i(View view, jn9 jn9Var) {
        this.f31345n = jn9Var;
        nn9 nn9Var = this.f31342k;
        bi9 bi9Var = nn9Var.f24135r;
        gn9 gn9Var = jn9Var.f16496a;
        bi9Var.m1187f(k15.m5968y(gn9Var.mo1826i(8)));
        if (this.f31343l) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f31344m) {
            nn9Var.f24136s.m1187f(k15.m5968y(gn9Var.mo1826i(8)));
            nn9.m7676b(nn9Var, jn9Var);
        }
        return nn9Var.f24137t ? jn9.f16495b : jn9Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f31343l) {
            this.f31343l = false;
            this.f31344m = false;
            jn9 jn9Var = this.f31345n;
            if (jn9Var != null) {
                nn9 nn9Var = this.f31342k;
                nn9Var.f24136s.m1187f(k15.m5968y(jn9Var.f16496a.mo1826i(8)));
                nn9.m7676b(nn9Var, jn9Var);
                this.f31345n = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
