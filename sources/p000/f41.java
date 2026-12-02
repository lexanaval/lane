package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f41 implements Iterator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8791i = 0;

    /* JADX INFO: renamed from: j */
    public int f8792j = 0;

    /* JADX INFO: renamed from: k */
    public final int f8793k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f8794l;

    public f41(q2a q2aVar) {
        this.f8794l = q2aVar;
        this.f8793k = q2aVar.mo8297f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8791i) {
            case 0:
                return this.f8792j < this.f8793k;
            default:
                return this.f8792j < this.f8793k;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f8791i;
        Object obj = this.f8794l;
        int i = this.f8793k;
        switch (b) {
            case 0:
                int i2 = this.f8792j;
                if (i2 < i) {
                    this.f8792j = i2 + 1;
                    return Byte.valueOf(((i41) obj).mo3924h(i2));
                }
                bf2.m1136e();
                return null;
            default:
                int i3 = this.f8792j;
                if (i3 < i) {
                    this.f8792j = i3 + 1;
                    return Byte.valueOf(((q2a) obj).mo8295b(i3));
                }
                bf2.m1136e();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8791i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public f41(i41 i41Var) {
        this.f8794l = i41Var;
        this.f8793k = i41Var.size();
    }
}
