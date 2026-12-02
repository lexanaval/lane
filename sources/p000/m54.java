package p000;

import java.nio.charset.CharacterCodingException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m54 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final l54 f20904i;

    /* JADX INFO: renamed from: j */
    public final oe7 f20905j;

    /* JADX INFO: renamed from: k */
    public final a74 f20906k;

    /* JADX INFO: renamed from: l */
    public boolean f20907l = true;

    /* JADX INFO: renamed from: m */
    public boolean f20908m;

    public m54(l54 l54Var, oe7 oe7Var, a74 a74Var) {
        this.f20904i = l54Var;
        this.f20905j = oe7Var;
        this.f20906k = a74Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f20908m) {
            return false;
        }
        oe7 oe7Var = this.f20905j;
        if (oe7Var.m11747x() == 9) {
            this.f20908m = true;
            oe7Var.m11738i((byte) 9);
            if (oe7Var.m11747x() == 10) {
                return false;
            }
            if (oe7Var.m11747x() != 8) {
                oe7Var.m11744q();
                return false;
            }
            AbstractC0855x0.m11731s(oe7Var, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (oe7Var.m11747x() != 10 || this.f20908m) {
            return true;
        }
        String strM11845N = C0860x5.m11845N((byte) 9);
        int i = oe7Var.f39487j;
        int i2 = i > 0 ? i - 1 : i;
        e00 e00Var = oe7Var.f25258q;
        AbstractC0855x0.m11731s(oe7Var, tc5.m10170m("Expected ", strM11845N, ", but had '", (i == e00Var.f6965j || i2 < 0) ? "EOF" : String.valueOf(e00Var.f6964i[i2]), "' instead"), i2, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() throws CharacterCodingException {
        boolean z = this.f20907l;
        oe7 oe7Var = this.f20905j;
        if (z) {
            this.f20907l = false;
        } else {
            oe7Var.mo383j(',');
        }
        a74 a74Var = this.f20906k;
        return new ui8(this.f20904i, nq9.OBJ, oe7Var, a74Var.mo24e(), null).mo9454h(a74Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
