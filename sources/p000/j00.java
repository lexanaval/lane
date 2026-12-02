package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j00 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public int f15452i;

    /* JADX INFO: renamed from: j */
    public int f15453j;

    /* JADX INFO: renamed from: k */
    public boolean f15454k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f15455l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f15456m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j00(n00 n00Var, byte b) {
        this(n00Var.f9090k);
        this.f15455l = b;
        switch (b) {
            case 1:
                this.f15456m = n00Var;
                this(n00Var.f9090k);
                break;
            default:
                this.f15456m = n00Var;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15453j < this.f15452i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM3377f;
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f15453j;
        byte b = this.f15455l;
        Object obj = this.f15456m;
        switch (b) {
            case 0:
                objM3377f = ((n00) obj).m3377f(i);
                break;
            case 1:
                objM3377f = ((n00) obj).m3380i(i);
                break;
            default:
                objM3377f = ((p00) obj).f26545j[i];
                break;
        }
        this.f15453j++;
        this.f15454k = true;
        return objM3377f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f15454k) {
            fr2.m3619r("Call next() before removing an element.");
            return;
        }
        int i = this.f15453j - 1;
        this.f15453j = i;
        byte b = this.f15455l;
        Object obj = this.f15456m;
        switch (b) {
            case 0:
                ((n00) obj).m3378g(i);
                break;
            case 1:
                ((n00) obj).m3378g(i);
                break;
            default:
                ((p00) obj).m8244a(i);
                break;
        }
        this.f15452i--;
        this.f15454k = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j00(p00 p00Var) {
        this(p00Var.f26546k);
        this.f15455l = (byte) 2;
        this.f15456m = p00Var;
    }

    public j00(int i) {
        this.f15452i = i;
    }
}
