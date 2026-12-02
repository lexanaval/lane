package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yu2 implements Iterator, s64 {

    /* JADX INFO: renamed from: j */
    public final Iterator f42360j;

    /* JADX INFO: renamed from: l */
    public Object f42362l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ a48 f42363m;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42359i = 1;

    /* JADX INFO: renamed from: k */
    public int f42361k = -1;

    public yu2(zu2 zu2Var) {
        this.f42363m = zu2Var;
        this.f42360j = zu2Var.f43941a.iterator();
    }

    /* JADX INFO: renamed from: a */
    public final void m12717a() {
        Object next;
        zu2 zu2Var = (zu2) this.f42363m;
        do {
            Iterator it = this.f42360j;
            if (!it.hasNext()) {
                this.f42361k = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) zu2Var.f43943c.mo37c(next)).booleanValue() != zu2Var.f43942b);
        this.f42362l = next;
        this.f42361k = 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m12718c() {
        Iterator it = this.f42360j;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((fa2) this.f42363m).f9071c.mo37c(next)).booleanValue()) {
                this.f42361k = 1;
                this.f42362l = next;
                return;
            }
        }
        this.f42361k = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f42359i) {
            case 0:
                if (this.f42361k == -1) {
                    m12717a();
                }
                return this.f42361k == 1;
            default:
                if (this.f42361k == -1) {
                    m12718c();
                }
                return this.f42361k == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f42359i) {
            case 0:
                if (this.f42361k == -1) {
                    m12717a();
                }
                if (this.f42361k == 0) {
                    bf2.m1136e();
                    return null;
                }
                Object obj = this.f42362l;
                this.f42362l = null;
                this.f42361k = -1;
                return obj;
            default:
                if (this.f42361k == -1) {
                    m12718c();
                }
                if (this.f42361k == 0) {
                    bf2.m1136e();
                    return null;
                }
                Object obj2 = this.f42362l;
                this.f42362l = null;
                this.f42361k = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f42359i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public yu2(fa2 fa2Var) {
        this.f42363m = fa2Var;
        this.f42360j = fa2Var.f9070b.iterator();
    }
}
