package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fp4 {

    /* JADX INFO: renamed from: a */
    public static final ep4 f9764a;

    /* JADX INFO: renamed from: b */
    public static final ep4 f9765b;

    static {
        xa7 xa7Var = xa7.f40023c;
        ep4 ep4Var = null;
        try {
            ep4Var = (ep4) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9764a = ep4Var;
        f9765b = new ep4();
    }
}
