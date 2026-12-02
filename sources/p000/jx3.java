package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jx3 implements Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16885i;

    /* JADX INFO: renamed from: j */
    public final Object f16886j;

    public /* synthetic */ jx3(Object obj, byte b) {
        this.f16885i = b;
        this.f16886j = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.f16885i;
        Object obj = this.f16886j;
        switch (b) {
            case 0:
                return new ke2((Iterator) ((w73) obj).mo240b());
            case 1:
                return new b42((c42) obj);
            default:
                return new C0002a1((aq2) obj);
        }
    }
}
