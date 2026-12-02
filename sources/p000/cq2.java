package p000;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 extends AbstractC0117d1 implements bq2, RandomAccess, Serializable {

    /* JADX INFO: renamed from: i */
    public final Enum[] f4947i;

    public cq2(Enum[] enumArr) {
        this.f4947i = enumArr;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f4947i.length;
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r2 = (Enum) obj;
        return ((Enum) r00.m9065Q(r2.ordinal(), this.f4947i)) == r2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.f4947i;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        fr2.m3616o(tc5.m10167j(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) r00.m9065Q(iOrdinal, this.f4947i)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) r00.m9065Q(iOrdinal, this.f4947i)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
