package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zu2 implements a48 {

    /* JADX INFO: renamed from: a */
    public final a48 f43941a;

    /* JADX INFO: renamed from: b */
    public final boolean f43942b;

    /* JADX INFO: renamed from: c */
    public final y73 f43943c;

    public zu2(a48 a48Var, boolean z, y73 y73Var) {
        this.f43941a = a48Var;
        this.f43942b = z;
        this.f43943c = y73Var;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new yu2(this);
    }
}
