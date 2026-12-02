package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pw2 implements a48 {

    /* JADX INFO: renamed from: a */
    public final a48 f28005a;

    /* JADX INFO: renamed from: b */
    public final y73 f28006b;

    /* JADX INFO: renamed from: c */
    public final y73 f28007c;

    public pw2(a48 a48Var, y73 y73Var, y73 y73Var2) {
        a48Var.getClass();
        this.f28005a = a48Var;
        this.f28006b = y73Var;
        this.f28007c = y73Var2;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new ow2(this);
    }
}
