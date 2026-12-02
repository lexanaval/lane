package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: a1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0002a1 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25i;

    /* JADX INFO: renamed from: j */
    public int f26j;

    /* JADX INFO: renamed from: k */
    public final Object f27k;

    public C0002a1(aq2 aq2Var) {
        this.f25i = (byte) 3;
        this.f27k = aq2Var;
        this.f26j = aq2Var.f27778c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f25i;
        Object obj = this.f27k;
        switch (b) {
            case 0:
                return this.f26j < ((AbstractC0117d1) obj).mo34a();
            case 1:
                return this.f26j < ((Object[]) obj).length;
            case 2:
                return this.f26j < ((w37) obj).f38084j;
            case 3:
                return this.f26j > 0;
            case 4:
                return this.f26j < ((jf8) obj).m5694e();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return this.f26j < ((byte[]) obj).length;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return this.f26j < ((int[]) obj).length;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return this.f26j < ((long[]) obj).length;
            default:
                return this.f26j < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f25i;
        Object obj = this.f27k;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    bf2.m1136e();
                    return null;
                }
                int i = this.f26j;
                this.f26j = i + 1;
                return ((AbstractC0117d1) obj).get(i);
            case 1:
                try {
                    int i2 = this.f26j;
                    this.f26j = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f26j--;
                    px7.m8571h(e.getMessage());
                    return null;
                }
            case 2:
                w37 w37Var = (w37) obj;
                Object[] objArr = w37Var.f38083i;
                if (objArr != null) {
                    int i3 = this.f26j;
                    if (i3 >= w37Var.f38084j) {
                        objArr = null;
                    }
                    if (objArr != null) {
                        this.f26j = i3 + 1;
                        return objArr[i3];
                    }
                }
                bf2.m1136e();
                return null;
            case 3:
                aq2 aq2Var = (aq2) obj;
                int i4 = aq2Var.f27778c;
                int i5 = this.f26j;
                this.f26j = i5 - 1;
                return aq2Var.f27780e[i4 - i5];
            case 4:
                int i6 = this.f26j;
                this.f26j = i6 + 1;
                return ((jf8) obj).m5695f(i6);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int i7 = this.f26j;
                byte[] bArr = (byte[]) obj;
                if (i7 < bArr.length) {
                    this.f26j = i7 + 1;
                    return new ka9(bArr[i7]);
                }
                px7.m8571h(String.valueOf(i7));
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int i8 = this.f26j;
                int[] iArr = (int[]) obj;
                if (i8 < iArr.length) {
                    this.f26j = i8 + 1;
                    return new pa9(iArr[i8]);
                }
                px7.m8571h(String.valueOf(i8));
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int i9 = this.f26j;
                long[] jArr = (long[]) obj;
                if (i9 < jArr.length) {
                    this.f26j = i9 + 1;
                    return new ua9(jArr[i9]);
                }
                px7.m8571h(String.valueOf(i9));
                return null;
            default:
                int i10 = this.f26j;
                short[] sArr = (short[]) obj;
                if (i10 < sArr.length) {
                    this.f26j = i10 + 1;
                    return new fb9(sArr[i10]);
                }
                px7.m8571h(String.valueOf(i10));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f25i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ C0002a1(Object obj, byte b) {
        this.f25i = b;
        this.f27k = obj;
    }
}
