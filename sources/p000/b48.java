package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b48 implements Iterator, nn1, s64 {

    /* JADX INFO: renamed from: i */
    public byte f2072i;

    /* JADX INFO: renamed from: j */
    public Object f2073j;

    /* JADX INFO: renamed from: k */
    public nn1 f2074k;

    /* JADX INFO: renamed from: c */
    public final RuntimeException m911c() {
        byte b = this.f2072i;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.f2072i));
    }

    /* JADX INFO: renamed from: d */
    public final void m912d(nn1 nn1Var, Object obj) {
        this.f2073j = obj;
        this.f2072i = (byte) 3;
        this.f2074k = nn1Var;
        nn1Var.getClass();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.f2072i;
            if (b != 0) {
                break;
            }
            this.f2072i = (byte) 5;
            nn1 nn1Var = this.f2074k;
            nn1Var.getClass();
            this.f2074k = null;
            nn1Var.mo913k(dc9.f5870a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw m911c();
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        yy4.m12769w(obj);
        this.f2072i = (byte) 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f2072i;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            bf2.m1136e();
            return null;
        }
        if (b == 2) {
            this.f2072i = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw m911c();
        }
        this.f2072i = (byte) 0;
        Object obj = this.f2073j;
        this.f2073j = null;
        return obj;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return tn2.f34412i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
