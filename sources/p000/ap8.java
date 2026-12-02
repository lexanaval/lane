package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ap8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final Object f1447i;

    /* JADX INFO: renamed from: j */
    public final Object f1448j;

    /* JADX INFO: renamed from: k */
    public final Object[] f1449k;

    /* JADX INFO: renamed from: l */
    public final PointerInputEventHandler f1450l;

    public ap8(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.f1447i = obj;
        this.f1448j = obj2;
        this.f1449k = objArr;
        this.f1450l = pointerInputEventHandler;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new fp8(this.f1447i, this.f1448j, this.f1449k, this.f1450l);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        fp8 fp8Var = (fp8) nb5Var;
        Object obj = fp8Var.f9784w;
        Object obj2 = this.f1447i;
        boolean z = !z14.m12812k(obj, obj2);
        fp8Var.f9784w = obj2;
        Object obj3 = fp8Var.f9785x;
        Object obj4 = this.f1448j;
        if (!z14.m12812k(obj3, obj4)) {
            z = true;
        }
        fp8Var.f9785x = obj4;
        Object[] objArr = fp8Var.f9786y;
        Object[] objArr2 = this.f1449k;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        fp8Var.f9786y = objArr2;
        Class<?> cls = fp8Var.f9787z.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f1450l;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            fp8Var.m3604p1();
        }
        fp8Var.f9787z = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap8)) {
            return false;
        }
        ap8 ap8Var = (ap8) obj;
        if (!z14.m12812k(this.f1447i, ap8Var.f1447i) || !z14.m12812k(this.f1448j, ap8Var.f1448j)) {
            return false;
        }
        Object[] objArr = ap8Var.f1449k;
        Object[] objArr2 = this.f1449k;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.f1450l == ap8Var.f1450l;
    }

    public final int hashCode() {
        Object obj = this.f1447i;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f1448j;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f1449k;
        return this.f1450l.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
