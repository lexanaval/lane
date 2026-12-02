package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class od7 {

    /* JADX INFO: renamed from: i */
    public static final od7 f25240i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ od7[] f25241j;

    static {
        od7 od7Var = new od7("DEFAULT", 0);
        f25240i = od7Var;
        od7 od7Var2 = new od7("UNMETERED_ONLY", 1);
        od7 od7Var3 = new od7("UNMETERED_OR_DAILY", 2);
        od7 od7Var4 = new od7("FAST_IF_RADIO_AWAKE", 3);
        od7 od7Var5 = new od7("NEVER", 4);
        od7 od7Var6 = new od7("UNRECOGNIZED", 5);
        f25241j = new od7[]{od7Var, od7Var2, od7Var3, od7Var4, od7Var5, od7Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, od7Var);
        sparseArray.put(1, od7Var2);
        sparseArray.put(2, od7Var3);
        sparseArray.put(3, od7Var4);
        sparseArray.put(4, od7Var5);
        sparseArray.put(-1, od7Var6);
    }

    public static od7 valueOf(String str) {
        return (od7) Enum.valueOf(od7.class, str);
    }

    public static od7[] values() {
        return (od7[]) f25241j.clone();
    }
}
