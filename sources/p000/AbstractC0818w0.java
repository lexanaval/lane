package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: w0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0818w0 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public byte f37883i;

    /* JADX INFO: renamed from: j */
    public Object f37884j;

    /* JADX INFO: renamed from: a */
    public abstract void mo2869a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f37883i;
        if (b == 0) {
            this.f37883i = (byte) 3;
            mo2869a();
            return this.f37883i == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        fr2.m3618q("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f37883i;
        if (b == 1) {
            this.f37883i = (byte) 0;
            return this.f37884j;
        }
        if (b != 2) {
            this.f37883i = (byte) 3;
            mo2869a();
            if (this.f37883i == 1) {
                this.f37883i = (byte) 0;
                return this.f37884j;
            }
        }
        bf2.m1136e();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
