package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs2 {

    /* JADX INFO: renamed from: a */
    public static final qs2 f31087a = new qs2();

    /* JADX INFO: renamed from: b */
    public static final qs2 f31088b;

    static {
        xa7 xa7Var = xa7.f40023c;
        qs2 qs2Var = null;
        try {
            qs2Var = (qs2) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f31088b = qs2Var;
    }
}
