package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vi5 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public int f37132i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f37133j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0617qm f37134k;

    public vi5(C0617qm c0617qm) {
        this.f37134k = c0617qm;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f37132i + 1 < ((jf8) this.f37134k.f28971c).m5694e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        this.f37133j = true;
        jf8 jf8Var = (jf8) this.f37134k.f28971c;
        int i = this.f37132i + 1;
        this.f37132i = i;
        return (qi5) jf8Var.m5695f(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f37133j) {
            fr2.m3619r("You must call next() before you can remove an element");
            return;
        }
        jf8 jf8Var = (jf8) this.f37134k.f28971c;
        ((qi5) jf8Var.m5695f(this.f37132i)).f28869k = null;
        int i = this.f37132i;
        Object[] objArr = jf8Var.f16169k;
        Object obj = objArr[i];
        Object obj2 = j15.f15530y;
        if (obj != obj2) {
            objArr[i] = obj2;
            jf8Var.f16167i = true;
        }
        this.f37132i = i - 1;
        this.f37133j = false;
    }
}
