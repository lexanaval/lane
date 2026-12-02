package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fa2 implements a48 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f9069a;

    /* JADX INFO: renamed from: b */
    public final a48 f9070b;

    /* JADX INFO: renamed from: c */
    public final y73 f9071c;

    public /* synthetic */ fa2(a48 a48Var, y73 y73Var, byte b) {
        this.f9069a = b;
        this.f9070b = a48Var;
        this.f9071c = y73Var;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        switch (this.f9069a) {
            case 0:
                return new ea2(this.f9070b.iterator(), this.f9071c);
            default:
                return new yu2(this);
        }
    }
}
