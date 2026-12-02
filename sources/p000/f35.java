package p000;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f35 implements p35, k85, n85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f8779i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f8780j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f8781k;

    public /* synthetic */ f35(int i, long j, Object obj) {
        this.f8781k = obj;
        this.f8779i = i;
        this.f8780j = j;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        r35 r35Var = (r35) this.f8781k;
        dq3Var.mo1257N(r35Var.f29894c, i, this.f8779i, this.f8780j);
    }

    @Override // p000.k85
    /* JADX INFO: renamed from: f */
    public final void mo2863f(kh6 kh6Var, o55 o55Var) {
        q85 q85Var = (q85) this.f8781k;
        kh6Var.mo1065f(q85Var.m8672C0(o55Var, kh6Var, this.f8779i), this.f8780j);
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        long jMo1043P0;
        try {
            fl7 fl7VarM11800v = x11.m11800v(new r75(o55Var, (byte) 2), y11.m12384a((IBinder) this.f8781k));
            int iMo1077l0 = this.f8779i;
            if (iMo1077l0 == -1) {
                n65Var.m7445x();
                iMo1077l0 = n65Var.f23357t.mo1077l0();
                n65Var.m7445x();
                jMo1043P0 = n65Var.f23357t.mo1043P0();
            } else {
                jMo1043P0 = this.f8780j;
            }
            return n65Var.m7440s(o55Var, fl7VarM11800v, iMo1077l0, jMo1043P0);
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return AbstractC0021ak.m350s(e);
        }
    }
}
