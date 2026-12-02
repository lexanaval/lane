package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 {

    /* JADX INFO: renamed from: i */
    public static final uf1 f35592i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ uf1[] f35593j;

    /* JADX INFO: Fake field, exist only in values array */
    uf1 EF0;

    static {
        uf1 uf1Var = new uf1("NOT_SET", 0);
        uf1 uf1Var2 = new uf1("EVENT_OVERRIDE", 1);
        f35592i = uf1Var2;
        f35593j = new uf1[]{uf1Var, uf1Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, uf1Var);
        sparseArray.put(5, uf1Var2);
    }

    public static uf1 valueOf(String str) {
        return (uf1) Enum.valueOf(uf1.class, str);
    }

    public static uf1[] values() {
        return (uf1[]) f35593j.clone();
    }
}
