package p000;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s47 implements mn4 {

    /* JADX INFO: renamed from: q */
    public static final s47 f31571q = new s47();

    /* JADX INFO: renamed from: i */
    public int f31572i;

    /* JADX INFO: renamed from: j */
    public int f31573j;

    /* JADX INFO: renamed from: m */
    public Handler f31576m;

    /* JADX INFO: renamed from: k */
    public boolean f31574k = true;

    /* JADX INFO: renamed from: l */
    public boolean f31575l = true;

    /* JADX INFO: renamed from: n */
    public final qn4 f31577n = new qn4(this, true);

    /* JADX INFO: renamed from: o */
    public final RunnableC0001a0 f31578o = new RunnableC0001a0(this, 17);

    /* JADX INFO: renamed from: p */
    public final jl9 f31579p = new jl9((Object) this, (byte) 19);

    /* JADX INFO: renamed from: a */
    public final void m9585a() {
        int i = this.f31573j + 1;
        this.f31573j = i;
        if (i == 1) {
            if (this.f31574k) {
                this.f31577n.m8803d(dn4.ON_RESUME);
                this.f31574k = false;
            } else {
                Handler handler = this.f31576m;
                handler.getClass();
                handler.removeCallbacks(this.f31578o);
            }
        }
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return this.f31577n;
    }
}
