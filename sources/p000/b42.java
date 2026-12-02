package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b42 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2050i;

    /* JADX INFO: renamed from: j */
    public int f2051j;

    /* JADX INFO: renamed from: k */
    public int f2052k;

    /* JADX INFO: renamed from: l */
    public int f2053l;

    /* JADX INFO: renamed from: m */
    public Object f2054m;

    /* JADX INFO: renamed from: n */
    public final Object f2055n;

    public b42(c42 c42Var) {
        this.f2050i = (byte) 0;
        this.f2055n = c42Var;
        this.f2051j = -1;
        int iM7752k = nv4.m7752k(0, 0, ((CharSequence) c42Var.f3684b).length());
        this.f2052k = iM7752k;
        this.f2053l = iM7752k;
    }

    /* JADX INFO: renamed from: a */
    public final void m863a() {
        ox5 ox5Var;
        c42 c42Var = (c42) this.f2055n;
        CharSequence charSequence = (CharSequence) c42Var.f3684b;
        int i = this.f2053l;
        if (i < 0) {
            this.f2051j = 0;
            this.f2054m = null;
            return;
        }
        if (i <= charSequence.length() && (ox5Var = (ox5) ((m83) c42Var.f3685c).mo5o(charSequence, Integer.valueOf(this.f2053l))) != null) {
            int iIntValue = ((Number) ox5Var.f26456i).intValue();
            int iIntValue2 = ((Number) ox5Var.f26457j).intValue();
            this.f2054m = nv4.m7740D(this.f2052k, iIntValue);
            int i2 = iIntValue + iIntValue2;
            this.f2052k = i2;
            this.f2053l = i2 + (iIntValue2 == 0 ? 1 : 0);
        } else {
            this.f2054m = new s04(this.f2052k, nl8.m7649k0(charSequence), 1);
            this.f2053l = -1;
        }
        this.f2051j = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2050i) {
            case 0:
                if (this.f2051j == -1) {
                    m863a();
                }
                return this.f2051j == 1;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2050i) {
            case 0:
                if (this.f2051j == -1) {
                    m863a();
                }
                if (this.f2051j == 0) {
                    bf2.m1136e();
                    return null;
                }
                s04 s04Var = (s04) this.f2054m;
                s04Var.getClass();
                this.f2054m = null;
                this.f2051j = -1;
                return s04Var;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2050i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b42(gc8 gc8Var, int i, m93 m93Var, y95 y95Var) {
        this.f2050i = (byte) 1;
        this.f2054m = gc8Var;
        this.f2051j = i;
        this.f2055n = y95Var;
        this.f2052k = gc8Var.f10869p;
    }
}
