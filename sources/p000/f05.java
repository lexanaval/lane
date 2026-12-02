package p000;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f05 {

    /* JADX INFO: renamed from: i */
    public int f8663i;

    /* JADX INFO: renamed from: j */
    public int f8664j;

    /* JADX INFO: renamed from: k */
    public int f8665k;

    /* JADX INFO: renamed from: l */
    public Object f8666l;

    public f05() {
        if (de7.f6019k == null) {
            de7.f6019k = new de7((byte) 11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3227a(int i) {
        if (i < this.f8665k) {
            return ((ByteBuffer) this.f8666l).getShort(this.f8664j + i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m3228c() {
        if (((g05) this.f8666l).f10311p != this.f8665k) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3229d() {
        while (true) {
            int i = this.f8663i;
            g05 g05Var = (g05) this.f8666l;
            if (i >= g05Var.f10309n || g05Var.f10306k[i] >= 0) {
                return;
            } else {
                this.f8663i = i + 1;
            }
        }
    }

    public final boolean hasNext() {
        return this.f8663i < ((g05) this.f8666l).f10309n;
    }

    public final void remove() {
        g05 g05Var = (g05) this.f8666l;
        m3228c();
        if (this.f8664j == -1) {
            fr2.m3619r("Call next() before removing element from the iterator.");
            return;
        }
        g05Var.m3888d();
        g05Var.m3896l(this.f8664j);
        this.f8664j = -1;
        this.f8665k = g05Var.f10311p;
    }
}
