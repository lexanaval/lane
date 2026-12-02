package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c64 implements a48 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f3760a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f3761b;

    public /* synthetic */ c64(Iterator it, byte b) {
        this.f3760a = b;
        this.f3761b = it;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        byte b = this.f3760a;
        return this.f3761b;
    }
}
