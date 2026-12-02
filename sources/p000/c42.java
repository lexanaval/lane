package p000;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c42 implements a48 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f3683a;

    /* JADX INFO: renamed from: b */
    public final Object f3684b;

    /* JADX INFO: renamed from: c */
    public final Object f3685c;

    public c42(CharSequence charSequence, m83 m83Var) {
        this.f3683a = (byte) 0;
        charSequence.getClass();
        this.f3684b = charSequence;
        this.f3685c = m83Var;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        switch (this.f3683a) {
            case 0:
                return new b42(this);
            case 1:
                return new pu2(this);
            default:
                return new v93(this);
        }
    }

    public c42(w73 w73Var, y73 y73Var) {
        this.f3683a = (byte) 2;
        this.f3684b = w73Var;
        this.f3685c = y73Var;
    }

    public c42(File file) {
        this.f3683a = (byte) 1;
        this.f3684b = file;
        this.f3685c = ru2.f31149i;
    }
}
