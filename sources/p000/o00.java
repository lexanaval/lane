package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o00 {

    /* JADX INFO: renamed from: a */
    public static final int f24620a;

    static {
        Object oq7Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            oq7Var = property != null ? ul8.m10762Z(property) : null;
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        Integer num = (Integer) (oq7Var instanceof oq7 ? null : oq7Var);
        f24620a = num != null ? num.intValue() : 2097152;
    }
}
