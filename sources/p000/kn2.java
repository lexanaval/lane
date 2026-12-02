package p000;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kn2 extends ld0 {

    /* JADX INFO: renamed from: T */
    public final C0297hy f18312T;

    /* JADX INFO: renamed from: U */
    public final dn2 f18313U;

    /* JADX INFO: renamed from: V */
    public boolean f18314V = true;

    public kn2(C0297hy c0297hy) {
        this.f18312T = c0297hy;
        this.f18313U = new dn2(c0297hy);
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: K */
    public final void mo6345K(boolean z) {
        if (z) {
            m6347R();
        }
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: M */
    public final void mo6346M(boolean z) {
        this.f18314V = z;
        m6347R();
        C0297hy c0297hy = this.f18312T;
        c0297hy.setFilters(mo6348z(c0297hy.getFilters()));
    }

    /* JADX INFO: renamed from: R */
    public final void m6347R() {
        C0297hy c0297hy = this.f18312T;
        TransformationMethod transformationMethod = c0297hy.getTransformationMethod();
        if (this.f18314V) {
            if (!(transformationMethod instanceof on2) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new on2(transformationMethod);
            }
        } else if (transformationMethod instanceof on2) {
            transformationMethod = ((on2) transformationMethod).f25936i;
        }
        c0297hy.setTransformationMethod(transformationMethod);
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: z */
    public final InputFilter[] mo6348z(InputFilter[] inputFilterArr) {
        if (!this.f18314V) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof dn2) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            dn2 dn2Var = this.f18313U;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dn2Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == dn2Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
