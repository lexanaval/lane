package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p05 {

    /* JADX INFO: renamed from: a */
    public static final o05 f26553a;

    /* JADX INFO: renamed from: b */
    public static final o05 f26554b;

    static {
        xa7 xa7Var = xa7.f40023c;
        o05 o05Var = null;
        try {
            o05Var = (o05) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f26553a = o05Var;
        f26554b = new o05();
    }
}
