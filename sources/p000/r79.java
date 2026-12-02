package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r79 implements a48 {

    /* JADX INFO: renamed from: a */
    public final a48 f30105a;

    /* JADX INFO: renamed from: b */
    public final y73 f30106b;

    public r79(a48 a48Var, y73 y73Var) {
        a48Var.getClass();
        this.f30105a = a48Var;
        this.f30106b = y73Var;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new q79(this);
    }
}
