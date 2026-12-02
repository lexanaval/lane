package p000;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf7 implements af8 {

    /* JADX INFO: renamed from: i */
    public final i06 f23759i;

    /* JADX INFO: renamed from: j */
    public boolean f23760j;

    /* JADX INFO: renamed from: k */
    public final t01 f23761k = new t01();

    public nf7(i06 i06Var) {
        this.f23759i = i06Var;
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: V */
    public final void mo284V(long j) throws EOFException {
        if (!mo286e(j)) {
            throw new EOFException(ml1.m7222j(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: b */
    public final t01 mo285b() {
        return this.f23761k;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws EOFException {
        if (this.f23760j) {
            return;
        }
        this.f23760j = true;
        this.f23759i.f13586m = true;
        t01 t01Var = this.f23761k;
        t01Var.m9979p(t01Var.f33168k);
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: e */
    public final boolean mo286e(long j) {
        t01 t01Var;
        if (this.f23760j) {
            fr2.m3619r("Source is closed.");
            return false;
        }
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return false;
        }
        do {
            t01Var = this.f23761k;
            if (t01Var.f33168k >= j) {
                return true;
            }
        } while (this.f23759i.mo4814s(t01Var, 8192L) != -1);
        return false;
    }

    @Override // p000.af8
    public final nf7 peek() {
        if (!this.f23760j) {
            return new nf7(new i06(this));
        }
        fr2.m3619r("Source is closed.");
        return null;
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: r */
    public final boolean mo287r() {
        if (this.f23760j) {
            fr2.m3619r("Source is closed.");
            return false;
        }
        t01 t01Var = this.f23761k;
        return t01Var.mo287r() && this.f23759i.mo4814s(t01Var, 8192L) == -1;
    }

    @Override // p000.af8
    public final byte readByte() throws EOFException {
        mo284V(1L);
        return this.f23761k.readByte();
    }

    @Override // p000.ke7
    /* JADX INFO: renamed from: s */
    public final long mo4814s(t01 t01Var, long j) {
        if (this.f23760j) {
            fr2.m3619r("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return 0L;
        }
        t01 t01Var2 = this.f23761k;
        if (t01Var2.f33168k == 0 && this.f23759i.mo4814s(t01Var2, 8192L) == -1) {
            return -1L;
        }
        return t01Var2.mo4814s(t01Var, Math.min(j, t01Var2.f33168k));
    }

    public final String toString() {
        return "buffered(" + this.f23759i + ')';
    }
}
