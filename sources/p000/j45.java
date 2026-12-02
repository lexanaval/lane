package p000;

import android.app.PendingIntent;
import java.io.Serializable;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j45 {

    /* JADX INFO: renamed from: a */
    public boolean f15690a;

    /* JADX INFO: renamed from: b */
    public boolean f15691b;

    /* JADX INFO: renamed from: c */
    public boolean f15692c;

    /* JADX INFO: renamed from: d */
    public Object f15693d;

    /* JADX INFO: renamed from: e */
    public Object f15694e;

    /* JADX INFO: renamed from: f */
    public Object f15695f;

    /* JADX INFO: renamed from: g */
    public Serializable f15696g;

    /* JADX INFO: renamed from: h */
    public Cloneable f15697h;

    public j45(nw7 nw7Var, mw7 mw7Var) {
        this.f15693d = nw7Var;
        this.f15694e = mw7Var;
        this.f15695f = new kj7((byte) 6);
        this.f15696g = new LinkedHashMap();
        this.f15692c = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5505a() throws PendingIntent.CanceledException {
        nw7 nw7Var = (nw7) this.f15693d;
        if (nw7Var.mo1185g().f29073h != en4.f8024j) {
            fr2.m3619r("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f15690a) {
                fr2.m3619r("SavedStateRegistry was already attached.");
                return;
            }
            ((mw7) this.f15694e).mo240b();
            nw7Var.mo1185g().m8800a(new vs3(this, (byte) 2));
            this.f15690a = true;
        }
    }

    public j45() {
        this.f15695f = kl7.f18250o;
        this.f15691b = true;
        js3 js3Var = ms3.f22705j;
        this.f15696g = fl7.f9570m;
    }
}
