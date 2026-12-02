package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb5 implements j32 {

    /* JADX INFO: renamed from: j */
    public q41 f23502j;

    /* JADX INFO: renamed from: k */
    public int f23503k;

    /* JADX INFO: renamed from: m */
    public nb5 f23505m;

    /* JADX INFO: renamed from: n */
    public nb5 f23506n;

    /* JADX INFO: renamed from: o */
    public jp5 f23507o;

    /* JADX INFO: renamed from: p */
    public im5 f23508p;

    /* JADX INFO: renamed from: q */
    public boolean f23509q;

    /* JADX INFO: renamed from: r */
    public boolean f23510r;

    /* JADX INFO: renamed from: s */
    public boolean f23511s;

    /* JADX INFO: renamed from: t */
    public boolean f23512t;

    /* JADX INFO: renamed from: u */
    public ee1 f23513u;

    /* JADX INFO: renamed from: v */
    public boolean f23514v;

    /* JADX INFO: renamed from: i */
    public nb5 f23501i = this;

    /* JADX INFO: renamed from: l */
    public int f23504l = -1;

    /* JADX INFO: renamed from: b1 */
    public final zo1 m7465b1() {
        q41 q41Var = this.f23502j;
        if (q41Var != null) {
            return q41Var;
        }
        q41 q41VarM5358e = iz1.m5358e(C0823w5.m11356S(this).getCoroutineContext().mo88J(new r34((p34) C0823w5.m11356S(this).getCoroutineContext().mo89O(ko3.f18367w))));
        this.f23502j = q41VarM5358e;
        return q41VarM5358e;
    }

    /* JADX INFO: renamed from: c1 */
    public boolean mo558c1() {
        return !(this instanceof oi0);
    }

    /* JADX INFO: renamed from: d1 */
    public void mo5986d1() {
        if (this.f23514v) {
            sy3.m9965b("node attached multiple times");
        }
        if (this.f23508p == null) {
            sy3.m9965b("attach invoked on a node without a coordinator");
        }
        this.f23514v = true;
        this.f23511s = true;
    }

    /* JADX INFO: renamed from: e1 */
    public void mo5987e1() {
        if (!this.f23514v) {
            sy3.m9965b("Cannot detach a node that is not attached");
        }
        if (this.f23511s) {
            sy3.m9965b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f23512t) {
            sy3.m9965b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.f23514v = false;
        q41 q41Var = this.f23502j;
        if (q41Var != null) {
            iz1.m5366m(q41Var, new sb5("The Modifier.Node was detached", (byte) 2));
            this.f23502j = null;
        }
    }

    /* JADX INFO: renamed from: i1 */
    public void mo5988i1() {
        if (!this.f23514v) {
            sy3.m9965b("reset() called on an unattached node");
        }
        mo3223h1();
    }

    /* JADX INFO: renamed from: j1 */
    public void mo5989j1() {
        if (!this.f23514v) {
            sy3.m9965b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.f23511s) {
            sy3.m9965b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.f23511s = false;
        mo3f1();
        this.f23512t = true;
    }

    /* JADX INFO: renamed from: k1 */
    public void mo5990k1() {
        if (!this.f23514v) {
            sy3.m9965b("node detached multiple times");
        }
        if (this.f23508p == null) {
            sy3.m9965b("detach invoked on a node without a coordinator");
        }
        if (!this.f23512t) {
            sy3.m9965b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f23512t = false;
        ee1 ee1Var = this.f23513u;
        if (ee1Var != null) {
            ee1Var.mo240b();
        }
        mo4g1();
    }

    /* JADX INFO: renamed from: l1 */
    public void mo5991l1(nb5 nb5Var) {
        this.f23501i = nb5Var;
    }

    /* JADX INFO: renamed from: m1 */
    public void mo5992m1(im5 im5Var) {
        this.f23508p = im5Var;
    }

    /* JADX INFO: renamed from: f1 */
    public void mo3f1() {
    }

    /* JADX INFO: renamed from: g1 */
    public void mo4g1() {
    }

    /* JADX INFO: renamed from: h1 */
    public void mo3223h1() {
    }
}
