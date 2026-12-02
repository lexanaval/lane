package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ow2 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final Iterator f26377i;

    /* JADX INFO: renamed from: j */
    public Iterator f26378j;

    /* JADX INFO: renamed from: k */
    public byte f26379k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ pw2 f26380l;

    public ow2(pw2 pw2Var) {
        this.f26380l = pw2Var;
        this.f26377i = pw2Var.f28005a.iterator();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8202a() {
        Iterator it;
        Iterator it2 = this.f26378j;
        if (it2 != null && it2.hasNext()) {
            this.f26379k = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.f26377i;
            if (!it3.hasNext()) {
                this.f26379k = (byte) 2;
                this.f26378j = null;
                return false;
            }
            Object next = it3.next();
            pw2 pw2Var = this.f26380l;
            it = (Iterator) pw2Var.f28007c.mo37c(pw2Var.f28006b.mo37c(next));
        } while (!it.hasNext());
        this.f26378j = it;
        this.f26379k = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f26379k;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return m8202a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f26379k;
        if (b == 2) {
            bf2.m1136e();
            return null;
        }
        if (b == 0 && !m8202a()) {
            bf2.m1136e();
            return null;
        }
        this.f26379k = (byte) 0;
        Iterator it = this.f26378j;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
