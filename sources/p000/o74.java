package p000;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o74 extends nb5 implements n74 {

    /* JADX INFO: renamed from: w */
    public y73 f24915w;

    /* JADX INFO: renamed from: x */
    public y73 f24916x;

    @Override // p000.n74
    /* JADX INFO: renamed from: N */
    public final boolean mo3542N(KeyEvent keyEvent) {
        y73 y73Var = this.f24915w;
        if (y73Var != null) {
            return ((Boolean) y73Var.mo37c(new k74(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: n */
    public final boolean mo3543n(KeyEvent keyEvent) {
        y73 y73Var = this.f24916x;
        if (y73Var != null) {
            return ((Boolean) y73Var.mo37c(new k74(keyEvent))).booleanValue();
        }
        return false;
    }
}
