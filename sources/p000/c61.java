package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c61 {

    /* JADX INFO: renamed from: a */
    public Serializable f3752a;

    /* JADX INFO: renamed from: b */
    public e61 f3753b;

    /* JADX INFO: renamed from: c */
    public zn7 f3754c;

    /* JADX INFO: renamed from: d */
    public boolean f3755d;

    public final void finalize() {
        zn7 zn7Var;
        e61 e61Var = this.f3753b;
        if (e61Var != null) {
            d61 d61Var = e61Var.f7185j;
            if (!d61Var.isDone()) {
                d61Var.m10001k(new C0373k0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f3752a, (byte) 2));
            }
        }
        if (this.f3755d || (zn7Var = this.f3754c) == null) {
            return;
        }
        zn7Var.m10000j(null);
    }
}
